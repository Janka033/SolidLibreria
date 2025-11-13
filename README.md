Sistema de Gestión de Biblioteca — SOLID (Java, totalmente en español)

Este proyecto implementa:
- Gestión de libros (registro, listado, búsqueda).
- Gestión de miembros.
- Préstamos y devoluciones con políticas de límite y días.
- Cálculo de multas por retraso.
- Notificaciones abstractas (implementación por consola).
- Interfaz interactiva por consola (menú).

Principios SOLID:
- Responsabilidad Única: cada clase cumple una función concreta (entidad, política, servicio, repositorio, interfaz de usuario).
- Abierto/Cerrado: nuevas políticas o repositorios sin modificar servicios existentes.
- Sustitución de Liskov: servicios dependen de interfaces; cualquier implementación concreta respeta contratos.
- Segregación de Interfaces: varias interfaces pequeñas (repositorios, políticas, notificación) en lugar de una gigante.
- Inversión de Dependencias: servicios reciben abstracciones (interfaces) por constructor.

Estructura:
- com.biblioteca.dominio: Entidades y objetos de valor.
- com.biblioteca.dominio.politicas: Políticas de negocio (préstamos y multas).
- com.biblioteca.puertos.repositorios / servicios: Interfaces.
- com.biblioteca.aplicacion: Casos de uso.
- com.biblioteca.infraestructura: Implementaciones concretas (memoria y notificación).
- com.biblioteca.cli: Interfaz por consola.
- com.biblioteca.util: Utilidades (generador de ID).
- App.java: Punto de entrada.

Ejecutar:
1. Tener Java 17+ y Maven.
2. Abrir el proyecto en IntelliJ (File > Open).
3. Ejecutar `App.main()`.

Flujo interactivo:
1. Registrar libro.
2. Registrar miembro.
3. Prestar libro.
4. Devolver libro.
5. Consultar préstamos activos.
