# language: es
Característica: Rechazar entradas inválidas
  Como jugador
  Quiero que se detecten mis errores al escribir
  Para no perder intentos por accidente

  Antecedentes:
    Dado que la palabra secreta es "MANZANA"
    Y que he iniciado una nueva partida

  Escenario: Repetir una letra acertada
    Dado que he adivinado "A"
    Cuando adivino "A"
    Entonces debería ver el mensaje "Ya adivinaste la A"
    Y debería tener 6 intentos restantes

  Escenario: Repetir una letra fallada no cuesta otro intento
    Dado que he adivinado "X"
    Cuando adivino "x"
    Entonces debería ver el mensaje "Ya adivinaste la X"
    Y debería tener 5 intentos restantes

  Escenario: Repetir una vocal con tilde cuenta como repetida
    Dado que he adivinado "A"
    Cuando adivino "Á"
    Entonces debería ver el mensaje "Ya adivinaste la A"
    Y debería tener 6 intentos restantes

  Esquema del escenario: Una entrada que no es una sola letra se rechaza
    Cuando adivino "<entrada>"
    Entonces debería ver el mensaje "Por favor, escribe una sola letra"
    Y debería tener 6 intentos restantes
    Y no debería ver letras adivinadas

    Ejemplos:
      | entrada |
      | 7       |
      | ?       |
      | AB      |
      |         |
