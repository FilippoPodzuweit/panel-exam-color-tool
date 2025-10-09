package at.fhtw.slt;

import java.util.Map;

public class RgbService {

    private static final Map<String,String> RGB = Map.of(
            "red","RGB(255,0,0)",
            "green","RGB(0,255,0)",
            "blue","RGB(0,0,255)",
            "purple","RGB(128,0,128)",
            "orange","RGB(255,165,0)",
            "yellow","RGB(255,255,0)"
    );

    public String getRgbValue(String color) {
        String v = RGB.get(color);
        if (v == null) throw new IllegalArgumentException("unknown color: " + color);
        return v;
    }
}
