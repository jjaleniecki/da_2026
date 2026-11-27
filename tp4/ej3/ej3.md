# Cobertura con dominós de un tablero de 8x8 sin dos vértices opuestos

## Enunciado

Un domino es un rectángulo de 2x1 (horizontal o vertical). Se cubre una superficie de cuadrados de 1x1 con dominós, sin superposiciones.

**¿Es posible cubrir un tablero de 8x8 al que se le quitaron dos cuadrados ubicados en vértices diagonalmente opuestos? Justificar. Indicar la complejidad computacional y explicar.**

---

## 1. Respuesta

**No es posible.**

## 2. Justificación

1. Coloreamos el tablero como un tablero de ajedrez: el cuadrado de la posición `(i, j)` es **blanco** si `i + j` es par y **negro** si `i + j` es impar.
2. El tablero de 8x8 completo tiene `64` cuadrados: **32 blancos y 32 negros**.
3. Los vértices diagonalmente opuestos son `(1,1)` y `(8,8)` (o `(1,8)` y `(8,1)`):
   - `(1,1)`: `1 + 1 = 2` → par → blanco.
   - `(8,8)`: `8 + 8 = 16` → par → blanco.
   - (Con el otro par de esquinas: `1 + 8 = 9` y `8 + 1 = 9`, ambos impares → ambos negros.)

   En cualquier caso, **las dos esquinas opuestas tienen el mismo color**.
4. Al quitarlas quedan `62` cuadrados: **30 de un color y 32 del otro**.
5. Cada domino cubre dos cuadrados **adyacentes**, y dos cuadrados adyacentes siempre tienen colores distintos (`i + j` cambia de paridad al moverse un casillero). Por lo tanto, **cada domino cubre exactamente un cuadrado blanco y uno negro**.
6. Para cubrir los 62 cuadrados se necesitarían `31` dominós, que cubrirían `31` blancos y `31` negros. Pero el tablero tiene `30` y `32`.

**Contradicción**, entonces no existe ninguna cobertura.

---

## 3. Complejidad computacional

### 3.1 Formulación como problema de grafos

Se modela la superficie como un grafo `G = (V, E)`:

- Cada cuadrado es un vértice.
- Dos cuadrados adyacentes (comparten un lado) están unidos por una arista.

Una cobertura con dominos es exactamente un **matching perfecto** de `G` (cada vértice queda emparejado con exactamente un vecino).

Como el grafo de la grilla es **bipartito** (los dos colores del tablero son las dos partes), el problema es: *¿existe un matching perfecto en un grafo bipartito?*

### 3.2 Algoritmo y costo

Se puede resolver con un algoritmo de flujo máximo / matching bipartito, por ejemplo **Hopcroft-Karp**:

- Costo: `O(E · √V)`.
- En una grilla `n x n`: `V = n²` y `E ≤ 2n²`, es decir `E = Θ(V)`.
- Por lo tanto: `O(V · √V) = O(V^1.5) = O(n³)`.

Para una superficie arbitraria de `V` cuadrados: `O(V^1.5)`.

### 3.3 Clase de complejidad

El problema de decidir si una superficie puede cubrirse con dominos pertenece a la clase **P** (tiempo polinomial). No es NP-completo.

