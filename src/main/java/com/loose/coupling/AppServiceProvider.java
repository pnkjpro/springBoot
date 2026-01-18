package com.loose.coupling;

public class AppServiceProvider implements DatabaseProvider{
    public String getUserName(){
        return "loose";
    }
}
