package converter

import java.math.BigDecimal
import java.math.MathContext

/** Unit converter: every unit is a factor to its category's SI base unit. */
enum class Category(val units: Map<String, BigDecimal>) {
    LENGTH(mapOf(
        "Angstrom" to BigDecimal("0.0000000001"),
        "AstronomicalUnit" to BigDecimal("149597870700"),
        "Centimeter" to BigDecimal("0.01"),
        "Fathom" to BigDecimal("1.8288"),
        "Foot" to BigDecimal("0.3048"),
        "Inch" to BigDecimal("0.0254"),
        "Kilometer" to BigDecimal("1000"),
        "LightYear" to BigDecimal("9460730472580800"),
        "Meter" to BigDecimal("1"),
        "Micrometer" to BigDecimal("0.000001"),
        "Mile" to BigDecimal("1609.344"),
        "Millimeter" to BigDecimal("0.001"),
        "Nanometer" to BigDecimal("0.000000001"),
        "NauticalMile" to BigDecimal("1852"),
        "Parsec" to BigDecimal("30856775814913673"),
        "Yard" to BigDecimal("0.9144")
    )),
    MASS(mapOf(
        "Carat" to BigDecimal("0.0002051965483"),
        "CaratMetric" to BigDecimal("0.0002"),
        "Dram" to BigDecimal("0.0017718451953125"),
        "Grain" to BigDecimal("0.00006479891"),
        "Gram" to BigDecimal("0.001"),
        "Kilogram" to BigDecimal("1"),
        "LongTon" to BigDecimal("1016.0469088"),
        "Microgram" to BigDecimal("0.000000001"),
        "Milligram" to BigDecimal("0.000001"),
        "Ounce" to BigDecimal("0.028349523125"),
        "Pound" to BigDecimal("0.45359237"),
        "ShortTon" to BigDecimal("907.18474"),
        "Stone" to BigDecimal("6.35029318"),
        "Tonne" to BigDecimal("1000")
    )),
    AREA(mapOf(
        "Acre" to BigDecimal("4046.8564224"),
        "Hectare" to BigDecimal("10000"),
        "SquareCentimeter" to BigDecimal("0.0001"),
        "SquareFoot" to BigDecimal("0.09290304"),
        "SquareInch" to BigDecimal("0.00064516"),
        "SquareKilometer" to BigDecimal("1000000"),
        "SquareMeter" to BigDecimal("1"),
        "SquareMile" to BigDecimal("2589988.110336"),
        "SquareMillimeter" to BigDecimal("0.000001"),
        "SquareYard" to BigDecimal("0.83612736")
    )),
    VOLUME(mapOf(
        "AcreFoot" to BigDecimal("1233.48183754752"),
        "BarrelImperial" to BigDecimal("0.16365924"),
        "BarrelUS" to BigDecimal("0.119240471196"),
        "Centiliter" to BigDecimal("0.00001"),
        "CubicCentimeter" to BigDecimal("0.000001"),
        "CubicDecimeter" to BigDecimal("0.001"),
        "CubicFoot" to BigDecimal("0.028316846592"),
        "CubicInch" to BigDecimal("0.000016387064"),
        "CubicMeter" to BigDecimal("1"),
        "CubicMillimeter" to BigDecimal("0.000000001"),
        "CustomaryCupUS" to BigDecimal("0.0002365882365"),
        "Deciliter" to BigDecimal("0.0001"),
        "FluidOunceImperial" to BigDecimal("0.0000284130625"),
        "FluidOunceUS" to BigDecimal("0.0000295735295625"),
        "GallonImperial" to BigDecimal("0.00454609"),
        "GallonUS" to BigDecimal("0.003785411784"),
        "GillImperial" to BigDecimal("0.0001420653125"),
        "GillUS" to BigDecimal("0.00011829411825"),
        "LegalCupUS" to BigDecimal("0.00024"),
        "Liter" to BigDecimal("0.001"),
        "Milliliter" to BigDecimal("0.000001"),
        "PintImperial" to BigDecimal("0.00056826125"),
        "PintUS" to BigDecimal("0.000473176473"),
        "QuartImperial" to BigDecimal("0.0011365225"),
        "QuartUS" to BigDecimal("0.000946352946")
    )),
    ENERGY(mapOf(
        "BritishThermalUnit" to BigDecimal("1055.05585262"),
        "Calorie" to BigDecimal("4.184"),
        "Electronvolt" to BigDecimal("1.602176634E-19"),
        "Erg" to BigDecimal("0.0000001"),
        "FootPound" to BigDecimal("1.3558179483314004"),
        "Gigajoule" to BigDecimal("1000000000"),
        "Joule" to BigDecimal("1"),
        "Kilocalorie" to BigDecimal("4184"),
        "Kilojoule" to BigDecimal("1000"),
        "KilowattHour" to BigDecimal("3600000"),
        "Megajoule" to BigDecimal("1000000"),
        "MegawattHour" to BigDecimal("3600000000"),
        "Therm" to BigDecimal("105505585.262"),
        "WattHour" to BigDecimal("3600")
    )),
    PRESSURE(mapOf(
        "Atmosphere" to BigDecimal("101325"),
        "Bar" to BigDecimal("100000"),
        "InchOfMercury" to BigDecimal("3386.389"),
        "Kilopascal" to BigDecimal("1000"),
        "Megapascal" to BigDecimal("1000000"),
        "Millibar" to BigDecimal("100"),
        "MillimeterOfMercury" to BigDecimal("133.322387415"),
        "Pascal" to BigDecimal("1"),
        "Psi" to BigDecimal("6894.757293168"),
        "Torr" to BigDecimal("133.32236842105")
    )),
    SPEED(mapOf(
        "FootPerSecond" to BigDecimal("0.3048"),
        "KilometerPerHour" to BigDecimal("0.2777777777777778"),
        "KilometerPerSecond" to BigDecimal("1000"),
        "Mach" to BigDecimal("340.27"),
        "MeterPerSecond" to BigDecimal("1"),
        "MilePerHour" to BigDecimal("0.44704"),
        "SpeedOfLight" to BigDecimal("299792458")
    )),
    TIME(mapOf(
        "Day" to BigDecimal("86400"),
        "Hour" to BigDecimal("3600"),
        "Millisecond" to BigDecimal("0.001"),
        "Minute" to BigDecimal("60"),
        "Second" to BigDecimal("1"),
        "Week" to BigDecimal("604800")
    ));
}

object UnitConverter {
    private val mc = MathContext(34)

    fun convert(value: BigDecimal, category: Category, from: String, to: String): BigDecimal {
        val f = category.units[from] ?: error("Unknown unit: $from")
        val t = category.units[to] ?: error("Unknown unit: $to")
        return value.multiply(f, mc).divide(t, mc)
    }

    fun convertTemperature(value: Double, from: String, to: String): Double {
        val kelvin = when (from) {
            "Celsius" -> value + 273.15
            "Fahrenheit" -> (value - 32) * 5 / 9 + 273.15
            "Kelvin" -> value
            else -> error("Unknown unit: $from")
        }
        return when (to) {
            "Celsius" -> kelvin - 273.15
            "Fahrenheit" -> (kelvin - 273.15) * 9 / 5 + 32
            "Kelvin" -> kelvin
            else -> error("Unknown unit: $to")
        }
    }
}
