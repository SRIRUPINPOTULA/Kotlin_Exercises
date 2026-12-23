package com.acethecode.sampleproject

import java.util.Scanner
import kotlin.math.sqrt

class Point(val x: Double, val y: Double) {


    fun calculateDistance(p: Point) : Double {
        val dist = sqrt(
            ((p.x - x) * (p.x - x)) +
                    ((p.y - y) * (p.y - y))
        )
        return dist
    }

    override fun toString() = "($x, $y)"
}

fun main() {
    val scanner = Scanner(System.`in`)
    print("Enter coordinates of first point: (X, Y) : ")
    val x1 = scanner.nextDouble()
    val y1 = scanner.nextDouble()

    print("Enter coordinates of second point: (X, Y) : ")
    val x2 = scanner.nextDouble()
    val y2 = scanner.nextDouble()

    val a = Point(x1, y1)
    val b = Point(x2, y2)

    val distance = a.calculateDistance(b)
    println("Distance between $a and $b is $distance")
}
