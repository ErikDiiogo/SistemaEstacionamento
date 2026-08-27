package Java.Projetos.SistemaEstacionamento;

public class Vaga {
    private int numeroVaga;
    private boolean ocupado;
    private Veiculo veiculo;

    public Vaga(int numeroVaga){
        this.numeroVaga = numeroVaga;
        this.ocupado  = false;
        this.veiculo = null;
    }

    public int getNumeroVaga(){
        return numeroVaga;
    }

    public void setNumeroVaga(int numeroVaga){
        this.numeroVaga = numeroVaga;
    }

    public boolean isOcupado(){
        return ocupado;
    }

    public void setOcupado(boolean ocupado ){
        this.ocupado = ocupado ;
    }

    public void ocupar(Veiculo veiculo){
        this.ocupado = true;
        this.veiculo = veiculo;
    }

    public void liberar(){
        this.ocupado = false;
        this.veiculo = null;
    }

    public Veiculo getVeiculo(){
        return veiculo;
    }
}
