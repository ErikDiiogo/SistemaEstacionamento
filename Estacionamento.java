package Java.Projetos.SistemaEstacionamento;

import java.util.ArrayList;

public class Estacionamento {
    
   private ArrayList<Vaga> vagas;

   public Estacionamento(){
    vagas = new ArrayList<>();

    for (int i = 1; i <= 20; i++){
        vagas.add(new Vaga(i));
    }
   }

   public void buscarVaga(Veiculo veiculo){
    boolean encontrou = false;
    for (Vaga v : vagas) {
       if(!v.isOcupado()){
        v.ocupar(veiculo);
        System.out.println("O veiculo " + veiculo.getModelo() + " de cor " + veiculo.getCor() + " e de placa " + veiculo.getPlaca() + " está estacionado na vaga " + v.getNumeroVaga());
        encontrou = true;
        break;
       }
   }
    if(!encontrou){
        System.out.println("Não há vagas!");
       }
}
   public void listarVaga(){
    for (Vaga v : vagas) {
       if(v.isOcupado()){
        System.out.println("Vaga " + v.getNumeroVaga() + " -- Ocupada -- " + v.getVeiculo().getModelo() + " -- " + v.getVeiculo().getCor() + " -- " + v.getVeiculo().getPlaca());
       } else {
        System.out.println("Vaga " + v.getNumeroVaga() + " --Livre--");
       }
    }
   }
   public void liberarVagas(int numeroVaga){
    for (Vaga v : vagas) {
        if(v.getNumeroVaga() == numeroVaga) {
            v.liberar();
            System.out.println("A vaga " + v.getNumeroVaga() + " está liberada");
            break;
        }
    }
   }

   public void listarVagasOcupadas(){
    for (Vaga v : vagas) {
        if(v.isOcupado()){
            System.out.println("A vaga " + v.getNumeroVaga() + " está com o veiculo " + v.getVeiculo().getModelo());
        }
    }
   }
}
