package com.company.controller;

import java.util.regex.Pattern;

public class Regex {

    public boolean nameRegex( String name){
        return ( Pattern.matches("[a-zA-Z ]+" , name));// the name or lastname shouldnt be number
    }
    public boolean numberRegex(String number){
        return( Pattern.matches("[0-9]+",number));

    }

    public boolean phoneNumberRegex(String phoneNumber){  // 11 raqmi shamel hrof nbashd
        return (Pattern.matches("09(1[0-9]|3[1-9]|2[1-9])-?[0-9]{3}-?[0-9]{4}",phoneNumber));
    }

    public boolean addressRegex(String address){
        return (Pattern.matches("[a-zA-Z0-9 -]+" , address));
    }
}
