package org.izai.vanegas.dev.cleararchitecture.adapter.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.izai.vanegas.dev.cleararchitecture.entity.User;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;

    public static UserEntity fromDomain(User user){
        return new UserEntity(user.getId(), user.getEmail(), user.getName());
    }

    public User toDomain(){
        return new User(this.id, this.email, this.name);
    }

}
