### Pruebas unitarias
Se implementaron pruebas para cada funcionalidad:
### 1. Sumar días
Verifica que al sumar días a una fecha, el resultado sea correcto.

### 2. Restar días
Valida que al restar días se obtenga la fecha esperada.

### 3. Días entre fechas
Comprueba la diferencia exacta en días entre dos fechas.

### 4. Fecha anterior
Verifica si una fecha es anterior a otra.


## Aplicación del ciclo PDCA + TDD
Cada funcionalidad fue desarrollada siguiendo este proceso:
### 🟡 Plan (Plan)
Se define el comportamiento esperado y se escribe la prueba unitaria.

### 🔴 Do (Hacer)
Se implementa el código mínimo (incluso incorrecto inicialmente) para validar la prueba.

### 🟢 Check (Verificar)
Se ejecutan las pruebas para comprobar si fallan o pasan.

### 🔵 Act (Actuar)
Se corrige y refactoriza el código hasta que todas las pruebas pasen correctamente.

## ▶️ Cómo ejecutar el proyecto

### 1. Compilar
```bash
javac -cp "lib/junit-platform-console-standalone-1.10.2.jar" src/*.java
