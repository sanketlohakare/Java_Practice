
class GameLevel {

    public static void main(String[] args) {

        int points = 0;
        int level = 1;

        while (points < 500) {

            points = points + 10;
            level++;
        }

        System.out.println("Levels Completed: " + (level - 1));
        System.out.println("Total Points: " + points);
    }
}
