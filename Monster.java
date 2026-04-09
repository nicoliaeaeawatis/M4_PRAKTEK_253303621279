public class Monster {
    protected String name;
    protected int baseHp;

    public Monster(String name, int baseHp) {
        this.name = name;
        this.baseHp = baseHp;
    }

    public void showInfo() {
        System.out.println("Nama: " + name);
        System.out.println("HP: " + baseHp);
    }

    public void monsterSound() {
        System.out.println("Grooaarrr! Monster mendekat!");
    }
}
