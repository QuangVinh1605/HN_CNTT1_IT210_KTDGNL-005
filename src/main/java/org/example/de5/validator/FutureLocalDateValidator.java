package org.example.de5.validator;

import jakarta.validation.Validator;

import java.time.LocalDate;

public class FutureLocalDateValidator implements Validator<LocalDate> {
    public boolean isValid(LocalDate localDate){
        return localDate.isAfter(LocalDate.now());
    }
    public String getErrorMessage() {
        return "Date must be in the future";
    }
    public void setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
    }

}
