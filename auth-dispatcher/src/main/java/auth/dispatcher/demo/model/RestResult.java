package auth.dispatcher.demo.model;

import java.util.Map;

public record RestResult(
        Map<String, String> authBody,
        Object outputStructure
) {
}
