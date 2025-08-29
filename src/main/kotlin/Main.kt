import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.io.File

fun main() {
    embeddedServer(Netty, port = 8456) {
        module()
    }.start(wait = true)
}

fun Application.module() {
    routing {
        get("/") {
            call.respondText("BIAT")
            File("log.txt").writeText("test")
        }
        get("/getId") {
            File("id.txt").writeText("${File("id.txt").readText().toInt()+1}")
            call.respondText(File("id.txt").readText())
        }
        get("/getIdInfo/{id?}") {
            val id = call.parameters["id"]!!.toInt()
            call.respondText(getResList(id).joinToString("\n"))
        }
        get("/{fil?}/{emp?}") {
            val idf = call.parameters["fil"]!!.toInt()
            val emp = call.parameters["emp"]!!.toInt()
            if (!employeeExists(idf,emp)){
                call.respondText("404")
            }
            call.respondText(employeeDetails(idf,emp).dropLast(1))
        }
        get("/time/{fil?}/{emp?}/{date?}") {
            val idf = call.parameters["fil"]!!.toInt()
            val emp = call.parameters["emp"]!!.toInt()
            val date = call.parameters["date"]!!
            if (!employeeExists(idf,emp)){
                call.respondText("404")
            }
            call.respondText(employeeResOnDay(idf,emp,date).toString())
        }
        get("/create/{fil?}/{emp?}/{name?}") {
            val idf = call.parameters["fil"]!!.toInt()
            val emp = call.parameters["emp"]!!.toInt()
            val name = call.parameters["name"]!!
            if (employeeExists(idf,emp)){
                call.respondText("404")
            }
            createEmployee(idf,emp,name)
            call.respondText("200")
        }
        get("/{fil?}/{emp?}/{id?}/{duration?}/{date?}") {
            val idf = call.parameters["fil"]!!.toInt()
            val emp = call.parameters["emp"]!!.toInt()
            val id = call.parameters["id"]!!.toInt()
            val duration = call.parameters["duration"]!!.toInt()
            val date = call.parameters["date"]!!
            if (!employeeExists(idf,emp)){
                call.respondText("404")
            }
            log("test")
            reserveEmployee(idf,emp,id,duration,date)
            call.respondText("200")
        }
        get("/{fil?}") {
            if ((call.parameters["fil"])=="filiales"){
                File("log.txt").appendText(listFiliales().toString())
                call.respondText(listFiliales().joinToString("\n"))
            }
            val idf = call.parameters["fil"]!!.toInt()
            call.respondText(listFileNames(idf).map{s->s+","+employeeName(idf,s.toInt())}.joinToString("\n"))
        }
    }
}
