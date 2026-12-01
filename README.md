# Bessons de Gravetat

Videojuego arcade de plataformas en 2D desarrollado en Java bajo el patrón arquitectónico **Modelo–Vista–Controlador (MVC)** como proyecto final de la asignatura **Programación Orientada a Objetos** en la Universidad Autónoma de Manizales (UAM).

## Descripción

En *Bessons de Gravetat* (Gemelos de Gravedad), controlas a dos gemelos unidos por una soga: el gemelo azul camina por el piso con gravedad normal (`+1`) y el gemelo amarillo se desplaza por el techo con gravedad invertida (`-1`). Ambos comparten un escenario industrial con huecos desfasados y plataformas flotantes donde pueden apoyarse por encima o colgarse por debajo según su gravedad.

### Características principales
- **Modos de juego:**
  - **1 Jugador:** control simultáneo de ambos gemelos.
  - **2 Jugadores (cooperativo local):** cada jugador controla un gemelo independiente, conectados por la soga (distancia máxima de 420 px) y compartiendo vidas, puntaje y potenciadores.
- **Mecánica de soga y rescate:** si uno de los gemelos cae en un hueco mientras su compañero sigue apoyado, queda colgado de la soga y puede ser rescatado mediante un salto del compañero.
- **Enemigos y coleccionables:** tres tipos de enemigos (`EnemigoCaminante`, `EnemigoTecho`, `EnemigoVolador`), cristales (`+25` pts), orbes de cambio (`+10` pts e intercambio de posición y gravedad entre gemelos) y power-ups (`ESCUDO` por 8 s y `TURBO` por 7 s, con `+50` pts por enemigo destruido).
- **Dificultad progresiva y Top 3:** la velocidad aumenta cada 10 segundos y los resultados se almacenan localmente en `data/historial.txt` (UTF-8) para mostrar el podio histórico.
- **Tolerancia a fallos de recursos:** si falta algún sprite o el sistema no cuenta con dispositivo de audio, las entidades usan figuras geométricas de respaldo y el sonido se omite sin detener el juego.

---

## Requisitos del sistema

- **Sistema operativo:** Windows 10/11, macOS o Linux con entorno gráfico de escritorio (X11/Wayland).
- **Java:** **JDK 21 o superior** con soporte gráfico (*headful* para Swing/AWT; en Linux, evitar variantes `-headless`).
- **Opcional:**
  - **IntelliJ IDEA** para abrir y ejecutar el proyecto directamente desde su configuración `.iml`.
  - **Steam Input** o **DS4Windows** si se desea jugar con mando mapeando las teclas del juego.

---

## Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/seranbena/ProyectoFinalPoo.git
cd ProyectoFinalPoo
```

### 2. Ejecutar desde la terminal

#### En Linux / macOS
```bash
mkdir -p out
javac -d out -sourcepath src $(find src -name "*.java")
java -cp out:resources com.gemelosgravedad.app.Main
```

#### En Windows (PowerShell)
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
$archivos = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out -sourcepath src $archivos
java -cp "out;resources" com.gemelosgravedad.app.Main
```

### 3. Ejecutar desde IntelliJ IDEA
1. Abrir la carpeta `ProyectoFinalPoo` en IntelliJ IDEA.
2. Verificar en **Project Structure** que el **Project SDK** sea **JDK 21** (o superior), con `src` marcado como *Sources* y `resources` como *Resources*.
3. Ejecutar la clase principal `com.gemelosgravedad.app.Main`.

---

## Controles

| Modo | Tecla | Acción |
| :--- | :--- | :--- |
| **1 Jugador** | `←` / `→` o `A` / `D` | Mueve ambos gemelos |
| **1 Jugador** | `Espacio` | Salto conjunto o rescate de soga |
| **2 Jugadores (P1)** | `A` / `D` y `W` | Mueve y salta / rescata (gemelo azul, piso) |
| **2 Jugadores (P2)** | `←` / `→` y `↑` | Mueve y salta / rescata (gemelo amarillo, techo) |
| **General** | `P` | Pausar / reanudar partida |
| **General** | `ESC` | Volver al menú principal |

---

## Estructura del proyecto

```text
src/com/gemelosgravedad/
├── app/          # Punto de entrada (Main)
├── controlador/  # Navegación, bucle de juego, entrada, hilos y puntajes
├── modelo/
│   ├── datos/      # Puntaje, Plataforma, Efecto, TipoPowerUp, RegistroPartida y FormatoTiempo
│   ├── entidades/  # Entidad, Jugador, enemigos, coleccionables y power-ups
│   ├── interfaces/ # Actualizable y Dibujable
│   └── juego/      # EstadoJuego, Marcador, PoderActivo, Nivel y colisiones
├── recursos/     # Carga de sprites, audio y localización de recursos
└── vista/        # VentanaPrincipal, PanelJuego, componentes, dibujadores y pantallas
```

---

## Documentación

La carpeta `javadoc/` contiene la documentación HTML y los diagramas UML generados con **UMLDoclet 2.3.4**. Para regenerarla desde el código fuente:

```bash
javadoc -quiet -encoding UTF-8 -sourcepath src -subpackages com.gemelosgravedad -d javadoc -docletpath ruta/al/umldoclet-2.3.4-full.jar -doclet nl.talsmasoftware.umldoclet.UMLDoclet --create-puml-files
```

---

## Autor y créditos

- **Autor:** Sergio Andrés Naranjo Benavides (`seranbena`) — Universidad Autónoma de Manizales (UAM).
- **Herramientas externas y de IA citadas:**
  - **Google Gemini / Antigravity:** asistencia en refactorización MVC y revisión de concurrencia.
  - **UMLDoclet (2.3.4):** generación de documentación Javadoc y diagramas de dependencias en `javadoc/`.
