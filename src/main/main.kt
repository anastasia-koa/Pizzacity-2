fun main() {
    val moscow = pizzamoscow()
    val peter = pizzapeter()
    val kazan = pizzakazan()

    val cities = listOf(moscow, peter, kazan)

    while (true) {
        println("\nВыберите пиццерию:")
        println("1. Москва")
        println("2. Санкт-Петербург")
        println("3. Казань")
        println("4. Показать статистику")
        println("0. Выход")

        when (readLine()?.toIntOrNull()) {
            1 -> order(moscow)
            2 -> order(peter)
            3 -> order(kazan)
            4 -> {
                for (city in cities) {
                    println("\n=== ${city.cityName} ===")
                    city.showStatistics()
                }
            }
            0 -> return
            else -> println("ERROR")
        }
    }
}

fun order(city: pizzacity) {
    println("Доступные пиццы:")
    city.showMenu()
    print("Введите номер пиццы: ")
    val choice = readLine()?.toIntOrNull()
    if (choice == null || choice !in 1..city.pizzaMenu.size) {
        println("ERROR")
        return
    }

    var discount = false
    if (city is checkphoto) {
        println("Есть ли фотография чека? (Да/Нет)")
        discount = readLine()?.lowercase() == "Да"
    }

    var coffee = false
    if (city is drink) {
        println("Хотите кофе? (Да/Нет)")
        coffee = readLine()?.lowercase() == "Да"
    }

    var sauce: String? = null
    if (city.offersSauces) {
        println("Хотите соус?\n1 - Сырный соус\n2 - Кетчуп\n3 - нет")
        when (readLine()?.lowercase()) {
            "1" -> sauce = "A"
            "2" -> sauce = "B"
        }
    }

    city.sellPizza(choice - 1, discount, coffee, sauce)
}
