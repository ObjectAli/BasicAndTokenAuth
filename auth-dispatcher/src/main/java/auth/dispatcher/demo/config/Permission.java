package auth.dispatcher.demo.config;

import java.util.Optional;

public record Permission(String operation, String domain) {

    public static Permission parse(String permission) {
        String[] parts = permission.split("_", 2);
        if (parts.length < 2) {
            throw new IllegalArgumentException("Invalid permission: " + permission);
        }
        return new Permission(parts[0], parts[1]);
    }

    public static Optional<Permission> parseSafe(String permission) {
        try {
            return Optional.of(parse(permission));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
