//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("Одномерный массив")
    val precipitation = arrayOf(5, 0, 3, 0, 0, 8, 2, 0, 0, 0, 4, 0, 1, 0, 0, 6)
    val daysWithoutPrecipitation = precipitation.count { it == 0 }

    println("Количество дней без осадков: $daysWithoutPrecipitation")
    println("Всего дней: ${precipitation.size}")
    println()

    println("Двухмерный массив")
    val matrix = arrayOf(
        intArrayOf(1, 2, 3, 4, 5),
        intArrayOf(6, 7, 8, 9, 10),
        intArrayOf(11, 12, 13, 14, 15),
        intArrayOf(16, 17, 18, 19, 20)
    )

    val SumsWithArray = IntArray(matrix.size)
    for (i in matrix.indices) {
        for (j in matrix[i].indices) {
           SumsWithArray[i] += matrix[i][j]
        }
    }

    for (i in SumsWithArray.indices) {
        println("Сумма строки ${i + 1}: ${SumsWithArray[i]}")
    }

}
