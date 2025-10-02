    void main() {
    // Scanner utilizado para entrada do usuário.
    Scanner scan = new Scanner(System.in);
    // Objeto da classe carrinho para armazenar os produtos.
    Carrinho carrinho = new Carrinho();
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
                processarPedidoPizza(scan, menu, carrinho);
                break;
            case 2:
                processarPedidoOmeletes(scan, menu, carrinho);
                break;
            case 3:
                processarPedidoHamburguer(scan, menu,carrinho);
                break;
            case 4:
                carrinho.mostrarCarrinho();
                break;
            case 5:
                processarCompra(scan, menu,carrinho);
                break;
            default:
                IO.println("Opção Inválida.");
                break;
        }
    }

}

// Funcionalidades para aprimorar a modularização, separando todos os switchs para evitar o main de ficar gigantesco.
public static void processarPedidoPizza(Scanner scan, Menu menu, Carrinho carrinho) {
    menu.pizzaSubMenu();
    IO.print("Digite sua opção: ");
    int opcaoSubMenu = scan.nextInt();
    int quantidade = 0;
    switch (opcaoSubMenu) {
        case 0:
            IO.println(">>>> Voltando ao menu principal.......");
            break;
        case 1:
            IO.println("Qual quantidade você deseja? ");
            quantidade = scan.nextInt();
            Produto pizzaCalabresa = new Produto("Pizza de Calabresa",101,62.99, quantidade);
            carrinho.adicionarProduto(pizzaCalabresa);
            IO.println(">>>>>>>>>>>> Pizza de calabresa adicionada ao carrinho.");
            break;
        case 2:
            IO.println("Qual quantidade você deseja? ");
            quantidade = scan.nextInt();
            Produto pizzaPortuguesa = new Produto("Pizza Portuguesa",102,67.99,quantidade);
            carrinho.adicionarProduto(pizzaPortuguesa);
            IO.println(">>>>>>>>>>>> Pizza de portuguesa adicionada ao carrinho.");
            break;
        case 3:
            IO.println("Qual quantidade você deseja? ");
            quantidade = scan.nextInt();
            Produto pizzaHavaina = new Produto("Pizza Havaiana",103,69.99,quantidade);
            carrinho.adicionarProduto(pizzaHavaina);
            IO.println(">>>>>>>>>>>> Pizza Havaina adicionada ao carrinho.");
            break;
        default:
            IO.println(">>>>>>>>>>>> Sabor de pizza inválido!");
            break;
    }
}

public static void processarPedidoOmeletes(Scanner scan, Menu menu, Carrinho carrinho) {
    menu.omeleteSubMenu();
    IO.print("Digite sua opção: ");
    int opcaoSubMenu = scan.nextInt();
    int quantidade = 0;
    switch (opcaoSubMenu) {
        case 0:
            IO.println(">>>> Voltando ao menu principal.......");
            break;
        case 1:
            IO.println("Qual quantidade você deseja? ");
            quantidade = scan.nextInt();
            Produto omeletePresunto = new Produto("Omelete de Presunto",201,16.99, quantidade);
            carrinho.adicionarProduto(omeletePresunto);
            IO.println(">>>>>>>> Omelete de presunto adicionado ao carrinho. ");
            break;
        case 2:
            IO.println("Qual quantidade você deseja? ");
            quantidade = scan.nextInt();
            Produto omeleteQueijo = new Produto("Omelete de Queijo",202,17.99, quantidade);
            carrinho.adicionarProduto(omeleteQueijo);
            IO.println(">>>>>>>> Omelete de queijo adicionado ao carrinho. ");
            break;
        case 3:
            IO.println("Qual quantidade você deseja? ");
            quantidade = scan.nextInt();
            Produto omeletePresuntoQueijo = new Produto("Omelete de Presunto e Queijo",203,19.00, quantidade);
            carrinho.adicionarProduto(omeletePresuntoQueijo);
            IO.println(">>>>>>>> Omelete de presunto e queijo adicionado ao carrinho. ");
            break;
        default:
            IO.println(">>>>>>>>> Sabor de omelete inválido!");
            break;
    }
}

public static void processarPedidoHamburguer(Scanner scan, Menu menu, Carrinho carrinho) {
    menu.hamburguerSubMenu();
    IO.print("Digite sua opção: ");
    int opcaoSubMenu = scan.nextInt();
    int quantidade = 0;
    switch (opcaoSubMenu) {
        case 0:
            IO.println(">>>> Voltando ao menu principal.......");
            break;
        case 1:
            IO.println("Qual quantidade você deseja? ");
            quantidade = scan.nextInt();
            Produto xBacon = new Produto("X-Bacon",301,32.99, quantidade);
            carrinho.adicionarProduto(xBacon);
            IO.println(">>>>>>>> X-Bacon adicionado ao carrinho. ");
            break;
        case 2:
            IO.println("Qual quantidade você deseja? ");
            quantidade = scan.nextInt();
            Produto xTudo = new Produto("X-Tudo",302,42.99, quantidade);
            carrinho.adicionarProduto(xTudo);
            IO.println(">>>>>>>> X-Tudo adicionado ao carrinho. ");
            break;
        case 3:
            IO.println("Qual quantidade você deseja? ");
            quantidade = scan.nextInt();
            Produto xEgg = new Produto("X-Egg",303,30.99, quantidade);
            carrinho.adicionarProduto(xEgg);
            IO.println(">>>>>>>> X-Egg adicionado ao carrinho. ");
            break;
        default:
            IO.println(">>>>>>>>> Hamburguer inválido!");
            break;
    }
}

public static void processarCompra(Scanner scan,Menu menu, Carrinho carrinho) {
    menu.finalizarCompraSubMenu();
    IO.print("Digite sua opção: ");
    int opcaoSubMenu = scan.nextInt();
    // Criação do obbjeto metodoPagamento para definição da forma de pagar.
    Pix pix = new Pix();
    Cartao cartao = new Cartao();

    switch (opcaoSubMenu) {
        case 1:
            pix.processarPagamento(carrinho.calcularPrecototal());
            carrinho.limparCarrinho();
            break;
        case 2:
            int teste = 0, parcelas=0;

            while(teste==0)
            {
                IO.println("Quantas parcelas? (1 a 12, taxa de 5%)");
                parcelas = scan.nextInt();

                if(parcelas >=1 && parcelas <=12)
                    teste = 1;
                else
                    IO.println("Quantidade de parcelas inválidas!");
            }

            cartao.processarPagamentoCartao(carrinho.calcularPrecototal(), 1.05, parcelas);
            break;
        default:
            IO.println("Opção inválida.");
            break;
    }

}