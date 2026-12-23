package com.acethecode.sampleproject

data class Customer (
    val name: String,
    val mobileNo: String
)

data class SaleItem(
    val id: Int,
    val name: String,
    val price: Float,
    val saleQty: Int
)

class Bill {
    private lateinit var customer: Customer
    private lateinit var saleItems: Array<SaleItem>
    private var totalBill: Float = 0f
    val billNo: Int = nextBillNo

    fun inputDetails() {
        println("------------Customer Details-------------")
        print("Enter customer name: ")
        val name = readln()

        print("Enter mobile number : ")
        val mobileNo = readln()

        customer = Customer(name, mobileNo)

        println("------------Sale Details-------------")
        print("How many sale items: ")
        val n = readln().toInt()
        println("Enter details of $n sale items:")

        saleItems = Array<SaleItem>(n) {
            print("Enter product id: ")
            var id = readln().toInt()

            print("Enter product name: ")
            var pname = readln()
            print("Enter unit price: ")
            var price = readln().toFloat()
            print("Enter sale qty: ")
            var qty = readln().toInt()
            totalBill += qty * price
            SaleItem(id, pname, price ,qty)

        }
        nextBillNo++
    }

    fun showBill() {
        if(this::customer.isInitialized) {
            println("Bill No: $billNo")
            println("------------Customer Details-------------")
            println("Customer name: ${customer.name}")

            println("Customer mobile number : ${customer.mobileNo}")
        }

        if(this::saleItems.isInitialized) {
            println("------------Sale Details-------------")
            for (si in saleItems) {
                println("Product id     : ${si.id}")
                println("Product Name   : ${si.name}")
                println("Product price  : ${si.price}")
                println("Product Qty    : ${si.saleQty}")
                println("Product Amount : ${si.saleQty * si.price}")
                println("---------------------------------")

            }
            println("Total bill amount: $totalBill")
        }
    }

    companion object {
        private var nextBillNo: Int = 1234  // equivalent of satic data member
    }
}

fun main() {
    val bill = Bill()
    bill.inputDetails()
    bill.showBill()

    val bill1 = Bill()
    bill1.inputDetails()
    bill1.showBill()
}
