@main def deliveryStatus() =
  val item: String = "Headphones"
  val delivered: Boolean = true
  println("Order: " + item)
  if delivered then
    println("Your parcel has arrived")
  else println("Your parcel is on its way")