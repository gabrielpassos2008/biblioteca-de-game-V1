package PlayPod;
import java.util.ArrayList;
import java.util.Scanner;
public class biblioteca implements interfaceBiblioteca{
    usuario usu = new usuario();
    Scanner sc = new Scanner(System.in); 
    ArrayList<usuario> user = new ArrayList<usuario>();
    ArrayList<jogo> jogos = new ArrayList<jogo>();
    ArrayList<categoria> categoria = new ArrayList<categoria>();
    ArrayList<usuario> ban = new ArrayList<usuario>();

    usuario logado = new usuario() ;

    //Login - Verifica se o usuário é adm ou não
    public int TesteAdm(String email, String senha){
        //1 O usuário é adm, 2 é um usuário normal
        int status = 0;
        
       //Teste para saber se o usuário existe
       if(usuarioExiste(email)){
           status = 2;
       //Teste para ver se o usuário é adm 
       for (int i = 0; i < user.size(); i++) {
            if (email.equals(user.get(i).getEmail()) && (senha.equals(user.get(i).getSenha())) && (isAdminlogado(email))) {
                status = 1;
                }
            }
        }else{
           System.out.println("Não foi encontrado usuário para este email"); 
        }   
        return status;
    }
    
    //Retorna o nome do usuário
    public String NomeUsu(String email){
        String nomeUsu = "a "; 
        
        for(int i = 0; i < user.size(); i++) {
            if(email.equals(user.get(i).getEmail())){
                nomeUsu = (user.get(i).getNome());
            }
        }
        return nomeUsu;      
    }
    
    //metodo para cadastrar categoria
    public void cadastrarcategoria(int idCategoria,String Categoria){
       categoria games = new categoria(); 
       games.setIdCategoria(idCategoria);
       games.setCategoria(Categoria);
       categoria.add(games);
    }
    //Testa se a categoria existe
    public boolean existeCategoria(int idCategoria){
        boolean confirm = false;
        for (int i = 0; i < categoria.size(); i++) {
            if (idCategoria == categoria.get(i).getIdCategoria()) {
                confirm = true;
                break;
            }
        }
        return confirm;
    }
    //Metodo para remover um jogo
    public boolean removerjogo(){
        boolean confirm = false;
        String nomeJogo;
        System.out.println("\nInforme o nome do jogo");
        nomeJogo = sc.nextLine();
        for (int i = 0; i < jogos.size(); i++) {
             if (nomeJogo.equals(jogos.get(i).getnomeJogo())) {
                jogos.remove(i);
                confirm = true;
                break;
            }
        }
        return confirm;
    }
    public boolean removerAdmin(String email){
        boolean confirm = true;     
//        email = sc.nextLine();
        for (int i = 0; i < user.size(); i++) {
             if (email.equals(user.get(i).getEmail())) {
                 confirm = false;
                 setAdmin(email, confirm);
                break;          
            }
        }
        return confirm;
    }
    //Metodo para banir um usuário
    public boolean baniruser(){
        boolean confirm = false;
        String nomeUser;
        System.out.println("\nInforme o nome do usuário que deseja banir");
        nomeUser = sc.nextLine();
        for (int i = 0; i < user.size(); i++) {
             if (nomeUser.equals(user.get(i).getNomeUsuario())) {
                ban.add(user.get(i));
                user.remove(i);
                confirm = true;
                break;
            }
        }
    return confirm;
    }
    public boolean unban(){
        boolean confirm = false;
        String nomeUser;
        System.out.println("\nInforme o nome do usuário que deseja desbanir");
        nomeUser = sc.nextLine();
        for (int i = 0; i < ban.size(); i++) {
             if (nomeUser.equals(ban.get(i).getNomeUsuario())) {
                user.add(ban.get(i));
                ban.remove(i);
                confirm = true;
                break;
            }
        }
    return confirm;
    }
    //Lista os jogos de uma determinada categoria
    public void listarjogosPorCategoria(){
        int codigo;
        int count=0;
        System.out.println("informe o codigo da categoria:");
        codigo = sc.nextInt();
        for (int i = 0; i < jogos.size(); i++) {
            if (codigo == jogos.get(i).getIdCategoria()) {
                count++;
                System.out.println("\nNome: " + jogos.get(i).getnomeJogo()
                                + "\ndescriçao: " + jogos.get(i).getDescricaoJogo()
                                + "\ncodigo da categoria: " + jogos.get(i).getIdCategoria());
           }    
        }
        if (count == 0) {
            System.out.println("Não há nenhum jogo na cetegoria informada");
        }else{
            System.out.println("\nvalores de jogos por categoria: " +count);
        }
    }
    //Metodo para cadastrar jogos
    public void cadastrarjogo(String nomeJogo,String descricaoJogo,int idCategoria){
        jogo games = new jogo();
        if(!jogoExiste(nomeJogo)){
            games.setnomeJogo(nomeJogo);
            games.setDescricaojogo(descricaoJogo);
            games.setIdCategoria(idCategoria);
            jogos.add(games);
        }else{
            System.out.println("Jogo já existente!");
            
        }
    }
    //Metodo para cadastrar usuários
    public void cadastrarUsuario(String nome,String nomeUsuario, int data_Nascimento,String telefone, String email,String senha){
        if(!usuarioExiste(nomeUsuario)){ 
            for (int i = 0; i < user.size(); i++) {
                if(email.equals(user.get(i).getEmail() )){
                    System.out.println("Erro");   
               }
            }
        usuario userr = new usuario();
            userr.setNome(nome);
            userr.setNomeUsuario(nomeUsuario);
            userr.setData_Nascimento(data_Nascimento);
            userr.setTelefone(telefone);
            userr.setEmail(email);
            userr.setSenha(senha);
            user.add(userr);
        }
    }
    //Metodo para logar usuários
    public boolean logarUsuario(String email, String senha) {
        boolean confirm = false;
        for (int i = 0; i < user.size(); i++) {
            if (email.equals(user.get(i).getEmail()) && (senha.equals(user.get(i).getSenha()))) {
                confirm = true;
                logado = user.get(i);
                break;
            }
            
        }
        return confirm;
    }
    //Metodo para testar se o usuário já existe
    public boolean usuarioExiste(String email){
        boolean confirm = false;
        for (int i = 0; i < user.size(); i++) {
            if (email.equals(user.get(i).getEmail())) {
                confirm = true;
                break;
            }
        }
        return confirm;
    }
    //Metodo para testar se o jogo já existe
    public boolean jogoExiste(String nome_jogo){
        boolean confirm = false;
        for (int i = 0; i < jogos.size(); i++) {
            if (nome_jogo.equals(jogos.get(i).getnomeJogo())) {
                System.out.println("posiçao array " +  i );
                confirm = true;
                break;
            }
        }
        return confirm;
    }
    //Metodo para setar um usuário em admin
    public boolean setAdmin(String email,boolean status) {
        boolean comfirm = false;
        for (int i = 0; i < user.size(); i++) {
            if (email.equals(user.get(i).getEmail())) {
                user.get(i).setAdmin(status);
                comfirm = true;    
            }
        }
        return comfirm;
    }
    //Testa se o usuário é admin 
    public boolean isAdminlogado(String email){
        boolean confirm = false;
        for (int i = 0; i < user.size(); i++) {
            if (email.equals(user.get(i).getEmail()) && user.get(i).isAdmin()) {
                confirm = true;
                break;
            }
        }
        return confirm;
    }
    //Lista os usuários
    public void listarUsuarios(){
        for (int i = 0; i < user.size(); i++) {
            System.out.println("\nNome: " + user.get(i).getNome()
                    + "\nUsuario: " + user.get(i).getNomeUsuario()
                    + "\nEmail: " + user.get(i).getEmail());
            
        }
    } 
    public void listarBanidos(){
        for (int i = 0; i < ban.size(); i++) {
            System.out.println("\nNome: " + ban.get(i).getNome()
                    + "\nUsuario: " + ban.get(i).getNomeUsuario()
                    + "\nEmail: " + ban.get(i).getEmail());
            
        }
    } 
    //Lista os jogos
    public void listarjogos(){
        for (int i = 0; i < jogos.size(); i++) {
            System.out.println("\nNome: " + jogos.get(i).getnomeJogo()
                                + "\ndescriçao: " + jogos.get(i).getDescricaoJogo()
                                + "\ncodigo da categoria: " + jogos.get(i).getIdCategoria());
        }
    }
    //lista as categorias
    public void listarcategoria(){
        System.out.println("PlayPod - Listando categorias");
        for (int i = 0; i < categoria.size(); i++) {
            System.out.println("\ncodigo: " + categoria.get(i).getIdCategoria()
                    + "\nnome: " + categoria.get(i).getCategoria());
        }
    }
    //Exibe uma telinha de carregamento
    public void Loading()throws InterruptedException{
        pularlinhas(100);
        System.out.println("Loading…");
        System.out.println("█▒▒▒▒▒▒▒▒▒\n" +
                            "10%");
        Thread.sleep(400); 
        pularlinhas(100);
        System.out.println("Loading…");
        System.out.println("███▒▒▒▒▒▒▒\n" +
                            "30%");
        Thread.sleep(400); 
        pularlinhas(100);
        System.out.println("Loading…");
        System.out.println("█████▒▒▒▒▒\n" +
                            "50%");
        Thread.sleep(400); 
        pularlinhas(100);
        System.out.println("Loading…");
        System.out.println("███████▒▒▒\n" +
                            "70%");
        Thread.sleep(400); 
        pularlinhas(100);
        System.out.println("Loading…");
        System.out.println("██████████\n" +
                            "100%");
        Thread.sleep(400); 
        pularlinhas(100);
        System.out.println(" .d8888b.                             888          d8b      888          \n" +
        "d88P  Y88b                            888          Y8P      888          \n" +
        "888    888                            888                   888          \n" +
        "888         .d88b.  88888b.   .d8888b 888 888  888 888  .d88888  .d88b.  \n" +
        "888        d88\"\"88b 888 \"88b d88P\"    888 888  888 888 d88\" 888 d88\"\"88b \n" +
        "888    888 888  888 888  888 888      888 888  888 888 888  888 888  888 \n" +
        "Y88b  d88P Y88..88P 888  888 Y88b.    888 Y88b 888 888 Y88b 888 Y88..88P \n" +
        " \"Y8888P\"   \"Y88P\"  888  888  \"Y8888P 888  \"Y88888 888  \"Y88888  \"Y88P\"  \n" +
        "                                                                         ");
       
        Thread.sleep(1500);
        pularlinhas(100);
        
    }
    //metodo para pular linhas
    private static void pularlinhas(int linhas) {
        for (int x = 0; x < linhas; x++) {
            System.out.println(" ");
        }
    }
}