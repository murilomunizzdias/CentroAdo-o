public class Cao extends Animal {
    private String raça;

    public Cao(String nome, int idade, double peso, boolean vacinado, String raça) {
        super(nome, idade, peso, vacinado);
        this.raça = raça;
    }

    public String getRaça() {
        return raça;
    }

    @Override
    public String getDescricaoString() {
        String descricao = "--- FICHA DE ADOÇÃO ---" +
               "\nNome: " + this.getNome() + "\nTipo: " + this.getRaça() +
                "\nIdade: " + this.getIdade() + " anos" + "\n" +
                "\nSobre: É um animal muito brincalhão e é otimo para casas.";
        return descricao;
    }
    @Override
    public boolean podeSerAdotado() {
        if(getIdade()<=10 && getPeso()<15 && isVacinado()==true){
            System.out.println("Pode ser adotado");
            return true;
        }else{
            System.out.println("O animal nao atinge os critérios de adoção!");
            return false;
        }
       
    }

    public void emitirSom(){
        System.out.println(getNome()+" Começou a latir de felicidade!");
    }
    
}
