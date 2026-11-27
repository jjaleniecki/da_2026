# Enunnciado

Varias familias van a cenar juntas. Para aumentar la interacción social, desean sentarse de tal manera que no haya dos miembros de la misma familia en la misma mesa. Mostrar cómo se pueden ubicar para satisfacer esta condición (o probar que no se puede), utilizando el método de flujo máximo. Suponer que son f familias y que la familia i tiene m_i integrantes. Asumir también que hay q mesas y que la mesa j tiene capacidad para a_j personas. Indicar su complejidad computacional y explicar.

# Algoritmo de Ford-Hulkerson 

Sea una red de flujo representada por un grafo dirigido G = (V, E), con fuente s, destino t, y capacidades c(u,v) para cada arista (u,v) ∈ E, el objetivo es encontrar un flujo máximo desde s hacia t.

El algoritmo es como sigue:

1. Inicializar f(u,v) =  0 para toda arista (u,v) ∈ E
2. mientras existe un camino aumentante P desde a hasta t en la red residual G_j hacer: 
3. calcular la capacidad residual del camino: cf(p) = min{cf(u,v): (u,v) está sobre p};
4. for (cada arista (u,v) en p) { 
     f[u,v]= f[u,v] + cf(p); 
     f[v,u]= f[v,u] - cf(p); 
   }
5. Actualizar_grafo_residual();

# Aplicación al problema

Según el enunciado, tenemos **f** familias, que la familia i tiene m_i integrantes, que existen **m** mesas, y que la mesa j posee capacidad para a_j personajas. El objetivo es ubicar a los integrantes de las familias de forma que no haya más de 1 miembro en una mesa.

Para esto se declara la red G de la siguiente forma:

- Se agrega un nodo fuente s y un nodo destino t.
- Para cada familia i, se crea un nodo F_i
- Para cada mesa j, se crea un nodo T_j
Las aristas y capacidades se definen como
- (s, F_i) tiene capacidad m_i para cada familia i
- (F_i, T_j) tiene capacidad 1, para respetar la restricción de un integrante por mesa
- (T_j, t) tiene capacidad a_j, para cada mesa j

Aplicando el algoritmo:

1. El flujo que atraviesa (s, F_i) corresponde al número de personas de la familia i que serán ubicadas
2. Cada unidad de flujo que atraviesa (F_i, T_j) representa ubicar a un integrante de la familia i en la mesa j.
3. Las capacidades (T_j, t) aseguran que no se exceda la capacidad de ninguna mesa.

Sea M = la cantidad de total de personas, es decir la sumatoria de los m_i, existirá una distribución válida solo si el flujo máximo obtenido es igual a M. Si es menor, significa que no se puede ubicar a todas las personas sin violar las restricciones.

# Complejidad

Debido a que el algoritmo no especifica el método para encontrar el camino aumentante, posibles enfoques son DFS o BFS, ambas con complejidad O(E). Si las capacidades de la red de flujo son todas enteros, entonces por cada camino aumentante el flujo aumenta en el menos 1, y por lo tanto la complejidad será de O(E·F), donde es el máximo flujo de la red.