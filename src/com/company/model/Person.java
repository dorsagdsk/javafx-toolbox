package com.company.model;


import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

 //Model class for a Person.

public class Person {

    private final StringProperty firstName;
    private final StringProperty lastName;
    private final StringProperty ADDRESS;
    private final StringProperty PHONENUMBER;


     // Default constructor.

    public Person() {
        this(null, null, null, null);
    }


     // Constructor with some initial data.

    public Person(String firstName, String lastName, String Address, String phonenumber) {
        this.firstName = new SimpleStringProperty(firstName);
        this.lastName = new SimpleStringProperty(lastName);
        this.ADDRESS = new SimpleStringProperty(Address);
        this.PHONENUMBER = new SimpleStringProperty(phonenumber);
    }

    public String getFirstName() {
        return firstName.get();
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public StringProperty firstNameProperty() {
        return firstName;
    }

    public String getLastName() {
        return lastName.get();
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    public StringProperty lastNameProperty() {
        return lastName;
    }

    public String getADDRESS() {
        return ADDRESS.get();
    }

    public StringProperty ADDRESSProperty() {
        return ADDRESS;
    }

    public void setADDRESS(String ADDRESS) {
        this.ADDRESS.set(ADDRESS);
    }

    public String getPHONENUMBER() {
        return PHONENUMBER.get();
    }

    public StringProperty PHONENUMBERProperty() {
        return PHONENUMBER;
    }

    public void setPHONENUMBER(String PHONENUMBER) {
        this.PHONENUMBER.set(PHONENUMBER);
    }
}



