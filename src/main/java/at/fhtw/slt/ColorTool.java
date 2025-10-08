package at.fhtw.slt;

import java.util.Locale;
import java.util.Scanner;


public class ColorTool {
    private final ComplementaryService complementary = new ComplementaryService();
    private final RgbService rgb = new RgbService();

    public void run(String[] args) {
        String input = (args != null && args.length > 0) ? args[0] : ask();
        String color = normalize(input);
        String comp = complementary.getComplementaryColor(color);

        System.out.println("Complementary color: " + comp);
        System.out.println("RGB values: " + color + " " + rgb.getRgbValue(color)
                + ", " + comp + " " + rgb.getRgbValue(comp));
    }

    private String ask() { System.out.print("Input color: "); return new Scanner(System.in).nextLine(); }

    private String normalize(String s) {
        if (s == null) throw new IllegalArgumentException("color is null");
        return s.trim().toLowerCase(Locale.ROOT);
    }
}

