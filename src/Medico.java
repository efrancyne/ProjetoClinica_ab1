public class Medico {
    private String crm;
    private String nome;
    private String especialidade;
    private  String horariosDisponiveis;

    public Medico(String crm, String nome, String especialidade, String horariosDisponiveis) {
        this.crm = crm;
        this.nome = nome;
        this.especialidade = especialidade;
        this.horariosDisponiveis = horariosDisponiveis;
    }


    public String getCrm() {
        return crm;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }
    public String getHorariosDisponiveis() {
        return horariosDisponiveis;
    }

}
