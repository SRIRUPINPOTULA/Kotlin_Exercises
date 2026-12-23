package com.acethecode.sampleproject

class MySet {
    val set = mutableListOf<Int>()

    fun add(n: Int) {
        if( n !in set) {
            set.add(n)
        }
    }

    fun union(s: MySet): MySet {
        val res = MySet()

        res.set.addAll(this.set)
        for(t in s.set) {
            if(t !in set) {
                res.set.add(t)
            }
        }

        return res
    }

    fun intersect(s: MySet): MySet {
        val res = MySet()

        for(t in set) {
            if(t in s.set) {
                res.set.add(t)
            }
        }

        return res
    }

    override fun toString() = set.joinToString()
}

fun main() {
    val a: MySet = MySet()

    a.add(22)
    a.add(67)
    a.add(50)
    a.add(25)
    a.add(33)
    a.add(10)

    val b: MySet = MySet()

    b.add(20)
    b.add(30)
    b.add(40)
    b.add(50)
    b.add(10)

    val c: MySet = a.union(b)
    val d: MySet = a.intersect(b)

    println("Set A = $a")
    println("Set B = $a")
    println("Set A U B = $c")
    println("Set A ∩ B = $d")
}
