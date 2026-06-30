import java.util.ArrayList;
import java.util.List;

public class Clinica {
    private ArrayList<Consulta> consultas = new ArrayList<>();
    String nome;

    public Clinica(String nome) {
        this.nome = nome;
    }

    void mostrarConsultas(ArrayList<Consulta> consultas) {
        for (Consulta consulta : consultas) {
            System.out.println("Consulta marcada para o animal: " + consulta.animal.nome + " as " + consulta.dataConsulta);
        };
    }

    public ArrayList<Consulta> getConsultas() {
        return consultas;
    }

    public void setConsultas(ArrayList<Consulta> consultas) {
        this.consultas = consultas;
    }

    public void addConsulta(Consulta consulta) {
        consultas.add(consulta);
    }

    public ArrayList<Consulta> getConsultasByVeterinario(Veterinario veterinario) throws NullPointerException {
        try {
            ArrayList<Consulta> consultasVet = new ArrayList<Consulta>();
            if(consultas.isEmpty()) {
                throw new NullPointerException("Nenhuma consulta existente");
            }
            for (Consulta consulta : consultas) {
                if (consulta.veterinario.nome == veterinario.nome) {
                    consultasVet.add(consulta);
                }
            }
            return consultasVet;
        }
        catch(NullPointerException error) {
            throw error;
        }
    }
}
