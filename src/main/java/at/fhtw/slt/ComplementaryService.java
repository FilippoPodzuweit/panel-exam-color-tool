package at.fhtw.slt;
import java.util.Map;

public class ComplementaryService {
    private static final Map<String,String> COMPLEMENTS = Map.of(
            "red","green", "green","red",
            "blue","purple", "purple","blue",
            "orange","blue", "yellow","purple"
    );

    public String getComplementaryColor(String color) {
        String c = COMPLEMENTS.get(color);
        if (c == null) throw new IllegalArgumentException("unknown color: " + color);
        return c;
    }
}
