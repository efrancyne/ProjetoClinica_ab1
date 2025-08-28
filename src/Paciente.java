public class Paciente {
    private String cpf;
    private String nome;
    private String dataNascimento;
    private String sexo;
    private String planoSaude;
    private String alergia;
    private String telefone;

    public Paciente(String cpf, String nome, String dataNascimento, String sexo, String planoSaude, String alergia, String telefone) {
        this.cpf = cpf;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.sexo = sexo;
        this.planoSaude = planoSaude;
        this.alergia = alergia;
        this.telefone = telefone;


    }
    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        }else{
            System.out.println("Nome invalido!");
        }
    }
    public String getCpf(){
        return cpf;
    }
    public String getSexo(){
        return sexo;
    }
    public String getDataNascimento(){
        return dataNascimento;
    }
    public String getPlanoSaude(){
        return planoSaude;
    }
    public String getTelefone(){
        return telefone;
    }
    public String getAlergia(){
        return alergia;
    }
}
