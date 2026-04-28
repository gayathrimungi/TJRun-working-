package core;
import core.World;
import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;
import tileengine.TETile;
//import tileengine.TETile;
//import tileengine.Tileset;

import java.awt.Color;
import java.awt.Font;

//import static java.awt.image.ImageObserver.HEIGHT;
//import static java.awt.image.ImageObserver.WIDTH;
import java.util.HashMap;

//import static demo.RandomWorldDemo.SEED;
//had Claude tell me what font parameters would be ideal for the screen

public class Main {
    public static final int TILE_SIZE = 22;
    public static final int WIDTH = 60;
    public static final int HEIGHT = 40;

    private static char language = 'E';

    private static String currentSeed = "";

    //private static HashMap<String, String> words = new Hashmap<>();

    public static void main(String[] args) {

        // build your own world!
        TERenderer ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT + 2, 0, 2);
        showLanguageMenu(ter);


    }


    private static void showLanguageMenu(TERenderer ter) {
        while (true) {
            //   language screen display
            drawLanguageMenu();
            StdDraw.show();
            while (StdDraw.hasNextKeyTyped()) {
                char c = Character.toLowerCase(StdDraw.nextKeyTyped());
                if (c == 'e') {
                    language = 'E';
                    loadLanguage();
                    showMain(ter);
                    return;
                }
                if (c == 's') {
                    language = 'S';
                    loadLanguage();
                    showMain(ter);
                    return;
                }
            }
        }
    }

    private static void drawLanguageMenu() {
        StdDraw.clear(Color.BLACK);

        StdDraw.setFont(new Font("Monospaced", Font.BOLD, 32));
        StdDraw.setPenColor(new Color(255, 215, 0));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.72, "TJ RUN");

        StdDraw.setFont(new Font("Monospaced", Font.PLAIN, 18));
        StdDraw.setPenColor(new Color(200, 200, 200));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.55, "Select Language / Selecciona un idioma");

        StdDraw.setFont(new Font("Monospaced", Font.PLAIN, 20));
        StdDraw.setPenColor(new Color(90, 220, 90));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.43, "English  (E)");

        StdDraw.setPenColor(new Color(90, 170, 255));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.33, "Español  (S)");

        StdDraw.setFont(new Font("Monospaced", Font.PLAIN, 11));
        StdDraw.setPenColor(new Color(90, 90, 90));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.08, "Press E to choose English / Presiona S para elegir Español");
    }


    //had Claude help me generate the text that need to  be translated based on the code I had including formatting of the premise/specs to make sure it all fit
    private static HashMap<String, String> text = new HashMap<>();

    private static void loadLanguage() {
        text.clear();
        if (language == 'E') {
            text.put("title", "BUILD YOUR OWN WORLD");
            text.put("new_game", "New Game  (N)");
            text.put("load_game", "Load Game  (L)");
            text.put("quit", "Quit  (Q)");
            text.put("footer", "Press a key to select an option");
            text.put("seed_title", "NEW GAME");
            text.put("seed_instr", "Type a seed number, then press S to start.");
            text.put("seed_empty", "Enter any number as your world seed.");
            text.put("seed_ready", "Press S to generate your world!");
            text.put("seed_back", "Press Q to return to the main menu");
            text.put("premise_banner", "☢ NUCLEAR FALLOUT ADVISORY — YEAR 3012  ☢");
            text.put("premise",
                    "The Big One, the GREAT tsunami of 2024, hit the Pacific Northwest,\n"
                            + "and due to active nuclear testing, the waves and testing spread nuclear fallout\n"
                            + "all over California, Washington, and Oregon, making the above-ground habituation\n"
                            + "unlivable. However, life must go on, and you are a 20-year-old, matcha-drinking,\n"
                            + "labubu-loving student at the University of California, Berkeley. As such, you head\n"
                            + "to TJs to stock up on essential supplies like Fakis, guacamole, raspberry goat\n"
                            + "cheese, and ethically-sourced non-GMO organic lactose-free sugar-free fat-free\n"
                            + "carb-free green juice.\n"
                            + "\n"
                            + "*This is a copyrighted creative asset that cannot be reproduced or disseminated\n"
                            + "in any form. Descriptions of this game cannot be retransmitted without express\n"
                            + "written consent from Mafia LLC, a BG's Brewhouse holding, is prohibited.\n"
                            + "\n"
                            + "This is a work of fiction. Names, characters, businesses, places, events, locales,\n"
                            + "and incidents are either the products of the author's imagination or used in a\n"
                            + "fictitious manner. Any resemblance to actual persons, living or dead, or actual\n"
                            + "events is purely coincidental.*\n"
                            + "\n"
                            + "Press S to begin your game."
            );
            text.put("seed_label", "SEED");
            text.put("Tile", "Tile");


        } else {
            text.put("title", "CONSTRUYE TU PROPIO MUNDO");
            text.put("new_game", "Nuevo Juego  (N)");
            text.put("load_game", "Cargar Juego  (L)");
            text.put("quit", "Salir  (Q)");
            text.put("footer", "Presiona una tecla para seleccionar");
            text.put("seed_title", "NUEVO JUEGO");
            text.put("seed_instr", "Escribe un número semilla y presiona S para iniciar.");
            text.put("seed_empty", "Ingresa cualquier número como semilla.");
            text.put("seed_ready", "¡Presiona S para generar tu mundo!");
            text.put("seed_back", "Presiona Q para volver al menú principal");
            text.put("premise",
                    "«El Grande» —el GRAN tsunami de 2024— azotó el Noroeste del Pacífico y,\n"
                            + "debido a las pruebas nucleares activas, las olas y dichas pruebas esparcieron\n"
                            + "lluvia radiactiva por toda California, Washington y Oregón, haciendo que la vida\n"
                            + "en la superficie resultara inhabitable. Sin embargo, la vida debe continuar, y tú\n"
                            + "eres un estudiante de 20 años —amante del matcha y de los Labubu— de la\n"
                            + "Universidad de California en Berkeley. Como tal, te diriges a TJs para abastecerte\n"
                            + "de provisiones esenciales, tales como Fakis, guacamole, queso de cabra con\n"
                            + "frambuesa y jugo verde de origen ético: orgánico, sin OGM, sin lactosa,\n"
                            + "sin azúcar, sin grasa y sin carbohidratos.\n"
                            + "\n"
                            + "*Este es un activo creativo protegido por derechos de autor que no puede ser\n"
                            + "reproducido ni difundido de ninguna forma. Queda prohibida la retransmisión\n"
                            + "de las descripciones de este juego sin el consentimiento expreso por escrito\n"
                            + "de Mafia LLC, una sociedad de cartera de BG's Brewhouse.*\n"
                            + "\n"
                            + "*Esta es una obra de ficción. Los nombres, personajes, empresas, lugares,\n"
                            + "eventos, escenarios e incidentes son producto de la imaginación del autor\n"
                            + "o se utilizan de manera ficticia. Cualquier parecido con personas reales,\n"
                            + "vivas o fallecidas, o con eventos reales, es pura coincidencia.*\n"
                            + "\n"
                            + "Presiona la tecla 's' para comenzar tu juego."
            );
            text.put("premise_banner", "☢  AVISO DE LLUVIA NUCLEAR — AÑO 3012  ☢");
            text.put("seed_label", "SEMILLA");
            text.put("Tile", "Teja");

        }
    }

    private static void showMain(TERenderer ter) {
        while (true) {
            drawMain();
            StdDraw.show();

            while (StdDraw.hasNextKeyTyped()) {
                char c = Character.toLowerCase(StdDraw.nextKeyTyped());
                switch (c) {
                    case 'n':
                        showSeed(ter);
                        return;
                    case 'l':
                        loadGame(ter);
                        return;
                    case 'q':
                        System.exit(0);
                        break;
                    default:
                        break;
                }
            }
        }

    }

    private static void drawMain() {
        StdDraw.clear(Color.BLACK);

        // Title
        StdDraw.setFont(new Font("Monospaced", Font.BOLD, 38));
        StdDraw.setPenColor(new Color(255, 215, 0));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.72, text.get("title"));

        // Divider
        StdDraw.setPenColor(new Color(235, 225, 0));
        StdDraw.setPenRadius(0.004);
        StdDraw.line(WIDTH * 0.20, HEIGHT * 0.615, WIDTH * 0.80, HEIGHT * 0.615);
        StdDraw.setPenRadius();

        // Menu options
        StdDraw.setFont(new Font("Monospaced", Font.PLAIN, 22));
        StdDraw.setPenColor(new Color(90, 220, 90));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.52, text.get("new_game"));

        StdDraw.setPenColor(new Color(90, 170, 255));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.42, text.get("load_game"));

        StdDraw.setPenColor(new Color(255, 90, 90));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.32, text.get("quit"));

        // Footer
        StdDraw.setFont(new Font("Monospaced", Font.PLAIN, 12));
        StdDraw.setPenColor(new Color(90, 90, 90));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.08, text.get("footer"));
    }

    public static void showSeed(TERenderer ter) {
        StringBuilder seed = new StringBuilder();

        while (true) {
            drawSeedScreen(seed.toString());
            StdDraw.show();

            while (StdDraw.hasNextKeyTyped()) {
                char c = StdDraw.nextKeyTyped();

                if (Character.isDigit(c)) {
                    seed.append(c);

                } else if (Character.toLowerCase(c) == 's' && seed.length() > 0) {
                    currentSeed = seed.toString();
                    long seedValue = Long.parseLong(seed.toString());
                    showPremise(ter, seedValue);
                    return;

                } else if (Character.toLowerCase(c) == 'q') {
                    long seedValue = Long.parseLong(currentSeed);
                    showPremise(ter, seedValue);
                    //showMain(ter);
                    return;
                }
            }

        }
    }

    private static void drawSeedScreen(String currentSeed) {
        StdDraw.clear(new Color(0, 0, 2));

        StdDraw.setFont(new Font("Monospaced", Font.BOLD, 20));
        StdDraw.setPenColor(new Color(255, 215, 0));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.76, text.get("seed_title"));

        StdDraw.setFont(new Font("Monospaced", Font.PLAIN, 16));
        StdDraw.setPenColor(new Color(200, 200, 200));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.64, text.get("seed_instr"));

        StdDraw.setPenColor(new Color(255, 215, 0));
        StdDraw.setPenRadius(0.003);
        StdDraw.rectangle(WIDTH / 2.0, HEIGHT * 0.47, WIDTH * 0.22, HEIGHT * 0.065);
        StdDraw.setPenRadius();

        StdDraw.setFont(new Font("Monospaced", Font.PLAIN, 12));
        StdDraw.setPenColor(new Color(150, 150, 150));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.55, text.get("seed_label"));

        if (!currentSeed.isEmpty()) {
            StdDraw.setFont(new Font("Monospaced", Font.PLAIN, 13));
            StdDraw.setPenColor(new Color(90, 220, 90));
            StdDraw.text(WIDTH / 2.0, HEIGHT * 0.35, text.get("seed_ready"));
        }
        StdDraw.setFont(new Font("Monospaced", Font.BOLD, 18));
        StdDraw.setPenColor(Color.WHITE);
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.465, currentSeed.isEmpty() ? "0" : currentSeed);


        StdDraw.setFont(new Font("Monospaced", Font.PLAIN, 11));
        StdDraw.setPenColor(new Color(90, 90, 90));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.08, text.get("seed_back"));
    }

    private static void loadGame(TERenderer ter) {
        // TODO:
    }


    private static void showPremise(TERenderer ter, long seedValue) {
        //World world = new World(seedValue, WIDTH, HEIGHT, ter);
        StdDraw.clear(new Color(0, 0, 1));


        //advisory banner
        StdDraw.setFont(new Font("Monospaced", Font.BOLD, 18));
        StdDraw.setPenColor(new Color(255, 200, 0));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.90, text.get("premise_banner"));


        StdDraw.setFont(new Font("Monospaced", Font.PLAIN, 11));
        StdDraw.setPenColor(new Color(224));
        String[] lines = text.get("premise").split("\n");
        double y = HEIGHT * 0.78;
        for (String line : lines) {
            StdDraw.text(WIDTH / 2.0, y, line);
            y -= HEIGHT * 0.035;
        }

        StdDraw.show();

        while (true) {
            while (StdDraw.hasNextKeyTyped()) {
                char c = Character.toLowerCase(StdDraw.nextKeyTyped());
                if (c == 's') {
                    World world = new World(seedValue, WIDTH, HEIGHT, ter);
                    world.displayWorld();
                    return;

                }


            }
        }
    }

    public static void drawHud(TETile[][] world) {
        int cursorX = (int) StdDraw.mouseX();
        int cursorY = (int) StdDraw.mouseY();

        StdDraw.setPenColor(new Color(245, 245, 245));
        StdDraw.filledRectangle(WIDTH / 2.0, HEIGHT + 1, WIDTH / 2.0, 1);

        if (cursorY >= 0 && cursorX >= 0 && cursorX < WIDTH && cursorY >= 2 && cursorY < HEIGHT + 2) {
            String tileDesc = world[cursorX][cursorY - 2].description();
            StdDraw.setFont(new Font("Arial", Font.PLAIN, 12));
            StdDraw.setPenColor(new Color(10, 10, 25));
            StdDraw.textLeft(0.9, HEIGHT + 0.9, text.get("Tile")+ ":" + tileDesc);
            StdDraw.textRight(WIDTH -1, HEIGHT + 0.9, text.get("seed_label")+ ":"  + currentSeed);

        }


    }


}

//void main() {
//}

