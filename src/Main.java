import java.util.Scanner;

public class Main {

    public static void main() {
        Scanner scan = new Scanner(System.in);
        Menu menu = new Menu();
        int opc;
            menu.menuInicial();
        do{
            opc = scan.nextInt();
            switch(opc){
                case 0:
                    break;
                case 1:
                    menu.pizzaSubMenu();
                    break;
                case 2:
                    menu.omeleteSubMenu();
                    break;
                case 3:
                    menu.hamburguerSubMenu();
                    break;
            }
        } while(true);

    }
}
