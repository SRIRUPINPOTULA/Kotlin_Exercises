package com.acethecode.sampleproject

class PaySlip (
    val empId: Int,
    val name: String,
    val basicSalary: Float
) {
    val hra = if(basicSalary > 90000) {
        basicSalary * 0.25f
    } else if(basicSalary > 70000) {
        basicSalary * 0.2f
    } else if(basicSalary > 40000) {
        basicSalary * 0.15f
    } else {
        basicSalary * 0.1f
    }

    val da = if(basicSalary > 90000) {
        basicSalary * 0.35f
    } else if(basicSalary > 70000) {
        basicSalary * 0.25f
    } else if(basicSalary > 40000) {
        basicSalary * 0.20f
    } else {
        basicSalary * 0.15f
    }

    val grossSalary = basicSalary + hra + da

    val tax = if(grossSalary > 120000) {
        grossSalary * 0.30f
    } else if(grossSalary > 90000) {
        grossSalary * 0.25f
    } else if(grossSalary > 70000) {
        grossSalary * 0.20f
    } else  if(grossSalary > 50000) {
        grossSalary * 0.15f
    } else {
        grossSalary * 0.05f
    }

    val netSalary = grossSalary - tax

    fun showPaySlip() {
        println("---------------Employee PaySlip------------------")

        println("Employee ID           : $empId")
        println("Employee Name         : $name")
        println("Employee Basic Salary : $basicSalary")
        println("Employee HRA          : $hra")
        println("Employee DA           : $da")
        println("Employee Gross Salary = Basic Salary + HRA + DA = $grossSalary")
        println("Employee Tax          : $tax")
        println("Employee Net Salary = Gross Salary - Tax : $netSalary")
    }
}

fun main() {
    print("Enter employee ID: ")
    val id = readln().toInt()

    print("Enter employee Name: ")
    val name = readln()

    print("Enter Basic Salary: ")
    val basicSalary = readln().toFloat()

    val paySlip: PaySlip = PaySlip(id, name, basicSalary)

    paySlip.showPaySlip()
    
}
