package org.substring.auth.backend.dtos;

import lombok.*;
import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder


public class RoleDto {
    private UUID id = UUID.randomUUID();
    private String name;
}
