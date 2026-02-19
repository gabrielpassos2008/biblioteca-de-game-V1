package PlayPod;

import java.util.Scanner;

public class SistemaBiblioteca2 {
    static biblioteca biblio;
    static usuario usr;
    private static boolean pararloop;
    private static String strread, strread2, strread4, strread5, strread6, confirmacao;
    private static int strread3;
    private static String nomeJogo, descricaoJogo;
    private static int idCategoria;
    private static Scanner read = new Scanner(System.in);

    public static void main(String[] args) throws InterruptedException {
        biblio = new biblioteca();
        SistemaBiblioteca2 biblio2 = new SistemaBiblioteca2();
        String email;
        String senha;
        pararloop = false;
        // CONTA PARA ENTRAR miguel@gmail.com SENHA: 1234567

        // Usuários previamente cadastrados:
        biblio.cadastrarUsuario("Miguel Braga", "Braga01", 2007, "51989079430", "miguel@gmail.com", "1234567"); // ADM
        biblio.cadastrarUsuario("gabriel passos", "gabrielpassos", 2008, "51989079431", "@gmail.com", "1234567");
        biblio.cadastrarUsuario("Julio friski", "Julio", 2008, "51909077431", "julio@gmail.com", "1234567");
        biblio.setAdmin("miguel@gmail.com", true);
        // Jogos previamente cadastrados
        biblio.cadastrarjogo("Call of duty", "Jogo de tiro em 3 pessoa", 1);
        biblio.cadastrarjogo("free fire", "jogo de tiro altamente dificil", 1);
        biblio.cadastrarjogo("Granny", "jogo da veia maldita", 2);
        biblio.cadastrarjogo("Outlast", "jogo de terror altamente dificil", 2);
        biblio.cadastrarjogo("Minecraft", "jogo de aventura altamente dificil", 3);
        biblio.cadastrarjogo("Skyrim ", "jogo de Rpg altamente dificil", 4);
        biblio.cadastrarjogo("Valorant", "jogo de fps altamente dificil", 5);

        // Categorias previamente cadastradas
        biblio.cadastrarcategoria(1, "Ação");
        biblio.cadastrarcategoria(2, "Terror");
        biblio.cadastrarcategoria(3, "Aventura");
        biblio.cadastrarcategoria(4, "Rpg");
        biblio.cadastrarcategoria(5, "Fps");

        // Loop Principal: Possivel view
        System.out.println("PlayPod - Entrada\n");
        System.out.println("Informe o email para login: ");
        email = read.next();
        System.out.println("Senha: ");
        senha = read.next();

        biblio2.MenuAdmin(biblio.TesteAdm(email, senha), biblio.NomeUsu(email));
    }

    public void MenuAdmin(int status, String nomeusuario) throws InterruptedException {
        if (status == 1) {
            while (!pararloop) {
                System.out.println("PlayPod  -  Menu Administrativo");
                System.out.println("Olá, " + nomeusuario

                        + "\n\nListagens:"
                        + "\n1 - Jogos por categoria"
                        + "\n2 - Categorias"
                        + "\n3 - Jogos"
                        + "\n4 - Usuarios"//
                        + "\n5 - Usuarios Banidos"//
                        + "\n\nCadastros:"
                        + "\n6 - Cadastrar Jogos "
                        + "\n7 - Cadastrar Usuarios"
                        + "\n\nRemover"
                        + "\n8 - Jogos"
                        + "\n\nFunções Basicas:"
                        + "\nE - Encerrar programa"
                        + "\nT - Trocar de Usuario"
                        + "\nB - Banir Usuario"
                        + "\nX - Remover Ban"
                        + "\nD - Conceder acesso administrativo"
                        + "\nR - Remover acesso administrativo");
                strread = read.nextLine();
                pularlinhas(100);
                switch (strread) {
                    case "T":
                    case "t":
                        String email, senha;
                        System.out.println("Informe o email para login: \n");
                        email = read.nextLine();
                        pularlinhas(100);
                        System.out.println("PlayPod  -  Entrada\n");
                        System.out.println("Senha: \n");
                        senha = read.nextLine();
                        pularlinhas(30);
                        if (biblio.logarUsuario(email, senha)) {
                            MenuAdmin(biblio.TesteAdm(email, senha), biblio.NomeUsu(email));
                        } else {
                            System.out.println("O usuário não existe ou está banido");
                        }
                        break;

                    case "E":
                    case "e":
                        pararloop = true;
                        break;
                    case "D":
                    case "d":
                        System.out.println("\nDigite o email do usuário que irá receber acesso de administrador:\n");
                        strread5 = read.nextLine();
                        if (biblio.setAdmin(strread5, true)) {
                            System.out.println("Adicionado com sucesso.\n");
                        } else {
                            System.out.println("Usuario não encontrado.\n");
                        }

                        break;
                    case "R":
                    case "r":
                        System.out.println("\nInforme o email do usuario a ser removido");
                        strread5 = read.nextLine();
                        if (!biblio.removerAdmin(strread5)) {
                            System.out.println("Removido com sucesso.\n");
                        } else {
                            System.out.println("Usuario não encontrado.\n");
                        }
                        break;
                    case "1":
                        System.out.println("PlayPod - Listando jogos por categoria");
                        biblio.listarjogosPorCategoria();
                        break;
                    case "2":
                        System.out.println("PlayPod - Listando categoria");
                        biblio.listarcategoria();
                        break;
                    case "3":
                        System.out.println("PlayPod - Listando jogos");
                        biblio.listarjogos();
                        break;
                    case "4":
                        System.out.println("PlayPod - Listando Usuarios");
                        biblio.listarUsuarios();
                        break;
                    case "6":
                        System.out.println("PlayPod - Cadastro");
                        cadastro_de_jogos(1);
                        break;
                    case "7":
                        System.out.println("PlayPod - Cadastro");
                        cadastrar(1);
                        break;
                    case "8":
                        System.out.println("PlayPod - Remover");
                        biblio.removerjogo();
                        break;
                    case "B":
                    case "b":
                        System.out.println("PlayPod - Banir");
                        biblio.baniruser();
                        break;
                    case "X":
                    case "x":
                        System.out.println("PlayPod - Desbanir");
                        biblio.unban();
                        break;
                    case "5":
                        System.out.println("PlayPod - Listando Banidos");
                        biblio.listarBanidos();
                        break;

                }
                System.out.println("\nPressione enter para entrar no menu.");
                read.nextLine();
                pularlinhas(30);
            }
        } else if (status == 2) {
            // menu usuario normal
            while (!pararloop) {
                pularlinhas(30);
                System.out.println("PlayPod  -  Menu");
                System.out.println("Olá, " + nomeusuario
                        + "\n\nListagens:"
                        + "\n1 - Jogos por categoria"
                        + "\n2 - Categorias"
                        + "\n3 - Jogos"
                        + "\n\nFunções Basicas:"
                        + "\nE - Encerrar programa"
                        + "\nT - Trocar de Usuario");
                strread = read.nextLine();
                pularlinhas(100);
                switch (strread) {
                    case "T":
                    case "t":
                        System.out.println("Informe o email para login: \n");
                        strread5 = read.nextLine();
                        pularlinhas(100);
                        System.out.println("PlayPod  -  Entrada\n");
                        System.out.println("Senha: \n");
                        strread6 = read.nextLine();
                        if (biblio.usuarioExiste(strread5)) {
                            biblio.logarUsuario(strread5, strread6);
                            pularlinhas(30);
                            MenuAdmin(biblio.TesteAdm(strread5, strread6), biblio.NomeUsu(strread5));
                            ;

                        }

                        pularlinhas(100);
                        System.out.println("PlayPod  -  Entrada\n");
                        System.out.println("Senha e/ou Usuario incorreto! Tente novamente.\n");
                        break;
                    case "E":
                    case "e":
                        pararloop = true;
                        break;
                    case "1":
                        System.out.println("PlayPod - Listando jogos por categoria");
                        biblio.listarjogosPorCategoria();
                        break;
                    case "2":
                        biblio.listarcategoria();
                        break;
                    case "3":
                        System.out.println("PlayPod - Listando jogos");
                        biblio.listarjogos();
                        break;
                }
                System.out.println("\nPressione enter para entrar no menu.");
                read.nextLine();
                pularlinhas(30);
            }
        }
    }

    // Metodo para cadastrar jogos - possivel controller
    private static void cadastro_de_jogos(int opcao) throws InterruptedException {
        pularlinhas(100);
        boolean concluido = false;
        System.out.println("Digite as informações solicitadas para cadastrar o jogo:");
        switch (opcao) {
            case 1:
                while (!concluido) {
                    System.out.println("\nNome do jogo: (5+ caracteres)");
                    nomeJogo = read.nextLine();
                    System.out.println("\nDescrição do jogo: (10+ caracteres)");
                    descricaoJogo = read.nextLine();
                    System.out.println("\nCódigo da categoria: ");
                    idCategoria = read.nextInt();
                    read.nextLine();
                    if (nomeJogo.length() < 5) {
                        pularlinhas(10);
                        System.out.println("\nNome do jogo deve possuir mais que 4 caracteres\n");
                    } else if (descricaoJogo.length() < 10) {
                        pularlinhas(10);
                        System.out.println("\nA descrição deve possuir mais que 9 caracteres\n");
                    } else if (!biblio.existeCategoria(idCategoria)) {
                        pularlinhas(10);
                        System.out.println("\nDeve informar um código de categoria existente\n");
                    } else {
                        // Solicita a confirmação do usuário
                        System.out.println(
                                "\nConfira os dados acima!\nCaso esteja incorreto, digite 0 para tentar novamente!");
                        confirmacao = read.nextLine();
                        biblio.Loading();
                        if (!confirmacao.equals("0")) {
                            // Chama o método para cadastrar o jogo no sistema
                            biblio.cadastrarjogo(nomeJogo, descricaoJogo, idCategoria);
                            concluido = true;
                        } else {
                            // Se o usuário deseja tentar novamente
                            pularlinhas(100);
                            System.out.println("Reiniciando o cadastro...");
                        }
                    }
                }
                break;
        }
    }

    // metodo para cadastrar usuários - possivel controller
    private static void cadastrar(int opcao) {
        pularlinhas(100);
        boolean concluido = false;
        System.out.println("Digite as informações solicitadas para cadastrar o item:");
        switch (opcao) {
            case 1:
                while (!concluido) {
                    System.out.println("\nNome completo do usuário: (10+ caracteres)");
                    strread = read.nextLine();
                    System.out.println("\nNome de usuário: (10+ caracteres)");
                    strread2 = read.nextLine();
                    System.out.println("\nAno de nascimento: ");
                    strread3 = read.nextInt();
                    read.nextLine(); // Consumir o '\n' que fica no buffer após o nextInt()
                    System.out.println("\nNúmero de telefone: (11+ caracteres)");
                    strread4 = read.nextLine();
                    System.out.println("\nE-mail: (10+ caracteres)");
                    strread5 = read.nextLine();
                    System.out.println("\nSenha: (6+ caracteres)");
                    strread6 = read.nextLine();

                    if (strread.length() <= 10) {
                        pularlinhas(50);
                        System.out.println("\nO Nome completo deve ter mais de 10 caracteres.\n");
                    } else if (strread2.length() < 10) {
                        pularlinhas(50);
                        System.out.println("\nO Nome de usuário deve ter mais de 10 caracteres.\n");
                    } else if (strread4.length() != 11) { // Validando 11 caracteres para o telefone
                        pularlinhas(50);
                        System.out.println("\nO Número de telefone deve ter 11 caracteres.\n");
                    } else if (strread5.length() < 10) {
                        pularlinhas(50);
                        System.out.println("\nO E-mail deve ter mais de 10 caracteres.\n");
                    } else if (strread6.length() < 6) { // A senha deve ter no mínimo 6 caracteres
                        pularlinhas(50);
                        System.out.println("\nA Senha deve ter mais de 6 caracteres.\n");
                    } else {
                        // Solicitar confirmação
                        System.out.println(
                                "\nConfira os dados acima!\nCaso esteja incorreto, digite 0 para tentar novamente!");
                        confirmacao = read.nextLine();
                        if (!confirmacao.equals("0")) {
                            // Tente cadastrar o usuário
                            biblio.cadastrarUsuario(strread, strread2, strread3, strread4, strread5, strread6);
                            concluido = true; // Cadastro bem-sucedido, sai do loop
                        } else {
                            // Caso o usuário queira tentar novamente
                            pularlinhas(10);
                            System.out.println("\nReiniciando o cadastro...\n");
                        }
                    }
                }
                break;
        }
    }

    // metodo para pular linhas - possivel controller
    private static void pularlinhas(int linhas) {
        for (int x = 0; x < linhas; x++) {
            System.out.println(" ");
        }
    }
}