import android.os.Build
import androidx.annotation.RequiresApi
import com.example.taskmanager.data.Event
import java.time.LocalDateTime
import com.example.taskmanager.R


@RequiresApi(Build.VERSION_CODES.O)
val dummyEvents = listOf(
    // Music
    Event("Jazz Night", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 12, 19, 0), "Downtown Club"),
    Event("Rock Concert", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 15, 20, 30), "City Arena"),
    Event("Indie Vibes", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 18, 18, 0), "Open Air Stage"),
    Event("Classical Evening", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 20, 19, 30), "Concert Hall"),
    Event("Pop Hits Live", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 22, 20, 0), "Main Square"),
    Event("Acoustic Sessions", R.drawable.headphone, listOf("Music"), LocalDateTime.of(2025, 11, 25, 17, 0), "Cafe Lounge"),

    // Sports
    Event("City Marathon", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 10, 8, 0), "City Streets"),
    Event("Soccer Finals", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 14, 16, 0), "Stadium Field"),
    Event("Basketball Tournament", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 17, 15, 30), "Indoor Arena"),
    Event("Swimming Gala", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 19, 10, 0), "Community Pool"),
    Event("Tennis Open", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 21, 14, 0), "Tennis Court"),
    Event("Cycling Championship", R.drawable.headphone, listOf("Sports"), LocalDateTime.of(2025, 11, 24, 9, 30), "Park Loop"),

    // Workshop
    Event("Photography 101", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 11, 13, 0), "Studio Room A"),
    Event("Cooking Basics", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 13, 11, 0), "Kitchen Hall"),
    Event("Painting Masterclass", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 16, 14, 0), "Art Room"),
    Event("DIY Crafts", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 18, 10, 30), "Community Center"),
    Event("Coding Bootcamp", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 20, 15, 0), "Tech Lab"),
    Event("Yoga Workshop", R.drawable.headphone, listOf("Workshop"), LocalDateTime.of(2025, 11, 23, 9, 0), "Wellness Studio"),

    // Exhibition
    Event("Art Expo", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 12, 10, 0), "Gallery A"),
    Event("Tech Innovations", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 14, 12, 0), "Convention Center"),
    Event("Car Show", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 17, 11, 0), "Exhibition Hall"),
    Event("Food Fair", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 19, 13, 0), "City Square"),
    Event("Science Expo", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 21, 10, 0), "University Hall"),
    Event("Photography Exhibition", R.drawable.headphone, listOf("Exhibition"), LocalDateTime.of(2025, 11, 24, 14, 0), "Gallery B")
)