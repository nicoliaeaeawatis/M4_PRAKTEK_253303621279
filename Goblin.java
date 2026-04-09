public class Goblin extends Monster {

    public Goblin(String name, int baseHp) {
        super(name, baseHp);
    }

    @Override
    public void monsterSound() {
        System.out.println(name + ": kikikik... aku datang diam-diam!");
    }
}