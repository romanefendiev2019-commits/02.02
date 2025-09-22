fun main() {
    println("Введите строку для подсчета различных символов:")
    val input = readLine() ?: ""

    if (input.isEmpty()) {
        println("Ошибка: строка не должна быть пустой.")
        return
    }

    val charCount = mutableMapOf<Char, Int>()

    for (char in input) {
        if (charCount.containsKey(char)) {
            charCount[char] = charCount[char]!! + 1
        } else {
            charCount[char] = 1
        }
    }

    val sortedKeys = charCount.keys.sorted()
    println("Результат:")
    for (key in sortedKeys) {
        println("$key - ${charCount[key]}")
    }
}

