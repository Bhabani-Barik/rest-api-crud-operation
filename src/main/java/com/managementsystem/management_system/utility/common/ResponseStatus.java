package com.managementsystem.management_system.utility.common;

public enum ResponseStatus {
    SUCCESS("success"),
    FAILED("failed"),
    FAILURE("failure");

   private final String value;

   ResponseStatus(String value) {
       this.value = value;
   }

   public String getValue() {
       return value;
   }
}
