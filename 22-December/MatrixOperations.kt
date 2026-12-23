// Online Kotlin compiler (editor)
// Write and run Kotlin online using this editor.
class Matrix(val rows: Int, val cols:Int) {
  val data = Array(rows) 
  { Array(cols) { 
    0 
  } }
  
  
  fun sum(m: Matrix): Matrix?
  {
    if (rows != m.rows || cols != m.cols) 
      return null

    val res = Matrix(rows, cols)
    for (i in 0 until rows) 
    {
      for (j in 0 until cols) 
      {
          res.data[i][j] = data[i][j] + m.data[i][j]
      }
    }
    return res
  }

  fun multiplication(m: Matrix): Matrix? {
      if (cols != m.rows) return null
  
      val res = Matrix(rows, m.cols)
      for (i in 0 until rows) {
          for (j in 0 until m.cols) {
              var sum = 0
              for (k in 0 until cols) {
                  sum += data[i][k] * m.data[k][j]
              }
              res.data[i][j] = sum
          }
      }
      return res
  }

  fun transpose() : Matrix {
    val res = Matrix(cols, rows)
    for(i in 0 until rows)
    {
      for(j in 0 until cols)
      {
        res.data[j][i] = data[i][j]  
      }
    }
    return res
  }
}


fun main() {
  print("Enter the dimensions of the matrix: ")
  val m = readln().toInt()
  val n = readln().toInt()
  val mat1: Matrix = Matrix(m, n)
  for(i in 0 until m)
  {
    for(j in 0 until n)
    {
      mat1.data[i][j] = readln().toInt()
    }
  }
  print("Enter the dimensions of the matrix: ")
  val m1 = readln().toInt()
  val n1 = readln().toInt()
  val mat2: Matrix = Matrix(m1, n1)
  for(i in 0 until m1)
  {
    for(j in 0 until n1)
    {
      mat2.data[i][j] = readln().toInt()
    }
  }

  val sumMat : Matrix? = mat1.sum(mat2)
  if(sumMat == null)
  {
    println("Could not perform add operation")
  }
  else {
    println("-----------------Addition Result---------------------")
    for(i in 0 until sumMat.data.size)
    {
      for(j in 0 until sumMat.data[0].size)
      {
        print("${sumMat.data[i][j]} ")
      }
      println()
    }
  }


  val mulMat : Matrix? = mat1.multiplication(mat2)
  if(mulMat == null)
  {
    println("Could not perform add operation")
  }
  else {
    println("------------------------Multiplication Result---------------------")
    for(i in 0 until mulMat.data.size)
    {
      for(j in 0 until mulMat.data[0].size)
      {
        print("${mulMat.data[i][j]} ")
      }
      println()
    }
  }

  val transposeRes = mat1.transpose()
  println("-------------Transpose Matrix--------------------")
  for(i in 0 until transposeRes.data.size)
  {
    for(j in 0 until transposeRes.data[0].size)
    {
      print("${transposeRes.data[i][j]} ")
    }
    println()
  }
}
