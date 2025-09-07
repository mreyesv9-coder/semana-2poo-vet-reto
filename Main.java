import java.time.LocalDateTime;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        System.out.println("CLÍNICA VETERINARIA ");

        System.out.println("\n Parte B: Generando datos masivos...");
        // 1. Crear arreglos
        Dueno[] duenos = new Dueno[500];
        Paciente[] pacientes = new Paciente[1000];
        Random random = new Random(); // Para generar números aleatorios

        // Llenar el arreglo de dueños
        for (int i = 0; i < duenos.length; i++) {
            long id = i + 1; // id incremental iniciando en 1
            String nombre = "Dueño " + id;
            String telefono = "502-" + (10000000 + random.nextInt(90000000)); // Teléfono aleatorio de 8 dígitos
            duenos[i] = new Dueno(id, nombre, telefono);
        }

        // Llenar el arreglo de pacientes (2 por dueño)
        for (int i = 0; i < pacientes.length; i++) {
            long id = i + 1;
            String nombre = "Mascota " + id;
            // Especie alterna por índice par/impar
            String especie = (i % 2 == 0) ? "perro" : "gato";
            int edadMeses = (i % 120) + 1; // de 1 a 120 meses
            double pesoKg = 1.0 + (i % 30); // de 1.0 a 30.0 kg

// Asignación: crea 2 mascotas por dueño
            Dueno duenoAsignado = duenos[i / 2];
            pacientes[i] = new Paciente(id, nombre, especie, "mestizo", edadMeses, pesoKg);
        }
        System.out.println("Se crearon " + duenos.length + " dueños y " + pacientes.length + " mascotas.");

        // 2. Imprime verificación básica
        System.out.println("\n Verificación de Datos Generados");
        System.out.println("Primeros 3 Dueños:");
        for (int i = 0; i < 3; i++) {
            System.out.println(duenos[i].resumen());
        }

        System.out.println("\nPrimeras 6 Mascotas:");
        for (int i = 0; i < 6; i++) {
            System.out.println(pacientes[i].resumen());
        }


        System.out.println("\n Parte C: Generando Reportes");

        // 1. Conteo de cachorros
        int contadorCachorros = 0;
        for (Paciente p : pacientes) {
            if (p.esCachorro()) {
                contadorCachorros++;
            }
        }
        System.out.println("\n1. Conteo de cachorros (perros < 12 meses): " + contadorCachorros);

        // 2. Distribución por especie
        int contadorPerros = 0;
        int contadorGatos = 0;
        double pesoTotalPerros = 0;
        double pesoTotalGatos = 0;

        for (Paciente p : pacientes) {
            if ("perro".equalsIgnoreCase(p.getEspecie())) {
                contadorPerros++;
                pesoTotalPerros += p.getPesoKg();
            } else if ("gato".equalsIgnoreCase(p.getEspecie())) {
                contadorGatos++;
                pesoTotalGatos += p.getPesoKg();
            }
        }
        System.out.println("\n2. Distribución por especie:");
        System.out.println("Perros: " + contadorPerros);
        System.out.println("Gatos: " + contadorGatos);

        // 3. Peso promedio por especie
        double promedioPesoPerros = (contadorPerros > 0) ? pesoTotalPerros / contadorPerros : 0;
        double promedioPesoGatos = (contadorGatos > 0) ? pesoTotalGatos / contadorGatos : 0;
        System.out.println("\n3. Peso promedio por especie:");
        System.out.printf("   - Perros: %.2f kg\n", promedioPesoPerros);
        System.out.printf("   - Gatos: %.2f kg\n", promedioPesoGatos);
// 4. Top 5 mascotas más longevas (sin usar librerías de ordenamiento)
        System.out.println("\n4. Top 5 mascotas más longevas:");
        Paciente[] top5 = new Paciente[5]; // Arreglo para guardar el top 5

        for (Paciente actual : pacientes) {
            for (int i = 0; i < top5.length; i++) {
                if (top5[i] == null || actual.getEdadMeses() > top5[i].getEdadMeses()) {
                    // Encontramos un lugar para el paciente actual.
                    // Hay que desplazar los demás hacia abajo.
                    for (int j = top5.length - 1; j > i; j--) {
                        top5[j] = top5[j - 1];
                    }
                    top5[i] = actual; // Insertamos el paciente actual
                    break;
                }
            }
        }

        // Imprimir el resultado del top 5
        for (int i = 0; i < top5.length; i++) {
            if (top5[i] != null) {
                System.out.println("   " + (i + 1) + ". " + top5[i].resumen());
            }
        }


        System.out.println("\n--- Parte D: Gestión de Citas ---");

        // 1. Crear 40 citas para los primeros 20 dueños
        Cita[] citas = new Cita[40];
        int citaIndex = 0;
        for(int i = 0; i < 20; i++) { // Primeros 20 dueños
            Dueno dueno = duenos[i];
            // Cita para la primera mascota del dueño
            citas[citaIndex] = new Cita(citaIndex + 1, LocalDateTime.now().plusDays(1).withHour(10).withMinute(0), "Vacunación", dueno, pacientes[i*2]);
            citaIndex++;
            // Cita para la segunda mascota del dueño
            citas[citaIndex] = new Cita(citaIndex + 1, LocalDateTime.now().plusDays(1).withHour(11).withMinute(0), "Revisión", dueno, pacientes[i*2 + 1]);
            citaIndex++;
        }
        System.out.println("Se generaron " + citas.length + " citas iniciales.");

        // 2. Acciones por condiciones
        for(Cita cita : citas) {
            int id = cita.getId();
            if(id % 3 == 0) {
                cita.cancelar();
            } else if (id % 2 == 0) {
                cita.reagendar(LocalDateTime.now().plusDays(2));
            } else {
                cita.marcarAtendida();
            }
        }
        System.out.println("Se procesaron las acciones sobre las citas.");

        // 3. Resumen final
        System.out.println("\nResumen Final del Estado de las Citas");
        for (Cita cita : citas) {
            System.out.println(cita.resumen() + " - Estado: " + cita.getEstado());
        }

        System.out.println("\n FIN DE LA SIMULACIÓN");
}
}

