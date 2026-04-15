package adventure;

import java.io.InputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Generates an HTML character sheet from a template and a Character object.
 */
public class CharacterViewer {

    /**
     * Full-page background behind the character sheet (body in the HTML template).
     * Proxied URL helps when opening the generated file from disk.
     */
    private static final String DEFAULT_SCENE_IMAGE_URL =
        "https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fwww.ionos.com%2Fpt-br%2Fdigitalguide%2Ffileadmin%2FDigitalGuide%2FTeaser%2Fminecraft-server-hosten-t.jpg&f=1&nofb=1&ipt=ce3f74321e1ae0c74f621d9435418a753609920e2f275f5112942d9f18d26c85";

    public static void generateHTML(Character character, String outputPath) {
        String template = loadTemplate();

        String sceneUrl = htmlEscapeUrl(DEFAULT_SCENE_IMAGE_URL);

        String html = template;
        html = html.replace("{{NAME}}", character.getName());
        html = html.replace("{{HEALTH}}", String.valueOf(character.getHealth()));
        html = html.replace("{{ARMOR_TYPE}}", character.getArmorType().name().toLowerCase());
        html = html.replace("{{ARMOR_PROTECTION}}", String.valueOf(character.getArmorProtection()));
        html = html.replace("{{ARMOR_COLOR}}", character.getArmorTintHex());
        html = html.replace("{{SKIN_COLOR}}", character.getSkinColorHex());
        html = html.replace("{{SKIN_TONE}}", String.valueOf(character.getSkinTone()));
        html = html.replace("{{EYE_COLOR}}", character.getEyeColorHex());
        html = html.replace("{{EYE_NAME}}", character.getEyeColor().name());
        html = html.replace("{{SHIRT_COLOR}}", character.getTorsoColorHex());
        html = html.replace("{{PANTS_COLOR}}", character.getLeggingsColorHex());
        html = html.replace("{{TORSO_DESC}}", character.getTorsoDescription());
        html = html.replace("{{LEGS_DESC}}", character.getLegsDescription());
        html = html.replace("{{SCENE_BG_URL}}", sceneUrl);
        html = html.replace("{{HEARTS}}", buildHearts(character.getHealth()));
        html = html.replace("{{ARMOR_PIPS}}", buildArmorPips(character.getArmorProtection()));
        html = html.replace("{{PIXEL_GRID}}", buildPixelGrid(character));
        html = html.replace("{{SWORD_DISPLAY}}", buildSwordDisplay(character.getHasSword()));

        Path out = Path.of(outputPath).toAbsolutePath().normalize();
        try {
            Files.writeString(out, html, StandardCharsets.UTF_8);
            System.out.println("✔ Character sheet saved.");
            System.out.println("  Full path (copy into Finder / Explorer, or some terminals):");
            System.out.println("  " + out);
            System.out.println("  Paste in browser address bar:");
            System.out.println("  " + out.toUri());
        } catch (IOException e) {
            System.err.println("Error writing HTML file: " + e.getMessage());
        }
    }

    /** Escape {@code &} for safe use inside HTML (including {@code <style>}). */
    private static String htmlEscapeUrl(String url) {
        return url.replace("&", "&amp;");
    }

    private static String loadTemplate() {
        try (InputStream in = CharacterViewer.class.getResourceAsStream("/character-template.html")) {
            if (in == null) {
                System.err.println("Could not find character-template.html in resources!");
                return "<html><body><h1>Template not found</h1></body></html>";
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Error reading template: " + e.getMessage());
            return "<html><body><h1>Error loading template</h1></body></html>";
        }
    }

    private static String buildHearts(int health) {
        StringBuilder sb = new StringBuilder();
        String heartSvg =
            "<svg viewBox='0 0 18 16'>"
            + "<path d='M9 14.5L1.5 7.5C-0.5 5.5-0.5 2 2 1c2-1 4.5 0 5.5 1.5L9 4.5l1.5-2C11.5 1 14 0 16 1c2.5 1 2.5 4.5 0.5 6.5L9 14.5z'/>"
            + "</svg>";

        int fullHearts = health / 2;
        boolean halfHeart = (health % 2) == 1;
        int emptyHearts = 10 - fullHearts - (halfHeart ? 1 : 0);

        for (int i = 0; i < fullHearts; i++) {
            sb.append("<span class='heart heart-full'>").append(heartSvg).append("</span>\n");
        }
        if (halfHeart) {
            sb.append("<span class='heart heart-half'>").append(heartSvg).append("</span>\n");
        }
        for (int i = 0; i < emptyHearts; i++) {
            sb.append("<span class='heart heart-empty'>").append(heartSvg).append("</span>\n");
        }
        return sb.toString();
    }

    private static String buildArmorPips(int protection) {
        StringBuilder sb = new StringBuilder();
        String pipSvg =
            "<svg viewBox='0 0 16 16'>"
            + "<path d='M8 1L2 4v4c0 3.5 2.5 6.5 6 7.5 3.5-1 6-4 6-7.5V4L8 1z'/>"
            + "</svg>";

        int fullPips = protection / 2;
        boolean halfPip = (protection % 2) == 1;
        int emptyPips = 10 - fullPips - (halfPip ? 1 : 0);

        for (int i = 0; i < fullPips; i++) {
            sb.append("<span class='armor-pip pip-full'>").append(pipSvg).append("</span>\n");
        }
        if (halfPip) {
            sb.append("<span class='armor-pip pip-half'>").append(pipSvg).append("</span>\n");
        }
        for (int i = 0; i < emptyPips; i++) {
            sb.append("<span class='armor-pip pip-empty'>").append(pipSvg).append("</span>\n");
        }
        return sb.toString();
    }

    private static String buildSwordDisplay(boolean hasSword) {
        if (hasSword) {
            return "<span class='sword-icon'>&#9876;</span>\n"
                 + "<span class='sword-yes'>Sword Equipped</span>";
        } else {
            return "<span class='sword-icon' style='opacity:0.3'>&#9876;</span>\n"
                 + "<span class='sword-no'>No Sword</span>";
        }
    }

    private static String buildPixelGrid(Character c) {
        String[][] grid = {
            {"_","H","H","H","H","H","H","_"},
            {"H","H","H","H","H","H","H","H"},
            {"H","S","S","S","S","S","S","H"},
            {"H","S","W","E","S","E","W","H"},
            {"_","S","S","S","S","S","S","_"},
            {"_","S","S","M","M","S","S","_"},
            {"_","S","S","S","S","S","S","_"},
            {"_","_","S","S","S","S","_","_"},
            {"T","T","T","T","T","T","T","T"},
            {"T","T","T","T","T","T","T","T"},
            {"S","S","T","T","T","T","S","S"},
            {"S","S","T","T","T","T","S","S"},
            {"_","_","P","P","P","P","_","_"},
            {"_","_","P","P","P","P","_","_"},
            {"_","_","P","_","_","P","_","_"},
            {"_","_","O","_","_","O","_","_"},
        };

        boolean hasArmor = c.getArmorType() != ArmorType.NONE;

        StringBuilder sb = new StringBuilder();
        for (String[] row : grid) {
            for (String cell : row) {
                String cssClass;
                switch (cell) {
                    case "H": cssClass = "c-hair";  break;
                    case "S": cssClass = "c-skin";  break;
                    case "E": cssClass = "c-eyes";  break;
                    case "W": cssClass = "c-white"; break;
                    case "M": cssClass = "c-mouth"; break;
                    case "O": cssClass = "c-shoe";  break;
                    case "P": cssClass = "c-pants"; break;
                    case "T":
                        cssClass = hasArmor ? "c-armor" : "c-shirt";
                        break;
                    default:
                        cssClass = "c-empty";
                        break;
                }
                sb.append("<div class='").append(cssClass).append("'></div>");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
