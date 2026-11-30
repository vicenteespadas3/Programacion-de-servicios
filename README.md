# Programación de Servicios y Procesos (2.º DAM)

Ejercicios y prácticas de la asignatura, ordenados por evaluación y tema.
Cada carpeta de proyecto es un proyecto Maven independiente: ábrelo por separado en el IDE.

```
.
├── 1-Evaluacion/
│   ├── Tema-1-Procesos/
│   │   ├── EjerciciosDePractica/
│   │   ├── Practica1PSP/
│   │   └── RepasoExamenPSPtema1/
│   └── Tema-2-Hilos/
│       ├── ExamenMultiHilo/
│       ├── ExamenTema2/
│       ├── MultiplayerLobby/
│       └── PracticoMultiHilo/
├── 2-Evaluacion/      (pendiente)
└── 3-Evaluacion/      (pendiente)
```

## 1.ª evaluación

### Tema 1 – Procesos
- **EjerciciosDePractica**: ejercicios con la API de procesos de Java (`ProcessBuilder`, redirecciones, `waitFor` con tiempo límite y comunicación por stdin/stdout).
- **Practica1PSP**: práctica evaluable por hitos; un monitor de procesos por consola (`ProcessMonitorCLI`) que lanza un proceso hijo (`LogFilterEngine`) y le pasa texto.
- **RepasoExamenPSPtema1**: ejercicios de repaso para el examen del tema 1.

### Tema 2 – Hilos
- **ExamenMultiHilo**: cinco ejercicios para preparar el examen de hilos (carrera, suma paralela, contador, banco con interbloqueo y productor-consumidor) con un `Main` que los corrige.
- **ExamenTema2**: examen del tema 2; un cruce con semáforos sincronizado con `synchronized`, `wait()` y `notifyAll()`.
- **MultiplayerLobby**: sala de espera de una partida; los jugadores se unen y la partida empieza al llenarse (`wait()`/`notifyAll()`).
- **PracticoMultiHilo**: ejercicios prácticos de hilos y sincronización, uno por paquete (`ejercicio1`, `ejercicio2`, `ejercicio3`).

## 2.ª evaluación
Pendiente.

## 3.ª evaluación
Pendiente.