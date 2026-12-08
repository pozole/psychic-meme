# language: es
Característica: Iniciar una nueva partida
  Como jugador
  Quiero empezar una partida con una palabra oculta
  Para tener algo que adivinar

  Escenario: Una nueva partida oculta la palabra secreta
    Dado que la palabra secreta es "PLANETA"
    Cuando inicio una nueva partida
    Entonces debería ver la palabra oculta "_ _ _ _ _ _ _"
    Y debería tener 6 intentos restantes
    Y no debería ver letras adivinadas

  Escenario: La palabra secreta se elige de la lista de palabras
    Dado que la lista de palabras contiene "MANZANA", "PERA", "CEREZA"
    Cuando inicio una nueva partida
    Entonces la palabra secreta debería ser una de "MANZANA", "PERA", "CEREZA"

  Escenario: El dibujo del ahorcado está vacío al inicio
    Dado que la palabra secreta es "PLANETA"
    Cuando inicio una nueva partida
    Entonces el dibujo del ahorcado debería mostrar 0 partes del cuerpo
