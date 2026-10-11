public class Main {
    public static void main(String[] args){
        //Obtenemos la única instancia de la caché
        CacheMemoria cache = CacheMemoria.getCacheMemoria();
        //Guardamos un perfil de usuario
        cache.almacenar("user_123","Sofia - Nivel Principiante");
        //Verificamos si existe y lo recuperamos
        if(cache.existe("user_123")){
            System.out.println("Dato encontrado: "+cache.recuperar("user_123"));
        }
        //Eliminamos el perfil de usuario que ya habiamos creado antes
        System.out.println("\nEliminando el usuario.");
        cache.eliminar("user_123");
        //Verificamos nuevamente si existe después de eliminarlo
        if(cache.existe("user_123")){
            System.out.println("El usuario sigue en la caché.");
        }else{
            System.out.println("El usuario ya no existe en la caché, fue eliminado con éxito!");
        }
        //Comprobamos que si otra parte de la aplicación pide la caché, accede al mismo objeto en memoria
        CacheMemoria cache2 = CacheMemoria.getCacheMemoria();
        System.out.println("\nComparando si 'cache' y 'cache2' apuntan al mismo objeto en memoria:");
        System.out.println("¿Es exactamente la misma instancia?: "+(cache == cache2));//Imprime: true (Si se hubieran creado dos objetos distintos, daría false)
    }
}
