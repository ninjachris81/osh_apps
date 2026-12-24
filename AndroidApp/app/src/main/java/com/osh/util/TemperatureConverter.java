package com.osh.util;

import androidx.databinding.InverseMethod;

public class TemperatureConverter {

    @InverseMethod("intToDouble")
    public static int doubleToInt(double value) {
        return (int) Math.round(value);
    }

    public static double intToDouble(int value) {
        return (double) value;
    }
}
