# Carrera de Hilos

## v4.0.1 
Ahora los corredores son circulos y cuando pasas el mouse encima se vuelven cuadrados.
En Ventana.java, en el metodo dibujar, puse un if que revisa si el mouse esta encima del corredor. Si esta encima lo dibuja con fillRect (cuadrado) y si no con fillOval (circulo).

## v4.0.2
Se agrego un boton que baja la velocidad de todos a la mitad. Si lo vuelves a aplastar regresan a la normal.
En Corredor.java puse una variable mitad y el metodo mitadVelocidad() que la prende o la apaga. Tambien cambie pausa() para que si esta prendida la pausa sea el doble, osea va a la mitad de rapido.
En Pista.java puse el metodo mitadVelocidad() que recorre todos los corredores y les aplica el cambio.
En Ventana.java agregue el boton "Mitad velocidad" que llama a ese metodo.

## v4.0.3
Si presionas la tecla C todos los corredores cambian a un color random.
En Corredor.java le quite el final al color para poder cambiarlo y puse el metodo colorRandom() que le da un color al azar.
En Pista.java puse el metodo cambiarColores() que le cambia el color a todos.
En Ventana.java agregue que al presionar la tecla C se llame a cambiarColores(). Use el InputMap y no un KeyListener porque con el KeyListener la tecla dejaba de funcionar despues de aplastar un boton.
