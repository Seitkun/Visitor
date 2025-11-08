public class HealVisitor implements Visitor {

    @Override
    public void visitWarrior(Warrior warrior) {
        System.out.println("Warrior use heal potion!!!");
    }

    @Override
    public void visitRanger(Ranger ranger) {
        System.out.println("Ranger use heal potion!!!");
    }
}
