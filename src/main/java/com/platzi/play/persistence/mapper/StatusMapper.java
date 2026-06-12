package com.platzi.play.persistence.mapper;

import org.mapstruct.Named;

public class StatusMapper {

    @Named("stringToBool")
    public static Boolean StringToBool(String status) {
        if (status == null) return null;

        if (status.equals("D")) return true;
        else return false;
    }

    @Named("boolToString")
    public static String boolToString(Boolean status) {
        if (status == null) return "N";

        if (status) return "D";
        else return "N";
    }

}