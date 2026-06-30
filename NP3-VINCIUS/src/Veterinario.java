public class Veterinario {
    String nome;

    Veterinario(String nome) {
        this.nome = nome;

    }

    void examinar(Animal animal) {
        System.out.println(nome + " começou a examinar o animal: " + animal.nome);
        animal.examinar();
        System.out.println(nome + " terminou de examinar o animal: " + animal.nome);
    }
}
