public class AttackVisitor implements Visitor {

    @Override
    public void visitWarrior(Warrior warrior) {
        System.out.println("Warrior attack enemy!!!");
    }

    @Override
    public void visitRanger(Ranger ranger) {
        System.out.println("Ranger attack enemy!!!");
    }
}
