package PlayPod;

public interface interfaceBiblioteca {
    boolean logarUsuario(String usuario, String senha);

    void cadastrarUsuario(String nome, String nomeUsuario, int data_Nascimento, String telefone, String email,
            String senha);

    void cadastrarcategoria(int id_categoria, String tipo_categoria);

    void cadastrarjogo(String nome_jogo, String descricao_jogo, int id_categoria);

}
