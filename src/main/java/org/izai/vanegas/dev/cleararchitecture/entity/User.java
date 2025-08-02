package org.izai.vanegas.dev.cleararchitecture.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@Getter
@AllArgsConstructor
public class User {

    private Long id;
    private String name;
    private String email;

    /**
     * Validates whether the email associated with the user is not null
     * and contains the "@" symbol.
     *
     * @return true if the email is not null and includes the "@" character;
     *         false otherwise.
     */
    public boolean isValidEmail(){
        return email != null && email.contains("@");
    }


}
