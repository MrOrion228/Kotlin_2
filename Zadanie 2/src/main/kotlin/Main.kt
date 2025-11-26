package ru.Bot


/*fun main() { //Задание 1
   /* println(ago(30)) // только что
    println(ago(120))  // 2 минуты назад
    println(ago(3600)) // 1 час назад
    println(ago(7200))   // 2 часа назад
    println(ago(87000)) // вчера
    println(ago(172000)) // позавчера
    println(ago(300000)) // давно

}

fun ago(seconds: Int): String {
    val minutes = seconds / 60
    val hours = seconds / 3600

    return when (seconds) {
        in 0..60 -> "был(а) только что"
        in 61..3600 -> "был(а) в сети ${minut(minutes)} назад"
        in 3601..86400 -> "был(а) в сети ${hors(hours)} назад"
        in 86401..172800 -> "был(а) в сети вчера"
        in 172801..259200 -> "был(а) в сети позавчера"
        else -> "был(а) в сети давно"
    }
}

fun minut(minutes: Int): String {
    return when {
        minutes % 10 == 1 && minutes % 100 != 11 -> "$minutes минуту"
        minutes % 10 in 2..4 && minutes % 100 !in 12..14 -> "$minutes минуты"
        else -> "$minutes минут"
    }
}

fun hors(hours: Int): String {
    return when {
        hours % 10 == 1 && hours % 100 != 11 -> "$hours час"
        hours % 10 in 2..4 && hours % 100 !in 12..14 -> "$hours часа"
        else -> "$hours часов"
    }
}

*/

}

*/
fun podschet(
    card: String = "VK Pay",
    perevodi1: Int = 0,
    perevodi2: Int
): Double {
    if (card == "VK Pay") {
        if (perevodi2 > 15_000) {
            throw IllegalArgumentException("Превышен лимит для VK Pay: 15 000 ₽ за перевод")
        }
        if (perevodi1 + perevodi2 > 40_000) {
            throw IllegalArgumentException("Превышен месячный лимит для VK Pay: 40 000 ₽")
        }
        return 0.0
    }
    if (perevodi2 > 150_000) {
        throw IllegalArgumentException("Превышен лимит для банковских карт: 150 000 ₽ за перевод")
    }
    if (perevodi1 + perevodi2 > 600_000) {
        throw IllegalArgumentException("Превышен месячный лимит для банковских карт: 600 000 ₽")
    }

    return when (card) {
        "MasterCard", "Maestro" -> {
            if (perevodi1 + perevodi2 <= 75_000) {
                0.0
            } else {
                perevodi2 * 0.006 + 20
            }
        }
        "Visa", "Мир" -> {
            val commission = perevodi2 * 0.0075
            val minCommission = 35.0
            if (commission < minCommission) minCommission else commission
        }
        else -> throw IllegalArgumentException("Неизвестный тип карты: $card")
    }
}