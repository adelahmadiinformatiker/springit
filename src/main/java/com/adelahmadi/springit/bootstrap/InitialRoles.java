package com.adelahmadi.springit.bootstrap;

import lombok.experimental.UtilityClass;

/**
 * Initial roles to be created in the system.
 */
@UtilityClass // makes the class final, adds a private constructor, and makes all fields
              // static Whit Lombok dependency
public class InitialRoles {

    public static final String ADMIN = "ADMIN";
    public static final String USER = "USER";

}
