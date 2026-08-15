package org.substring.auth.backend.dtos;

import lombok.*;
import org.substring.auth.backend.entities.Provider;
import org.substring.auth.backend.entities.Role;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {


        private UUID id = UUID.randomUUID();
        private String email;
        private String username;
        private String password;
        private String image;
        private boolean enabled=true;

        private Instant createdAt = Instant.now();
        private Instant updatedAt = Instant.now();

        private Provider provider = Provider.LOCAL;
        private Set<Role> roles= new HashSet<>();

}
