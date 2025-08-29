import java.io.File

fun createEmployee(idf:Int,ide: Int,name: String){
    val folder = File("filiale/$idf")
    if(!folder.exists()){folder.mkdir()}
    val info = File("filiale/$idf/info")
    info.writeText("nom filiale $idf")
    val file = File("filiale/$idf/$ide")
    file.writeText("$name:")
}

fun employeeExists(idf:Int,ide: Int): Boolean{
    return File("filiale/$idf/$ide").exists()
}

fun reserveEmployee(idf:Int,ide: Int,id:Int,duration:Int,date:String):Boolean{
    log("this was called\n")
    if (!employeeExists(idf,ide)) return false
    val file = File("filiale/$idf/$ide")
    file.appendText("$id $duration $date,")
    return true
}

fun employeeDetails(idf:Int,ide:Int):String{
    return File("filiale/$idf/$ide").readText().split(":")[1]
}

fun employeeResOnDay(idf:Int,ide:Int,date: String):Int{
    var time : Int = 0
    if (employeeDetails(idf,ide).length==0){
        return 0
    }
    val list = employeeDetails(idf,ide).dropLast(1).split(',').forEach{s ->
        val l = s.split(" ")
        log(l.toString())
        if(l.size>1 && l[2]==date) time += l[1].toInt()
        log(date)
        log(l[2])
    }
    return time
}
fun employeeName(idf:Int,ide:Int):String{
    return File("filiale/$idf/$ide").readText().split(":")[0]
}

fun listFileNames(idf:Int): List<String> {
    val folder = File("filiale/$idf")
    return folder.listFiles()
        ?.filter { it.name != "info" }
        ?.filter { it.isFile }
        ?.map { it.name }
        ?: emptyList()
}
fun listFiliales (): List<String> {
    val folder = File("filiale")
    return folder.listFiles()
        ?.map { it.name + "," + File("filiale/${it.name}/info").readText() }
        ?: emptyList()
}
fun listFilialesInt (): List<Int> {
    val folder = File("filiale")
    return folder.listFiles()
        ?.map { it.name.toInt() }
        ?: emptyList()
}
//fun getResList(id:Int):List<String>{
//    return listFiliales().map{s->s.split(",")[0]}.map { s->s+"/"+listFileNames(s.toInt()) }
//}
fun getResList(id:Int):List<String>{
    var list = mutableListOf<String>()
    for (i in listFilialesInt()){
        for (j in listFileNames(i)){
            val s =File("filiale/$i/$j").readText()
            for (k in s.split(":")[1].split(",")){
                if(k.length>0 && k.split(" ")[0].toInt()==id){
                    list.add("$i/$j/$k")
                }
            }
        }
    }
    return list.toList()
}
fun log(s:String){
    File("log.txt").appendText("$s\n")
}