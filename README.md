# Product - Gestión de Motocicletas en Java

## Descripción del Proyecto

Este proyecto implementa una clase Java llamada `Product` que representa una **motocicleta**, modelando sus atributos principales como marca, referencia, modelo, placa, color, cilindrada y estado de impuestos. El proyecto demuestra el uso de conceptos fundamentales de la programación orientada a objetos en Java: constructores (por defecto y parametrizado), métodos getter y setter, y sobrescritura del método `toString()`.

---

## Estructura del Proyecto

```
proyecto/
├── Product.java   # Clase principal que modela una motocicleta
├── Main.java      # Clase de demostración con el método main
└── README.md      # Este archivo
```

---

## Atributos de la Clase `Product`

| Atributo         | Tipo      | Descripción                          |
|------------------|-----------|--------------------------------------|
| `marca`          | `String`  | Marca de la motocicleta              |
| `referencia`     | `String`  | Referencia o modelo comercial        |
| `modelo`         | `int`     | Año del modelo                       |
| `placa`          | `String`  | Placa de identificación vehicular    |
| `color`          | `String`  | Color de la motocicleta              |
| `cilindrada`     | `double`  | Cilindrada del motor en cc           |
| `impuestosPagos` | `boolean` | Indica si los impuestos están al día |

---

## Compilar y Ejecutar

### Requisitos

- Java Development Kit (JDK) 8 o superior
- Terminal o línea de comandos

### Pasos

1. Clona o descarga el repositorio.
2. Navega a la carpeta del proyecto:
   ```bash
   cd proyecto
   ```
3. Compila los archivos Java:
   ```bash
   javac Product.java Main.java
   ```
4. Ejecuta el programa:
   ```bash
   java Main
   ```

---

## Salida Esperada

```
Producto[marca='YAMAHA', referencia='FZ25', modelo=2026, placa='AB123I', color='Azul', cilindrada=250.0, impuestosPagos=true]
Producto[marca='YAMAHA', referencia='FZ25', modelo=2026, placa='AB123I', color='Azul', cilindrada=250.0, impuestosPagos=true]
Morado
YAMAHA
HONDA
```

---

## Funcionalidades Implementadas

- **Constructor por defecto**: inicializa una motocicleta YAMAHA FZ25 2026 con valores predeterminados.
- **Constructor parametrizado**: permite crear un objeto con atributos personalizados.
- **Métodos getter**: permiten leer el valor de cada atributo.
- **Métodos setter**: permiten modificar el valor de cada atributo.
- **`toString()` sobrescrito**: retorna una representación legible del objeto con todos sus atributos.

---

## Autor

Proyecto desarrollado como actividad académica para la asignatura de **Programación Orientada a Objetos**.