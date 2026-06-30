public class Cachorro extends Animal implements Domesticavel {
    public Cachorro(String nome, int anoNascimento) {
        super(nome, anoNascimento);
    }
    public void brincar() {
        System.out.println("Brincando com Cachorro");
    }
    @Override
    public void emitirSom() {
        System.out.println("AUAU");
    }
}
