// DummyData.kt (or wherever you have it)
import android.os.Build
import androidx.annotation.RequiresApi
import com.example.taskmanager.data.Event
import java.time.LocalDateTime
import com.example.taskmanager.R

@RequiresApi(Build.VERSION_CODES.O)
val dummyEvents = listOf(
    // Music
    Event("Jazz Night", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 12, 19, 0), "Toronto", "Smooth jazz melodies in an intimate setting with top local artists.", 45.0),
    Event("Rock Concert", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 15, 20, 30), "Toronto",
        "High-energy rock show featuring legendary bands and new hits.", 75.00),
    Event("Indie Vibes", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 18, 18, 0), "Montreal",
        "Discover emerging indie talents in a cozy venue.", 35.00),
    Event("Classical Evening", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 20, 19, 30), "Montreal",
        "Timeless classical masterpieces performed by a full orchestra.", 60.00),
    Event("Pop Hits Live", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 22, 20, 0), "Vancouver",
        "All your favorite pop anthems live on stage!", 85.00),
    Event("Acoustic Sessions", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 25, 17, 0), "Vancouver",
        "Unplugged and intimate acoustic performances.", 40.00),

    // Sports
    Event("City Marathon", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 10, 8, 0), "Montreal",
        "42K run through the heart of the city. All levels welcome!", 55.00),
    Event("Soccer Finals", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 14, 16, 0), "Montreal",
        "Championship match between top rival teams.", 120.00),
    Event("Basketball Tournament", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 17, 15, 30), "Toronto",
        "3-day pro tournament with slam dunks and thrill.", 90.00),
    Event("Swimming Gala", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 19, 10, 0), "Toronto",
        "Olympic-level swimmers compete for gold.", 50.00),
    Event("Tennis Open", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 21, 14, 0), "Vancouver",
        "Grand slam qualifier with world-class players.", 110.00),
    Event("Cycling Championship", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 24, 9, 30), "Vancouver",
        "100km race through scenic coastal routes.", 65.00),

    // Workshop
    Event("Photography 101", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 11, 13, 0), "Montreal",
        "Learn composition, lighting, and editing basics.", 80.00),
    Event("Cooking Basics", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 13, 11, 0), "Montreal",
        "Master essential knife skills and simple recipes.", 70.00),
    Event("Painting Masterclass", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 16, 14, 0), "Vancouver",
        "Oil and acrylic techniques with a pro artist.", 95.00),
    Event("DIY Crafts", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 18, 10, 30), "Vancouver",
        "Create home decor from recycled materials.", 45.00),
    Event("Coding Bootcamp", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 20, 15, 0), "Vancouver",
        "Build your first app in Kotlin/Android.", 150.00),
    Event("Yoga Workshop", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 23, 9, 0), "Vancouver",
        "Deep stretch and mindfulness for all levels.", 55.00),

    // Exhibition
    Event("Art Expo", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 12, 10, 0), "Montreal",
        "Contemporary works from 50+ international artists.", 25.00),
    Event("Tech Innovations", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 14, 12, 0), "Montreal",
        "Latest gadgets, AI demos, and startup pitches.", 30.00),
    Event("Car Show", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 17, 11, 0), "Toronto",
        "Supercars, classics, and electric future.", 40.00),
    Event("Food Fair", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 19, 13, 0), "Toronto",
        "Taste global cuisines from 100+ vendors.", 20.00),
    Event("Science Expo", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 21, 10, 0), "Vancouver",
        "Interactive experiments and VR science journeys.", 35.00),
    Event("Photography Exhibition", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 24, 14, 0), "Vancouver",
        "Stunning prints from award-winning photographers.", 28.00)
)