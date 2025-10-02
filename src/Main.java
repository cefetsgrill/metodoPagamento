void main() {
    // Scanner utilizado para entrada do usuário.
    Scanner scan = new Scanner(System.in);

    // Objeto da classe menu para chamar os menus.
    Menu menu = new Menu();

    // Variável opção para o usuário escolher.
    int opcaoPrincipal = -1;

    // Loop para printar os menus até o usuário desejar sair do cardápio.
    while (opcaoPrincipal != 0) {
        // Chamada do menu para o cardápio.
        menu.menuInicial();

        // Opção que o usuário irá entrar com.
        IO.print("Escolha sua opção principal: ");
        opcaoPrincipal = scan.nextInt();

        // Condicional para a navegação entre menus.
        switch (opcaoPrincipal) {
            case 0:
                IO.println("Obrigado pelos pedidos, volte sempre.");
                break;
            case 1:
                processarPedidoPizza(scan, menu);
                break;
            case 2:
                processarPedidoOmeletes(scan, menu);
                break;
            case 3:
                processarPedidoHamburguer(scan, menu);
                break;
            default:
                IO.println("Opção Inválida.");
                break;
        }
    }

}

// Funcionalidades para aprimorar a modularização, separando todos os switchs para evitar o main de ficar gigantesco.
public static void processarPedidoPizza(Scanner scan, Menu menu) {
    menu.pizzaSubMenu();
    int opcaoSubMenu = scan.nextInt();
    switch (opcaoSubMenu) {
        case 0:
            IO.println(">>>> Voltando ao menu principal.......");
            break;
        case 1:
            IO.println(">>>>>>>>>>>> Pizza de calabresa adicionada ao carrinho.");
            break;
        case 2:
            IO.println(">>>>>>>>>>>> Pizza de portuguesa adicionada ao carrinho.");
            break;
        case 3:
            IO.println(">>>>>>>>>>>> Pizza Havaina adicionada ao carrinho.");
            break;
        default:
            IO.println(">>>>>>>>>>>> Sabor de pizza inválido!");
            break;
    }
}

public static void processarPedidoOmeletes(Scanner scan, Menu menu) {
    menu.omeleteSubMenu();
    int opcaoSubMenu = scan.nextInt();
    switch (opcaoSubMenu) {
        case 0:
            IO.println(">>>> Voltando ao menu principal.......");
            break;
        case 1:
            IO.println(">>>>>>>> Omelete de presunto adicionado ao carrinho. ");
            break;
        case 2:
            IO.println(">>>>>>>> Omelete de queijo adicionado ao carrinho. ");
            break;
        case 3:
            IO.println(">>>>>>>> Omelete de presunto e queijo adicionado ao carrinho. ");
            break;
        default:
            IO.println(">>>>>>>>> Sabor de omelete inválido!");
            break;
    }
}

public static void processarPedidoHamburguer(Scanner scan, Menu menu) {
    menu.hamburguerSubMenu();
    int opcaoSubMenu = scan.nextInt();
    switch (opcaoSubMenu) {
        case 0:
            IO.println(">>>> Voltando ao menu principal.......");
            break;
        case 1:
            IO.println(">>>>>>>> X-Bacon adicionado ao carrinho. ");
            break;
        case 2:
            IO.println(">>>>>>>> X-Tudo adicionado ao carrinho. ");
            break;
        case 3:
            IO.println(">>>>>>>> X-Egg adicionado ao carrinho. ");
            break;
        default:
            IO.println(">>>>>>>>> Hamburguer inválido!");
            break;
    }
}
