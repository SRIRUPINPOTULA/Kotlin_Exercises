// Online Kotlin compiler (editor)
// Write and run Kotlin online using this editor.
class gradeCalculator(val examNumber: Int,
                     val studentName: String,
                     val marks: IntArray,
                     val minMarks: IntArray,
                     val maxMarks: IntArray
) {
    fun finalGrade() {
        var passed = true
        for (i in 0 until marks.size) {
            if (marks[i] < minMarks[i]) {
                passed = false
                break
            }
        }
        var totalMarks = 0
        for (i in 0 until marks.size)
            totalMarks += marks[i]
        var maxMarksSum = 0
        for (i in 0 until maxMarks.size) {
            maxMarksSum += maxMarks[i]
        }
        val percentage = totalMarks * 100.0 / maxMarksSum

        val grade = if(percentage > 90){
            "A"
            }else if(percentage >= 70)
        {
            "B"
        }
        else if (percentage >= 50) {
            "C"
        }else if(percentage >= 40)
        {
            "D"
        }
        else {
            "F"
        }

        println("Exam Number: $examNumber")
        println("Student Name: $studentName")
        println("Total Marks: $totalMarks")
        println("Percentage: $percentage")
        println("Grade: $grade")
        if(passed)
            println("Congratulations: Result: Pass")
        else {
            println("Result: Fail")
        }
    }
}

fun main() {
    println("Enter the exam number: ")
    val examNumber = readln().toInt()
    println("Enter the Student Name: ")
    val studentName = readln()
    println("Enter the number of subjects: ")
    val n = readln().toInt()

    val marks = IntArray(n){0}
    val minMarks = IntArray(n){0}
    val maxMarks = IntArray(n){0}

    for (i in 0 until n) {
        println("Enter the marks for subject ${i + 1}: ")
        marks[i] = readln().toInt()
        println("Enter the passing marks: ")
        minMarks[i] = readln().toInt()
        println("Enter the maximum marks: ")
        maxMarks[i] = readln().toInt()
    }

    val student = gradeCalculator(examNumber, studentName, marks, minMarks, maxMarks)
    student.finalGrade()
}
