package com.codesmells.demo.side_effects;

public class SideEffectsSmell {

    static class Player {
        int gold;
        int health;

        void setGold(int amount) {
            this.gold = amount;

            // ❌ unexpected side effects
            triggerAnimation();
            resetDailyBonus();
        }

        void setHealth(int value) {
            this.health = value;

            // ❌ unrelated side effect
            logToAnalytics();
        }

        private void triggerAnimation() {
            System.out.println("Playing animation...");
        }

        private void resetDailyBonus() {
            System.out.println("Resetting daily bonus timer...");
        }

        private void logToAnalytics() {
            System.out.println("Logging health change...");
        }
    }

    public static void main(String[] args) {
        Player p = new Player();

        p.setGold(0);     // looks simple...
        p.setHealth(100); // ...but does multiple hidden things
    }
}
