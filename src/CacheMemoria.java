import java.util.HashMap;
import java.util.Map;

public class CacheMemoria {
    //Atributo privado estático para guardar la única instancia
    private static CacheMemoria instanciaUnica;
    //Atributo para guardar los parámetros clave-valor (la caché)
    private Map<String,String> propiedades;
    //Constructor privado para evitar que usen 'new CacheMemoria()' afuera
    private CacheMemoria(){
        System.out.println("\nServicio de Caché inicializando en memoria.");
        propiedades = new HashMap<>();
    }
    //Metodo estático de acceso público
    public static CacheMemoria getCacheMemoria(){
        //Si la instancia es nula, quiere decir que nadie la creó todavía
        if(instanciaUnica == null){
            instanciaUnica = new CacheMemoria();
        }
        return instanciaUnica;
    }
    //Metodo para almacenar elementos de la caché en memoria
    public void almacenar(String clave, String valor){
        propiedades.put(clave, valor);
    }
    //Metodo para recuperar elementos de la caché en memoria a partir de su clave
    public String recuperar(String clave){
        return propiedades.get(clave);
    }
    //Metodo para eliminar elementos de la caché en memoria a partir de su clave
    public void eliminar(String clave){
        propiedades.remove(clave);
    }
    //Metodo para verificar la existencia de claves
    public boolean existe(String clave){
        return propiedades.containsKey(clave);
    }
}
