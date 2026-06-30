public class Gato extends Animal implements Domesticavel {
    public Gato(String nome, int anoNascimento) {
        super(nome, anoNascimento);
    }
    public void brincar() {
        System.out.println(nome + " está gostando muito!");
    }

    @Override
    public void emitirSom() {
        System.out.println("Meow");
    }

}
