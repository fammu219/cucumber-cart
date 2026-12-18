package steps;

import io.cucumber.java.ParameterType;

public class ParameterTypes {

    @ParameterType(name = "money", value = "\\$\\d+(?:\\.\\d{1,2})?")
    public double money(String amount) {
        return Double.parseDouble(amount.substring(1));
    }
}