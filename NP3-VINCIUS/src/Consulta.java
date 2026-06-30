public class Consulta {
    Animal animal;
    Veterinario veterinario;
    static int totalConsultas;

    String dataConsulta = "30/06/2026";

    public Consulta(Animal animal, Veterinario veterinario, Clinica clinica) {
        this.animal = animal;
        this.veterinario = veterinario;
        this.totalConsultas += 1;
    }

    void iniciarConsulta() {
        this.veterinario.examinar(animal);
    }

}
