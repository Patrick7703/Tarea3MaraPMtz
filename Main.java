public class Main {

    public static void main(String[] args) {
        System.out.println("=== 1. CONTRASTE: PRIMITIVOS AISLADOS VS. OBJETO ===");
        int idPrimitivo = 101;
        double tempPrimitiva = 23.5;
        boolean estadoPrimitivo = true;
        char zonaPrimitiva = 'N';
        System.out.println("Primitivos sueltos -> ID: " + idPrimitivo +
                ", Temp: " + tempPrimitiva + "°C, Zona: " + zonaPrimitiva +
                ", Activo: " + estadoPrimitivo);

        // Estructura de datos básica: arreglo de objetos RegistroSensor
        RegistroSensor[] registros = new RegistroSensor[5];

        // Casos de prueba (1 válido y 4 inválidos para evidenciar reglas)
        registros[0] = new RegistroSensor(101, 23.5, true, 'N', "Invernadero A", "2026-12-04 10:00"); // Válido
        registros[1] = new RegistroSensor(-3, 21.0, true, 'S', "Laboratorio B", "2026-12-04 10:05");  // Inválido: ID <= 0
        registros[2] = new RegistroSensor(103, 150.0, true, 'E', "Caldera", "2026-12-04 10:10");     // Inválido: temp fuera de rango
        registros[3] = new RegistroSensor(104, 18.4, false, 'Z', "Bodega", "2026-12-04 10:15");      // Inválido: zona inválida
        registros[4] = new RegistroSensor(105, 20.2, true, 'O', "", "2026-12-04 10:20");            // Inválido: ubicación vacía

        System.out.println("\n=== 2. VALIDACION DE REGISTROS ===");
        procesarRegistros(registros);
    }

    // Algoritmo finito y determinista: recorre exactamente el tamaño del arreglo
    public static void procesarRegistros(RegistroSensor[] lista) {
        int validos = 0;
        int invalidos = 0;

        for (int i = 0; i < lista.length; i++) {
            String estado = validarRegistro(lista[i]);
            if (estado.equals("OK")) {
                validos++;
                System.out.println("[VALIDO]   #" + (i + 1) + " -> " + lista[i]);
            } else {
                invalidos++;
                System.out.println("[INVALIDO] #" + (i + 1) + " -> " + estado);
            }
        }

        System.out.println("\n=== RESUMEN ===");
        System.out.println("Total: " + lista.length + " | Validos: " + validos + " | Invalidos: " + invalidos);
    }

    // Entrada: RegistroSensor | Salida: "OK" o descripción del error
    public static String validarRegistro(RegistroSensor r) {
        if (r == null) {
            return "Registro nulo (dato faltante).";
        }
        if (r.getIdSensor() <= 0) {
            return "ID invalido (" + r.getIdSensor() + "). Debe ser mayor que 0.";
        }
        if (r.getTemperatura() < -50.0 || r.getTemperatura() > 100.0) {
            return "Temperatura fuera de rango (-50.0 a 100.0°C): " + r.getTemperatura();
        }
        char z = r.getZona();
        if (z != 'N' && z != 'S' && z != 'E' && z != 'O') {
            return "Zona invalida ('" + z + "'). Debe ser N, S, E u O.";
        }
        if (r.getUbicacion() == null || r.getUbicacion().trim().isEmpty()) {
            return "Ubicacion faltante o vacia.";
        }
        if (r.getMarcaTiempo() == null || !r.getMarcaTiempo().matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}")) {
            return "Formato de fecha invalido (esperado YYYY-MM-DD HH:MM).";
        }
        return "OK";
    }
}