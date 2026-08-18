fun main() {
    // Listas
    val greenNumbers = listOf(1, 4, 23)
    val redNumbers = listOf(17, 2)
    val totalCount = greenNumbers.count() + redNumbers.count()
    println("$totalCount")

    // Sets 
    val SUPPORTED = setOf("HTTP", "HTTPS", "FTP")
    val requested = "smtp"
    val isSupported = requested.uppercase() in SUPPORTED
    println("Protocolo $requested soportado: $isSupported")

    // Maps 
    val number2word = mapOf(1 to "one", 2 to "two", 3 to "three")
    val n = 2
    println("El número $n se escribe: ${number2word[n]}")
}