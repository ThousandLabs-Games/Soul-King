package com.thousandlabs.soulking.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.TrendingUp
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.Castle
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.Whatshot
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.LiveTv
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.NightsStay
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.outlined.Sailing
import androidx.compose.material.icons.outlined.Tv
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Morceau précis choisi à la main : vérifié avant d'entrer dans la partie.
 * [alts] : autres façons d'écrire le titre. [loose] : génériques, reconnus par le nom de l'émission.
 */
data class Curated(
    val title: String,
    val artist: String = "",
    val anime: String? = null,
    val alts: List<String> = emptyList(),
    val query: String? = null,
    val loose: Boolean = false,
    /** Le résultat doit être présenté comme un générique (« Générique », « Theme »…). */
    val needsMarker: Boolean = false,
    /** Générique sans paroles à l'origine : une version instrumentale est la bonne. */
    val instrumentalOk: Boolean = false,
    /** Mots qui signalent une autre version (suite, reboot récent) : résultat refusé. */
    val exclude: List<String> = emptyList(),
)

/** Écarte les autres versions de l'émission (suites, reboots). */
private fun Curated.except(vararg words: String) = copy(exclude = exclude + words)

private fun Curated.instrumental() = copy(instrumentalOk = true)

/** Générique de dessin animé, recherché en version française par le nom de l'émission. */
private fun cartoon(show: String, vararg alts: String) =
    Curated(title = show, anime = show, alts = alts.toList(), query = "générique $show", loose = true, needsMarker = true)

/** Générique dont la version originale est celle que tout le monde connaît. */
private fun cartoonOriginal(show: String, query: String, vararg alts: String) =
    Curated(title = show, anime = show, alts = alts.toList(), query = query, loose = true)

data class ThemeDef(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    /** Les morceaux les plus connus de chacun de ces artistes. */
    val artists: List<String> = emptyList(),
    /** Recherches de playlists publiques. */
    val playlists: List<String> = emptyList(),
    /** Morceaux précis. */
    val curated: List<Curated> = emptyList(),
    /** Tous les morceaux du thème appartiennent à cet animé. */
    val forceAnime: String? = null,
    /** Morceaux du téléphone qui vont avec : un animé précis… */
    val localAnime: String? = null,
    /** … ou tous les openings du téléphone. */
    val localAnyAnime: Boolean = false,
    /** Mot affiché dans la question : « Trouvez le dessin animé ». */
    val whoWord: String? = null,
    /** On devine uniquement l'émission ou l'animé, pas le titre. */
    val whoOnly: Boolean = false,
)

object Themes {

    private val rapUs = ThemeDef(
        id = "rap_us",
        title = "Rap US",
        subtitle = "Travis Scott, Drake, Kendrick, Juice WRLD…",
        icon = Icons.Outlined.Mic,
        artists = listOf(
            "Travis Scott", "Drake", "Kendrick Lamar", "J. Cole", "Juice WRLD", "XXXTENTACION", "Lil Uzi Vert",
            "Post Malone", "21 Savage", "Future", "Lil Baby", "Gunna", "Playboi Carti", "Metro Boomin",
            "Kanye West", "Eminem", "Nicki Minaj", "Cardi B", "Megan Thee Stallion", "Doja Cat", "Roddy Ricch",
            "DaBaby", "Don Toliver", "Tyler, The Creator", "A\$AP Rocky", "Lil Nas X", "Jack Harlow", "NBA YoungBoy",
        ),
    )

    private val drill = ThemeDef(
        id = "drill",
        title = "Drill",
        subtitle = "UK et US : Pop Smoke, Central Cee…",
        icon = Icons.Outlined.GraphicEq,
        artists = listOf(
            "Pop Smoke", "Central Cee", "Digga D", "Headie One", "Fivio Foreign", "Chief Keef", "King Von",
            "Unknown T", "Russ Millions", "Sheff G", "Kay Flock", "Lil Durk", "Dutchavelli",
        ),
        playlists = listOf("drill hits"),
    )

    private val rnb = ThemeDef(
        id = "rnb_us",
        title = "R&B US",
        subtitle = "SZA, The Weeknd, Chris Brown, Rihanna…",
        icon = Icons.Outlined.NightsStay,
        artists = listOf(
            "SZA", "The Weeknd", "Chris Brown", "Rihanna", "Summer Walker", "Brent Faiyaz", "Bryson Tiller",
            "Khalid", "Daniel Caesar", "Frank Ocean", "H.E.R.", "Jhené Aiko", "6LACK", "Giveon", "Tems",
            "Usher", "Beyoncé", "Bruno Mars", "Tinashe", "Kehlani", "Ella Mai", "Victoria Monét", "PARTYNEXTDOOR",
        ),
    )

    private val classics = ThemeDef(
        id = "classics",
        title = "Classiques",
        subtitle = "Les tubes d'avant que tout le monde connaît encore",
        icon = Icons.Outlined.AutoAwesome,
        curated = listOf(
            Curated("Billie Jean", "Michael Jackson"),
            Curated("Beat It", "Michael Jackson"),
            Curated("Thriller", "Michael Jackson"),
            Curated("Smooth Criminal", "Michael Jackson"),
            Curated("Bohemian Rhapsody", "Queen"),
            Curated("We Will Rock You", "Queen"),
            Curated("Don't Stop Me Now", "Queen"),
            Curated("Another One Bites the Dust", "Queen"),
            Curated("Take On Me", "a-ha"),
            Curated("Africa", "Toto"),
            Curated("Eye of the Tiger", "Survivor"),
            Curated("Dancing Queen", "ABBA"),
            Curated("Gimme! Gimme! Gimme!", "ABBA"),
            Curated("I Will Survive", "Gloria Gaynor"),
            Curated("Stayin' Alive", "Bee Gees"),
            Curated("September", "Earth, Wind & Fire"),
            Curated("Livin' on a Prayer", "Bon Jovi"),
            Curated("Sweet Child O' Mine", "Guns N' Roses"),
            Curated("Don't Stop Believin'", "Journey"),
            Curated("Never Gonna Give You Up", "Rick Astley"),
            Curated("Toxic", "Britney Spears"),
            Curated("...Baby One More Time", "Britney Spears"),
            Curated("Wannabe", "Spice Girls"),
            Curated("Crazy in Love", "Beyoncé"),
            Curated("In the End", "Linkin Park"),
            Curated("Numb", "Linkin Park"),
            Curated("Mr. Brightside", "The Killers"),
            Curated("Seven Nation Army", "The White Stripes"),
            Curated("Smells Like Teen Spirit", "Nirvana"),
            Curated("Hey Ya!", "OutKast"),
            Curated("Yeah!", "Usher"),
            Curated("In Da Club", "50 Cent"),
            Curated("Lose Yourself", "Eminem"),
            Curated("Gasolina", "Daddy Yankee"),
            Curated("Macarena", "Los Del Rio"),
            Curated("Barbie Girl", "Aqua"),
            Curated("Blue (Da Ba Dee)", "Eiffel 65"),
            Curated("Rasputin", "Boney M."),
            Curated("Careless Whisper", "George Michael"),
            Curated("Everybody (Backstreet's Back)", "Backstreet Boys"),
            Curated("Bye Bye Bye", "NSYNC"),
            Curated("Umbrella", "Rihanna"),
            Curated("Hips Don't Lie", "Shakira"),
            Curated("Waka Waka", "Shakira"),
            Curated("Diamonds", "Rihanna"),
            Curated("Boulevard of Broken Dreams", "Green Day"),
            Curated("Somebody That I Used to Know", "Gotye"),
            Curated("Rolling in the Deep", "Adele"),
            Curated("Gangnam Style", "PSY"),
            Curated("Party Rock Anthem", "LMFAO"),
            Curated("I Gotta Feeling", "Black Eyed Peas"),
            Curated("Low", "Flo Rida"),
            Curated("Danza Kuduro", "Don Omar"),
            Curated("Bad", "Michael Jackson"),
            Curated("Uptown Funk", "Mark Ronson"),
            Curated("Happy", "Pharrell Williams"),
        ),
    )

    private val worldHits = ThemeDef(
        id = "world_hits",
        title = "Hits mondiaux",
        subtitle = "Blinding Lights, Heat Waves, 7 Years, Despacito…",
        icon = Icons.Outlined.Public,
        curated = listOf(
            Curated("7 Years", "Lukas Graham"),
            Curated("Shape of You", "Ed Sheeran"),
            Curated("Perfect", "Ed Sheeran"),
            Curated("Thinking Out Loud", "Ed Sheeran"),
            Curated("Rolling in the Deep", "Adele"),
            Curated("Someone Like You", "Adele"),
            Curated("Hello", "Adele"),
            Curated("Uptown Funk", "Mark Ronson"),
            Curated("Despacito", "Luis Fonsi"),
            Curated("Gangnam Style", "PSY"),
            Curated("Blinding Lights", "The Weeknd"),
            Curated("Starboy", "The Weeknd"),
            Curated("Happy", "Pharrell Williams"),
            Curated("Old Town Road", "Lil Nas X"),
            Curated("Bad Guy", "Billie Eilish"),
            Curated("Birds of a Feather", "Billie Eilish"),
            Curated("Levitating", "Dua Lipa"),
            Curated("Dance Monkey", "Tones And I"),
            Curated("Believer", "Imagine Dragons"),
            Curated("Radioactive", "Imagine Dragons"),
            Curated("Counting Stars", "OneRepublic"),
            Curated("Wake Me Up", "Avicii"),
            Curated("Titanium", "David Guetta"),
            Curated("Faded", "Alan Walker"),
            Curated("See You Again", "Wiz Khalifa"),
            Curated("Let Her Go", "Passenger"),
            Curated("Love Yourself", "Justin Bieber"),
            Curated("Sorry", "Justin Bieber"),
            Curated("Baby", "Justin Bieber"),
            Curated("Waka Waka", "Shakira"),
            Curated("Hips Don't Lie", "Shakira"),
            Curated("Umbrella", "Rihanna"),
            Curated("Diamonds", "Rihanna"),
            Curated("Single Ladies", "Beyoncé"),
            Curated("Halo", "Beyoncé"),
            Curated("Firework", "Katy Perry"),
            Curated("Roar", "Katy Perry"),
            Curated("Poker Face", "Lady Gaga"),
            Curated("Bad Romance", "Lady Gaga"),
            Curated("Shallow", "Lady Gaga"),
            Curated("Viva la Vida", "Coldplay"),
            Curated("Yellow", "Coldplay"),
            Curated("Somebody That I Used to Know", "Gotye"),
            Curated("Call Me Maybe", "Carly Rae Jepsen"),
            Curated("Shake It Off", "Taylor Swift"),
            Curated("Blank Space", "Taylor Swift"),
            Curated("Cheap Thrills", "Sia"),
            Curated("Chandelier", "Sia"),
            Curated("Sugar", "Maroon 5"),
            Curated("Moves Like Jagger", "Maroon 5"),
            Curated("Payphone", "Maroon 5"),
            Curated("Stay", "The Kid LAROI"),
            Curated("As It Was", "Harry Styles"),
            Curated("Flowers", "Miley Cyrus"),
            Curated("Wrecking Ball", "Miley Cyrus"),
            Curated("Party Rock Anthem", "LMFAO"),
            Curated("I Gotta Feeling", "Black Eyed Peas"),
            Curated("Rather Be", "Clean Bandit"),
            Curated("Lean On", "Major Lazer"),
            Curated("Closer", "The Chainsmokers"),
            Curated("Havana", "Camila Cabello"),
            Curated("Señorita", "Shawn Mendes"),
            Curated("Stressed Out", "twenty one pilots"),
            Curated("Grenade", "Bruno Mars"),
            Curated("Just the Way You Are", "Bruno Mars"),
            Curated("Locked Out of Heaven", "Bruno Mars"),
            Curated("Calm Down", "Rema"),
            Curated("Watermelon Sugar", "Harry Styles"),
            Curated("Hall of Fame", "The Script"),
            Curated("Love the Way You Lie", "Eminem"),
            Curated("Without Me", "Eminem"),
            Curated("Stereo Hearts", "Gym Class Heroes"),
            Curated("Timber", "Pitbull"),
            Curated("Give Me Everything", "Pitbull"),
            Curated("Dynamite", "Taio Cruz"),
            Curated("On the Floor", "Jennifer Lopez"),
            Curated("Danza Kuduro", "Don Omar"),
            Curated("Mi Gente", "J Balvin"),
            Curated("Drivers License", "Olivia Rodrigo"),
            Curated("Espresso", "Sabrina Carpenter"),
            Curated("APT.", "ROSÉ"),
            Curated("Die With A Smile", "Lady Gaga"),
            Curated("Cruel Summer", "Taylor Swift"),
            Curated("Unholy", "Sam Smith"),
            Curated("Rockabye", "Clean Bandit"),
            Curated("Treat You Better", "Shawn Mendes"),
            Curated("Industry Baby", "Lil Nas X"),
            Curated("Heat Waves", "Glass Animals"),
            Curated("good 4 u", "Olivia Rodrigo"),
            Curated("Peaches", "Justin Bieber"),
            Curated("MONTERO (Call Me By Your Name)", "Lil Nas X"),
            Curated("Kill Bill", "SZA"),
            Curated("Anti-Hero", "Taylor Swift"),
            Curated("vampire", "Olivia Rodrigo"),
            Curated("Paint The Town Red", "Doja Cat"),
            Curated("Greedy", "Tate McRae"),
            Curated("Lovin On Me", "Jack Harlow"),
            Curated("Beautiful Things", "Benson Boone"),
            Curated("Too Sweet", "Hozier"),
            Curated("Lose Control", "Teddy Swims"),
            Curated("Please Please Please", "Sabrina Carpenter"),
            Curated("Not Like Us", "Kendrick Lamar"),
            Curated("luther", "Kendrick Lamar"),
            Curated("Save Your Tears", "The Weeknd"),
            Curated("Shivers", "Ed Sheeran"),
            Curated("Bad Habits", "Ed Sheeran"),
            Curated("Sunflower", "Post Malone"),
            Curated("Circles", "Post Malone"),
            Curated("Someone You Loved", "Lewis Capaldi"),
            Curated("Watermelon Sugar", "Harry Styles"),
            Curated("Mood", "24kGoldn"),
            Curated("Savage Love", "Jawsh 685"),
            Curated("Unstoppable", "Sia"),
            Curated("Enemy", "Imagine Dragons"),
            Curated("Thunder", "Imagine Dragons"),
            Curated("Cupid", "FIFTY FIFTY"),
            Curated("Dynamite", "BTS"),
            Curated("Pink Venom", "BLACKPINK"),
            Curated("Daylight", "David Kushner"),
            Curated("Ella Baila Sola", "Eslabon Armado"),
            Curated("Tití Me Preguntó", "Bad Bunny"),
        ),
    )

    private val nowHits = ThemeDef(
        id = "now_hits",
        title = "Hits du moment",
        subtitle = "Ce qui tourne en ce moment dans le monde",
        icon = Icons.AutoMirrored.Outlined.TrendingUp,
        playlists = listOf("Top Worldwide", "Global Top 50", "Top Hits"),
    )

    private val animeOpenings = ThemeDef(
        id = "anime",
        title = "Openings cultes",
        subtitle = "Naruto, Attack on Titan, Dragon Ball…",
        icon = Icons.Outlined.LiveTv,
        curated = listOf(
            Curated("We Are!", "Hiroshi Kitadani", "One Piece"),
            Curated("Blue Bird", "Ikimonogakari", "Naruto Shippuden"),
            Curated("Silhouette", "KANA-BOON", "Naruto Shippuden"),
            Curated("Sign", "FLOW", "Naruto Shippuden"),
            Curated("GO!!!", "FLOW", "Naruto"),
            Curated("Haruka Kanata", "ASIAN KUNG-FU GENERATION", "Naruto"),
            Curated("Guren no Yumiya", "Linked Horizon", "L'Attaque des Titans"),
            Curated("Shinzou wo Sasageyo", "Linked Horizon", "L'Attaque des Titans"),
            Curated("The Rumbling", "SiM", "L'Attaque des Titans"),
            Curated("Unravel", "TK from Ling tosite sigure", "Tokyo Ghoul"),
            Curated("Again", "YUI", "Fullmetal Alchemist: Brotherhood"),
            Curated("Cha-La Head-Cha-La", "Hironobu Kageyama", "Dragon Ball Z"),
            Curated("Dragon Soul", "Takayoshi Tanimoto", "Dragon Ball Kai"),
            Curated("Limit Break x Survivor", "Kazuya Yoshii", "Dragon Ball Super"),
            Curated("The World", "Nightmare", "Death Note"),
            Curated("Kaikai Kitan", "Eve", "Jujutsu Kaisen"),
            Curated("Specialz", "King Gnu", "Jujutsu Kaisen"),
            Curated("Gurenge", "LiSA", "Demon Slayer"),
            Curated("Idol", "YOASOBI", "Oshi no Ko"),
            Curated("Kick Back", "Kenshi Yonezu", "Chainsaw Man"),
            Curated("Peace Sign", "Kenshi Yonezu", "My Hero Academia"),
            Curated("Odd Future", "UVERworld", "My Hero Academia"),
            Curated("Hikaru Nara", "Goose house", "Your Lie in April"),
            Curated("Tank!", "SEATBELTS", "Cowboy Bebop"),
            Curated("A Cruel Angel's Thesis", "Yoko Takahashi", "Neon Genesis Evangelion"),
            Curated("Colors", "FLOW", "Code Geass"),
            Curated("Departure!", "Masatoshi Ono", "Hunter x Hunter"),
            Curated("Mixed Nuts", "Official HIGE DANdism", "Spy x Family"),
            Curated("Bling-Bang-Bang-Born", "Creepy Nuts", "Mashle"),
            Curated("Haruka Mirai", "Kankaku Piero", "Black Clover"),
            Curated("Black Catcher", "Vickeblanka", "Black Clover"),
            Curated("Inferno", "Mrs. GREEN APPLE", "Fire Force"),
            Curated("Hacking to the Gate", "Kanako Itou", "Steins;Gate"),
            Curated("Crossing Field", "LiSA", "Sword Art Online"),
            Curated("Asterisk", "ORANGE RANGE", "Bleach"),
            Curated("Ichirin no Hana", "HIGH and MIGHTY COLOR", "Bleach"),
            Curated("Rolling Star", "YUI", "Bleach"),
            Curated("Bloody Stream", "Coda", "JoJo's Bizarre Adventure"),
            Curated("Great Days", "Karen Aoki", "JoJo's Bizarre Adventure"),
            Curated("Re:Re:", "ASIAN KUNG-FU GENERATION", "Erased"),
        ),
        localAnyAnime = true,
    )

    private val onePiece = ThemeDef(
        id = "one_piece",
        title = "Spécial One Piece",
        subtitle = "Les 29 openings, de We Are! à Luminous",
        icon = Icons.Outlined.Sailing,
        curated = listOf(
            Curated("We Are!", "Hiroshi Kitadani"),
            Curated("Believe", "Folder5"),
            Curated("Hikari e", "The Babystars"),
            Curated("Bon Voyage!", "Bon-Bon Blanco"),
            Curated("Kokoro no Chizu", "BOYSTYLE"),
            Curated("Brand New World", "D-51"),
            Curated("Kaze wo Sagashite", "Mari Yaguchi"),
            Curated("Jungle P", "5050"),
            Curated("Share the World", "TVXQ"),
            Curated("One Day", "The ROOTLESS"),
            Curated("Fight Together", "Namie Amuro"),
            Curated("We Go!", "Hiroshi Kitadani"),
            Curated("Hands Up!", "Kota Shinzato"),
            Curated("Wake Up!", "AAA"),
            Curated("Hard Knock Days", "GENERATIONS"),
            Curated("We Can!", "Kishidan"),
            Curated("Hope", "Namie Amuro"),
            Curated("Super Powers", "V6"),
            Curated("Over the Top", "Hiroshi Kitadani"),
            Curated("Dreamin' On", "Da-iCE"),
            Curated("Paint", "I Don't Like Mondays."),
            Curated("The Peak", "SEKAI NO OWARI"),
            Curated("UUUUUS!", "Hiroshi Kitadani", alts = listOf("Us!", "Assu!", "A-su!")),
            Curated("Tenshi to Akuma", "GRe4N BOYZ", alts = listOf("Angel and Devil", "天使と悪魔")),
            Curated("Carmine", "ELLEGARDEN"),
            Curated("Luminous", "AiNA THE END"),
        ),
        forceAnime = "One Piece",
        localAnime = "One Piece",
    )

    private val cartoons = ThemeDef(
        id = "cartoons",
        title = "Génériques de dessins animés",
        subtitle = "Gulli, Nickelodeon, Disney Channel, Cartoon Network…",
        icon = Icons.Outlined.Tv,
        curated = listOf(
            cartoon("Pokémon"),
            cartoon("Miraculous", "Ladybug"),
            cartoon("LoliRock"),
            cartoon("Yakari"),
            cartoon("Les Lapins Crétins", "Lapins Cretins").instrumental(),
            cartoon("Monster Buster Club"),
            cartoonOriginal("Souvenirs de Gravity Falls", "Gravity Falls main title theme", "Gravity Falls").instrumental(),
            cartoonOriginal("Kung Fu Panda : L'Incroyable Légende", "Kung Fu Panda Legends of Awesomeness theme", "Legends of Awesomeness"),
            cartoon("Dragon Ball Z").except("super", "kai", "gt", "daima", "heroes"),
            cartoon("Code Lyoko", "Un monde sans danger"),
            cartoon("Totally Spies"),
            cartoon("Bob l'éponge"),
            cartoon("Oggy et les Cafards", "Oggy").instrumental(),
            cartoon("Kim Possible"),
            cartoon("Phinéas et Ferb", "Phineas"),
            cartoon("Ben 10").except("2016", "reboot"),
            cartoon("Les Supers Nanas", "Powerpuff"),
            cartoon("Le Laboratoire de Dexter", "Dexter"),
            cartoon("Johnny Test"),
            cartoon("Danny Fantôme", "Danny Phantom"),
            cartoonOriginal("Avatar, le dernier maître de l'air", "Avatar The Last Airbender main title theme", "Last Airbender", "dernier maître de l'air").instrumental().except("korra", "pandora", "horner"),
            cartoonOriginal("Teen Titans", "Teen Titans Theme Puffy AmiYumi").except("go"),
            cartoon("Winx Club"),
            cartoon("W.I.T.C.H.", "Witch"),
            cartoon("Martin Mystère"),
            cartoon("Atomic Betty"),
            cartoon("Les Razmoket", "Rugrats"),
            cartoon("Hé Arnold", "Hey Arnold"),
            cartoon("Jimmy Neutron"),
            cartoon("Yu-Gi-Oh!"),
            cartoon("Beyblade"),
            cartoon("Digimon"),
            cartoon("Inazuma Eleven"),
            cartoon("Olive et Tom"),
            cartoon("Zig et Sharko").instrumental(),
            cartoon("Lilo et Stitch, la série", "Lilo & Stitch The Series"),
            cartoon("Les Tortues Ninja").except("rise", "1987", "mutant mayhem", "chaos mutant"),
            cartoon("Titeuf"),
            cartoon("Les Zinzins de l'espace"),
            cartoon("Foster, la maison des amis imaginaires", "Foster"),
            cartoon("Ed, Edd et Eddy").instrumental(),
            cartoon("Courage, le chien froussard", "Courage le chien").instrumental(),
            cartoon("Samouraï Jack").instrumental(),
            cartoon("Les Pingouins de Madagascar").instrumental(),
            cartoonOriginal("Sonic X", "Gotta Go Fast Sonic X", "Gotta Go Fast"),
            cartoon("Hamtaro"),
            cartoon("Bakugan"),
            cartoonOriginal("Ninjago", "The Weekend Whip The Fold", "Weekend Whip"),
            cartoon("Galactik Football"),
            cartoonOriginal("Le Monde incroyable de Gumball", "The Amazing World of Gumball theme", "Gumball"),
            cartoonOriginal("Adventure Time", "Adventure Time theme"),
            cartoon("Kid Paddle"),
            cartoon("Mes parrains sont magiques"),
            cartoon("Wakfu"),
            cartoon("Détective Conan"),
            cartoonOriginal("Les Simpson", "The Simpsons Main Title Theme Danny Elfman", "Simpsons").instrumental(),
            cartoon("Dora l'exploratrice"),
        ),
        whoWord = "le dessin animé",
        whoOnly = true,
    )

    private val rapFr = ThemeDef(
        id = "rap_fr",
        title = "Rap français",
        subtitle = "Ninho, Gazo, Tiakola, PNL, SCH…",
        icon = Icons.Outlined.RecordVoiceOver,
        artists = listOf(
            "Ninho", "Gazo", "Tiakola", "Werenoi", "PNL", "SCH", "Jul", "Damso", "Booba", "Hamza", "Niska", "Naps",
            "Heuss L'enfoiré", "Leto", "Zola", "Koba LaD", "Maes", "Freeze Corleone", "Josman", "Aya Nakamura",
            "Soolking", "Tayc", "Dadju", "La Fève", "Nekfeu", "Orelsan", "Kaaris", "Lacrim",
        ),
    )

    private val popUs = ThemeDef(
        id = "pop",
        title = "Pop internationale",
        subtitle = "Taylor Swift, Billie Eilish, Dua Lipa, Ed Sheeran…",
        icon = Icons.Outlined.Star,
        artists = listOf(
            "Taylor Swift", "Billie Eilish", "Dua Lipa", "Ed Sheeran", "Ariana Grande", "Olivia Rodrigo", "Harry Styles",
            "Justin Bieber", "Doja Cat", "Sabrina Carpenter", "Lady Gaga", "Katy Perry", "Shawn Mendes", "Camila Cabello",
            "Selena Gomez", "Miley Cyrus", "Imagine Dragons", "Coldplay", "Maroon 5", "Charlie Puth", "Sia", "Lizzo",
            "Halsey", "Lewis Capaldi", "Benson Boone", "Chappell Roan", "Tate McRae", "Glass Animals", "OneRepublic",
        ),
    )

    private val years2000 = ThemeDef(
        id = "y2000",
        title = "Années 2000",
        subtitle = "Les tubes qui passaient partout quand on était petits",
        icon = Icons.Outlined.History,
        playlists = listOf("Hits 2000s", "Best of 2000s", "2000s Party", "Années 2000"),
        artists = listOf("Akon", "Sean Paul", "50 Cent", "Eminem", "Rihanna", "Usher", "Black Eyed Peas", "Shakira", "Beyoncé", "Timbaland"),
    )

    private val years2010 = ThemeDef(
        id = "y2010",
        title = "Années 2010",
        subtitle = "Gangnam Style, Uptown Funk, Despacito, See You Again…",
        icon = Icons.Outlined.Celebration,
        playlists = listOf("Hits 2010s", "Best of 2010s", "2010s Party", "Années 2010"),
    )

    private val tiktok = ThemeDef(
        id = "tiktok",
        title = "Viraux TikTok",
        subtitle = "Les sons que tout le monde reconnaît en deux secondes",
        icon = Icons.Outlined.Whatshot,
        playlists = listOf("TikTok Viral", "TikTok Hits", "Viral Hits", "TikTok Songs"),
    )

    private val latino = ThemeDef(
        id = "latino",
        title = "Latino et reggaeton",
        subtitle = "Bad Bunny, J Balvin, Karol G, Daddy Yankee…",
        icon = Icons.Outlined.LocalFireDepartment,
        artists = listOf(
            "Bad Bunny", "J Balvin", "Karol G", "Daddy Yankee", "Ozuna", "Maluma", "Rauw Alejandro", "Anuel AA",
            "Feid", "Peso Pluma", "Nicky Jam", "Myke Towers", "Rosalía", "Shakira", "Luis Fonsi", "Becky G",
        ),
    )

    private val kpop = ThemeDef(
        id = "kpop",
        title = "K-pop",
        subtitle = "BTS, BLACKPINK, Stray Kids, NewJeans…",
        icon = Icons.Outlined.MusicNote,
        artists = listOf(
            "BTS", "BLACKPINK", "Stray Kids", "NewJeans", "TWICE", "SEVENTEEN", "aespa", "LE SSERAFIM", "IVE",
            "Jungkook", "Jimin", "LISA", "JENNIE", "ROSÉ", "PSY", "EXO", "ITZY", "(G)I-DLE",
        ),
    )

    private val disney = ThemeDef(
        id = "disney",
        title = "Chansons Disney",
        subtitle = "La Reine des neiges, Le Roi lion, Vaiana, Encanto…",
        icon = Icons.Outlined.Castle,
        playlists = listOf("Disney Hits", "Disney Songs", "Chansons Disney", "Disney Classics"),
    )

    private val gaming = ThemeDef(
        id = "gaming",
        title = "Jeux vidéo",
        subtitle = "Fortnite, Minecraft, Mario, Pokémon, GTA…",
        icon = Icons.Outlined.SportsEsports,
        playlists = listOf("Video Game Music", "Video Game Themes", "Gaming Soundtracks", "Fortnite"),
    )

    /** Tous les thèmes musicaux mélangés (sans les génériques) : un échantillon d'artistes à chaque partie. */
    private val mix by lazy {
        val sources = listOf(rapUs, drill, rnb, classics, worldHits, popUs, latino, kpop, rapFr)
        ThemeDef(
            id = "mix",
            title = "Mix total",
            subtitle = "Un peu de tout : rap, pop, R&B, classiques, latino…",
            icon = Icons.Outlined.Shuffle,
            artists = sources.flatMap { it.artists }.distinct(),
            playlists = listOf("Global Top 50", "Hits 2010s", "TikTok Viral"),
            curated = worldHits.curated,
        )
    }

    val all: List<ThemeDef> by lazy {
        listOf(mix, rapUs, drill, rnb, popUs, classics, worldHits, nowHits, tiktok, years2000, years2010, latino, kpop,
            animeOpenings, onePiece, cartoons, disney, gaming, rapFr)
    }
}
