open class Vehicle(val brand: String, val year: Int) {
    open fun displayInfo() {
        println("Brand: $brand, Year: $year")
    }
}

class Car(brand: String, year: Int, val doors: Int) : Vehicle(brand, year) {
    override fun displayInfo() {
        println("Brand: $brand, Year: $year, Doors: $doors")
    }
}

class Truck(brand: String, year: Int, val payloadCapacity: Double) : Vehicle(brand, year) {
    override fun displayInfo() {
        println("Brand: $brand, Year: $year, Payload Capacity: ${payloadCapacity} kg")
    }
}

fun main() {
    val car = Car("Toyota", 2021, 4)
    val truck = Truck("Ford", 2020, 1000.0)

    car.displayInfo()
    truck.displayInfo()
}
