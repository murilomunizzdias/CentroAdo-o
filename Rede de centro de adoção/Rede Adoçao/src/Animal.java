public abstract class Animal implements Adotavel {
    private String nome;
    private int idade; 
    private double peso;
    private boolean vacinado;
    
    public Animal(String nome, int idade, double peso, boolean vacinado) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.vacinado = vacinado;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getPeso() {
        return peso;
    }

    public boolean isVacinado() {
        return vacinado;
    }

    public abstract void emitirSom();
}
