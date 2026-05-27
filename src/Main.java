import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        // Crear una LinkedList con 5 pacientes
        LinkedList<String> sala = new LinkedList<>();
        sala.add("Ana");
        sala.add("Luis");
        sala.add("María");
        sala.add("Carlos");
        sala.add("Sofía");

        System.out.println("Pacientes en lista: " + sala);

        // Meter un paciente VIP al frente
        sala.addFirst("VIP - Dr. Hernández");
        System.out.println("Después de añadir VIP al frente: " + sala);

        // Llamar al siguiente paciente (quien está al frente)
        String llamado = sala.removeFirst();
        System.out.println("Llamando al siguiente paciente: " + llamado);

        // Mostrar cuántos quedan en sala
        System.out.println("Quedan en sala: " + sala.size());
    }
}

