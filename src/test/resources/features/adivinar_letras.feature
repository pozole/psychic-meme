# language: es
Característica: Adivinar letras
  Como jugador
  Quiero adivinar letras una por una
  Para descubrir la palabra secreta

  Antecedentes:
    Dado que la palabra secreta es "MANZANA"
    Y que he iniciado una nueva partida

  Escenario: Un acierto revela todas las apariciones de la letra
    Cuando adivino "A"
    Entonces debería ver la palabra oculta "_ A _ _ A _ A"
    Y debería tener 6 intentos restantes
    Y debería ver el mensaje "¡Bien hecho!"

  Escenario: Un fallo cuesta un intento y añade una parte del cuerpo
    Cuando adivino "X"
    Entonces debería ver la palabra oculta "_ _ _ _ _ _ _"
    Y debería tener 5 intentos restantes
    Y el dibujo del ahorcado debería mostrar 1 parte del cuerpo
    Y debería ver el mensaje "Lo siento, no hay ninguna X"

  Escenario: Las letras no distinguen mayúsculas de minúsculas
    Cuando adivino "n"
    Entonces debería ver la palabra oculta "_ _ N _ _ N _"

  Escenario: Las letras adivinadas se muestran en orden
    Cuando adivino "A"
    Y adivino "X"
    Y adivino "N"
    Entonces debería ver las letras adivinadas "A, X, N"

  Esquema del escenario: Los intentos restantes bajan con cada fallo
    Cuando cometo <fallos> fallos
    Entonces debería tener <restantes> intentos restantes
    Y el dibujo del ahorcado debería mostrar <fallos> partes del cuerpo

    Ejemplos:
      | fallos | restantes |
      | 1      | 5         |
      | 3      | 3         |
      | 5      | 1         |
