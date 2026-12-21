package AndroidCourse.Lesson8.HomeWork.ProductStore

//The Product interface has a getFinalPrice() method – the price after applying a discount.
//Classes: Electronics (10% discount), Clothing (15% discount), Food (no discount). Each product has a name and a price.
//In the main method, create an array of products: display the final price of each product and the total purchase amount.

interface ProductStore {
    val name: String
    val price: Double
    fun getFinalPrice(): Double

}

class Electronic(override val name : String, override val price: Double) : ProductStore{
    override fun getFinalPrice() : Double {
        return price * 0.90
    }
}
class Clothing(override val name : String, override val price: Double) : ProductStore{
    override fun getFinalPrice( ):Double {
        return price * 0.85
    }
}

class Food(
    override val name : String, override val price: Double)
    : ProductStore {
    override fun getFinalPrice(): Double {
        return price
    }
}


fun main() {
    val electronicPrice = Electronic("Ps5", 500.00).getFinalPrice()

    println("Final price: %.2f".format(electronicPrice))

    val clothPrice = Clothing("Prada", 100.00).getFinalPrice()
     println("Final price: %.2f".format(clothPrice))

   val food = Food("Food", 100.00).getFinalPrice()
    println(println("Final price: %.2f : ".format(food)))
}






