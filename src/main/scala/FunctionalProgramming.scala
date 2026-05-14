object FunctionalProgramming {
  def main(args: Array[String]): Unit = {
    class Person(name: String) {
      def apply(age: Int) = println(s"I have aged $age years")
    }

    val bob =  new Person("bob")
    bob.apply(43)
    bob(43) // INVOKING bob as a function === bob.apply(43)

    /*
    Scala runs on the JVM
    Functional programming:
      - compose functions.
      - pass functions as args
      - return functions as results

     Conclusion: FunctionX = Function1, Function2, Function3, ..., Function22
     */

    val simpleIncrementer = new Function1[Int, Int] {
      override def apply(arg: Int): Int = arg + 1
    }

    simpleIncrementer.apply(23) // 24
    simpleIncrementer(23) // simpleIncrementer.apply(23)


    // ALL SCALA FUNCTIONS ARE INSTANCES OF THESE FUNCTION_X TYPES

    val stringConcatenate = new Function2[String, String, String] {
      override def apply(arg1: String, arg2: String): String = arg1 + arg2
    }

    stringConcatenate("I love", " Scala")

    // syntax sugar

    val doubler: Function1[Int, Int] = (x: Int) => 2*x
    doubler(4) //8
    //    val doubler = (x: Int) => 2*x
    //    val doubler: (Int) => Int = (x: Int) => 2*x



    // higher-order functions: take functions as args/return functions as results
    val aMappedList = List(1,2,3).map( x => x*x)
    val aFlatMappedList = List(1,2,3).flatMap(x => List(x, 2*x))
    println(aFlatMappedList)

//    val aFilteredList = List(1,2,3,4,5).filter( x => x <= 3)
    val aFilteredList = List(1,2,3,4,5).filter( _ <= 3) // same as above

    val allPairs = List(1,2,3).flatMap( x => List('a','b', 'c').map(c=> s"$x-$c"))
    println(allPairs)

    // for comprehension
    val alternativePairs = for {
      number <- List(1,2,3)
      letter <- List('a', 'b', 'c')
    } yield s"$number-$letter"
  }


  // Collections

  // lists
  val aList = List(1,2,3,4,5)
  val firstElement = aList.head
  val rest = aList.tail


  val aPrependedList = 0 :: aList // List(0,1,2,3,4,5)
  val anExtendedList = 0 +: aList :+ 6 // List(0,1,2,3,4,5, 6)

  // sequences
  val aSequence: Seq[Int] = Seq(1,2,3)
  val accessedElement = aSequence(1) // the element at index 1: 2

  // vectors: fast seq implementation
  val aVector = Vector(1,2,3,4,5)

  // sets = no duplicates
  val aSet = Set(1,2,3,4,1,2,3) // Set(1,2,3,4)
  val setHas5 = aSet.contains(5) // false
  val anAddedSet = aSet + 5 // Set(1,2,3,4,5)
  val aRemovedSet = aSet - 3 // Set(1,2,4)


  // ranges
  val aRange = 1 to 1000
  val twoByTwo = aRange.map(x => 2*x).toList

  // tuples = groups of values under the same value
  val aTuple = ("Bon Jovi", "Rock", 1982)

  // maps
  val aMap: Map[String, Int] = Map(
    ("Dan", 1232),
    ("Stacy", 32543)
  )


 }
