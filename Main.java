public class Main {
    public static void main(String[] args) {
        Goblin g1 = new Goblin("Zog", 45);
        g1.showInfo();
        g1.monsterSound();

        System.out.println();

        Dragon d1 = new Dragon("Balerion", 250, 120);
        d1.showInfo();
        d1.monsterSound();
        d1.attackFire();
    }
}