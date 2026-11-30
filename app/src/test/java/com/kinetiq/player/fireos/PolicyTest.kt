package com.kinetiq.player.fireos
import org.junit.Test
import org.junit.Assert.*
class PolicyTest {
    @Test fun urlPolicy(){assertNull(Policy.https("http://example.org/a"));assertNull(Policy.https("https://user:pass@example.org"));assertNull(Policy.https("https://example.org/#x"));assertEquals("https://example.org/a",Policy.https("https://example.org/a"))}
    @Test fun identities(){assertNotEquals(Policy.key("a","bc","d"),Policy.key("ab","c","d"));assertNotEquals(Policy.key("a","b","1"),Policy.key("b","b","1"))}
    @Test fun rate(){var now=1000L;val gate=RateGate{now};val a="https://a.example/x";val b="https://b.example/x";assertEquals(0L,gate.remaining(a));gate.observe(a,403,null);assertEquals(0L,gate.remaining(a));gate.observe(a,503,null);assertEquals(0L,gate.remaining(a));gate.observe(a,429,"5");assertEquals(5000L,gate.remaining(a));assertEquals(0L,gate.remaining(b));gate.observe(a,200,null);assertEquals(5000L,gate.remaining(a));now+=5000;assertEquals(0L,gate.remaining(a));gate.observe(a,429,null);assertEquals(120000L,gate.remaining(a))}
}
