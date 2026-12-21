package AndroidCourse.Lesson8.Classwork.paypal

abstract class Payment(val amount: Int,val currency:String) {
    abstract fun processPayment()
}
class PayPalPayment(amount: Int, currency: String,private val email:String) : Payment(amount, currency) {
    override fun processPayment() {
        println("paypalPayment $amount and $currency and $email")

    }

}
class CreditCardPayment(amount: Int,currency: String, private val cardNumber: String): Payment(amount, currency){
    override fun processPayment() {
        println("creditCardPayment $amount and $currency and ${cardNumber.takeLast(4)}")
    }
}

fun main(){
    val array = arrayOf<Payment>(PayPalPayment(110,"Ruble","Shahmeer@gmail.com"),
        CreditCardPayment(112,"dollar","2022-73617-0263"))

    for(i in array){
        i.processPayment()

    }
}

