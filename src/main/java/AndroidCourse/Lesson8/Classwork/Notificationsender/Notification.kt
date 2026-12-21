package AndroidCourse.Lesson8.Classwork.Notificationsender

interface Notifier{
    fun sendMessage( message:String )
}

class EmailNotifier : Notifier{
    override fun sendMessage( message:String ) {
        println("Email sent $message")
    }
}

class SMSNotifier : Notifier{
    override fun sendMessage( message:String ) {
        println("SMS sent $message")
    }
}
class PushNotifier : Notifier{
    override fun sendMessage( message:String ) {
        println("Push sent $message")
    }
}

class NotificationService (private val notifier: Notifier) {
    fun notifySender( message:String ) {
        notifier.sendMessage(message)
    }
}
fun main(args: Array<String>) {
    val notification = NotificationService(SMSNotifier())
    notification.notifySender("notificaion send")
    val email= NotificationService(EmailNotifier())
    email.notifySender( "notificaion send")
    val sms= NotificationService(SMSNotifier())
    sms.notifySender( "notificaion send")
}