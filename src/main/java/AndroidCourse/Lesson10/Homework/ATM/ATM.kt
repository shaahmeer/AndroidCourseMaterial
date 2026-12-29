package AndroidCourse.Lesson10.Homework.ATM

//Task 3: ATM
//- Create an Atm class with two arrays:
//- denominations: An array of denominations (5000, 1000, 500, 100).
//- counts: An array of the number of bills for each denomination.
//- The withdraw(amount: Int) function should return an array indicating how many bills of each denomination are dispensed, or throw an exception:
//- InvalidAmountException: If the amount is less than or equal to 0, or not a multiple of 100.
//- NotEnoughCashException: If there is not enough money in the ATM (include an available field).
//- CannotDispenseException: If there is enough money in the ATM, but the amount cannot be dispensed with the available denominations.
//- Important: In case of any error, the bills in the ATM should not be reduced.
//- Test with the following initial bill counts: 1, 2, 1, 3 (total 7800), and the following withdrawal requests: 6700, 150, 9000, 400.

class InvalidAmountException(message: String) : Exception(message)

class NotEnoughCashException(val available: Int) :
    Exception("Not enough cash in the ATM. Available: $available.")

class CannotDispenseException(message: String) : Exception(message)

class Atm(
    val denominations: IntArray = intArrayOf(5000, 1000, 500, 100),
    val counts: IntArray
) {
    init {
        require(denominations.size == counts.size) {
            "Each denomination must have a matching bill count."
        }
        require(counts.all { it >= 0 }) {
            "Bill counts cannot be negative."
        }
    }

    fun withdraw(amount: Int): IntArray {
        if (amount <= 0 || amount % 100 != 0) {
            throw InvalidAmountException("Amount must be positive and a multiple of 100.")
        }

        val available = denominations.indices.sumOf { denominations[it] * counts[it] }
        if (amount > available) {
            throw NotEnoughCashException(available)
        }

        val dispensed = findDispensablePlan(amount)
            ?: throw CannotDispenseException("The ATM cannot dispense $amount with its available bills.")


        for (index in counts.indices) {
            counts[index] -= dispensed[index]
        }
        return dispensed
    }

    private fun findDispensablePlan(amount: Int): IntArray? {
        val plan = IntArray(denominations.size)

        fun search(index: Int, remaining: Int): Boolean {
            if (remaining == 0) return true
            if (index == denominations.size) return false

            val denomination = denominations[index]
            val maxBills = minOf(counts[index], remaining / denomination)
            for (billCount in maxBills downTo 0) {
                plan[index] = billCount
                if (search(index + 1, remaining - billCount * denomination)) {
                    return true
                }
            }
            plan[index] = 0
            return false
        }

        return if (search(0, amount)) plan else null
    }
}

fun main() {
    val atm = Atm(counts = intArrayOf(1, 2, 1, 3))
    val requests = intArrayOf(6700, 150, 9000, 400)

    for (amount in requests) {
        try {
            val bills = atm.withdraw(amount)
            println("Dispensed $amount: ${bills.contentToString()}")
        } catch (e: NotEnoughCashException) {
            println("Cannot withdraw $amount: ${e.message}")
        } catch (e: Exception) {
            println("Cannot withdraw $amount: ${e.message}")
        }
    }

    println("Bills remaining: ${atm.counts.contentToString()}")
}
