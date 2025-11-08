import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Unit warrior = new Warrior();
        Unit ranger = new Ranger();

        Visitor attackVisitor = new AttackVisitor();
        Visitor healVisitor = new HealVisitor();

        System.out.println("Fight started!!!\n==================================================");

        System.out.println("Choose unit (1:Warrior or 2:Ranger): \n");
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        System.out.println("==================================================");
        if(input.equals("1") || input.equals("Warrior") || input.equals("warrior")) {
            System.out.println("Choose action (1:attack or 2:heal): \n");
            String action = scanner.nextLine();
            if(action.equals("1") || action.equals("attack")) {
                warrior.accept(attackVisitor);
            }
            else if(action.equals("2") || action.equals("heal")) {
                warrior.accept(healVisitor);
            }
            else System.out.println("Invalid action!!!");
        }
        else if(input.equals("2") || input.equals("Ranger") || input.equals("ranger")) {
            System.out.println("Choose action (1:attack or 2:heal): \n");
            String action = scanner.nextLine();
            if(action.equals("1") || action.equals("attack")) {
                ranger.accept(attackVisitor);
            }
            else if(action.equals("2") || action.equals("heal")) {
                ranger.accept(healVisitor);
            }
            else System.out.println("Invalid action!!!");
        }
        else System.out.println("Invalid unit!!!");
    }
}
