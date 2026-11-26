# Tarea 27 - La palabra más larga UDP
Franco Naraza
## Descripción

El programa está formado por un cliente y un servidor que se
comunican mediante UDP.

El cliente solicita varias palabras al usuario y las envía
al servidor. El servidor busca la palabra más larga y devuelve
la palabra junto con su longitud.

## Estructura del proyecto

- cliente.java: solicita las palabras, las envía al servidor
  y recibe la respuesta.
- servidor.java: recibe las palabras, calcula la más larga
  y responde al cliente.

## Formato de comunicación

Las palabras se envían en un único datagrama UDP como una
cadena de texto codificada en UTF-8.

Se ha elegido separar las palabras mediante espacios porque
es un formato sencillo de introducir y procesar.

Por ejemplo, el cliente envía:

```text
minecraft valorant gta counterstrike
```

El servidor separa las palabras utilizando `split("\\s+")`
y compara sus longitudes.

La respuesta del servidor tiene el siguiente formato:

```text
palabra mas larga: counterstrike | longitud: 13
```

En caso de que varias palabras tengan la misma longitud,
se devuelve la primera que tenga la longitud máxima.

## Configuración

- Protocolo: UDP.
- Dirección del servidor: localhost.
- Puerto: 6666.
- Tamaño máximo del mensaje enviado: 1024 bytes.
- Tiempo de espera: 2000 milisegundos.
- Número máximo de reintentos: 3.

## Funcionamiento

1. Se ejecuta el servidor.
2. Se ejecuta el cliente.
3. El usuario introduce varias palabras separadas por espacios.
4. El cliente envía las palabras mediante un datagrama UDP.
5. El servidor recibe las palabras y busca la más larga.
6. El servidor responde utilizando `getAddress()` y `getPort()`.
7. El cliente recibe y muestra el resultado.

## Control de reintentos

El cliente espera un máximo de dos segundos para recibir
la respuesta del servidor.

Si no recibe respuesta, realiza hasta tres reintentos
adicionales al envío inicial.

Si después de los tres reintentos sigue sin recibir respuesta,
muestra el mensaje:

```text
Servidor no disponible
```

El programa finaliza después de aproximadamente ocho segundos
si el servidor no responde.

## Pruebas

### Servidor disponible

Entrada:

```text
minecraft valorant gta counterstrike
```

Resultado:

```text
palabra mas larga: counterstrike | longitud: 13
```

### Servidor no disponible

Se ejecuta el cliente sin arrancar el servidor.

Resultado:

```text
reintento 1 de 3
reintento 2 de 3
reintento 3 de 3
Servidor no disponible
```

### Palabras de igual longitud

Entrada:

```text
gato perro coche
```

Resultado esperado:

```text
palabra mas larga: perro | longitud: 5
```

### Entrada vacía

Si el usuario no introduce ninguna palabra, el cliente
muestra un mensaje de aviso y finaliza.

## Declaración del uso de la IA

>Para realizar esta tarea, he utilizado la inteligencia artificial
como herramienta de apoyo (Claude). Le proporcioné las tareas anteriores
realizadas en clase y cuando tenía una duda pequeña se la preguntaba, al ser pequeñas las preguntas no tuve un prompt en especifico salvo el hecho de pasarle las tareas para tenerlas de guía.

>También he consultado los repositorios de algunos compañeros
para comparar diferentes formas de implementar la comunicación
UDP, el tratamiento de las palabras y el control de los reintentos.

>Con estas referencias y la ayuda de la IA, he desarrollado
la solución de forma progresiva, dividiendo la implementación
en varios commits e incorporando las funcionalidades necesarias
para cumplir los requisitos del enunciado.
