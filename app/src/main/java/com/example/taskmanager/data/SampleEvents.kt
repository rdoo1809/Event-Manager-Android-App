import android.os.Build
import androidx.annotation.RequiresApi
import com.example.taskmanager.data.Event
import java.time.LocalDateTime
import com.example.taskmanager.R


@RequiresApi(Build.VERSION_CODES.O)
val dummyEvents = listOf(
    // Music
    Event("Jazz Night", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 12, 19, 0), "Toronto"),
    Event("Rock Concert", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 15, 20, 30), "Toronto"),
    Event("Indie Vibes", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 18, 18, 0), "Montreal"),
    Event("Classical Evening", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 20, 19, 30), "Montreal"),
    Event("Pop Hits Live", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 22, 20, 0), "Vancouver"),
    Event("Acoustic Sessions", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 25, 17, 0), "Vancouver"),

    // Sports
    Event("City Marathon", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 10, 8, 0), "Montreal"),
    Event("Soccer Finals", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 14, 16, 0), "Montreal"),
    Event("Basketball Tournament", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 17, 15, 30), "Toronto"),
    Event("Swimming Gala", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 19, 10, 0), "Toronto"),
    Event("Tennis Open", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 21, 14, 0), "Vancouver"),
    Event("Cycling Championship", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 24, 9, 30), "Vancouver"),

    // Workshop
    Event("Photography 101", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 11, 13, 0), "Montreal"),
    Event("Cooking Basics", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 13, 11, 0), "Montreal"),
    Event("Painting Masterclass", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 16, 14, 0), "Vancouver"),
    Event("DIY Crafts", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 18, 10, 30), "Vancouver"),
    Event("Coding Bootcamp", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 20, 15, 0), "Vancouver"),
    Event("Yoga Workshop", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 23, 9, 0), "Vancouver"),

    // Exhibition
    Event("Art Expo", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 12, 10, 0), "Montreal"),
    Event("Tech Innovations", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 14, 12, 0), "Montreal"),
    Event("Car Show", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 17, 11, 0), "Toronto"),
    Event("Food Fair", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 19, 13, 0), "Toronto"),
    Event("Science Expo", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 21, 10, 0), "Vancouver"),
    Event("Photography Exhibition", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 24, 14, 0), "Vancouver")
)