#!/usr/bin/env python3
"""Read-only assertions plus D-pad input on a disposable Android TV emulator.
Start on the Appearance gallery (Settings > Experience > Appearance), with a QA profile.
No APK installation, data clearing, theme selection, network or file uploads.
"""
import argparse
import re
import subprocess
import time
import unittest
import xml.etree.ElementTree as ET

PACKAGE = 'com.kinetiq.player.fireos'
PATH = '/data/local/tmp/kinetiq-ui-smoke.xml'

def focused(xml):
    root = ET.fromstring(xml)
    nodes = [n for n in root.iter('node') if n.get('package') == PACKAGE and n.get('focused') == 'true' and n.get('focusable') == 'true']
    if len(nodes) != 1:
        raise AssertionError(f'Expected exactly one focused Kinetiq node, got {len(nodes)}')
    n = nodes[0]
    label = n.get('content-desc') or n.get('text') or ''
    if not label.strip():
        raise AssertionError('Focused control has no accessible label')
    return label

def contains(xml, text):
    return any(text in (n.get('text', '') + ' ' + n.get('content-desc', '')) for n in ET.fromstring(xml).iter('node') if n.get('package') == PACKAGE)

class Emulator:
    def __init__(self, serial):
        if not re.fullmatch(r'emulator-\d+', serial):
            raise ValueError('This QA harness only permits a disposable local Android emulator')
        self.serial = serial
    def adb(self, *args):
        return subprocess.run(['adb', '-s', self.serial, *args], check=True, stdout=subprocess.PIPE, stderr=subprocess.PIPE, text=True, timeout=30).stdout
    def snapshot(self):
        self.adb('shell', 'uiautomator', 'dump', PATH)
        return self.adb('shell', 'cat', PATH).strip()
    def key(self, key):
        self.adb('shell', 'input', 'keyevent', key)
        time.sleep(.45)
    def run(self):
        try:
            xml = self.snapshot()
            if not contains(xml, 'Choose your experience'):
                raise AssertionError('Open Appearance in a disposable English QA profile before running')
            start = focused(xml)
            if not any(x in start for x in ('inspired', 'Kinetiq Original')):
                raise AssertionError('Start with a theme tile focused')
            # Navigate without selecting a theme or changing profile data.
            labels = {start}
            for key in ('KEYCODE_DPAD_RIGHT', 'KEYCODE_DPAD_LEFT', 'KEYCODE_DPAD_DOWN', 'KEYCODE_DPAD_UP'):
                self.key(key)
                labels.add(focused(self.snapshot()))
            if len(labels) < 2:
                raise AssertionError('D-pad did not move between accessible controls')
            self.key('KEYCODE_BACK')
            xml = self.snapshot()
            if not contains(xml, 'Appearance:'):
                raise AssertionError('Back did not restore Experience settings')
            if 'Appearance:' not in focused(xml):
                raise AssertionError('Back did not restore Appearance control focus')
            print('PASS: gallery focus movement, accessible focus and Settings restoration')
        finally:
            self.adb('shell', 'rm', '-f', PATH)

class Fixtures(unittest.TestCase):
    def xml(self, *nodes):
        return '<hierarchy>' + ''.join(nodes) + '</hierarchy>'
    def node(self, label='Theme', focus='true', package=PACKAGE):
        return f'<node package="{package}" focused="{focus}" focusable="true" text="" content-desc="{label}"/>'
    def test_description(self):
        self.assertEqual(focused(self.xml(self.node('Kinetiq Original, selected'))), 'Kinetiq Original, selected')
    def test_multiple_focus_rejected(self):
        with self.assertRaises(AssertionError): focused(self.xml(self.node(), self.node()))
    def test_foreign_focus_rejected(self):
        with self.assertRaises(AssertionError): focused(self.xml(self.node(package='com.android.systemui')))
    def test_empty_label_rejected(self):
        with self.assertRaises(AssertionError): focused(self.xml(self.node('')))
    def test_contains_package(self):
        self.assertTrue(contains(self.xml(self.node('Appearance: Netflix-inspired')), 'Appearance:'))
        self.assertFalse(contains(self.xml(self.node('Appearance:', package='other')), 'Appearance:'))
    def test_physical_device_rejected(self):
        with self.assertRaises(ValueError): Emulator('192.168.1.1:5555')

if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--serial', help='Local emulator serial, e.g. emulator-5554')
    parser.add_argument('--self-test', action='store_true')
    args = parser.parse_args()
    if args.self_test:
        unittest.main(argv=[__file__])
    elif args.serial:
        Emulator(args.serial).run()
    else:
        parser.error('Choose --self-test or --serial emulator-NNNN')
