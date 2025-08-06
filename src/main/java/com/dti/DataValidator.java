package com.dti;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DataValidator {
    public static boolean validarData(String data) {
        String regexData = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/(\\d{4})$";
        Pattern pattern = Pattern.compile(regexData);
        Matcher matcher = pattern.matcher(data);
        return matcher.matches();
    }
}
