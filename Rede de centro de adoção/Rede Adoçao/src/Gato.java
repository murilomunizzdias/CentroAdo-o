public class Gato extends Animal {
    private String raça;

    public Gato(String nome, int idade, double peso, boolean vacinado, String raça) {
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
                "\nSobre: É um animal muito dócil e se dá bem com crianças.";
        return descricao;
    }
    @Override
    public boolean podeSerAdotado() {
        if(getIdade()<=10 && getPeso()<6 && isVacinado()==true){
            System.out.println("Pode ser adotado");
            return true;
        }else{
            System.out.println("O animal nao atinge os critérios de adoção!");
            return false;
        }
       
    }

    public void emitirSom(){
        System.out.println(getNome()+" Começou a miar de felicidade!");
    }
}
