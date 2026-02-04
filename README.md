# Minecraft en Java (prototipo 2D)

Este repositorio contiene un prototipo en Java inspirado en Minecraft que replica mecánicas básicas (colocar y quitar bloques) y usa texturas procedurales con un estilo similar. Las texturas se generan en tiempo de ejecución para evitar dependencias externas.

## Requisitos

- Java 17+ (o compatible con el runtime local)

## Ejecutar

```bash
gradle run
```

## Controles

- **Clic izquierdo:** coloca el bloque seleccionado.
- **Clic derecho:** reemplaza el bloque con tierra.
- Usa los botones superiores para seleccionar el tipo de bloque.

## Notas sobre texturas

Este prototipo usa texturas generadas por código. Si deseas usar un paquete de texturas oficial, puedes reemplazar la lógica de `TextureFactory` por carga de archivos desde `src/main/resources`.
