# Introducción a JUnit 5

Este proyecto demuestra el uso básico de **JUnit 5** con una clase simple `Calculadora`.

## Estructura
```
IntroduccionJUnit/
 ├─ pom.xml
 ├─ src/
 │  ├─ main/java/pe/usil/isw3/Calculadora.java
 │  └─ test/java/pe/usil/isw3/CalculadoraTest.java
```

## Ejecutar pruebas
```bash
mvn test
```

## Dependencia JUnit 5
```xml
<dependency>
 <groupId>org.junit.jupiter</groupId>
 <artifactId>junit-jupiter</artifactId>
 <version>5.10.0</version>
 <scope>test</scope>
</dependency>
```

## Ejemplo de prueba
```java
@Test
void testSuma() {
 Calculadora calc = new Calculadora();
 assertEquals(5, calc.sumar(2, 3));
}
```
