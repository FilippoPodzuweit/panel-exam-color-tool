package at.fhtw.slt;

import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class ComplementaryService {

    private static final Map<String, String> COMPLEMENTS = Map.of(
            "red", "green",
            "green", "red",
            "blue", "orange",
            "orange", "blue",
            "yellow", "purple",
            "purple", "yellow",
            "black", "white",
            "white", "black"
    );

    private static final Set<String> SUPPORTED = COMPLEMENTS.keySet();

    public String getComplementaryColor(String color) {
        if (color == null || color.isBlank()) {
            throw new IllegalArgumentException("Please provide a valid color name.");
        }

        // Eingabe vereinheitlichen
        String normalized = color.trim().toLowerCase(Locale.ROOT);

        String c = COMPLEMENTS.get(normalized);
        if (c == null) {
            throw new IllegalArgumentException(
                    "Unknown color: '" + color + "'. Supported colors are: " + String.join(", ", SUPPORTED)
            );
        }

        return c;
    }
}