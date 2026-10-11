# Ejercicio 2.1.4 - Servicio de Caché en Memoria
## Contexto del Problema
- Una plataforma web necesita almacenar perfiles de usuario consultados frecuentemente en una estructura de caché en memoria para evitar consultas repetitivas al servidor principal. La memoria disponible es limitada, por lo que toda la aplicación debe compartir un único repositorio de caché sincronizado.
## Objetivo
- Diseñar un Singleton funcional que gestione un estado interno dinámico accesible de forma transversal.
### Requisitos funcionales:
* Permitir almacenar, recuperar y eliminar elementos de la caché en memoria mediante claves únicas.
* Incluir un mecanismo interno de validación para verificar la existencia de claves y actualizar datos almacenados.
### Restricciones técnicas:
* La estructura de datos interna que almacena la caché debe estar encapsulada dentro de la clase Singleton y protegida contra modificaciones externas no autorizadas.
* La implementación debe asegurar que la inicialización de la caché ocurra de forma diferida solo cuando se solicite por primera vez.
# Salida por Consola
<img width="1238" height="349" alt="image" src="https://github.com/user-attachments/assets/4e1aaf62-9dc8-4aec-aaa8-ad064e044093" />
