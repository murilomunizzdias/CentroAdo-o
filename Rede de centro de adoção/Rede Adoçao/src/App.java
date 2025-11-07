import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        CentroDeAdocao centro= new CentroDeAdocao();
        
        Cao rex = new Cao("rex", 5, 8, false, "Vira Lata");
        centro.cadastrarAnimais(rex);

        Cao thor = new Cao("Thor", 2, 3, true, "lulu-polmeranea");
        centro.cadastrarAnimais(thor);

        Cao liz = new Cao("Liz ", 5, 10, true, "Golden Retriever");
        centro.cadastrarAnimais(liz);
        
        Gato lua = new Gato("Lua", 2, 2, true, "Siamês");
        centro.cadastrarAnimais(lua);

        Gato sol = new Gato("Sol", 2, 2, false, "Persa");
        centro.cadastrarAnimais(sol);

        Papagaio alberto = new Papagaio("Alberto", 3, 1, true, "roxo");
        centro.cadastrarAnimais(alberto);

        centro.listarAdotivos();
        centro.buscarAnimal("Sol");
        centro.buscarAnimalPorTipo("Rex");

        lua.emitirSom();
        rex.emitirSom();
        alberto.emitirSom();

        centro.removerAnimais(thor);
    }
}
