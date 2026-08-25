package com.hellon.aurora.common;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class UnitConverterTest {

    @Test
    void celsiusPassesThroughUnchanged() {
        assertThat(UnitConverter.toCelsius(21.5, TemperatureUnit.CELSIUS)).isEqualTo(21.5);
        assertThat(UnitConverter.toCelsius(-40.0, TemperatureUnit.CELSIUS)).isEqualTo(-40.0);
    }

    @Test
    void kelvinIsShiftedByAbsoluteZero() {
        assertThat(UnitConverter.toCelsius(273.15, TemperatureUnit.KELVIN)).isCloseTo(0.0, within(1e-9));
        assertThat(UnitConverter.toCelsius(77.4, TemperatureUnit.KELVIN)).isCloseTo(-195.75, within(1e-9));
    }
}
