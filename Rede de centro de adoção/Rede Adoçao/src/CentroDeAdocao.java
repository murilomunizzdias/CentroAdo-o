import java.util.ArrayList;

public class CentroDeAdocao {
    ArrayList<Animal>animais=new ArrayList<>();
    

    

    public CentroDeAdocao() {
    }

    public void cadastrarAnimais(Animal animal){
        animais.add(animal);
        System.out.println("Cadastrado!");
    }

    public void listarAdotivos(){
        for (Animal animal : animais) {
            System.out.println(animal.getDescricaoString());
            animal.podeSerAdotado();
        }
    }

    public void removerAnimais(Animal animal){
        animais.remove(animal);
        System.out.println("Animal removido");
    }

    public void buscarAnimal(String nomeBuscar){
        for (Animal animal : animais) {
            if(animal.getNome().equals(nomeBuscar)){
                System.out.println("--ENCONTRADO!--");
                System.out.println(animal.getDescricaoString());
                return;
            }
        

        }
        System.out.println("Animal nao encontrado");
    }
    public void buscarAnimalPorTipo(String nome){
        for (Animal animal : animais) {
            if(animal instanceof Cao){
                System.out.println("--ENCONTRADO!--");
                System.out.println("Aqui esta o cachorro: "+animal.getNome());
                System.out.println(animal.getDescricaoString());
                return;
            }else if(animal instanceof Gato){
                System.out.println("--ENCONTRADO!--");
                System.out.println("Aqui esta o gato: "+animal.getNome());
                System.out.println(animal.getDescricaoString());
                return;
            }else{
                System.out.println("--ENCONTRADO!--");
                System.out.println("Aqui esta o papagaio: "+animal.getNome());
                System.out.println(animal.getDescricaoString());
                return;
            }
        }
    }
}
