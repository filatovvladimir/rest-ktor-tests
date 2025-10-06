package rest.dto.booking


class BookingEntityBuilder {
    var firstname: String = ""
    var lastname: String = ""
    var totalprice: Int = 0
    var depositpaid: Boolean = false
    var bookingdates: BookingDates? = null
    var additionalneeds: String = ""

    fun build(): BookingEntity = BookingEntity(
        firstname = firstname,
        lastname = lastname,
        totalprice = totalprice,
        depositpaid = depositpaid,
        bookingdates = bookingdates ?: throw IllegalArgumentException("bookingdates is required"),
        additionalneeds = additionalneeds
    )
}

class BookingDatesBuilder {
    var checkin: String = ""
    var checkout: String = ""

    fun build(): BookingDates = BookingDates(
        checkin = checkin,
        checkout = checkout
    )
}

fun booking(block: BookingEntityBuilder.() -> Unit): BookingEntity =
    BookingEntityBuilder().apply(block).build()

fun BookingEntityBuilder.bookingDates(block: BookingDatesBuilder.() -> Unit) {
    bookingdates = BookingDatesBuilder().apply(block).build()
}