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

import java.util.List;

/**
 * Executable checks, runnable without opening a window.
 *
 *   java -cp out maze.Checks              supplied model checks only
 *   java -cp out maze.Checks milestones   every milestone, stops at the first failure
 */
public final class Checks {
    private static int passed = 0;

    static void require(boolean ok, String label) {
        if (!ok) throw new AssertionError(label);
        passed++;
    }

    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "true");
        supplied();
        System.out.println("Supplied model checks passed.");
        if (args.length == 0) return;
        todoA();
        System.out.println("A  Maze.neighbours        passed");
        todoB();
        System.out.println("B  GameState.move         passed");
        todoC();
        System.out.println("C  BfsFinder.path         passed");
        hintRoute();
        System.out.println("   GameState.route        passed");
        hintLifecycle();
        System.out.println("D  Hint lifecycle (UI)    passed");
        feature();
        System.out.println("F  Direction-label hint   passed");
        System.out.println("All " + passed + " checks passed.");
    }

    // ------------------------------------------------------------------ supplied
    static void supplied() {
        Maze m = new Maze("S#E", "...");
        GameState g = new GameState(m, new BfsFinder());
        require(!m.open(new Cell(0, 1)), "wall");
        require(!m.open(new Cell(-1, 0)), "boundary");
        require(m.open(m.exit()), "exit is walkable");
        require(g.moves() == 0 && g.player().equals(m.start()), "initial state");
    }

    // ------------------------------------------------------------------ TODO A
    static void todoA() {
        Maze m = new Maze("S#E", "...");
        require(m.neighbours(m.start()).equals(List.of(new Cell(1, 0))), "A: corner (0,0) has only (1,0)");
        require(m.neighbours(new Cell(1, 1)).equals(List.of(new Cell(1, 0), new Cell(1, 2))),
                "A: corridor (1,1) -> left, right in fixed order");
        require(m.neighbours(new Cell(0, 1)).isEmpty(), "A: wall origin has no neighbours");
        require(m.neighbours(new Cell(-1, 0)).isEmpty(), "A: out-of-bounds origin has no neighbours");

        Maze demo = MazeApp.DEMO;
        require(demo.neighbours(new Cell(0, 2)).equals(List.of(new Cell(1, 2), new Cell(0, 1))),
                "A: DEMO (0,2) order is up, down, left, right");
        require(demo.neighbours(new Cell(4, 3)).equals(List.of(new Cell(3, 3), new Cell(4, 2), new Cell(4, 4))),
                "A: DEMO junction (4,3)");
        // Every legal edge works in both directions.
        for (int r = 0; r < demo.height(); r++) {
            for (int c = 0; c < demo.width(); c++) {
                Cell p = new Cell(r, c);
                for (Cell q : demo.neighbours(p)) {
                    require(demo.neighbours(q).contains(p), "A: edge " + p + "-" + q + " is undirected");
                    require(Math.abs(p.row() - q.row()) + Math.abs(p.col() - q.col()) == 1, "A: orthogonal step");
                }
            }
        }
    }

    // ------------------------------------------------------------------ TODO B
    static void todoB() {
        Maze m = new Maze("S#E", "...");
        GameState g = new GameState(m, new BfsFinder());
        require(!g.move(0, 1) && g.moves() == 0, "B: wall leaves state unchanged");
        require(!g.move(-1, 0) && g.player().equals(m.start()), "B: boundary leaves state unchanged");
        require(g.move(1, 0) && g.moves() == 1 && g.player().equals(new Cell(1, 0)), "B: legal move");

        Maze se = new Maze("SE");
        GameState s = new GameState(se, new BfsFinder());
        require(!s.move(0, -1) && s.moves() == 0, "B: left from start has no effect");
        require(!s.move(1, 1) && s.moves() == 0, "B: diagonal attempt has no effect");
        require(!s.move(0, 2) && s.moves() == 0, "B: two-square jump has no effect");
        require(s.move(0, 1) && s.won() && s.moves() == 1, "B: right wins in one move");
        require(!s.move(0, -1) && s.won() && s.moves() == 1, "B: moves after victory are ignored");
        s.reset();
        require(s.player().equals(se.start()) && s.moves() == 0 && !s.won(), "B: restart restores start and zero moves");
    }

    // ------------------------------------------------------------------ TODO C
    static void todoC() {
        BfsFinder bfs = new BfsFinder();

        Maze detour = new Maze("S#E", "...");
        List<Cell> r1 = bfs.path(detour, detour.start(), detour.exit());
        require(validRoute(detour, r1, detour.start(), detour.exit(), 4), "C: S#E / ... is a four-move detour");
        require(r1.get(1).equals(new Cell(1, 0)), "C: hint from (0,0) points down");
        List<Cell> r2 = bfs.path(detour, new Cell(1, 1), detour.exit());
        require(r2.get(1).equals(new Cell(1, 2)), "C: hint from (1,1) points right");

        Maze loop = new Maze("S.", ".E");
        List<Cell> r3 = bfs.path(loop, loop.start(), loop.exit());
        require(validRoute(loop, r3, loop.start(), loop.exit(), 2), "C: S. / .E two-move route despite the cycle");

        Maze blocked = new Maze("S#E");
        require(bfs.path(blocked, blocked.start(), blocked.exit()).isEmpty(), "C: S#E unreachable -> empty");

        Cell same = new Cell(1, 1);
        require(bfs.path(detour, same, same).equals(List.of(same)), "C: equal endpoints -> singleton, zero moves");

        Maze demo = MazeApp.DEMO;
        List<Cell> r4 = bfs.path(demo, demo.start(), demo.exit());
        require(validRoute(demo, r4, demo.start(), demo.exit(), 11), "C: DEMO shortest route is 11 moves");
        require(bfs.path(demo, demo.start(), demo.exit()).equals(r4), "C: repeated calls give the same route");
    }

    static void hintRoute() {
        Maze m = new Maze("S#E", "...");
        GameState g = new GameState(m, new BfsFinder());
        g.move(1, 0);
        g.move(0, 1);                                     // now at (1,1) after two moves
        List<Cell> route = g.route();
        require(route.get(0).equals(new Cell(1, 1)) && route.get(1).equals(new Cell(1, 2)),
                "route starts at the current position");
        g.route();
        require(g.player().equals(new Cell(1, 1)) && g.moves() == 2, "repeated hints preserve position and count");
        g.move(0, 1);
        g.move(-1, 0);
        require(g.won() && g.route().equals(List.of(m.exit())), "at the exit the route is a singleton");
    }

    // ------------------------------------------------------------------ Hint UI and feature
    static void hintLifecycle() {
        GameState g = new GameState(new Maze("S#E", "..."), new BfsFinder());
        MazeApp app = new MazeApp(g);
        app.showHint();
        require(new Cell(1, 0).equals(app.hint()), "UI: hint marks the next square");
        require(g.moves() == 0, "UI: hint does not spend a move");
        app.step(0, 1);                                   // wall: no move, marker stays
        require(new Cell(1, 0).equals(app.hint()), "UI: a rejected move keeps the marker");
        app.step(1, 0);
        require(app.hint() == null && g.moves() == 1, "UI: a successful move clears the marker");
        app.showHint();
        require(new Cell(1, 1).equals(app.hint()), "UI: new hint is adjacent to the new position");
        app.restart();
        require(app.hint() == null && g.moves() == 0 && g.player().equals(g.maze().start()),
                "UI: restart clears the hint and the count");

        MazeApp blocked = new MazeApp(new GameState(MazeApp.UNREACHABLE, new BfsFinder()));
        blocked.showHint();
        require(blocked.hint() == null && blocked.feedback().contains("cannot be reached"),
                "UI: unreachable exit is reported");
    }

    static void feature() {
        Cell p = new Cell(2, 2);
        require(Direction.between(p, new Cell(1, 2)) == Direction.UP, "F: up");
        require(Direction.between(p, new Cell(3, 2)) == Direction.DOWN, "F: down");
        require(Direction.between(p, new Cell(2, 1)) == Direction.LEFT, "F: left");
        require(Direction.between(p, new Cell(2, 3)) == Direction.RIGHT, "F: right");
        require(Direction.between(p, new Cell(3, 3)) == null, "F: diagonal is not a direction");

        MazeApp app = new MazeApp(new GameState(new Maze("S#E", "..."), new BfsFinder()));
        app.showHint();
        require(app.feedback().contains("Down"), "F: hint message names the direction (Down)");
        require(app.feedback().contains("4 moves"), "F: hint message shows the remaining moves");
    }

    // ------------------------------------------------------------------ helper
    /** Endpoints, every consecutive step is a legal edge, and the expected number of moves. */
    static boolean validRoute(Maze m, List<Cell> route, Cell from, Cell to, int moves) {
        if (route.size() != moves + 1) return false;
        if (!route.get(0).equals(from) || !route.get(route.size() - 1).equals(to)) return false;
        for (int i = 1; i < route.size(); i++) {
            if (!m.neighbours(route.get(i - 1)).contains(route.get(i))) return false;
        }
        return true;
    }
}
