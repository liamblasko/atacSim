package it.maltempo.atacsim.objs;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;
import it.maltempo.atacsim.util.DateHelper;

import java.time.LocalDateTime;

public class Train {
    private String registrationNumber;
    private String model;
    private LocalDateTime registrationDate;

    private Train() {

    }

    public Train(String registrationNumber, String model, LocalDateTime registrationDate) {
        this.registrationNumber = registrationNumber;
        this.model = model;
        this.registrationDate = registrationDate;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getModel() {
        return model;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }


    @JsonGetter("registrationDate")
    public String getRegistrationDateJson() {
        return DateHelper.formatDate(registrationDate);
    }

    @JsonSetter("registrationDate")
    public void setRegistrationDateJson(String date) {
        this.registrationDate = DateHelper.parseDate(date);
    }
}
