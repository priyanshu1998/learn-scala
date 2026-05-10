object Basics {
  def main(args: Array[String]): Unit = {

    val meaningOfLife: Int = 42 // const int meaningOfLife = 42;

    // Double, Float, Long, Int, Short, Byte, Char, Unit, and Boolean
    val aBoolean = false


    // string and string operation
    val aString = "I love Scala";
    val aComposedString = "I " + "love " + "Scala";
    val anInterpolatedString = s"The meaning of life is $meaningOfLife"

    // expression = structures that can be reduced to a value
    val anExpression = 2 + 3


    // if-expression
    val ifExpression = if meaningOfLife > 43 then 56 else 999
    val chainedIfExpression = {
      if meaningOfLife > 43 then 56
      else if meaningOfLife < 0 then -2
      else if meaningOfLife > 999 then 78
      else 0
    }

    // code block
    val aCodeBlock = {
      // definition
      val aLocalValue = 67

      // value of block is the value of the last expression
      aLocalValue + 3
    }

    // define a function
    def myFunction(x: Int, y: String): String = y + " " + x;


    // recursive function
    def factorial(n: Int): Int =
      if n <= 1 then 1
      else n * factorial(n-1)

    val factorial5 = factorial(5)

    // Unit type = no meaningful value === "void"
  }
}
