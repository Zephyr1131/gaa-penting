/**
 * ES234317-Algorithm and Data Structures
 * Semester Ganjil, 2025/2026
 * Group Capstone Project
 * Group #1
 * 1 - 5026251058 - Dimas Dwi Darmawan
 * 2 - 5026251106 - Mohammad Daffa Balthazar Rusbini
 * 3 - 5026251221 - Fadhil Mauludi
 */
package maze;

/** The four orthogonal moves, with a label and arrow the player can read. */
public enum Direction {
    UP(-1, 0, "Up", "↑"),
    DOWN(1, 0, "Down", "↓"),
    LEFT(0, -1, "Left", "←"),
    RIGHT(0, 1, "Right", "→");

    public final int dr;
    public final int dc;
    public final String label;
    public final String arrow;

    Direction(int dr, int dc, String label, String arrow) {
        this.dr = dr;
        this.dc = dc;
        this.label = label;
        this.arrow = arrow;
    }

    /** Direction of a single step from one cell to an adjacent cell, or null if not adjacent. */
    public static Direction between(Cell from, Cell to) {
        for (Direction d : values()) {
            if (from.offset(d.dr, d.dc).equals(to)) return d;
        }
        return null;
    }
}
