public class Papagaio extends Animal {
     private String cor;

    public Papagaio(String nome, int idade, double peso, boolean vacinado, String cor) {
        super(nome, idade, peso, vacinado);
        this.cor = cor;
    }

    public String getCor() {
        return cor;
    }

    @Override
    public String getDescricaoString() {
        String descricao = "--- FICHA DE ADOÇÃO ---" +
               "\nNome: " + this.getNome() + "\nTipo: " + this.getCor() +
                "\nIdade: " + this.getIdade() + " anos" + "\n" +
                "\nSobre: É um animal engraçado e barulhento!";
        return descricao;
    }
    @Override
    public boolean podeSerAdotado() {
        if(getIdade()<=10 && getPeso()<=2 && isVacinado()==true){
            System.out.println("Pode ser adotado");
            return true;
        }else{
            System.out.println("O animal nao atinge os critérios de adoção!");
            return false;
        }
       
    }

    public void emitirSom(){
        System.out.println(getNome()+" Começou a papagaiar de felicidade!");
    }
}


