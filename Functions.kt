import kotlin.math.PI

// EJERCICIO 1
fun circleArea1(radius: Int): Double {
    return PI * radius * radius
}

// EJERCICIO 2
fun circleArea2(radius: Int): Double = PI * radius * radius

// EJERCICIO 3
fun intervalInSeconds(
    hours: Int = 0,
    minutes: Int = 0,
    seconds: Int = 0
) = ((hours * 60) + minutes) * 60 + seconds

// EJERCICIO 5
fun repeatN(n: Int, action: () -> Unit) {
    for (i in 1..n) {
        action()
    }
}

fun main() {

    // EJERCICIO 1
    println(circleArea1(2))

    // EJERCICIO 2
    println(circleArea2(2))

    // EJERCICIO 3
    println(intervalInSeconds(1, 20, 15))
    println(intervalInSeconds(minutes = 1, seconds = 25))
    println(intervalInSeconds(hours = 2))
    println(intervalInSeconds(minutes = 10))
    println(intervalInSeconds(hours = 1, seconds = 1))

    // EJERCICIO 4
    val actions = listOf("title", "year", "author")
    val prefix = "https://example.com/book-info"
    val id = 5
    val urls = actions.map { action -> "$prefix/$id/$action" }

    println(urls)

    // EJERCICIO 5
    repeatN(5) {
        println("Hello")
    }
}