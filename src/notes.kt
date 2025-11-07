fun main() {

    //var myByte: Byte = 0
   // va//r myShort: Short = 3
   // var //myLong: Long = 3
//
  //  var myFloat: Float = 0.0F
//
  //  var myDouble: Double = 0.0
//
//
 //   var myInt: Int = 3

// unsigned number types
   // var myUnsignedint: UInt = 0u

    //var mychar = 'a'
    //var myString = "hello world"

    //var myboolean = true

    //if (myInt > 3) {
       // println("its greater than 3 ")
    //} else {
        //println("Its not greater than 3")
 //   }
    //val g = 9.8 // gravity acc in m/s^2

    //val myCircle = Circle(1.0, 2.0, 3.0)
    //val myCircle2 = Circle(radius = 2.0, x = 3.0, y = 2.0)
    //val myCircle3 = Circle(x = 2.0, y = 2.0)
val anotherString : String? = null


    val a = 3
    val b = 0
    val c : String? = null
    val l = c?. length ?: 0
    print(l)

     var riversArray = arrayOf("nile", " Amazon", "yangtze")
    riversArray += "Mississippi"
    println(riversArray.joinToString())

    val myCircle = Circle(1.0, 2.0, 3.0)
    println(myCircle.radius())
    mycircle.radius = 5.3
    println(myCircle.radius)




}

fun safeDivide(a: Int, b: Int): Int? {
    if ( b!= 0) return a / b
    return null
}

class Circle(
    val radius: Double = 1.0,
    val x: Double = 0.0,
    val y: Double = 0.0
) {

private var radius: Double = myRadius
    var radius: Double = radius
        set(value) {
            if (value > 0) {}
        }









}