package PlayPod;

/* Está certo, porém é necessario organizar nomes e ver se as variaveis estão todas certas */
public class usuario {
    private int usuarioId; //Id referente a o usuário
    private String usuario;
    private String senha; //Senha do usuário
    private String nome;  //Nome do usuário
    private String nomeUsuario;
    private int dataNascimento; //Data de nascimento do usuário
    private String telefone; 
    private String email;
    private boolean admin;

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
       this.admin = admin;
    }
    
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public int getUsuario_Id() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public int getData_Nascimento() {
        return dataNascimento;
    }

    public void setData_Nascimento(int dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}