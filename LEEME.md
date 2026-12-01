# Proyecto de pruebas · UT3

Proyecto **Maven** con **JUnit 5**, **Mockito** y **JaCoCo** ya configurados en el `pom.xml`.
El código está escrito; **las pruebas las vamos a escribir nosotros**.

## Qué hay dentro

```
pom.xml                    La configuración del proyecto y sus dependencias
src/main/java/cuenta/      CuentaAhorro: el ejemplo del repaso de POO
src/main/java/gimnasio/    Socio, ClaseDirigida, Notificador y GestorReservas
src/test/java/             Vacío: aquí van las pruebas
```

## Cómo abrirlo

- **IntelliJ IDEA** · *File → Open…* y elige esta carpeta. Reconoce el `pom.xml` solo y
  marca `src/main/java` como código y `src/test/java` como pruebas.
- **VS Code** · *File → Open Folder…*, con el *Extension Pack for Java*.

**La primera vez tarda:** Maven descarga JUnit, Mockito y JaCoCo de internet. Ábrelo
**antes de clase** para que esa espera no te la comas en el aula. Después quedan
guardados en tu equipo y ya no hace falta conexión.

## Comandos

```
mvn test                 Compila y ejecuta todas las pruebas
mvn test jacoco:report   Además genera el informe de cobertura
```

El informe de cobertura queda en `target/site/jacoco/index.html`.

Desde el IDE no hace falta la terminal: cada prueba tiene un triángulo verde al lado.
