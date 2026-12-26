# Atropellalo

> El juego sigue en [La Combinada](https://github.com/fedemuntaabski/LACOMBINADA), hecho de nuevo en Godot: [se juega en el navegador](https://fedemuntaabski.github.io/LACOMBINADA/). Esta es la versión original en Java y ya no se actualiza.

Juego de supervivencia contra oleadas de zombies, hecho en Java con Swing. Manejás una camioneta en un estacionamiento, las armas disparan solas y en cada nivel elegís una mejora.

> **In English:** Atropellalo is a small top-down survivor game written in Java 17 and Swing. You drive a truck around a parking lot while your weapons fire on their own, pick an upgrade on every level and try to outlast the zombie waves and two bosses. The game itself is in Spanish.

![Una partida con varios enemigos](docs/partida.jpg)

## Cómo se juega

El objetivo es sobrevivir la mayor cantidad de oleadas en un estacionamiento sin obstáculos, más grande que la pantalla. Cada zombie que muere deja un orbe de experiencia; al juntar suficiente subís de nivel y elegís una de tres mejoras. No hay una oleada final: después de la 10 siguen llegando, cada vez más fuertes.

### Controles

| Acción | Teclas |
|---|---|
| Manejar | W, A, S, D o las flechas |
| Elegir una mejora | 1, 2 o 3; o moverse con las flechas (o A y D) y confirmar con Enter |
| Pausa, con las estadísticas de la partida | Esc |
| Reiniciar después de perder | R |

El menú principal, la pausa y las opciones también se usan con el mouse. Las mejoras se eligen con el teclado.

La camioneta gasta combustible mientras se mueve. Sin combustible no se detiene, pero va a la mitad de la velocidad. En el piso aparecen bidones de combustible y chatarra, que repara la camioneta. Subir de nivel también devuelve un poco de combustible.

### Armas

Empezás con la pistola y podés llevar hasta cuatro.

| Arma | Qué hace |
|---|---|
| Pistola | Dispara al enemigo más cercano, con buen alcance |
| Ametralladora ligera | Más daño por segundo que la pistola, con menos alcance |
| Escopeta | Abanico de perdigones, muy fuerte de cerca |
| Lanzagranadas | Explota en área; tira lento |
| Lanzallamas | Quema todo lo que está en un cono corto |
| Rifle de francotirador | Llega muy lejos, atraviesa varios enemigos y elige primero a los especiales |

Las mejoras suben daño, cadencia, cantidad de objetivos, radio de explosión, alcance o ángulo de la llama, además de la vida y la velocidad de la camioneta.

![El menú de mejoras al subir de nivel](docs/mejoras.jpg)

### Enemigos

| Zombie | Desde la oleada | Qué hace |
|---|---|---|
| Rápido | 1 | Corre; aguanta poco |
| Lento | 1 | Aguanta mucho y pega fuerte |
| Explosivo | 1 | Explota al morir |
| Escupidor | 3 | Tira ácido de lejos y deja charcos |
| Potenciador | 4 | Acelera y fortalece a los que tiene cerca |
| Portador | 6 | Al morir suelta zombies rápidos |

### Jefes

- **El Aplastador** (oleada 5): embiste en línea recta y golpea el piso.
- **El Infectador** (oleada 10): lleva una nube tóxica alrededor, deja pozas y explota al morir.

![El Aplastador en la oleada 5](docs/jefe.jpg)

## Descargar

Las versiones compiladas están en [Releases](https://github.com/fedemuntaabski/ATROPELLALO/releases). Hace falta Java 17 o posterior. El `.exe` no está firmado, así que Windows puede mostrar un aviso antes de abrirlo. El `.jar` se corre con `java -jar` seguido del nombre del archivo.

## Compilarlo

Requisitos: JDK 17 o posterior y Maven 3.6.3 o posterior.

```sh
git clone https://github.com/fedemuntaabski/ATROPELLALO.git
cd ATROPELLALO
mvn clean verify
java -jar target/Atropellalo-1.0.0.jar
```

`mvn clean verify` corre las pruebas y deja en `target/` el `.jar` y el `.exe`. Para jugar sin empaquetar:

```sh
mvn compile exec:java
```

## Cómo está hecho

El código está en `src/main/java/com/atropellalo/game`:

| Paquete | Contenido |
|---|---|
| `ui` | Ventana, menús, HUD y `GamePanel`, que maneja la partida |
| `entity`, `input`, `camera` | La camioneta, el teclado y la cámara |
| `enemy` | Zombies, jefes y el sistema de oleadas |
| `weapon`, `upgrade` | Armas, proyectiles y mejoras |
| `loot` | Combustible, chatarra y experiencia |
| `sprite`, `effect`, `sound` | Imágenes, explosiones, llamas y audio |
| `config`, `debug` | Los valores de balance (`GameConfig`) y las herramientas de depuración |

Todo corre en el hilo de eventos de Swing. Un `javax.swing.Timer` marca cada cuadro:

```mermaid
flowchart LR
    T[Timer, cada 14 ms] --> U[update]
    U --> J[Camioneta] --> B[Botín] --> E[Enemigos y oleadas] --> A[Armas] --> F[Efectos y cámara]
    F --> R[repaint: mapa, objetos, enemigos, camioneta, HUD y menús]
```

Durante la partida, F1 abre una consola (`help` lista los comandos: `god`, `clearwave`, `addxp`, `levelup`, `heal`, `addfuel`, `stopspawn`, `startspawn`) y F3 muestra la oleada y datos de rendimiento.

## Alcance

- Hay un solo mapa y dos jefes; después de la oleada 10 solo crecen las oleadas.
- No guarda partidas ni puntajes; solo los volúmenes, en la carpeta `.atropellalo` del usuario.
- La ventana es de 1280x720 y no se puede agrandar.
- En Linux la integración continua compila y corre las pruebas, pero el juego no se probó jugando ni ahí ni en macOS.

Para el audio MP3 usa tres librerías, con la licencia que declara su POM:

| Librería | Versión | Licencia |
|---|---|---|
| mp3spi | 1.9.5.4 | LGPL 2.1 |
| JLayer | 1.0.1.4 | LGPL 2.1 |
| tritonus-share | 0.3.7.4 | LGPL 2.1 |

Hecho por pasatiempo entre dos amigos, en 2025.
