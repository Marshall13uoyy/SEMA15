import java.util.HashMap;

public class MapaSimple {
    public static void main(String[] args) {
        // 1. Crear el mapa
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Juan");
        informacionPersonal.put("edad", 30);
        informacionPersonal.put("ciudad", "Lima");

        // 2. Cambiar ciudad y agregar profesion
        informacionPersonal.put("ciudad", "Cusco");
        informacionPersonal.put("profesion", "Profesor");

        // 3. Verificar si existe "telefono", y agregarlo si no existe
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.put("telefono", "987654321");
        }

        // 4. Eliminar la clave "edad"
        informacionPersonal.remove("edad");

        // 5. Imprimir el resultado
        System.out.println("Contenido final del HashMap:");
        System.out.println(informacionPersonal);
    }
}
