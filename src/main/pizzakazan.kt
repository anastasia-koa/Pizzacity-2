class pizzakazan : pizzacity("Казань"), checkphoto, drink {
    override val offersSauces: Boolean = true

    init {
        pizzas.add(Pizza("Маргарита", 530.0))
        pizzas.add(Pizza("Пепперони", 640.0))
        pizzas.add(Pizza("Грибная", 580.0))
    }
}
