public abstract class Usuario {
    private int id;
    private String nome;
    private String email;
    private String telefone;

    public Usuario(){
        try{
            if (!this.email.contains("@")){
                System.out.println("Por favor! Tente novamente.");
            }
        }catch(IllegalArgumentException e){
            System.out.println("Erro! Este email deve conter o '@'.");
        }
    }
    

    //Getters e Setters desta Classe
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void mostrarInfo(){
        System.out.println("INFORMAÇÕES DO USUÁRIO");
        System.out.println("ID do usuário: " + getId() + "\nNome do Usuário " + getNome() + "\nEmail do Usuário: " + getEmail() + "\nTelefone do Usuário " + getTelefone());
    }

    
}
