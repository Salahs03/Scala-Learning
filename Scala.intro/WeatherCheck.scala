@main def weatherCheck() =
  val temperature: Double = 12.5
  val city: String = "London"
  println("Weather in " + city)
  if temperature < 15 then
    println("Bring a jacket")
  else println("Enjoy the warm weather")