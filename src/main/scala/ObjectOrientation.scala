
object ObjectOrientation {
  def main(args: Array[String]): Unit = {

    // class and instance
    class Animal {
      // fields
      val age: Int = 0


      // methods
      def eat(): Unit = println("Eat")
    }

    val anAnimal = new Animal

    class Dog(val name: String) extends Animal
    val aDog = new Dog("Bond")


    // constructor arguments are NOT fields:
    // need to put a val before the constructor
    aDog.name

    // subtype polymorphism
    val aDeclaredAnimal = new Dog("Hachi")
    aDeclaredAnimal.eat() // the most derived method will be called at runtime


    // abstract class
    abstract class WalkingAnimal {
      val hasLegs = true // by default public,
      def walk(): Unit;
    }


    // interface
    trait Carnivore {
      def eat(animal: Animal): Unit
    }

    trait Philosopher {
      def ?!(thought: String): Unit;
    }

    // single-class inheritance, multi-trait "mixing"
    class Crocodile extends Animal with Carnivore with Philosopher {
      override def eat(animal: Animal): Unit = println("I am eating you")
      override def ?!(thought: String): Unit = println(s"I was thinking: $thought")
    }

    val aCroc = new Crocodile
    aCroc.eat(aDog)
    aCroc eat aDog // infix notation = object method argument,
    // only available for methods with One argument
    aCroc ?! "What if we could fly?"


    // operator in Scala are actually methods
    val basicMath = 1 + 2
    val anotherBasicMath = 1.+(2) // equivalent

    // anonymous classes
    val dinosaur = new Carnivore {

      override def eat(animal: Animal): Unit =
        println("I am a dinosaur so I can eat pretty much anything")
    }


    // singleton object
    object MySingleton {
      val mySpecialValue = 23456;
      def mySpecialMethod(): Int = 2324;

      def apply(x: Int): Unit = {
        x + 1
      }
    }

    MySingleton.mySpecialMethod();
    MySingleton.apply(65)
    MySingleton(65) //equivalent

    object Animal { // companion object
      // companions can access each other's private fields/methods
      // single Animal and instances of Animal are different things

      val canLiveIndefinitely = false
    }
    val animalsCanLiveForever = Animal.canLiveIndefinitely // static fields/method

    /* case classes = lightweight data structure with some boilerplate
      - sensible equals and hash code
      - serialization
      - companion with apply
     */
    case class Person(name: String, age:Int)

    val bob = Person("Bob", 54)

    // exceptions
    try {
      // code that can throw
      val x: String = null
      x.length
    } catch {
      case e: Exception => "some faulty error message"
    } finally {
      // execute some code no matter what
    }

    // generics
    abstract class MyList[T] {
      def head: T
      def tail: MyList[T]
    }

    val aList: List[Int] = List(1,2,3)
    val first = aList.head
    val rest = aList.tail

    val aStringList = List("hello", "Scala")
    val firstString = aStringList.head // string

    // Point1: in scala we usually operate with IMMUTABLE value/objects
    /*
    1. works miracles in multithreaded/distributed env
    2. helps making sense of the code ("reasoning about")
     */
    val reversedList = aList.reverse


  }

}
