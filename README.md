# Space Invaders en Java

autor: @uzielthecreator
lenguaje: java

---

📄 descripcion

este proyecto recrea el clasico videojuego Space Invaders utilizando java, swing y graphics2d.
el juego cuenta con enemigos en formacion, disparos, colisiones, barreras destructibles y sistema de puntuacion.

el objetivo principal fue practicar:

* programacion orientada a objetos
* arquitectura modular
* manejo de eventos
* renderizado 2d
* logica de videojuegos

---

⚙️ caracteristicas

* movimiento fluido de la nave
* disparos del jugador y enemigos
* enemigos con movimiento clasico
* colisiones entre objetos
* barreras destructibles
* sistema de puntuacion
* pantalla de game over
* arquitectura separada por clases y managers

---

🧩 tecnologias usadas

* java 21
* swing
* graphics2d
* intellij idea
* poo (programacion orientada a objetos)

---

🚀 ejecucion

compila y ejecuta el archivo Main.java desde IntelliJ IDEA o desde terminal.

ejemplo:

```bash
javac Main.java
java Main
```

---

💡 ejemplo de uso

controles:

```text
A -> mover izquierda
D -> mover derecha
ESPACIO -> disparar
```

objetivo:
destruir todos los enemigos evitando que lleguen a la nave.

---

📁 estructura del proyecto

```text
Space_Invaders/
│
├── src
│   │
│   ├── logica
│   │   ├── DisparoManager.java
│   │   ├── EnemigoManager.java
│   │   └── JuegoManager.java
│   │
│   ├── main
│   │   ├── Lienzo.java
│   │   ├── Main.java
│   │   └── resources
│   │       ├── enemigos.png
│   │       └── nave.png
│   │
│   └── personajes
│       ├── Disparo.java
│       ├── Enemigos.java
│       ├── Nave.java
│       └── Personaje.java
│
└── README.md
```

---

📜 licencia

este proyecto es de uso libre para fines educativos y de aprendizaje.

---

💬 mensaje

cada proyecto que terminas demuestra que ya no eres el mismo que cuando comenzaste.

sigue creando.
sigue fallando.
sigue aprendiendo. 🚀
