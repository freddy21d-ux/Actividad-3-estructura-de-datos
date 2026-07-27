a) Implementar una clase en Java para crear un árbol binario y permitir la inserción de nodos. Introducir los siguientes valores [1, 3, 5, 7, 9, 11, 13, 15].

como vimos, un arbol binario es un arbol cuyos nodos no pueden tener más de dos subárboles. en el código cada nodo guarda un dato en este un numero entero: int valor y tiene dos brazos que apuntan hacias sus hijos izquierdo y derecho. para el constructor public Nodo (int valor) es el método que se ejecuta cuando creas un nodo nuevo, toma el número que le damos, lo guarda y define que los brazos izquierdo y derecho están  vacios (null) ya que no tiene hijos. En la clase ArbolBinario se contiene la raiz del arbol y las "reglas" para manipularlo. Este contiene la insercion que coloca cada número nuevo en su lugar siguiendo la regla de los menores a la izquierda y los  mayores a la derecha. en ste se utiliza la recursividad ya que e método se llama así mismo, Si el lugar está vacío (nodo == null), crea la caja y la pone ahí.Si el número nuevo es menor que el número actual, viaja por la rama izquierda.Si es mayor, viaja por la rama derecha.Repite esto hasta encontrar un espacio vacío.


b) Ordenar la siguiente lista de números utilizando el algoritmo de burbuja en Java [11, 5, 1, 13, 4, 2, 8, 6, 30, 10], explicar el código a como lo hayan entendido, describir el tipo de ordenamiento que utilizaron y determinar la complejidad del algoritmo con la notación Big O.
para este punto, el código utiliza dos ciclos for. el for exterior controla cuántas pasadas le damos a la lista y el for interior va comparando  a los números de dos en dos (arr[j] y arr[j + 1]). si el primer numero es mayor que el segundo los intercambia. La variable temp se utiliza para guardar temporalmente un número para poder intercambiarlos sin borrar datos. asi mismo, es un algoritmo interno porque los datos se ordenan dentro de la memoria RAM. su complejidad es O(n^2) ya que utiliza dos ciclos fr anidados. para ordenar una lista de n elementos debe recorrer la lista n veces en el exterior y realiza n comparaciones en el interior.



c) Utilizar el algoritmo del primer punto donde se creó el árbol binario y sobre este realizar la búsqueda secuencial en Java. Posteriormente, buscar el número 5 en los valores de su árbol, pueden ir alternando con diferentes números para hacer pruebas.

el código "pregunta" al nodo actual, luego revisa toda la rama izquierda y luego toda la rama derecho y el símbolo || significa que la búsqueda es exitosa si lo encuentra a la izquierda o a la derecha. para la búsqueda del numero 5 se creó un archivo main para poder ejecutar los programas. en la variable objetivo1 = 5; le decimos al algoritmo que busque ese numero asi mismo se implemenó buscar el numero 20, para lo cual la consola imrpimira que no lo encontró.



d) Escribir un algoritmo en Java que utilice el archivo datos.txt y buscar un registro en dicho archivo utilizando una tabla hash externa. Si el registro existe, mostrar un mensaje de que se encontró; si no, indicar que no fue encontrado.

BufferedReader y FileReader Son herramientas de Java para abrir y leer un archivo renglón por renglón.El ciclo while lee el archivo hasta que ya no haya líneas (!= null).
tablaHash.putguarda el dato, y tablaHash.containsKeypregunta si la llave existe