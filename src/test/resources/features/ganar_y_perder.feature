# language: es
Característica: Ganar o perder la partida
  Como jugador
  Quiero que la partida termine al descubrir la palabra o al quedarme sin intentos
  Para conocer el resultado

  Antecedentes:
    Dado que la palabra secreta es "GATO"
    Y que he iniciado una nueva partida

  Escenario: El jugador gana al descubrir todas las letras
    Cuando adivino "G"
    Y adivino "A"
    Y adivino "T"
    Y adivino "O"
    Entonces debería ver la palabra oculta "G A T O"
    Y debería ver el mensaje "¡Ganaste! La palabra era GATO"
    Y la partida debería haber terminado

  Escenario: El jugador gana con algunos fallos en el camino
    Cuando adivino "X"
    Y adivino "G"
    Y adivino "Y"
    Y adivino "A"
    Y adivino "T"
    Y adivino "O"
    Entonces debería ver el mensaje "¡Ganaste! La palabra era GATO"
    Y debería tener 4 intentos restantes

  Escenario: El jugador pierde tras 6 fallos
    Cuando adivino "B", "C", "D", "E", "F" y "H"
    Entonces el dibujo del ahorcado debería mostrar 6 partes del cuerpo
    Y debería ver el mensaje "¡Perdiste! La palabra era GATO"
    Y la partida debería haber terminado

  Escenario: El jugador pierde aunque haya acertado alguna letra
    Cuando adivino "G"
    Y adivino "B", "C", "D", "E", "F" y "H"
    Entonces debería ver el mensaje "¡Perdiste! La palabra era GATO"
    Y debería ver la palabra oculta "G _ _ _"

  Escenario: No se aceptan más letras al terminar la partida
    Dado que he ganado la partida
    Cuando adivino "Z"
    Entonces debería ver el mensaje "La partida ha terminado. Inicia una nueva partida para volver a jugar"
    Y las letras adivinadas no deberían incluir "Z"

  Escenario: Iniciar una nueva partida después de terminar
    Dado que he perdido la partida
    Y que la siguiente palabra secreta es "PERRO"
    Cuando inicio una nueva partida
    Entonces debería ver la palabra oculta "_ _ _ _ _"
    Y debería tener 6 intentos restantes
    Y no debería ver letras adivinadas
