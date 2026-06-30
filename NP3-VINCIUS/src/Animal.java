import java.util.ArrayList;

public abstract class Animal {
    protected String nome;
    public int anoNascimento;
    public static ArrayList<Animal> animais = new ArrayList<>();

    Animal(String nome, int anoNascimento) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
    }

    public void examinar() {
        this.alimentar();
        this.emitirSom();
    };

    abstract public void emitirSom();

    void alimentar() {
        System.out.println("Alimentando animal: " + this.nome);
    }
}
