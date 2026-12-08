# language: es
Característica: Letras propias del español
  Como jugador
  Quiero que la Ñ y las tildes funcionen correctamente
  Para jugar con palabras en español

  Escenario: La Ñ es una letra válida
    Dado que la palabra secreta es "NIÑO"
    Y que he iniciado una nueva partida
    Cuando adivino "Ñ"
    Entonces debería ver la palabra oculta "_ _ Ñ _"

  Escenario: La N no revela la Ñ
    Dado que la palabra secreta es "NIÑO"
    Y que he iniciado una nueva partida
    Cuando adivino "N"
    Entonces debería ver la palabra oculta "N _ _ _"

  Escenario: Una ñ minúscula cuenta como Ñ
    Dado que la palabra secreta es "NIÑO"
    Y que he iniciado una nueva partida
    Cuando adivino "ñ"
    Entonces debería ver la palabra oculta "_ _ Ñ _"

  Escenario: Una vocal sin tilde revela la vocal con tilde
    Dado que la palabra secreta es "CANCIÓN"
    Y que he iniciado una nueva partida
    Cuando adivino "O"
    Entonces debería ver la palabra oculta "_ _ _ _ _ Ó _"

  Escenario: Una vocal con tilde cuenta como la vocal sin tilde
    Dado que la palabra secreta es "CAMIÓN"
    Y que he iniciado una nueva partida
    Cuando adivino "Á"
    Entonces debería ver la palabra oculta "_ A _ _ _ _"
    Y debería ver las letras adivinadas "A"

  Escenario: La U revela la Ü
    Dado que la palabra secreta es "PINGÜINO"
    Y que he iniciado una nueva partida
    Cuando adivino "U"
    Entonces debería ver la palabra oculta "_ _ _ _ Ü _ _ _"
