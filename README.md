# GimberPang

Práctica 1 de **Programación Avanzada** (2º curso · Curso 2026–2027) — Versión jugable en Java (Swing/AWT) del clásico arcade *Pang (1989)* diseñada con arquitectura **MVC** y patrones de diseño orientados a objetos.

**Autores:**
- **Manuel Benites Rojas**
- **Carlos Eduardo Martínez Rodríguez**

---

## Arquitectura y patrones de diseño

El proyecto sigue una arquitectura **Modelo–Vista–Controlador (MVC)** estricta:

- **`vista`** (`VistaDeJoc`, `ZonaDeJoc`): ventana Swing (`JFrame`) y panel de dibujo (`JPanel`) suscrito al modelo como `Observador`. La vista nunca modifica el estado del juego.
- **`controlador`** (`ControladorDeJoc`, `GestorDeDibuix`): captura teclado y botones del HUD, ejecuta el bucle principal a ~60 FPS y gestiona la caché de imágenes PNG.
- **`model`** (`IModelDeJoc`, `ListModelDeJoc`, `Observador`, `SpriteFactory`): concentra todo el estado del juego, la colección polimórfica `vEntes`, las generaciones por ticks, las colisiones, las oleadas por nivel y las notificaciones a observadores.
- **`sprites`** (`Sprite`, `SpriteAnimat`, `Esfera`, `EsferaL`, `EsferaR`, `GimberBoy`, `Arpon`, `NaveEspacial`, `Alimento`, `Fondo`, `Marcador`, `EstrategiaMoviment` y 6 estrategias concretas): jerarquía polimórfica de entidades y algoritmos de movimiento intercambiables.

**Patrones aplicados:**
- **Singleton**: `ListModelDeJoc` (con `getInstancia()` `synchronized` para seguridad frente a concurrencia entre el EDT de Swing y `joc-thread`) y `GestorDeDibuix`.
- **Observer propio**: interfaz `model.Observador` implementada por `ZonaDeJoc` (sin usar la obsoleta `java.util.Observable`).
- **Strategy**: `EstrategiaMoviment` y sus 6 implementaciones (`MovimentTeclat`, `MovimentVerticalAscendent`, `ParabolicoRebote`, `MovimentLineal`, `CaidaConParada`, `MovimentEstatic`), con cambio en caliente sobre `NaveEspacial` al recoger un `Alimento`.
- **Factory Method**: `SpriteFactory` como único punto de creación de los sprites dinámicos en partida.

---

## Estructura del proyecto

```text
GimberPang/
├── src/
│   ├── vista/          # VistaDeJoc (JFrame) y ZonaDeJoc (JPanel / Observador)
│   ├── controlador/    # ControladorDeJoc (input + bucle ~60 FPS) y GestorDeDibuix
│   ├── model/          # IModelDeJoc, ListModelDeJoc, Observador, SpriteFactory
│   └── sprites/        # Jerarquía Sprite + EstrategiaMoviment y estrategias concretas
├── recursos/           # Imágenes PNG cargadas por GestorDeDibuix
├── doc/
│   ├── Memoria_Practica1_GimberPang_firmada.pdf  # Memoria completa firmada
│   ├── Memoria_Practica1_GimberPang.md           # Fuente Markdown de la memoria
│   ├── GimberPang.drawio / .svg / .png           # Diagrama UML de clases final
│   ├── capturas/                                 # Capturas de ejecución y verificación
│   └── javadoc/                                  # Documentación HTML (0 avisos)
└── README.md
```

---

## Compilación y ejecución

**Requisitos:** JDK 21 o superior.  
Ejecutar siempre **desde la raíz del proyecto** (`GimberPang/`) para que carguen las imágenes de `recursos/`.

```bash
# Compilar
javac -d out -cp src src/vista/VistaDeJoc.java src/sprites/*.java src/model/*.java src/controlador/*.java

# Ejecutar
java -cp out vista.VistaDeJoc
```

### Generación de Javadoc (0 avisos)

```bash
javadoc -d doc/javadoc -subpackages vista controlador model sprites -sourcepath src
```

---

## Controles

| Tecla / Botón | Acción |
|---|---|
| `←` / `→` o `A` / `D` | Mover a GimberBoy por el suelo |
| `ESPACIO` | Empezar partida (en inicio) / Disparar arpón (máximo 1 activo) |
| `ENTER` | Empezar partida / Reintentar (`Try Again` en Game Over) |
| `P` / `ESC` o botón **Pausa** | Pausar / Reanudar |
| `R` o botón **Reiniciar** | Reiniciar partida |

---

## Documentación

- **Memoria firmada (PDF):** [`doc/Memoria_Practica1_GimberPang_firmada.pdf`](doc/Memoria_Practica1_GimberPang_firmada.pdf)
- **Diagrama UML final:** [`doc/GimberPang.png`](doc/GimberPang.png) (editable en [`doc/GimberPang.drawio`](doc/GimberPang.drawio))
- **Javadoc HTML:** [`doc/javadoc/index.html`](doc/javadoc/index.html)
