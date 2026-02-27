public class Cep {
    private String cep;
    private String bairro;
    private String cidade;
    private String rua;
    private String estado;
    private int ddd;

    public Cep(String cep, String rua, String bairro, String cidade, String estado, int ddd) {
        this.cep = cep;
        this.rua = rua;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.ddd = ddd;
    }

    Cep(CepAPI novaBuscaCep){
        this.cep = novaBuscaCep.cep();
        this.rua = novaBuscaCep.logradouro();
        this.bairro = novaBuscaCep.bairro();
        this.cidade = novaBuscaCep.localidade();
        this.estado = novaBuscaCep.estado();
        this.ddd = Integer.valueOf(novaBuscaCep.ddd());
    }

    @Override
    public String toString() {
        return "cep: "+this.cep+ ", "+"rua, " + this.rua +", "+ "bairro: "+this.bairro+ ", "
                + "cidade: "+this.cidade+ ", " + "estado: "+this.estado +", "
                + "ddd: "+this.ddd;
    }
}
