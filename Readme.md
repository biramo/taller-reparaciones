===========================================================
PROYECTO: SISTEMA DE GESTION DE TALLER DE REPARACIONES
===========================================================

----------------------------------------------------------
1. CONTEXTO Y OBJETIVO
----------------------------------------------------------

Proyecto nuevo para practicar tecnologias mas avanzadas que el
proyecto anterior (alquiler de instrumentos, hecho en Java puro
con JDBC manual + arquitectura en capas a mano).

Idea de negocio: un taller de reparacion de electronica
(moviles, ordenadores, lo que se quiera ambientar) donde se
gestionan clientes, sus dispositivos, las ordenes de
reparacion, los tecnicos, las piezas usadas y la factura final.

Por que este proyecto:
- Tiene relaciones de datos variadas (1 a N, N a N, 1 a 1)
  que se resuelven solas con un ORM (Hibernate), en vez de
  escribir el SQL a mano como en el proyecto anterior.
- Tiene logica de negocio real (no solo guardar y leer): el
  estado de una orden de reparacion no puede saltarse pasos
  (no se puede "entregar" algo que no esta "listo").
- Es un proyecto de portfolio reconocible: cualquiera entiende
  "gestiono reparaciones" sin tener que explicarlo mucho.


----------------------------------------------------------
2. TECNOLOGIAS NUEVAS A USAR (vs el proyecto anterior)
----------------------------------------------------------

  Antes (proyecto instrumentos)      Ahora (taller reparaciones)
  ----------------------------       ----------------------------
  JDBC manual (Connection,           Spring Data JPA + Hibernate
  PreparedStatement)                 (ORM: las clases @Entity
                                      generan el SQL solas)

  Conexion a pelo en una clase       Spring Boot gestiona la
  estatica (ConexionBD.java)         conexion con pool (HikariCP)
                                      automaticamente

  Menus de consola con Scanner       API REST (endpoints HTTP:
                                      GET /clientes, POST /ordenes...)

  Imports de carpetas a mano         Maven (gestor de dependencias,
                                      como npm pero para Java)

  ControlErrores.java a mano         @ExceptionHandler /
                                      @ControllerAdvice (manejo
                                      centralizado de errores)

  Getters/setters escritos a mano    Lombok (@Getter, @Data...
                                      los genera solo)

  Sin separar API de modelo BD       DTOs (Data Transfer Objects)

  Contraseña de BD en el codigo      application.properties /
  (texto plano)                      variables de entorno


Flujo de una peticion HTTP, de principio a fin:

  Cliente HTTP (Postman)
        |
        v
  Controller   -> recibe la peticion REST
        |
        v
  Service      -> logica de negocio (ej: comprobar stock,
        |          comprobar que el estado puede cambiar)
        v
  Repository   -> Spring Data JPA genera el SQL solo
        |
        v
  Hibernate    -> traduce a SQL real
        |
        v
  Base de datos


----------------------------------------------------------
3. MODELO DE DATOS (ENTIDADES Y RELACIONES)
----------------------------------------------------------

ENTIDADES:

  Cliente
    - id (PK)
    - nombre
    - telefono
    - email

  Dispositivo
    - id (PK)
    - cliente_id (FK -> Cliente)
    - tipo          (ej: movil, portatil, tablet)
    - marca
    - modelo
    - numeroSerie

  Tecnico
    - id (PK)
    - nombre
    - especialidad

  OrdenReparacion
    - id (PK)
    - cliente_id (FK -> Cliente)
    - dispositivo_id (FK -> Dispositivo)
    - tecnico_id (FK -> Tecnico)
    - factura_id (FK -> Factura, puede ser NULL mientras la
                  orden no se ha facturado todavia)
    - estado   (enum: RECIBIDO, DIAGNOSTICADO, EN_REPARACION,
                LISTO, ENTREGADO)
    - descripcionProblema
    - fechaEntrada
    - fechaEstimada

  Pieza
    - id (PK)
    - nombre
    - precio
    - stock

  OrdenPieza   (tabla intermedia para la relacion N a N)
    - orden_id (FK -> OrdenReparacion)
    - pieza_id (FK -> Pieza)
    - cantidad

  Factura
    - id (PK)
    - manoObra
    - totalPiezas
    - total
    - fechaEmision
    (Una factura puede agrupar varias OrdenReparacion, por
    ejemplo varios dispositivos del mismo cliente facturados
    juntos a fin de mes)


RELACIONES Y CARDINALIDAD:

  Cliente          (1) <-> (N)   Dispositivo
  Cliente          (1) <-> (N)   OrdenReparacion
  Dispositivo       (1) <-> (N)   OrdenReparacion
  Tecnico           (1) <-> (N)   OrdenReparacion
  OrdenReparacion   (N) <-> (N)   Pieza        [via OrdenPieza]
  Factura           (1) <-> (N)   OrdenReparacion

Notas sobre las relaciones:
  - Un cliente puede tener varios dispositivos y pedir varias
    reparaciones a lo largo del tiempo (1 a N).
  - El mismo dispositivo puede pasar por el taller mas de una
    vez (1 a N: un Dispositivo tiene muchas OrdenReparacion).
  - Un tecnico lleva muchas ordenes, pero cada orden tiene un
    solo tecnico asignado (1 a N).
  - Una orden puede usar varias piezas, y una pieza concreta se
    usa en muchas ordenes distintas -> relacion N a N resuelta
    con la tabla intermedia OrdenPieza, que ademas guarda la
    cantidad usada en cada orden.
  - Una factura puede agrupar varias ordenes de reparacion (por
    ejemplo, varios dispositivos del mismo cliente facturados
    juntos a fin de mes) -> relacion 1 a N: la FK (factura_id)
    va en OrdenReparacion, que es el lado "muchos". Mientras una
    orden no se ha facturado todavia, factura_id es NULL.


----------------------------------------------------------
4. LOGICA DE NEGOCIO A IMPLEMENTAR
----------------------------------------------------------

- Maquina de estados de OrdenReparacion:
    RECIBIDO -> DIAGNOSTICADO -> EN_REPARACION -> LISTO -> ENTREGADO
  No se puede saltar de estado sin pasar por el anterior, ni
  retroceder. Esta validacion vive en el Service, no en el
  Controller ni en la Entity.

- Al añadir una pieza a una orden (OrdenPieza), se debe
  descontar el stock de esa pieza. Si no hay stock suficiente,
  se rechaza la operacion.

- Solo se puede asociar una OrdenReparacion a una Factura si la
  orden esta en estado LISTO o ENTREGADO. El total de la factura
  se calcula sumando, de todas las ordenes que agrupa: su mano
  de obra + el precio de cada pieza usada x cantidad.


----------------------------------------------------------
5. STACK TECNICO COMPLETO
----------------------------------------------------------

  - Java 21
  - Spring Boot 3
  - Maven (gestor de dependencias y build)
  - Spring Data JPA + Hibernate (ORM)
  - MySQL / MariaDB (motor de base de datos)
  - HikariCP (pool de conexiones, viene integrado en Spring Boot)
  - Spring Web (controladores REST)
  - Postman / Insomnia (para probar los endpoints sin frontend)
  - Bean Validation (@NotNull, @Email...) para validar entradas
  - @ExceptionHandler / @ControllerAdvice para manejo de errores
  - Lombok (@Getter, @Data...) para reducir codigo repetitivo
  - DTOs para no exponer las entidades de BD directamente en la API
  - application.properties / application.yml para configuracion
    (credenciales fuera del codigo)


----------------------------------------------------------
6. ESTRUCTURA DE CARPETAS DEL PROYECTO
----------------------------------------------------------

Dentro de src/main/java/com/tallerreparaciones/ se organiza
el codigo por capas (igual filosofia que el proyecto anterior
de Controller/Service/Menu/Model, pero con los nombres y roles
estandar de un proyecto Spring Boot):

  com.tallerreparaciones/
  |
  |-- TallerReparacionesApplication.java
  |     Clase principal con el metodo main(). Arranca todo
  |     el contenedor de Spring Boot (servidor web, conexion
  |     a BD, etc). No se toca casi nunca una vez creada.
  |
  |-- model/
  |     Las clases @Entity: Cliente, Dispositivo, Tecnico,
  |     OrdenReparacion, Pieza, OrdenPieza, Factura.
  |     Cada clase de aqui representa una tabla de la BD.
  |     Equivale al "model/" del proyecto anterior, pero
  |     ahora con anotaciones de JPA en vez de campos a pelo.
  |
  |-- model/enums/
  |     Los enum: EstadoOrden (RECIBIDO, DIAGNOSTICADO,
  |     EN_REPARACION, LISTO, ENTREGADO).
  |     Equivale al "model/Enum/" del proyecto anterior.
  |
  |-- repository/
  |     Una interfaz por entidad, cada una extendiendo
  |     JpaRepository<Entidad, Long>. Aqui NO se escribe SQL:
  |     Spring Data JPA genera el CRUD basico (save, findById,
  |     findAll, delete...) solo, a partir del nombre de la
  |     interfaz y de metodos con nombres especiales
  |     (ej: findByEmail(String email)).
  |     Equivale al "Controller/...CRUD.java" del proyecto
  |     anterior (los que hacian SQL a mano con JDBC), pero
  |     ahora ese SQL no se escribe.
  |
  |-- service/
  |     La logica de negocio real: la maquina de estados de
  |     OrdenReparacion, el descuento de stock al usar piezas,
  |     el calculo del total de la Factura. Aqui es donde se
  |     usan los repository para leer/guardar datos, pero las
  |     decisiones ("¿se puede pasar a este estado?") se
  |     deciden aqui, no en el repository ni en el controller.
  |     Equivale al "Services/" del proyecto anterior, mismo
  |     rol exacto.
  |
  |-- controller/
  |     Los endpoints REST: clases con @RestController que
  |     reciben peticiones HTTP (GET /clientes, POST /ordenes,
  |     PUT /ordenes/{id}/estado...) y llaman al service
  |     correspondiente. No tienen logica de negocio, solo
  |     reciben la peticion, llaman al service y devuelven
  |     la respuesta HTTP.
  |     Sustituye a la vez al "Menu/" (que pedia datos por
  |     consola) y a parte del "Controller/" del proyecto
  |     anterior, pero ahora habla HTTP en vez de Scanner.
  |
  |-- dto/
  |     Las clases DTO (Data Transfer Object): version
  |     simplificada de una entidad para entrada/salida de
  |     la API. Por ejemplo, ClienteDTO puede no incluir
  |     campos internos que no queremos exponer, o puede
  |     combinar datos de varias entidades en una sola
  |     respuesta. Evita exponer las @Entity directamente
  |     al exterior.
  |     No existia nada parecido en el proyecto anterior.
  |
  |-- exception/
        Las excepciones personalizadas (ej: StockInsuficiente
        Exception, EstadoInvalidoException) y la clase con
        @ControllerAdvice que las captura todas en un solo
        sitio y las convierte en respuestas HTTP coherentes
        (400, 404, 409...).
        Equivale al "Funciones/ControlErrores.java" del
        proyecto anterior, pero centralizado de forma
        automatica en vez de llamarlo a mano en cada try/catch.


Resumen de la equivalencia con el proyecto anterior:

  Proyecto instrumentos (manual)      Proyecto taller (Spring Boot)
  -------------------------------     -------------------------------
  model/                              model/  (+ @Entity)
  model/Enum/                         model/enums/
  model/Interfaces/                   (ya no hace falta, JPA cubre
                                        ese rol con las anotaciones)
  Controller/...CRUD.java (SQL)       repository/  (sin SQL escrito)
  Services/                           service/  (mismo rol)
  Menu/ + Controller/                 controller/  (habla HTTP)
  Funciones/ControlErrores.java       exception/  (centralizado)
  (no existia)                        dto/  (nuevo concepto)


----------------------------------------------------------
7. PLAN DE TRABAJO (ORDEN RECOMENDADO)
----------------------------------------------------------

  1. Preparacion del proyecto
     - Generar el proyecto con Spring Initializr
       (dependencias: Web, JPA, MySQL Driver, Lombok, Validation)
     - Configurar application.properties (BD, puerto, etc.)
     - Crear la base de datos vacia en MySQL/MariaDB

  2. Capa de modelo (Entities)
     - Crear las clases @Entity una a una a partir del modelo
       de datos de este documento
     - Definir las relaciones con anotaciones
       (@OneToMany, @ManyToOne, @ManyToMany / entidad intermedia)
     - Definir el enum EstadoOrden

  3. Capa de persistencia (Repositories)
     - Una interfaz por entidad extendiendo JpaRepository
     - Spring Data JPA genera el CRUD basico solo

  4. Capa de negocio (Services)
     - Logica de la maquina de estados de OrdenReparacion
     - Logica de descuento de stock al añadir piezas
     - Logica de generacion de Factura

  5. Capa web (Controllers + DTOs)
     - Endpoints REST por entidad
     - DTOs de entrada/salida para no exponer las entidades
     - Pruebas con Postman

  6. Manejo de errores
     - @ControllerAdvice centralizado
     - Respuestas HTTP coherentes (400, 404, 409, etc.)

  7. (Mas adelante) Frontend sencillo
     - Una mini web que consuma esta API REST


===========================================================
FIN DEL DOCUMENTO
===========================================================
