package it.maltempo.atacsim.objs;

import java.time.LocalDateTime;

public class Train {
    private String registrationNumber;
    private String model;
    private LocalDateTime registrationDate;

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
}
