package com.vye78.vyemod;

import java.util.ArrayDeque;
import java.util.Deque;

public class CpsHandler {
    private static final Deque<Long> leftClicks = new ArrayDeque<>();
    private static final Deque<Long> rightClicks = new ArrayDeque<>();
    private static boolean lastAttack = false, lastUse = false;

    public static void onTick(boolean attack, boolean use) {
        long now = System.currentTimeMillis();
        if (attack && !lastAttack) leftClicks.add(now);
        if (use && !lastUse) rightClicks.add(now);
        lastAttack = attack;
        lastUse = use;
        while (!leftClicks.isEmpty() && now - leftClicks.peekFirst() > 1000) leftClicks.pollFirst();
        while (!rightClicks.isEmpty() && now - rightClicks.peekFirst() > 1000) rightClicks.pollFirst();
    }

    public static int getLeftCps() { return leftClicks.size(); }
    public static int getRightCps() { return rightClicks.size(); }
}
