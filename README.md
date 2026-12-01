# Base de datos MySQL con Docker Compose

## Demostracion de productos

La validacion de productos y el calculo de importes se pueden ejecutar sin MySQL:

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out DemoProductos
```

La demostracion muestra un producto envasado, uno a granel, sus importes redondeados a dos decimales y el rechazo de `1.5` unidades envasadas.

El servicio `mysql` utiliza MySQL 8.4, crea la base de datos `gasolinera` y conserva los datos en el volumen Docker `mysql_data`. También se incluye Adminer, una interfaz web open source y ligera para administrar MySQL.

## Puesta en marcha

1. Copiar `.env.example` como `.env` y cambiar las dos contraseñas.
2. Ejecutar:

```powershell
docker compose up -d
```

3. Comprobar el estado:

```powershell
docker compose ps
docker compose logs -f mysql
```

Adminer queda disponible en `http://localhost:${ADMINER_PORT}` (por defecto, `http://localhost:8080`). En el formulario de acceso utiliza `mysql` como servidor, junto con `MYSQL_USER`, `MYSQL_PASSWORD` y `MYSQL_DATABASE` de `.env`.

Los scripts `.sql` de `sql/` se ejecutan automáticamente, en orden alfabético, solo al inicializar el volumen por primera vez. Para conectarse desde el equipo anfitrión se puede usar `localhost`, el puerto indicado por `MYSQL_PORT`, el usuario `MYSQL_USER` y la base `MYSQL_DATABASE`.

Para detener el servicio conservando los datos:

```powershell
docker compose down
```

No ejecutar `docker compose down -v` salvo que se quiera eliminar también el volumen y todos los datos de MySQL.
