package auth.gateway.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GatewayUser {

    private Long id;
    private String name;
    private String desc;
    private String pass;
    private String role;
}
