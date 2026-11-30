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

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public final class MazeApp extends JPanel {
    static final Maze DEMO = new Maze("S..#...", ".#.#.#.", "...#.#.", ".#...#E", ".......");
    /** Manual-test fixture from the guide: the exit cannot be reached. Run with argument "unreachable". */
    static final Maze UNREACHABLE = new Maze("S#E");

    private final GameState game;
    private final JLabel[][] tiles;
    private final JLabel message = new JLabel();
    private Cell hint;
    private String feedback = "";

    public MazeApp(GameState game) {
        super(new BorderLayout(8, 8));
        this.game = game;
        setBorder(new EmptyBorder(12, 12, 12, 12));
        Maze maze = game.maze();
        tiles = new JLabel[maze.height()][maze.width()];
        JPanel grid = new JPanel(new GridLayout(maze.height(), maze.width(), 2, 2));
        for (int r = 0; r < maze.height(); r++) {
            for (int c = 0; c < maze.width(); c++) {
                JLabel tile = new JLabel("", SwingConstants.CENTER);
                tile.setPreferredSize(new Dimension(42, 42));
                tile.setOpaque(true);
                tiles[r][c] = tile;
                grid.add(tile);
            }
        }
        JPanel bar = new JPanel();
        // Arrow keys and buttons share one Action, so both inputs always behave the same.
        bar.add(new JButton(bind("UP", "Up", () -> step(-1, 0))));
        bar.add(new JButton(bind("DOWN", "Down", () -> step(1, 0))));
        bar.add(new JButton(bind("LEFT", "Left", () -> step(0, -1))));
        bar.add(new JButton(bind("RIGHT", "Right", () -> step(0, 1))));
        bar.add(new JButton(bind("H", "Hint (H)", this::showHint)));
        bar.add(new JButton(bind("R", "Restart (R)", this::restart)));
        add(grid, BorderLayout.CENTER);
        add(bar, BorderLayout.NORTH);
        add(message, BorderLayout.SOUTH);
        draw("Guide P to E. Use the arrow keys or buttons.");
    }

    private Action bind(String key, String label, Runnable body) {
        Action action = new AbstractAction(label) {
            @Override
            public void actionPerformed(ActionEvent event) { body.run(); }
        };
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key), key);
        getActionMap().put(key, action);
        return action;
    }

    void step(int dr, int dc) {
        if (game.won()) { draw("Exit reached. Restart to play again."); return; }
        boolean moved = game.move(dr, dc);
        if (moved) hint = null;                      // a successful move clears the old marker
        draw(game.won() ? "Exit reached in " + game.moves() + " moves!" : moved ? "Keep exploring." : "No move.");
    }

    void restart() {
        game.reset();
        hint = null;
        draw("Restarted.");
    }

    void showHint() {
        if (game.won()) { hint = null; draw("Already at the exit."); return; }
        List<Cell> route = game.route();             // from the current position; state is unchanged
        if (route.isEmpty()) {
            hint = null;
            draw("The exit cannot be reached from here.");
            return;
        }
        hint = route.get(1);                         // index 0 is the player, index 1 is the next step
        Direction d = Direction.between(game.player(), hint);
        draw("Hint: go " + d.label + " " + d.arrow + " to (" + hint.row() + "," + hint.col() + ")"
                + "  (" + (route.size() - 1) + " moves to the exit).");
    }

    /** Package-private views for the headless checks. */
    Cell hint() { return hint; }
    String feedback() { return feedback; }

    private void draw(String text) {
        feedback = text;
        Maze maze = game.maze();
        for (int r = 0; r < tiles.length; r++) {
            for (int c = 0; c < tiles[r].length; c++) {
                Cell p = new Cell(r, c);
                JLabel tile = tiles[r][c];
                // Feature: the hint tile shows an arrow and is highlighted, so a
                // first-time player does not overlook it.
                boolean isHint = p.equals(hint) && !p.equals(game.player());
                String arrow = isHint ? Direction.between(game.player(), hint).arrow : "";
                String mark = p.equals(game.player()) ? "P" : isHint ? arrow :
                        p.equals(maze.exit()) ? "E" : p.equals(maze.start()) ? "S" :
                        maze.open(p) ? "" : "#";
                tile.setText(mark);
                tile.setBackground(isHint ? new Color(255, 214, 92)
                        : maze.open(p) ? new Color(225, 240, 234) : Color.DARK_GRAY);
                tile.setFont(tile.getFont().deriveFont(isHint ? Font.BOLD : Font.PLAIN, isHint ? 20f : 12f));
                tile.setForeground(maze.open(p) ? Color.BLACK : Color.WHITE);
            }
        }
        message.setText("Moves " + game.moves() + "   |   " + text);
    }

    public static void main(String[] args) {
        Maze maze = args.length > 0 && args[0].equals("unreachable") ? UNREACHABLE : DEMO;
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Maze Escape | ES234317");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new MazeApp(new GameState(maze, new BfsFinder())));
            frame.pack();
            frame.setLocationByPlatform(true);
            frame.setVisible(true);
        });
    }
}
