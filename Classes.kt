import kotlin.random.Random

// EJERCICIO 1
data class Employee1(val name: String, var salary: Int)

// EJERCICIO 2
data class Person(
    val name: Name,
    val address: Address,
    val ownsAPet: Boolean = true
)

data class Name(
    val first: String,
    val last: String
)

data class Address(
    val street: String,
    val city: City
)

data class City(
    val name: String,
    val countryCode: String
)

// EJERCICIO 3
data class Employee3(val name: String, var salary: Int)

class RandomEmployeeGenerator(
    var minSalary: Int,
    var maxSalary: Int
) {
    val names = listOf("John", "Mary", "Ann", "Paul", "Jack", "Elizabeth")

    fun generateEmployee() =
        Employee3(
            names.random(),
            Random.nextInt(
                from = minSalary,
                until = maxSalary
            )
        )
}

fun main() {
    // EJERCICIO 1
    val emp = Employee1("Mary", 20)

    println(emp)

    emp.salary += 10

    println(emp)

    // EJERCICIO 2
    val person = Person(
        Name("John", "Smith"),
        Address(
            "123 Fake Street",
            City("Springfield", "US")
        ),
        ownsAPet = false
    )

    println(person)

    // EJERCICIO 3
    val empGen = RandomEmployeeGenerator(10, 30)

    println(empGen.generateEmployee())
    println(empGen.generateEmployee())
    println(empGen.generateEmployee())

    empGen.minSalary = 50
    empGen.maxSalary = 100

    println(empGen.generateEmployee())
}