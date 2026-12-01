# Plan — 03 clientes

- Estado: pendiente de aprobación
- Modo: manual
- Fecha de revisión: 2026-12-01
- Fuentes: `research.md`, `requirements/03-clientes.md`, `context.md`, `style.md`, `AGENTS.md`, `deliverables/SPEC.md`
- Git HEAD revisado: `724d46a8dd556df20b28de46921bd1add2548852`
- Cambios locales relevantes: ninguno al iniciar.

## Alcance

Implementar únicamente clientes, tarjetas de fidelización y compras sin cliente del requerimiento 03. No implementar productos, proveedores, campañas, devoluciones, incidencias, historial de precios ni CRUD JDBC.

## Diseño previsto

- Mantener `Cliente.id` como identificador técnico para compatibilidad y añadir un código de cliente de negocio único.
- Mantener una entidad `TarjetaFidelizacion` independiente, con número único, fecha de emisión y fecha de asignación opcional; la asignación será opcional y uno a uno.
- Hacer opcionales los medios de contacto y documentar la regla elegida: teléfono o correo debe estar informado.
- Representar una compra/pago anónimo con cliente opcional. Las compras asociadas seguirán verificando que el cliente exista.
- Persistir las tarjetas junto con los datos de clientes en un archivo JSON compatible con la estrategia actual, sin introducir bibliotecas ni cambiar el parser manual.
- Añadir comentarios pedagógicos en las clases y validaciones nuevas, explicando el funcionamiento y la decisión de diseño cuando sea relevante.

## Pasos de implementación

1. **Ampliar el modelo Java**
   - Actualizar `Cliente` con el código de negocio y los contactos definidos.
   - Crear `TarjetaFidelizacion` y el contenedor/lista necesario para persistir clientes y tarjetas.
   - Mantener constructores o lectura compatibles con los datos existentes cuando sea posible.
   - Relación con aceptación: código distinto del identificador técnico, contactos y tarjetas independientes.

2. **Implementar validaciones y gestión**
   - Validar código único, nombre, contactos y normalización de valores.
   - Añadir alta de tarjetas antes de asignarlas y asignación/liberación con las reglas uno a uno.
   - Permitir registrar una compra/pago sin cliente y conservar la validación cuando se indique uno.
   - Relación con aceptación: clientes con/sin tarjeta, tarjetas sin titular y compras anónimas.

3. **Actualizar persistencia sin regresiones**
   - Extender `Almacenamiento`, `AlmacenamientoJSON` y `JsonTraductor` para tarjetas y los nuevos campos.
   - Revisar `AlmacenamientoCSV`, `ClienteRepositoryCSV` y `MigraCSVToJson` para que los CSV antiguos sigan cargándose y no se sobrescriban durante migraciones.
   - Mantener pagos/clientes anteriores legibles y actualizar la memoria solo después de guardar correctamente.

4. **Integrar la consola**
   - Añadir opciones sencillas para registrar/listar clientes, registrar/listar/asignar tarjetas y registrar una compra anónima.
   - Mostrar explícitamente clientes con tarjeta, clientes sin tarjeta y tarjetas sin asignar.
   - Mantener los flujos existentes de estaciones, empleados y pagos.

5. **Actualizar SQL incremental**
   - Añadir tablas de clientes y tarjetas, claves técnicas, códigos/números de negocio, contactos opcionales y restricción uno a uno.
   - Ajustar la relación de compra/pago para permitir `cliente_id` nulo cuando corresponda.
   - Añadir datos ficticios que demuestren las tres situaciones exigidas, respetando las dependencias de requisitos previos.
   - Añadir consultas válidas y comprobaciones de error separadas en `sql/04_comprobaciones.sql`.

6. **Actualizar entregables**
   - Añadir únicamente las secciones de clientes, tarjetas y compras anónimas en el modelo relacional, diccionario, modelo Java, reglas y comprobaciones.
   - Registrar las decisiones de diseño y la validación en `auditoria-ia.md`.
   - No modificar `deliverables/SPEC.md` ni documentar requisitos posteriores.

7. **Validar**
   - Compilar con `javac -encoding UTF-8 -d <directorio-temporal> src/*.java`.
   - Ejecutar una prueba aislada que cubra código único, contactos, compra anónima, tarjeta sin asignar, cliente sin tarjeta, asignación uno a uno y persistencia.
   - Verificar lectura de los datos JSON y CSV existentes y ausencia de regresiones en pagos.
   - Ejecutar SQL contra MySQL si el servicio está disponible; si no, registrar la validación no realizada.
   - Revisar `git diff --check` y actualizar `implementation.md` con resultados reales.

## Matriz de aceptación

| Criterio | Evidencia prevista |
|---|---|
| Cliente con código único, nombre y contacto | Entidad, gestor, validaciones, tabla y datos SQL |
| Medios de contacto opcionales documentados | Regla de validación y entregables |
| Compra sin cliente registrado | Modelo/persistencia, gestor, menú y comprobación |
| Tarjeta independiente con número y fechas | Entidad, almacenamiento, tabla y datos |
| Relación opcional uno a uno | Validación Java, `UNIQUE`, FK y casos de error |
| Código y número de tarjeta distintos del ID técnico | Modelo y diccionario de datos |
| Demostración de las tres situaciones | Datos SQL, JSON/prueba y salida de consola |
| Compatibilidad CSV/JSON y entregables actualizados | Compilación, carga/migración y documentación |

## Decisión requerida

El plan queda detenido para aprobación, conforme al modo manual. La ausencia de `requirements/00-alcance.md` está registrada como incertidumbre documental, no como bloqueo, porque el alcance general aplicable está definido por los documentos del proyecto ya existentes.
