# Práctica 1 — GimberPang: POO, Patrones de Diseño y Arquitectura MVC

**Asignatura:** Programación Avanzada (2º curso · Curso 2026–2027)  
**Proyecto:** GimberPang (Java Swing/AWT, arquitectura MVC y patrones de diseño)  
**Autores:**
- Manuel Benites Rojas
- Carlos Eduardo Martínez Rodríguez

**Fecha:** 20 de diciembre de 2026

---

## Índice

1. [Diagrama UML de clases del diseño final](#1-diagrama-uml-de-clases-del-diseño-final)
2. [Justificación de diseño (MVC y patrones)](#2-justificación-de-diseño-mvc-y-patrones)
   - [2a. El flujo MVC en nuestro código](#2a-el-flujo-mvc-en-nuestro-código)
   - [2b. Fichas de decisión de diseño](#2b-fichas-de-decisión-de-diseño)
   - [2c. Experimento de verificación del patrón Observer (`notificar()` comentado)](#2c-experimento-de-verificación-del-patrón-observer-notificar-comentado)
3. [Documentación Javadoc y verificación](#3-documentación-javadoc-y-verificación)
4. [Manual de compilación, ejecución y capturas](#4-manual-de-compilación-ejecución-y-capturas)
5. [Reparto del trabajo, limitaciones y mejoras](#5-reparto-del-trabajo-limitaciones-y-mejoras)

---

## 1. Diagrama UML de clases del diseño final

El diagrama completo de clases del diseño final se encuentra también a tamaño completo en la carpeta `doc/` en formato editable ([`GimberPang.drawio`](GimberPang.drawio)), vectorial ([`GimberPang.svg`](GimberPang.svg)) e imagen ([`GimberPang.png`](GimberPang.png)).

![Diagrama UML de clases final de GimberPang](GimberPang.png)

### Resumen de capas MVC y participantes de cada patrón

| Capa / Paquete | Clase / Interfaz | Rol en MVC / Patrón de diseño |
|---|---|---|
| **`vista`** | `VistaDeJoc` | `«View»` — Contenedor Swing de alto nivel (`JFrame`) que aloja `ZonaDeJoc`. |
| **`vista`** | `ZonaDeJoc` | `«View, ConcreteObserver»` — Panel de pintado (`JPanel`) suscrito al modelo vía `Observador`. |
| **`controlador`** | `ControladorDeJoc` | `«Controller»` — Captura teclado/botones (`KeyListener`, `ActionListener`) y ejecuta el bucle a ~60 FPS (`Runnable`). |
| **`controlador`** | `GestorDeDibuix` | `«Singleton»` — Caché única de recursos PNG cargados desde `recursos/`. |
| **`model`** | `IModelDeJoc` | `«interface»` — Contrato público del Modelo hacia Controlador y Vista. |
| **`model`** | `Observador` | `«interface, Observer»` — Contrato propio del patrón Observer (`actualizar()`). |
| **`model`** | `ListModelDeJoc` | `«Singleton, Subject»` — Estado único del juego, colección polimórfica `vEntes`, ticks, colisiones y notificaciones. |
| **`model`** | `EstatJoc` | `«enumeration»` — Ciclo de vida de la partida (`INICI`, `JUGANT`, `PAUSAT`, `GAME_OVER`). |
| **`model`** | `SpriteFactory` | `«Factory Method»` — Único punto de instanciación de sprites dinámicos generados en partida. |
| **`sprites`** | `Sprite` *(abstract)* | `«Context»` — Raíz de la jerarquía polimórfica; compone `EstrategiaMoviment`. |
| **`sprites`** | `Fondo`, `Marcador` | Sprites estáticos no colisionables (`MovimentEstatic`). |
| **`sprites`** | `SpriteAnimat` *(abstract)* | Clase intermedia para todos los sprites con movimiento activo. |
| **`sprites`** | `GimberBoy`, `Arpon`, `NaveEspacial`, `Alimento` | Entidades animadas concretas del juego. |
| **`sprites`** | `Esfera` *(abstract)* → `EsferaL`, `EsferaR` | Clase intermedia para esferas parabólicas con colisión circular y división polimórfica. |
| **`sprites`** | `EstrategiaMoviment` | `«interface, Strategy»` — Contrato de movimiento (`moure(Sprite)`). |
| **`sprites`** | `MovimentTeclat`, `MovimentVerticalAscendent`, `ParabolicoRebote`, `MovimentLineal`, `CaidaConParada`, `MovimentEstatic` | `«ConcreteStrategy»` — Las 6 estrategias concretas de movimiento intercambiables. |

---

## 2. Justificación de diseño (MVC y patrones)

### 2a. El flujo MVC en nuestro código

En GimberPang la separación entre **Modelo**, **Vista** y **Controlador** es estricta: la vista nunca altera el estado del juego y el controlador nunca dibuja en pantalla. El recorrido completo desde una acción del usuario hasta que la ventana se actualiza es el siguiente:

1. **Entrada del usuario (Vista → Controlador):** El usuario pulsa una tecla sobre el panel `ZonaDeJoc` (por ejemplo, flecha derecha `→`, `ESPACIO` para disparar o `P` para pausar) o hace clic en los botones del HUD (`Pausa` / `Try Again`, configurados con `setFocusable(false)` para no robar el foco de teclado). `ControladorDeJoc`, registrado como `KeyListener` y `ActionListener` sobre `ZonaDeJoc`, captura el evento.
2. **Traducción a operaciones del Modelo (Controlador → Modelo):** `ControladorDeJoc` no modifica coordenadas ni vidas; se limita a obtener la instancia única `ListModelDeJoc.getInstancia()` y delegar la intención del usuario en métodos del contrato `IModelDeJoc`: `teclaEsquerra(boolean)`, `teclaDreta(boolean)`, `disparar()`, `comencarPartida()`, `alternarPausa()` o `reiniciarJoc()`. Paralelamente, el hilo `joc-thread` del propio `ControladorDeJoc` invoca `animarJoc()` cada ~16 ms (~60 FPS).
3. **Actualización del estado (Modelo y Sprites):** Dentro de `ListModelDeJoc.animarJoc()`, si el estado es `EstatJoc.JUGANT`, se recorre la colección polimórfica `vEntes` llamando a `s.animar()` (cada sprite delega su desplazamiento en su `EstrategiaMoviment`), se retiran los sprites muertos, se generan entidades periódicas mediante `SpriteFactory` (nave, alimento y pareja de esferas) y se ejecuta `gestorColisions()` (impactos del arpón, división de `EsferaL`, pérdida de vidas, bonus y cambio de estrategia en caliente de `NaveEspacial`, oleadas y `GAME_OVER`).
4. **Notificación reactiva (Modelo → Vista mediante Observer):** Al concluir `animarJoc()` y tras cada cambio relevante (pulsación de tecla, disparo, pausa o reinicio), `ListModelDeJoc` invoca `notificar()`, que recorre `observadors` y llama a `actualizar()` sobre cada `Observador` suscrito.
5. **Repintado pasivo (Vista → Modelo):** `ZonaDeJoc` implementa `Observador`. Su método `actualizar()` sincroniza el texto/estado de los botones del HUD en el EDT de Swing (`SwingUtilities.invokeLater`) y solicita el repintado con `repaint()`. Swing invoca entonces `ZonaDeJoc.paintComponent(Graphics g)`, que únicamente delega el dibujo en `ListModelDeJoc.getInstancia().pintarJoc(g2)`. El modelo recorre `vEntes` llamando a `s.pintar(g2)` (que a su vez delega en `GestorDeDibuix` o `Graphics2D` en las esferas) y finalmente dibuja `marcador.pintarOverlay(g2)` para que las pantallas de instrucciones, pausa o `GAME OVER` queden siempre visibles por encima de los sprites.

---

### 2b. Fichas de decisión de diseño

#### Ficha 1 — Jerarquía polimórfica de sprites y clases intermedias
```text
DECISION:      Organizar los sprites en tres niveles de abstraccion: Sprite (raiz abstracta) ->
               SpriteAnimat (intermedia para elementos moviles) -> Esfera (intermedia para las
               bolas parabolicas) -> subclases concretas; dejando Fondo y Marcador como hijos
               directos de Sprite con colision() devolviendo siempre false.
ALTERNATIVA:   Una jerarquia plana donde las 8 clases concretas heredasen directamente de Sprite,
               duplicando el dibujado radial, la colision circular y la construccion de
               ParabolicoRebote en EsferaL y EsferaR.
JUSTIFICACION: Subir posicion, dimension, estado vital, clave de imagen, estrategia de movimiento
               y colision simetrica a Sprite maximiza la reutilizacion y elimina codigo duplicado.
               La clase intermedia Esfera concentra el comportamiento compartido real (dibujo con
               degradado radial, colision circular y contrato abstracto dividir()/getPunts()), de
               modo que el modelo trata a todas las entidades polimorficamente como Sprite o Esfera
               sin acoplarse a EsferaL/EsferaR (extensibilidad y principio abierto/cerrado: añadir
               una esfera mediana seria una subclase de unas 15 lineas sin tocar ListModelDeJoc).
```

#### Ficha 2 — Patrón Singleton en el Modelo (`ListModelDeJoc`)
```text
DECISION:      Implementar ListModelDeJoc como Singleton con constructor privado y metodo estatico
               public static synchronized ListModelDeJoc getInstancia().
ALTERNATIVA:   Instanciar ListModelDeJoc en VistaDeJoc y pasar su referencia por constructor a
               ZonaDeJoc, ControladorDeJoc y Marcador; o implementar getInstancia() sin synchronized.
JUSTIFICACION: En el juego solo puede existir un unico estado de partida consistente al que acceden
               Vista, Controlador y Marcador (integridad). Ademas, el metodo es synchronized porque
               acceden concurrentemente dos hilos reales: el hilo de interfaz Swing (EDT) y el hilo
               del bucle del juego (joc-thread). Sin synchronized, una condicion de carrera en el
               arranque podria crear dos instancias distintas del modelo, rompiendo la robustez del
               sistema.
```

#### Ficha 3 — Patrón Observer propio (`model.Observador`) frente a `java.util.Observable`
```text
DECISION:      Definir nuestra propia interfaz model.Observador (con actualizar()) y la gestion de
               suscriptores (suscriure(Observador) y notificar()) en ListModelDeJoc, haciendo que
               ZonaDeJoc la implemente.
ALTERNATIVA:   Extender java.util.Observable e implementar java.util.Observer de la biblioteca
               estandar de Java, o bien llamar directamente a zona.repaint() desde ListModelDeJoc.
JUSTIFICACION: Llamar directamente a ZonaDeJoc desde el modelo crearia acoplamiento directo del
               Modelo hacia la Vista y romperia MVC. Por otro lado, java.util.Observable esta
               deprecada desde Java 9 y, al ser una clase y no una interfaz, obligaria a consumir
               la unica herencia simple disponible en Java. Con nuestra interfaz Observador
               reducimos el acoplamiento (el modelo solo conoce el contrato Observador), ganamos
               extensibilidad (podriamos suscribir un modulo de sonido o un marcador externo sin
               tocar el modelo) y evitamos ConcurrentModificationException iterando una copia de
               la lista de observadores al notificar (robustez).
```

#### Ficha 4 — Patrón Strategy para los movimientos (`EstrategiaMoviment`)
```text
DECISION:      Encapsular los 6 algoritmos de movimiento en clases concretas que implementan
               EstrategiaMoviment (MovimentTeclat, MovimentVerticalAscendent, ParabolicoRebote,
               MovimentLineal, CaidaConParada y MovimentEstatic). Sprite compone su estrategia y
               delega animar() en estrategia.moure(this).
ALTERNATIVA:   Programar el movimiento dentro del metodo animar() sobreescrito en cada subclase de
               Sprite mediante herencia pura.
JUSTIFICACION: Los movimientos son comportamientos intercambiables: con herencia pura, la fisica
               parabolica estaria duplicada o rigida, y cambiar el movimiento de una nave en tiempo
               de ejecucion exigiria condicionales dentro de NaveEspacial. Con Strategy,
               ParabolicoRebote se escribe una sola vez y la comparten EsferaL y EsferaR con
               instancias independientes (reutilizacion y cohesion); añadir un movimiento nuevo no
               modifica ningun sprite existente (extensibilidad / abierto-cerrado). Como prueba en
               vivo (Parte D2), al recoger GimberBoy un Alimento, ListModelDeJoc cambia en caliente
               la estrategia de las NaveEspacial activas a CaidaConParada mediante setEstrategia()
               sin modificar una sola linea de NaveEspacial.
```

#### Ficha 5 — Patrón Factory Method (`SpriteFactory`)
```text
DECISION:      Centralizar en model.SpriteFactory la creacion de todos los sprites dinamicos de la
               partida (arpones, naves, alimentos y esferas en oleadas, refuerzos y divisiones)
               mediante crear(tipo, x, y) y su sobrecarga crear(tipo, x, y, vx, vyInicial).
ALTERNATIVA:   Instanciar directamente con new Arpon(...), new NaveEspacial(...), new EsferaR(...)
               repartidos por animarJoc(), disparar(), llançarOleada() y EsferaL.dividir().
JUSTIFICACION: Concentrar el new en una unica fabrica desacopla al modelo de los constructores
               concretos de los sprites (menor acoplamiento) y facilita cambiar parametros de
               creacion o incorporar nuevos tipos de entidades (por ejemplo, arpon doble o nuevos
               enemigos) en un solo lugar sin dispersar cambios por el modelo (extensibilidad y
               mantenibilidad).
```

#### Ficha 6 — Colisión circular simétrica, división de esferas y recorrido seguro (`snapshot`)
```text
DECISION:      Implementar colision(Sprite s) en Sprite de forma simetrica mediante
               toca(s.getBounds()) && s.toca(getBounds()), redefiniendo toca(Rectangle) en Esfera
               con distancia centro-rectangulo; delegar la division en esfera.dividir(factory) con
               salto inicial vy = -9; y recorrer siempre una copia (snapshot) de vEntes.
ALTERNATIVA:   Usar solo intersecciones rectangulares (Rectangle.intersects), comprobar instanceof
               EsferaL en el modelo para dividir, e iterar directamente sobre vEntes.
JUSTIFICACION: La colision simetrica garantiza que tanto arpon.colision(esfera) como
               heroi.colision(esfera) apliquen la forma circular de la bola, evitando muertes
               injustas por esquinas transparentes (robustez). Delegar dividir(factory) en Esfera
               aplica polimorfismo puro (el modelo no pregunta si es EsferaL o EsferaR) y añadir el
               salto inicial vy = -9 reproduce fielmente la mecanica arcade del Pang. Recorrer un
               snapshot evita ConcurrentModificationException al añadir las esferas hijas durante
               la iteracion y el break impide que un mismo arpon destruya dos esferas en un solo
               fotograma (integridad).
```

#### Ficha 7 — Decisiones propias: física de impulso fijo, topes en ticks y estados de partida (`EstatJoc`)
```text
DECISION:      (1) Usar impulso fijo al tocar el suelo en ParabolicoRebote (EsferaL: impuls=-24 ->
               276 px; EsferaR: impuls=-17 -> 136 px) verificado aritmeticamente en 300 fotogramas.
               (2) Mantener los intervalos de ticks del enunciado (25/30/300) con topes simultaneos
               en pantalla (MAX_NAUS=1, MAX_ALIMENTS=2, MAX_ESFERES=8) y reiniciar ticks = 0 al
               subir de nivel para que cada oleada F2 arranque siempre con exactamente N EsferaL.
               (3) Añadir el enum EstatJoc (INICI, JUGANT, PAUSAT, GAME_OVER) en el modelo junto
               con pantalla inicial de controles, pausa y Try Again.
ALTERNATIVA:   Invertir velocidad (vy = -vy) al rebotar; generar naves cada 0,4 s sin tope; y
               arrancar el juego inmediatamente sin instrucciones ni pausa ni reinicio.
JUSTIFICACION: Con vy = -vy y aritmetica entera, las esferas cambian de altura de bote con el
               tiempo; el impulso fijo garantiza arcos identicos y estables (robustez). Los topes
               en los ticks cumplen las cadencias del enunciado sin saturar la escena a 60 FPS.
               Modelar el ciclo de vida con EstatJoc dentro de ListModelDeJoc y pintar los overlays
               al final de pintarJoc() mejora la usabilidad manteniendo 100% la arquitectura MVC.
```

---

### 2c. Experimento de verificación del patrón Observer (`notificar()` comentado)

Para comprobar empíricamente que el patrón **Observer** es el mecanismo que mantiene sincronizada la Vista con el Modelo:

1. Comentamos temporalmente la llamada a `notificar();` al final de `ListModelDeJoc.animarJoc()`.
2. Al ejecutar la aplicación e iniciar la partida, el hilo `joc-thread` continúa ejecutando `animarJoc()` 60 veces por segundo internamente (las coordenadas de las esferas avanzan, se producen colisiones y las vidas llegan a 0), pero `ZonaDeJoc.actualizar()` deja de recibir avisos y no solicita `repaint()`.
3. **Resultado observado:** la ventana queda completamente **congelada** en el último fotograma pintado aunque la lógica del juego siga avanzando por dentro. Al descomentar `notificar();`, el refresco a ~60 FPS vuelve de inmediato.

![Experimento del patrón Observer con notificar() comentado](capturas/00_experimento_observer_congelado.png)

*Figura 1. Comprobación del patrón Observer: con `notificar()` comentado en `animarJoc()`, la vista queda congelada aunque el modelo siga avanzando internamente (obsérvese `VIDAS: 2`, la nave y los alimentos generados).*

---

## 3. Documentación Javadoc y verificación

Todas las clases e interfaces públicas de los cuatro paquetes (`vista`, `controlador`, `model` y `sprites`) cuentan con comentarios Javadoc completos en el código fuente:

- **Comentarios de clase/interfaz:** describen qué responsabilidad cumple cada clase dentro de la arquitectura MVC y qué papel juega en los patrones de diseño aplicados, incluyendo las etiquetas `@author Manuel Benites Rojas`, `@author Carlos Eduardo Martinez Rodriguez` y `@version 1.0`.
- **Comentarios de métodos, constructores y constantes públicas:** explican el *para qué* de cada operación (sin repetir el código literalmente), documentando todos los parámetros (`@param`), valores de retorno (`@return`) y excepciones (`@throws`). Destaca la documentación detallada en `ListModelDeJoc.getInstancia()` sobre por qué el Singleton requiere `synchronized` ante la concurrencia entre el EDT de Swing y `joc-thread`.
- **Verificación sin avisos:** se ha generado la documentación HTML desde la raíz del proyecto mediante el comando indicado en la guía:

```bash
javadoc -d doc/javadoc -subpackages vista controlador model sprites -sourcepath src
```

La ejecución finalizó con **0 errores y 0 avisos (warnings)**, generando la web completa en `doc/javadoc/index.html`.

![Ejecución de javadoc sin avisos ni errores](capturas/05_javadoc_sin_avisos.jpg)

*Figura 2. Verificación por terminal de la generación del Javadoc de los cuatro paquetes con 0 avisos y 0 errores.*

---

## 4. Manual de compilación, ejecución y capturas

### Requisitos
- **Java Development Kit (JDK):** JDK 21 o superior (probado en macOS con OpenJDK 25 LTS, 100% compatible con JDK 21).
- **Sistema operativo probado:** macOS (también compatible con Windows y Linux al usar solo Java estándar + Swing/AWT).
- **Importante:** la ejecución debe lanzarse **siempre desde la carpeta raíz del proyecto** (`GimberPang/`) para que `GestorDeDibuix` encuentre la carpeta `recursos/` mediante rutas relativas.

### Compilación y ejecución por terminal

Desde la raíz del proyecto (`GimberPang/`):

```bash
# 1. Compilar todos los paquetes en la carpeta out/
javac -d out -cp src src/vista/VistaDeJoc.java src/sprites/*.java src/model/*.java src/controlador/*.java

# 2. Ejecutar el juego
java -cp out vista.VistaDeJoc
```

*(Alternativa directa del esqueleto sin carpeta `out/`: `javac -cp src src/vista/VistaDeJoc.java` y `java -cp src vista.VistaDeJoc`.)*

### Ejecución desde VS Code / IntelliJ IDEA
1. Abrir la carpeta raíz del proyecto (`GimberPang/`) en el IDE (no la subcarpeta `src/`).
2. En IntelliJ IDEA, asegurarse de que `src/` esté marcada como *Sources Root* (ya configurado en `.idea/GimberPang.iml`). En VS Code, tener instalada la extensión *Extension Pack for Java*.
3. Abrir el archivo `src/vista/VistaDeJoc.java`, localizar el método `public static void main(String[] args)` y pulsar el botón **Run**.

### Controles del juego

| Control | Acción |
|---|---|
| `←` / `→` o `A` / `D` | Mover a GimberBoy por el suelo (pulsando ambas a la vez queda quieto) |
| `ESPACIO` | Empezar partida (en pantalla inicial) / Disparar arpón (máximo 1 en pantalla) |
| `ENTER` | Empezar partida (en pantalla inicial) / Reintentar (`Try Again` en Game Over) |
| `P` / `ESC` o botón **Pausa** | Pausar y reanudar la partida |
| `R` o botón **Reiniciar / Try Again** | Reiniciar la partida directamente |

### Capturas del juego en funcionamiento

![Pantalla inicial de instrucciones de GimberPang](capturas/01_pantalla_inicio.png)

*Figura 3. Pantalla inicial (`EstatJoc.INICI`) con las instrucciones de control y el botón `Jugar`.*

![Partida en curso con esferas, nave, alimentos y GimberBoy](capturas/02_juego_en_marcha.png)

*Figura 4. Partida en marcha (`EstatJoc.JUGANT`) mostrando `EsferaL`, `EsferaR`, `NaveEspacial`, `Alimento`, `GimberBoy` y el marcador superior.*

![Marcador en nivel 2 con esferas divididas y pantalla de pausa](capturas/03_nivel2_pausa.png)

*Figura 5. Marcador con `NIVEL: 2` (`PUNTOS: 275`, `VIDAS: 2`), nueva oleada de esferas y superposición del estado `PAUSA` con botón `Reanudar`.*

![Pantalla de GAME OVER con puntuación final y nivel alcanzado](capturas/04_game_over.png)

*Figura 6. Fin de partida (`GAME OVER`) con `PUNTOS: 775`, `NIVEL: 3` (oleada de exactamente 3 `EsferaL`), arpón, `NAU` tras cambio de estrategia y botón `Try Again`.*

---

## 5. Reparto del trabajo, limitaciones y mejoras

### Reparto del trabajo

El desarrollo se ha realizado de forma colaborativa mediante sesiones conjuntas de diseño, ramas en Git y revisiones cruzadas del código, de modo que ambos integrantes conocemos y podemos explicar cualquier parte del proyecto.

| Parte | Contenido | Responsable principal | Revisión / Apoyo |
|---|---|---|---|
| **Parte A** | Jerarquía polimórfica de sprites, física de esferas y colisión circular | Manuel Benites Rojas | Carlos Eduardo Martínez Rodríguez |
| **Parte B** | Modelo Singleton `ListModelDeJoc`, colección `vEntes`, ticks e input | Carlos Eduardo Martínez Rodríguez | Manuel Benites Rojas |
| **Parte C** | Patrón Observer propio (`model.Observador`) e integración con `ZonaDeJoc` | Ambos (sesión conjunta) | Revisión cruzada |
| **Parte D** | Patrón Strategy (`EstrategiaMoviment`, 6 estrategias y cambio en caliente D2) | Manuel Benites Rojas | Carlos Eduardo Martínez Rodríguez |
| **Parte E** | Patrón Factory Method (`SpriteFactory`) y limpieza de instanciaciones | Carlos Eduardo Martínez Rodríguez | Manuel Benites Rojas |
| **Parte F + UX** | Colisiones, oleadas, `GAME OVER`, pantalla inicial, pausa y `Try Again` | Ambos (sesión conjunta) | Revisión cruzada |
| **Memoria y UML** | Javadoc sin avisos, diagrama UML en draw.io, redacción y pruebas | Ambos (sesión conjunta) | Revisión cruzada |

*(Ajustar la tabla si queréis reflejar otro reparto exacto antes de firmar.)*

**Firmas de los integrantes:**

| Manuel Benites Rojas | Carlos Eduardo Martínez Rodríguez |
|---|---|
| *(Firma)* | *(Firma)* |

---

### Limitaciones conocidas

Reconocemos de forma transparente las siguientes simplificaciones de la versión actual:
1. **Recursos gráficos placeholder en `NaveEspacial` y `Fondo`:** la carpeta `recursos/` del esqueleto no incluye un PNG específico para la nave ni para el fondo, por lo que `NaveEspacial` utiliza el placeholder por clave `"NAU"` de `GestorDeDibuix` y `Fondo` dibuja un fondo sólido con franja de suelo.
2. **Sin efectos de sonido integrados:** aunque existen archivos `.au` en `recursos adicionales/`, no se ha conectado todavía un reproductor de audio `javax.sound.sampled`.
3. **Sin persistencia de récords:** la puntuación se muestra durante la partida y en `GAME OVER`, pero no se guarda un historial de puntuaciones máximas al cerrar la aplicación.

---

### Mejoras futuras y patrones de diseño aplicables

Si dispusiéramos de más tiempo, plantearíamos las siguientes ampliaciones aplicando patrones del Tema 1:

1. **Sistema de audio desacoplado (patrón Observer):** crear un `GestorDeSo` que implemente `Observador` (o un observador de eventos de juego) suscrito a `ListModelDeJoc` para reproducir los sonidos de disparo, rebote, división de esfera y pérdida de vida sin ensuciar el modelo con código de `javax.sound.sampled`.
2. **Power-ups temporales para `GimberBoy` (patrón Decorator o Strategy):** añadir escudo protector (`EscutProteccio.png`) o doble arpón (`DArpo.png`) envolviendo al héroe o intercambiando su estrategia de disparo (`EstrategiaDispar`) en caliente al recoger objetos especiales, manteniendo el principio abierto/cerrado.
3. **Escenarios y niveles temáticos con fondos distintos (patrón Abstract Factory / Factory Method):** crear una fábrica de niveles que seleccione automáticamente el fondo (`Barcelona.png`, `Tokio.png`, `Saqqara.png`), los colores de las esferas y la configuración de cada oleada según el número de nivel.
4. **Gestión avanzada de estados de pantalla (patrón State):** si el juego incorporase menús de opciones, selección de dificultad y tabla de récords, sustituir el `enum EstatJoc` y los condicionales asociados por objetos de estado (`EstatInici`, `EstatJugant`, `EstatPausat`, `EstatGameOver`) que encapsulen el comportamiento y el renderizado propio de cada pantalla.
