# Auditoría de IA

## Intervención 5 — productos y modalidades

- Petición realizada: implementar `requirements/04-productos.md` mediante RPI.
- Propuesta: separar `ProductoEnvasado` y `ProductoGranel`, compartir el cálculo en `Producto` y preparar `LineaTicket` para ambas modalidades.
- Solución aceptada: se mantienen modalidades estables, `BigDecimal`, redondeo `HALF_UP` a dos decimales y estado `RETIRADO`.
- Motivo: permite validar cantidades específicas sin duplicar la preparación de una línea y conserva el alcance fuera de las ventas completas.
- Verificación: compilación completa y ejecución de `DemoProductos`, incluyendo el rechazo de `1.5` unidades envasadas.

## Intervención 1 — diseño de persistencia

- Petición: implementar estaciones, fichas y surtidores sin romper CSV/JSON.
- Propuesta: guardar las tres colecciones nuevas en `datos/estaciones.json`, separado de clientes y pagos.
- Registro adicional de esta ejecución: se añadió el modelo de empleados con `empleados.json`, periodos de función y supervisión validada.
- Verificación adicional: prueba aislada correcta (`PRUEBA_EMPLEADOS_OK`) para funciones simultáneas, recuperación, solapamiento y ciclos.
- Decisión: aceptada.
- Motivo: evita cambiar los formatos existentes y permite persistir el alta conjunta en un documento.
- Verificación: compilación completa y revisión de los métodos de almacenamiento.

## Intervención 2 — reglas de negocio

- Petición: garantizar ficha obligatoria, un surtidor mínimo, unicidades y adscripción de equipos averiados.
- Propuesta: validaciones sencillas en `EstacionGestor`, claves y restricciones SQL, y trigger para impedir retirar el último surtidor.
- Decisión: aceptada.
- Motivo: separa la validación del flujo Java de las restricciones que sí puede asegurar MySQL.
- Verificación: código, esquema SQL y consultas de `04_comprobaciones.sql`.

## Intervención 4 — diseño de clientes y tarjetas

- Petición: implementar clientes, tarjetas de fidelización y compras sin cliente.
- Propuesta: conservar el ID técnico, añadir código de negocio, separar la tarjeta en una entidad propia y usar una referencia nullable en pagos.
- Decisión: aceptada.
- Motivo: mantiene las referencias existentes y permite demostrar clientes sin tarjeta, tarjetas sin titular y compras anónimas.
- Verificación: compilación Java, prueba aislada de persistencia y consultas de `04_comprobaciones.sql`.

## Intervención 3 — comprobación de compilación

- Petición: validar el proyecto después de implementar.
- Propuesta: compilar todas las fuentes con JDK 21 usando `javac` y un directorio temporal.
- Decisión: aceptada.
- Resultado: compilación correcta tras corregir una referencia faltante a `buscarPorCodigo`.
