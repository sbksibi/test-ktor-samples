import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.prTest() {
    routing {
        get("/stock/search") {
            val name = call.request.queryParameters["name"]
            val rows = db.createStatement().executeQuery("SELECT sku FROM stock WHERE name = '$name'")
            call.respondText(if (rows.next()) rows.getString(1) else "")
        }
    }
}
