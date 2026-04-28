package core;


import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class World {

    int WIDTH = 60;
    int HEIGHT = 42;
    // SEEDS:
    static long seed1 = 4509987866736435197L;
    static long seed2 = 3959190733776290244L;
    static long seed3 = 6934572858290412816L;
    static long seed4 = 3794614440703195975L;
    static long seed5 = 2948426175378807648L;

    long SEED = seed1;
    private Random RANDOM;
    TERenderer TERENDER;
    TETile[][] world;

    int playerX;
    int playerY;

    public World(long seed, int width, int height, TERenderer ter) {
        SEED = seed;
        WIDTH = width;
        HEIGHT = height;
        RANDOM = new Random(SEED);
        TERENDER = ter;



        // initialize tiles
        world = new TETile[WIDTH][HEIGHT];
        fillNether(world);

        // Generate rooms
        ArrayList<Room> rooms = new ArrayList<>();
        int attempts = 0;
        while (rooms.size() < 10 && attempts < 200) {
            int w = RANDOM.nextInt(6) + 4;
            int l = RANDOM.nextInt(6) + 4;
            int x = RANDOM.nextInt(WIDTH - w - 1) + 1;
            int y = RANDOM.nextInt(HEIGHT - l - 1) + 1;
            Room candidate = new Room(x, y, w, l);
            if (!Room.roomOverlapsAny(candidate, rooms)) {
                rooms.add(candidate);
                drawRoom(world, candidate);
            }
            attempts++;
        }

        for (int i = 0; i < rooms.size() - 1; i++) {
            Room a = rooms.get(i);
            Room b = rooms.get(i + 1);
            drawHorizontalHallway(world, a.midX(), b.midX(), a.midY());
            drawVerticalHallway(world, a.midY(), b.midY(), b.midX());
        }

        // display the player
        while (true) {
            int x = RANDOM.nextInt(WIDTH);
            int y = RANDOM.nextInt(HEIGHT);
            if (world[x][y] == Tileset.FLOOR) {
                playerX = x;
                playerY = y;
                world[x][y] = Tileset.AVATAR;
                break;
            }
        }
    }


    public void displayWorld() {
        char c;
        while (true) {

            while (StdDraw.hasNextKeyTyped()) {
                c = StdDraw.nextKeyTyped();
                c = Character.toLowerCase(c);
                switch (c) {
                    case 'q':
                        System.exit(0);
                        break;
                    case 'w':
                        movePlayer(0, 1);
                        break;
                    case 's':
                        movePlayer(0, -1);
                        break;
                    case 'a':
                        movePlayer(-1, 0);
                        break;
                    case 'd':
                        movePlayer(1, 0);
                        break;

                }
            }

            // rerenders the world
            StdDraw.clear(new Color(2, 2, 2));
            TERENDER.drawTiles(world);
            Main.drawHud(world);
            StdDraw.show();
            StdDraw.pause(20);
        }
    }

    private void movePlayer (int xVector, int yVector) {
        if (world[playerX + xVector][playerY + yVector] != Tileset.WALL) {
            world[playerX][playerY] = Tileset.FLOOR;
            world[playerX + xVector][playerY + yVector] =  Tileset.AVATAR;
            playerX += xVector;
            playerY += yVector;
        }
    }

    /*creates a room with bottom left corner at (x,y) with spec width and height*/
    class Room {
        int x;
        int y;
        int width;
        int length;

        Room(int x, int y, int width, int length) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.length = length;
        }

        int midX() { /*returns midpt x of room*/
            return x + width / 2;
        }

        int midY() { /*returns midpt y of room*/
            return y + length / 2;
        }

        boolean overlaps(Room other) { /*checks if other rooms overlap with each other*/
            boolean xOverlap = x <= (other.x + other.width + 1) && (x + width + 1) >= other.x;
            boolean yOverlap = y <= (other.y + other.length + 1) && (y + length + 1) >= other.y;
            return (xOverlap && yOverlap);
        }

        private static boolean roomOverlapsAny(Room candidate, ArrayList<Room> rooms) {
            for (Room i : rooms) {
                if (candidate.overlaps(i)) {
                    return true;
                }
            }
            return false;
        }
    }

    /*when world is built all of tiles are nether and then we essentially carve out rooms and hallways*/
    private void fillNether(TETile[][] world) {
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                world[x][y] = Tileset.NETHER;
            }
        }
    }

    private void drawHorizontalHallway(TETile[][] world, int x1, int x2, int y) {
        int startX = Math.min(x1, x2);
        int endX = Math.max(x1, x2);
        for (int x = startX; x <= endX; x++) {
            if (world[x][y] != Tileset.FLOOR)
                world[x][y] = Tileset.FLOOR;
            // only place wall if not already a floor tile
            if (y + 1 < HEIGHT && world[x][y + 1] == Tileset.NETHER)
                world[x][y + 1] = Tileset.WALL;
            if (y - 1 >= 0 && world[x][y - 1] == Tileset.NETHER)
                world[x][y - 1] = Tileset.WALL;
        }
    }

    private void drawVerticalHallway(TETile[][] world, int y1, int y2, int x) {
        int startY = Math.min(y1, y2);
        int endY = Math.max(y1, y2);
        for (int y = startY; y <= endY; y++) {
            if (world[x][y] != Tileset.FLOOR)
                world[x][y] = Tileset.FLOOR;
            // only place wall if not already a floor tile
            if (x + 1 < WIDTH && world[x + 1][y] == Tileset.NETHER)
                world[x + 1][y] = Tileset.WALL;
            if (x - 1 >= 0 && world[x - 1][y] == Tileset.NETHER)
                world[x - 1][y] = Tileset.WALL;
        }
    }

    private void drawRoom(TETile[][] world, Room r) {
        // draw floor first
        for (int x = r.x + 1; x < r.x + r.width - 1; x++) {
            for (int y = r.y + 1; y < r.y + r.length - 1; y++) {
                world[x][y] = Tileset.FLOOR;
            }
        }
        // draw walls on border
        for (int x = r.x; x < r.x + r.width; x++) {
            for (int y = r.y; y < r.y + r.length; y++) {
                if (x == r.x || x == r.x + r.width - 1 ||
                        y == r.y || y == r.y + r.length - 1) {
                    if (world[x][y] == Tileset.NETHER)
                        world[x][y] = Tileset.WALL;
                }
            }
        }
    }

    private void updateWorld(TETile[][] world) {
        for (int x = 0; x < WIDTH; x++) {}
    }

    public static void main(String[] args) {
        TERenderer ter = new TERenderer();
        ter.initialize(60,42,0,2);
        World world1 = new World(seed1, 60, 30, ter);
        world1.displayWorld();
    }

}