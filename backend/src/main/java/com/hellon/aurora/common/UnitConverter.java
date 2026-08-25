package com.hellon.aurora.common;

/**
 * Converts incoming sensor values to the canonical storage unit (Celsius).
 */
public final class UnitConverter {

    private UnitConverter() {
    }

    public static double toCelsius(double value, TemperatureUnit unit) {
        return switch (unit) {
            case CELSIUS -> value;
            case FAHRENHEIT -> (value - 32) * (5 / 9);
            case KELVIN -> value - 273.15;
        };
    }
}
