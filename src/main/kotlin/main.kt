fun main() {
    // Task 1
    println("Task 1: Порівняння двох чисел.")
    println("Введіть a:"); val a1 = readLine()!!.toInt()
    println("Введіть b:"); val b1 = readLine()!!.toInt()
    if (a1 > b1) println("$a1 > $b1")
    else if (a1 < b1) println("$a1 < $b1")
    else println("$a1 = $b1")

    // Task 2
    println("Task 2: Ділення через віднімання.")
    println("Введіть ділене:"); val a2 = readLine()!!.toInt()
    println("Введіть дільник:"); val b2 = readLine()!!.toInt()
    var dividend = a2; var quotient = 0
    while (dividend >= b2) { dividend -= b2; quotient++ }
    println("Результат ділення: $quotient")

    // Task 3
    println("Task 3: Множення через додавання.")
    println("Введіть перше число:"); val a3 = readLine()!!.toInt()
    println("Введіть друге число:"); val b3 = readLine()!!.toInt()
    var result = 0; var i = 0
    while (i < b3) { result += a3; i++ }
    println("Результат множення: $result")

    // Task 4
    println("Task 4: Обчислення суми ряду.")
    println("Введіть N:"); val n = readLine()!!.toInt()
    var sum = 0.0; var j = 1
    while (j <= n) {
        val term = (power(3.0, j) * factorial(j)) / power(j.toDouble(), j)
        sum += term
        println("Сума на ітерації $j: $sum")
        j++
    }
}

fun factorial(n: Int): Int {
    var res = 1; var i = 1
    while (i <= n) { res *= i; i++ }
    return res
}

fun power(base: Double, exp: Int): Double {
    var res = 1.0; var i = 0
    while (i < exp) { res *= base; i++ }
    return res
}