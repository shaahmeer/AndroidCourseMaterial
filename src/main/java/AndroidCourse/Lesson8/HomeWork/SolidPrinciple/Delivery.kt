package AndroidCourse.Lesson8.HomeWork.SolidPrinciple

//ask 3. Delivery according to SOLID principles.
//The DeliveryMethod interface has a cost(weightKg) method. Implementations: courier, self-pickup (free), postal service – you need to devise the formulas yourself.
//The Order class receives a DeliveryMethod object through the constructor and calculates the total cost: the cost of the products + delivery.
//Add a fourth delivery method and, in the comment for the pull request, explain which SOLID principles are followed in this implementation.

interface DeliveryMethod{
    fun cost(weighKg: Double) : Double
}

class Courier(): DeliveryMethod{
    override fun cost(weighKg: Double): Double {
        return 100 + (weighKg)
    }
}

class SelfPickup(): DeliveryMethod{
    override fun cost(weighKg: Double): Double {
        return 0.0 + (weighKg )
    }
}

class PostalService(): DeliveryMethod{
    override fun cost(weighKg: Double): Double {
        return 40 + (weighKg)
    }
}

class MasterDelivery(): DeliveryMethod{
    override fun cost(weighKg: Double): Double {
        return 150 +(weighKg )
    }
}

class Order(
    private val productCost: Double,
    private val weightKg: Double,
    private val deliveryMethod: DeliveryMethod
) {
    fun totalCost(): Double {
        return productCost + deliveryMethod.cost(weightKg)
    }
}

fun main() {
    val order1 = Order(1000.0, 5.0, Courier())
    val order2 = Order(1000.0, 5.0, SelfPickup())
    val order3 = Order(1000.0, 5.0, PostalService())
    val order4 = Order(1000.0, 5.0, MasterDelivery())


    println("Courier: ${order1.totalCost()}")
    println("Self Pickup: ${order2.totalCost()}")
    println("Postal Service: ${order3.totalCost()}")
    println("Master Delivery: ${order4.totalCost()}")

}

//each class has a single responsiblity and new delivery method can be add without modifying
// all delivery method are inter changeble
//interface only required Deliverycost and the Order class depoend the one delivery method