open class pizzacity(val cityName: String) {
    data class Pizza(val name: String, val price: Double)

    protected val pizzas = mutableListOf<Pizza>()

    // статистика
    protected var totalRevenue: Double = 0.0
    protected var pizzaSoldCount: Int = 0

    protected var checksShownCount = 0
    protected var totalDiscountSum = 0.0

    protected var coffeeSoldCount = 0
    protected var coffeeRevenue = 0.0

    protected var sauceACount = 0
    protected var sauceARevenue = 0.0
    protected var sauceBCount = 0
    protected var sauceBRevenue = 0.0

    protected val pizzaWithCoffeeCounts = mutableMapOf<String, Int>()

    open val offersSauces: Boolean = false

    open val pizzaMenu: List<Pizza>
        get() = pizzas

    protected val coffeePrice = 200.0

    open fun showMenu() {
        pizzas.forEachIndexed { i, p -> println("${i + 1}. ${p.name} - ${p.price} руб.") }
    }

    open fun sellPizza(index: Int, withDiscount: Boolean, withCoffee: Boolean, sauce: String?) {
        val pizza = pizzas[index]
        var price = pizza.price
        pizzaSoldCount++

        if (this is checkphoto && withDiscount) {
            val discount = price * 0.1
            price -= discount
            checksShownCount++
            totalDiscountSum += discount
        }

        if (this is drink && withCoffee) {
            coffeeSoldCount++
            coffeeRevenue += coffeePrice
            pizzaWithCoffeeCounts[pizza.name] = pizzaWithCoffeeCounts.getOrDefault(pizza.name, 0) + 1
        }

        if (offersSauces && sauce != null) {
            if (sauce == "A") {
                sauceACount++
                sauceARevenue += 30.0
                price += 30.0
            } else if (sauce == "B") {
                sauceBCount++
                sauceBRevenue += 45.0
                price += 45.0
            }
        }

        totalRevenue += price
        println("Куплена пицца: ${pizza.name}. Итог: $price руб.")
    }

    open fun showStatistics() {
        println("Продано пицц: $pizzaSoldCount")
        println("Выручка всего: $totalRevenue руб.")

        if (this is checkphoto && pizzaSoldCount > 0) {
            val percentShown = checksShownCount * 100.0 / pizzaSoldCount
            val percentNot = 100 - percentShown
            println("Фотографии чека показывают: $percentShown% (${checksShownCount}), не показывают: $percentNot%")
            println("Общая сумма скидок: $totalDiscountSum руб.")
        }

        if (this is drink && pizzaSoldCount > 0) {
            val percentCoffee = coffeeSoldCount * 100.0 / pizzaSoldCount
            val percentNoCoffee = 100 - percentCoffee
            println("Кофе покупают: $percentCoffee% (${coffeeSoldCount}), не покупают: $percentNoCoffee%")
            println("Выручка от кофе: $coffeeRevenue руб.")
            if (coffeeSoldCount > 0) {
                println("К какой пицце чаще покупают кофе:")
                for ((pizza, count) in pizzaWithCoffeeCounts) {
                    val percent = count * 100.0 / coffeeSoldCount
                    println(" - $pizza: $count шт. ($percent%)")
                }
            }
        }

        if (offersSauces) {
            println("Продано сырного соуса: $sauceACount на сумму $sauceARevenue руб.")
            println("Продано кетчупа: $sauceBCount на сумму $sauceBRevenue руб.")
        }
    }
}
