//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Animal cachorro = new Cachorro("Doguinho", 2013);
        Animal gato = new Gato("Tom", 2025);
        Animal pomba = new Passaro("Pombinha", 2015);

        Veterinario veterinario1 = new Veterinario("Vinícius");
        Veterinario veterinario2 = new Veterinario("Pedro");

        Clinica  clinica = new Clinica("Santa Rita");
        Consulta consultaCachorro = new Consulta(cachorro, veterinario1, clinica);
        Consulta consultaGato = new Consulta(gato, veterinario1, clinica);
        Consulta consultaPomba = new Consulta(pomba, veterinario2, clinica);
        
        clinica.addConsulta(consultaGato);
        clinica.addConsulta(consultaCachorro);
        clinica.addConsulta(consultaPomba);

        //mostrando consultas na tela
        clinica.mostrarConsultas(clinica.getConsultas());

        comecarConsultas(clinica, veterinario1);
        comecarConsultas(clinica, veterinario2);

    }

    static void comecarConsultas(Clinica clinica, Veterinario veterinario) {
        try {
            for (Consulta consultasVet : clinica.getConsultasByVeterinario(veterinario)) {
                consultasVet.iniciarConsulta();
            }
        }
        catch(NullPointerException error) {
            System.out.println(error.getMessage());
        }
    }
}