import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)

    println("СИСТЕМА АВТОРИЗАЦИИ И АНАЛИЗА ПАРОЛЯ")
    print("Введите логин: ")
    val login = scanner.nextLine()

    print("Введите пароль: ")
    val password = scanner.nextLine()

    val criteria = checkPasswordCriteria(login, password)

    val strength = when (criteria) {
        in 0..2 -> "слабый"
        in 3..4 -> "средний"
        else -> "сильный"
    }

    println("\n" + "=".repeat(50))
    println("Отчёт по паролю")
    println("=".repeat(50))
    println("Логин: $login")
    println("Пароль: *** скрыт ***")
    println("Проверено критериев: $criteria/6")
    println("Уровень надежности: $strength")

    println("\nДетальная проверка:")
    println("-".repeat(30))
    println("[${if (password.length >= 8) "ДА" else "НЕТ"}] Длина >= 8: ${password.length}")
    println("[${if (hasDigit(password)) "ДА" else "НЕТ"}] Содержит цифру")
    println("[${if (hasUpperCase(password)) "ДА" else "НЕТ"}] Содержит заглавную букву")
    println("[${if (hasLowerCase(password)) "ДА" else "НЕТ"}] Содержит строчную букву")
    println("[${if (!hasSpace(password)) "ДА" else "НЕТ"}] Не содержит пробелов")
    println("[${if (password != login) "ДА" else "НЕТ"}] Не совпадает с логином")
    println("=".repeat(50))

}

fun checkPasswordCriteria(login: String, password: String): Int {
    var count = 0

    if (password.length >= 8) count++
    if(hasDigit(password)) count++
    if(hasUpperCase(password)) count++
    if (hasLowerCase(password)) count++
    if (!hasSpace(password)) count++
    if (password != login) count++

    return count
}

fun hasDigit(text: String): Boolean {
    val digits = "0123456789"
    for (char in text) {
        for (digit in digits) {
            if (char == digit) {
                return true
            }
        }
    }
    return false
}

fun hasUpperCase(text: String): Boolean {
    val upperCase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    for (char in text) {
        for (upper in upperCase) {
            if (char == upper) {
                return true
            }
        }
    }
    return false
}

fun hasLowerCase(text: String): Boolean {
    val lowerCase = "abcdefghijklmnopqrstuvwxyz"
    for (char in text) {
        for (lower in lowerCase) {
            if (char == lower) {
                return true
            }
        }
    }
    return false
}

fun hasSpace(text: String): Boolean {
    for (char in text) {
        for (space in " ") {
            if (char == space) {
                return true
            }
        }
    }
    return false
}