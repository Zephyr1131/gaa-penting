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

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Breadth-first search on the maze graph.
 * Every move costs one step, so the first time BFS removes the target from the
 * FIFO queue it has found a route with the minimum number of moves.
 */
public final class BfsFinder implements PathFinder {
    @Override
    public List<Cell> path(Maze maze, Cell from, Cell to) {
        if (!maze.open(from) || !maze.open(to)) return List.of();
        if (from.equals(to)) return List.of(from);

        // All search state is local, so repeated calls never share data.
        Deque<Cell> frontier = new ArrayDeque<>();
        Map<Cell, Cell> parent = new HashMap<>();   // key present = discovered

        frontier.add(from);
        parent.put(from, from);                     // start marks itself, a cycle cannot rediscover it

        while (!frontier.isEmpty()) {
            Cell current = frontier.poll();
            if (current.equals(to)) return reconstruct(parent, from, to);
            for (Cell next : maze.neighbours(current)) {
                if (!parent.containsKey(next)) {
                    parent.put(next, current);      // mark on discovery, never overwrite
                    frontier.add(next);
                }
            }
        }
        return List.of();                           // queue exhausted: unreachable
    }

    /** Follow parent links from the target back to the start, then reverse into walking order. */
    private static List<Cell> reconstruct(Map<Cell, Cell> parent, Cell from, Cell to) {
        List<Cell> route = new ArrayList<>();
        for (Cell c = to; !c.equals(from); c = parent.get(c)) {
            route.add(c);
        }
        route.add(from);
        Collections.reverse(route);
        return List.copyOf(route);
    }
}
