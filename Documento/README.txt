-------------------SISTEMA DE SIMULACIÓN DE JURASSIC APP--------------------------------------------

HERRAMIENTAS UTILIZADAS
Para la realización del proyecto se utilizaron las siguientes herramientas
1. Lenguaje: Java 17
2. Framework: SpringBoot
3. Gestor de dependencias: Maven
4. Testing: JUnit5 y Mockito: Para la visualización del COVEREDRATIO con JacoCO
5. Base de datos: Se utilizó un db.changelog-master.yml que incluye tres includes:
	a. Tourists
	b. finantial
	c. simulation_events

INSTRUCCIONES DE CONFIGURACIÓN
1. Estando en el repositorio hacer un git clone
2. Ajusta la base de datos con el nombre de la Base de datos y credenciales, ya que se maneja directamente con PostgreSQL, además de contar con JDK versión 17 y tener activa la base de datos y para mayor comodidad para visualizar las tablas puede instalar un gestor como DBaver.
3.Instalar dependencias utilizando desde IntelliJ o Visual Studio Code haciendo un reload para que se descarguen las dependencias del POM.XML.
4. Para iniciar debes de anotar el comando mvn spring-boot:run.
5. El caso específico de las pruebas para verificar el index.html generado por JacoCo utilizar el comando mvn test.

FORMA DE EJECUCIÓN DEL PROYECTO
1. Una vez que se cuente con la configuración del entorno, se inicializa la aplicación y te pone un menú con 3 opciones.
	a. El número 1 para realizar la simulación de los eventos de turistas.
	b. El número 2 para revisar el historial de eventos.
	c. El número 3 para salir.
	d. En el caso de que se elija el número 4, se mostrará un error, pidiendo que elija una opción válida.

EXPLICACIÓN GENERAL DEL SISTEMA
1. Lo que hace el sistema en términos generales es realizar la simulación de un parque estilo "Jurassic Park" con la finalidad de ofrecer una estadística basada en 3 bases de datos.
	a. Una base de datos de turistas que muestran la entrada, salida, satisfacción, sus gastos y el impacto de los diferentes eventos.
	b. Una base de datos que define la parte financiera del parque como la venta de productos, entradas, entre otros, además de los gastos generados por algún evento.
	c. Una base de datos que describe la simulación de los eventos y define particularmente los eventos que acontecen en el parque.

DESCRIPCIÓN DE LOS PATRONES DE DISEÑO
1. Con la finalidad de centralizar la configuración del sistema y evitar que resulte complicada la ejecución de la aplicación, se consideró necesario aplicar el patrón de diseño Singleton con la AppConfig.
2. En una labor por mejorar la diversidad de dinosaurios, se utilizó un patrón de diseño de Factory, para el encapsulamiento de los dinosuarios, con la finalidad de ofrecer mayor escalabilidad del parque, en caso de que tenga interés en ampliar el número de especies.


	