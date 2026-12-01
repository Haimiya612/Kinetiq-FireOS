package com.kinetiq.player.fireos

/** Direct port of the streaming Home browse-scope and preview policies from HomeView.swift. */
object CinemaHomePolicy {
    enum class Scope(val label:String){FOR_YOU("For You"),EXPLORE("Explore"),SHOWS("Shows"),MOVIES("Movies"),NEW_HOT("New & Hot")}
    data class Genre(val id:String,val title:String,val terms:List<String>,val examples:List<String>)
    val genres=listOf(
        Genre("romance","Romance",listOf("romance", "romantik", "romantic"),listOf("roshidere", "Horimiya", "Toradora", "Kaguya-sama", "The Angel Next Door")),
        Genre("romcom","Romantic Comedy",listOf("romcom", "romantic comedy", "romantische komödie"),listOf("Roshidere", "Kaguya-sama", "Nisekoi", "My Dress-Up Darling")),
        Genre("action","Action",listOf("action"),listOf("Attack on Titan", "Jujutsu Kaisen", "Demon Slayer", "Solo Leveling")),
        Genre("fantasy","Fantasy",listOf("fantasy", "fantasie"),listOf("Frieren", "Re:Zero", "Mushoku Tensei", "Fate/Zero")),
        Genre("comedy","Comedy",listOf("comedy", "komödie"),listOf("KonoSuba", "Nichijou", "Gintama", "Spy x Family")),
        Genre("slice","Slice of Life",listOf("slice of life", "alltag"),listOf("Bocchi the Rock", "Yuru Camp", "Non Non Biyori", "K-On")),
        Genre("adventure","Adventure",listOf("adventure", "abenteuer"),listOf("One Piece", "Hunter x Hunter", "Made in Abyss", "Fullmetal Alchemist")),
        Genre("drama","Drama",listOf("drama"),listOf("Violet Evergarden", "Your Lie in April", "Oshi no Ko", "A Silent Voice")),
        Genre("mystery","Mystery",listOf("mystery", "mysterium", "rätsel"),listOf("Death Note", "Erased", "Hyouka", "The Apothecary Diaries")),
        Genre("scifi","Sci-Fi",listOf("sci-fi", "science fiction", "science-fiction"),listOf("Steins Gate", "Psycho-Pass", "Cyberpunk Edgerunners", "Dr Stone")),
        Genre("thriller","Thriller",listOf("thriller", "suspense"),listOf("Monster", "Death Parade", "Paranoia Agent", "The Promised Neverland")),
        Genre("sports","Sports",listOf("sports", "sport"),listOf("Haikyuu", "Blue Lock", "Kuroko", "Yuri on Ice")),
        Genre("supernatural","Supernatural",listOf("supernatural", "übernatürlich"),listOf("Jujutsu Kaisen", "Mob Psycho 100", "Noragami", "Bungo Stray Dogs")),
        Genre("isekai","Isekai",listOf("isekai"),listOf("Re:Zero", "KonoSuba", "Slime", "Overlord")),
        Genre("school","School Life",listOf("school", "schule", "school life"),listOf("Classroom of the Elite", "Assassination Classroom", "Roshidere", "Kakegurui")),
        Genre("historical","Historical",listOf("historical", "history", "historisch"),listOf("Vinland Saga", "Kingdom", "Golden Kamuy", "The Apothecary Diaries")),
        Genre("music","Music",listOf("music", "musik"),listOf("Bocchi the Rock", "Your Lie in April", "K-On", "Sound Euphonium")),
        Genre("mecha","Mecha",listOf("mecha", "robot"),listOf("Gundam", "Code Geass", "Evangelion", "86 Eighty Six")),
        Genre("horror","Horror",listOf("horror", "horror-anime"),listOf("Another", "Higurashi", "Junji Ito", "Mieruko-chan")),
        Genre("psychological","Psychological",listOf("psychological", "psychologisch"),listOf("Death Note", "Monster", "Serial Experiments Lain", "Perfect Blue")),
        Genre("shoujo","Shoujo",listOf("shoujo", "shojo", "shōjo"),listOf("Fruits Basket", "Nana", "Yona of the Dawn", "Ouran Host Club")),
        Genre("shounen","Shounen",listOf("shounen", "shonen", "shōnen"),listOf("Naruto", "Bleach", "One Piece", "Demon Slayer")),
        Genre("seinen","Seinen",listOf("seinen"),listOf("Berserk", "Vinland Saga", "Monster", "Kingdom")),
        Genre("magical","Magical Girl",listOf("magical girl", "mahou shoujo"),listOf("Madoka Magica", "Sailor Moon", "Cardcaptor Sakura", "Precure")),
        Genre("slowburn","Slow-Burn Romance",listOf("slow burn", "slow-burn"),listOf("The Angel Next Door", "Kimi ni Todoke", "Insomniacs After School", "The Dangers in My Heart")),
        Genre("wholesome","Wholesome Romance",listOf("wholesome romance", "sweet romance"),listOf("Tonikawa", "The Angel Next Door", "My Happy Marriage", "A Sign of Affection")),
        Genre("gyaru","Gyaru Romance",listOf("gyaru", "gal romance"),listOf("Hokkaido Gals", "My Dress-Up Darling", "More than a Married Couple", "You and I Are Polar Opposites")),
        Genre("tsundere","Tsundere Romance",listOf("tsundere"),listOf("Toradora", "Roshidere", "Nisekoi", "Maid Sama")),
        Genre("triangles","Love Triangles",listOf("love triangle", "triangle romance"),listOf("The Quintessential Quintuplets", "Blue Spring Ride", "Nisekoi", "White Album 2")),
        Genre("unrequited","Unrequited Love",listOf("unrequited", "one-sided love"),listOf("Ao Haru Ride", "Honey and Clover", "Scums Wish", "Just Because")),
        Genre("teasing","Playful Romance",listOf("teasing romance", "playful romance"),listOf("Teasing Master Takagi-san", "Nagatoro", "Kubo Wont Let Me Be Invisible", "Uzaki-chan Wants to Hang Out")),
        Genre("harem","Harem",listOf("harem"),listOf("The Quintessential Quintuplets", "We Never Learn", "Date A Live", "Nisekoi")),
        Genre("reverse-harem","Reverse Harem",listOf("reverse harem"),listOf("Ouran High School Host Club", "Kiss Him Not Me", "Yona of the Dawn", "Fruits Basket")),
        Genre("josei","Josei",listOf("josei"),listOf("Nana", "Wotakoi", "Chihayafuru", "Paradise Kiss")),
        Genre("iyashikei","Cozy & Healing",listOf("iyashikei", "healing"),listOf("Yuru Camp", "Aria the Animation", "Non Non Biyori", "Flying Witch")),
        Genre("comingofage","Coming of Age",listOf("coming of age"),listOf("A Silent Voice", "March Comes in Like a Lion", "Blue Period", "Orange")),
        Genre("workplace","Workplace",listOf("workplace", "office"),listOf("Wotakoi", "New Game", "Shirobako", "The Masterful Cat Is Depressed Again Today")),
        Genre("food","Food & Cooking",listOf("food", "cooking"),listOf("Food Wars", "Sweetness and Lightning", "Delicious in Dungeon", "Campfire Cooking in Another World")),
        Genre("travel","Travel",listOf("travel", "journey"),listOf("A Place Further than the Universe", "Kino Journey", "Wandering Witch", "Yuru Camp")),
        Genre("darkfantasy","Dark Fantasy",listOf("dark fantasy"),listOf("Berserk", "Made in Abyss", "Claymore", "The Ancient Magus Bride")),
        Genre("highfantasy","High Fantasy",listOf("high fantasy"),listOf("Frieren", "Record of Lodoss War", "Delicious in Dungeon", "Ranking of Kings")),
        Genre("reincarnation","Reincarnation",listOf("reincarnation", "reborn"),listOf("Mushoku Tensei", "That Time I Got Reincarnated as a Slime", "Oshi no Ko", "The Eminence in Shadow")),
        Genre("magic","Magic & Sorcery",listOf("magic", "sorcery"),listOf("Little Witch Academia", "Black Clover", "Mashle", "The Irregular at Magic High School")),
        Genre("superpowers","Superpowers",listOf("superpowers", "special powers"),listOf("My Hero Academia", "Mob Psycho 100", "One Punch Man", "Charlotte")),
        Genre("mythology","Mythology",listOf("mythology", "gods"),listOf("Noragami", "Kamigami no Asobi", "Saint Seiya", "Fate Stay Night")),
        Genre("cyberpunk","Cyberpunk",listOf("cyberpunk"),listOf("Cyberpunk Edgerunners", "Ghost in the Shell", "Akudama Drive", "Psycho-Pass")),
        Genre("timetravel","Time Travel",listOf("time travel"),listOf("Steins Gate", "Erased", "Tokyo Revengers", "Summertime Rendering")),
        Genre("detective","Detective",listOf("detective"),listOf("Detective Conan", "Moriarty the Patriot", "Hyouka", "The Millionaire Detective")),
        Genre("crime","Crime",listOf("crime"),listOf("91 Days", "Banana Fish", "Great Pretender", "Odd Taxi")),
        Genre("survival","Survival",listOf("survival"),listOf("Dr Stone", "The Promised Neverland", "Danganronpa", "Btooom")),
        Genre("postapocalyptic","Post-Apocalyptic",listOf("post-apocalyptic", "apocalypse"),listOf("Girls Last Tour", "Heavenly Delusion", "Attack on Titan", "Seraph of the End")),
        Genre("military","Military",listOf("military", "war"),listOf("86 Eighty Six", "Code Geass", "Saga of Tanya the Evil", "Aldnoah Zero")),
        Genre("samurai","Samurai",listOf("samurai"),listOf("Samurai Champloo", "Rurouni Kenshin", "Dororo", "Sword of the Stranger")),
        Genre("martialarts","Martial Arts",listOf("martial arts"),listOf("Baki", "Kengan Ashura", "Hajime no Ippo", "Kenichi")),
        Genre("racing","Racing",listOf("racing"),listOf("Initial D", "MF Ghost", "Redline", "Overtake")),
        Genre("idols","Idols",listOf("idol"),listOf("Oshi no Ko", "Love Live", "Idolmaster", "Zombieland Saga")),
        Genre("performing","Performing Arts",listOf("performing arts"),listOf("Kageki Shoujo", "Revue Starlight", "Skip Beat", "Welcome to the Ballroom")),
        Genre("vampires","Vampires",listOf("vampire"),listOf("Call of the Night", "Vampire Knight", "Hellsing", "Seraph of the End")),
        Genre("demons","Demons",listOf("demon"),listOf("Demon Slayer", "Blue Exorcist", "The Devil Is a Part Timer", "Black Butler")),
        Genre("urbanfantasy","Urban Fantasy",listOf("urban fantasy"),listOf("Durarara", "Bungo Stray Dogs", "Noragami", "Kekkai Sensen")),
        Genre("thrillerromance","Romantic Suspense",listOf("romantic suspense"),listOf("Engage Kiss", "Future Diary", "Gosick", "Eden of the East")),
        Genre("movies","Anime Movies",listOf("anime movies", "film"),listOf("Your Name", "A Silent Voice", "Weathering with You", "Suzume")),
        Genre("shorts","Short Series",listOf("short series", "short anime"),listOf("Tsurezure Children", "I Cant Understand What My Husband Is Saying", "Honobono Log", "Love Is Like a Cocktail")),
        Genre("classic","Anime Classics",listOf("classic"),listOf("Cowboy Bebop", "Neon Genesis Evangelion", "Sailor Moon", "Yu Yu Hakusho")),
        Genre("games","Video Games",listOf("game", "gaming"),listOf("Sword Art Online", "No Game No Life", "Log Horizon", "Shangri-La Frontier")),
    )
    private val hotLabels=listOf("new","neu","hot","trending","popular","beliebt","top","aktuell","derzeit")
    fun scope(value:String?)=Scope.entries.firstOrNull{it.name==value}?:Scope.FOR_YOU
    fun genre(id:String?)=genres.firstOrNull{it.id==id}
    fun genreMatches(id:String,title:String,feedId:String?,genre:Genre?):Boolean = genre==null||genre.terms.any{(id+" "+title+" "+feedId.orEmpty()).contains(it,ignoreCase=true)}
    fun <T> visibleCards(scope:Scope,shelfTitle:String,cards:List<T>,badge:(T)->String):List<T> = when(scope){
        Scope.FOR_YOU,Scope.EXPLORE->cards
        Scope.SHOWS->cards.filter{!badge(it).equals("movie",true)}
        Scope.MOVIES->cards.filter{badge(it).equals("movie",true)}
        Scope.NEW_HOT->if(hotLabels.any{shelfTitle.contains(it,true)})cards else emptyList()
    }
    fun <T> featured(visible:List<T>,scope:Scope,filtered:Boolean,continues:List<T>,favorites:List<T>,recent:List<T>):T? = visible.firstOrNull() ?: if(scope==Scope.FOR_YOU&&!filtered)continues.firstOrNull()?:favorites.firstOrNull()?:recent.firstOrNull() else null
    fun <T,K> recent(recent:List<T>,continues:List<T>,favorites:List<T>,key:(T)->K):List<T>{val excluded=(continues+favorites).map(key).toSet();return recent.filter{key(it) !in excluded}.distinctBy(key)}
    fun allowProviderFeed(scope:Scope)=scope==Scope.FOR_YOU||scope==Scope.EXPLORE||scope==Scope.NEW_HOT
    fun heroHeight(width:Int,lowMemory:Boolean)=if(lowMemory)(width*0.40f).toInt().coerceIn(180,280) else (width*0.46f).toInt().coerceIn(200,340)
    fun pageSize(lowMemory:Boolean)=if(lowMemory)12 else 18
    // ModuleRuntime.swift: explicit season labels only, not inferred from a flat episode list.
    enum class EpisodeFilter(val label:String){ALL("All"),WATCHED("Watched"),UNWATCHED("Unwatched")}
    private val seasonPatterns=listOf(Regex("(?i)(?:season\\s*|s)(\\d{1,2})\\s*(?:e|ep|episode)\\s*\\d+"),Regex("(?i)\\b(\\d{1,2})x\\d{1,3}\\b"))
    fun season(number:String):Int?=seasonPatterns.firstNotNullOfOrNull{it.find(number)?.groupValues?.getOrNull(1)?.toIntOrNull()?.takeIf{n->n>0}}
    fun episodeMatches(filter:EpisodeFilter,watched:Boolean,selectedSeason:Int?,number:String)= (filter==EpisodeFilter.ALL||filter==EpisodeFilter.WATCHED&&watched||filter==EpisodeFilter.UNWATCHED&&!watched)&&(selectedSeason==null||season(number)==selectedSeason)
}
