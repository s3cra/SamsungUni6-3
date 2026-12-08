import java.net.HttpURLConnection
import java.net.URL
import java.io.InputStreamReader
import java.io.BufferedReader
import java.io.OutputStreamWriter

fun main() {
    val url = URL("https://dummyjson.com/auth/login")
    val connection = url.openConnection() as HttpURLConnection
    connection.requestMethod = "POST"
    connection.setRequestProperty("Content-Type", "application/json")
    connection.doOutput = true

    val out = OutputStreamWriter(connection.outputStream)
    out.write("{\"username\":\"emilys\",\"password\":\"emilyspass\"}")
    out.close()

    val reader = BufferedReader(InputStreamReader(connection.inputStream))
    var line: String?
    while (reader.readLine().also { line = it } != null) {
        println(line)
    }
    reader.close()
}
