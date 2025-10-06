package verifire

object Verifier {
    fun weatherVerifier() = WeatherVerifier.verify()
    fun bookingVerifier() = BookingVerifier.verify()
}