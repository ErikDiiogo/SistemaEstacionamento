package Java.Projetos.SistemaEstacionamento;

public class Veiculo {
    private String modelo;
    private String placa;
    private String cor;

    public Veiculo(String modelo, String placa, String cor){
        this.modelo = modelo;
        this.placa = placa;
        this.cor = cor;
    }

    public String getModelo(){
        return this.modelo;
    }

    public void setModelo(String modelo){
        this.modelo = modelo;
    }

    public String getPlaca(){
        return this.placa;
    }

    public void setPlaca(String placa){
        this.placa = placa;
    }

    public String getCor(){
        return this.cor;
    }

    public void setCor(String cor){
        this.cor = cor;
    }

    public void descreverVeiculo(){
        System.out.println("O veiculo " + modelo + " de placa " + placa + " e cor " + cor + "está no estacionamento.");
    }
}
