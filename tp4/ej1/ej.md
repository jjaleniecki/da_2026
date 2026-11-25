# Ejercicio 1: Oficina de correos con mejora iterativa

## 1. El problema

Dados `n` pueblos alineados en una ruta, con coordenadas enteras `x1, ..., xn`, hay que ubicar una oficina de correos en una posición `p` que **minimice la distancia promedio** a los pueblos. La oficina puede estar en un pueblo o en cualquier otro punto de la ruta.

Minimizar el promedio es lo mismo que minimizar la **suma** de distancias, porque dividir por `n` no cambia cuál `p` es el mejor:

```
f(p) = |x1 - p| + |x2 - p| + ... + |xn - p|
```

## 2. Planteo como mejora iterativa

| Elemento de la técnica | En este problema |
|---|---|
| Solución factible | Cualquier posición `p` de la oficina |
| Función objetivo | `f(p)`, a minimizar |
| Solución inicial | El promedio de las coordenadas |
| Paso de mejora | Mover `p` un poco a la izquierda o a la derecha si `f` baja |
| Condición de parada | Ningún movimiento mejora y el paso ya es menor que la precisión pedida |

## 3. Cómo funciona el algoritmo (a grandes rasgos)

1. **Inicio:** se coloca la oficina en el promedio de las coordenadas y se calcula su costo `f`.
2. **Probar a la izquierda:** se evalúa `f(p - paso)`. Si es menor que `f`, se acepta el movimiento.
3. **Probar a la derecha:** si la izquierda no mejoró, se evalúa `f(p + paso)`. Si es menor, se acepta.
4. **Achicar el paso:** si ninguno de los dos lados mejora, se divide el paso por 2.
5. **Fin:** se repite hasta que el paso es menor que la precisión (`0.001`). La posición final es la respuesta.

El paso empieza en `0.1`, y solo se achica cuando no hay mejora posible con el paso actual.

## 4. ¿Por qué es correcto?

La función `f(p)` es **convexa**, porque es una suma de funciones `|xi - p|`, y cada una es convexa. Esto tiene dos consecuencias:

- **No hay mínimos locales falsos.** En una función convexa, todo mínimo local es también global. Por eso la búsqueda local nunca queda atrapada en una solución mala.
- **Achicar el paso es seguro.** Si estando en `p` ni `p - paso` ni `p + paso` mejoran, entonces el mínimo real está dentro del intervalo `[p - paso, p + paso]`. Reducir el paso a la mitad solo "cierra el cerco" sobre el óptimo.

Además, `f` es lineal a tramos y sus quiebres están en las coordenadas de los pueblos. Por eso el mínimo siempre se alcanza en un pueblo (en particular, en la **mediana**). Cuando `n` es par, hay un tramo plano entre las dos medianas y cualquier punto de ese tramo es óptimo.

## 5. Complejidad computacional

Sea `n` la cantidad de pueblos y `R` la distancia que hay entre el punto inicial (el promedio) y el óptimo. `R` nunca es mayor que el rango de coordenadas (`max - min`).

- **Evaluar `f(p)`** recorre todos los pueblos, por lo que cuesta **O(n)**.
- **Fase de "caminata":** con paso fijo de `0.1`, la oficina puede necesitar hasta `R / 0.1` movimientos para llegar a la zona del óptimo. Cada iteración evalúa `f` una o dos veces.
- **Fase de refinamiento:** el paso se achica de `0.1` a `0.001` en unas 7 reducciones (`log2(0.1 / 0.001)`), lo cual aporta una cantidad constante de iteraciones.

```
Complejidad total: O(n * R / paso_inicial)
```

Esta complejidad **depende del valor de las coordenadas y no solo de `n`** (se llama *pseudopolinomial*). Con coordenadas del orden de 10^6 y el promedio lejos de la mediana, se necesitarían del orden de 10^7 pasos, cada uno de costo O(n).

Además, el resultado es **aproximado** (error menor a 0.001), aunque se puede redondear al pueblo más cercano para obtener el valor exacto.

## 6. ¿Es una forma eficiente de resolverlo?

**No, no es la forma más eficiente.** Es correcta y cumple con el esquema de mejora iterativa, pero hay mejores alternativas porque el problema tiene una estructura especial: **la solución óptima es la mediana** de las coordenadas.

| Enfoque | Complejidad | Resultado |
|---|---|---|
| Este algoritmo (paso fijo 0.1, recalculando `f`) | O(n · R / 0.1) | Aproximado |
| Mejora iterativa moviéndose entre pueblos ordenados, con delta en O(1) | O(n log n) | Exacto |
| Ordenar y tomar el elemento del medio | O(n log n) | Exacto |
| Quickselect (selección de la mediana) | **O(n) esperado** | Exacto |
| Mediana de medianas | O(n) en el peor caso | Exacto |

### Mejoras posibles sobre este mismo algoritmo

- **Empezar con un paso grande** (por ejemplo, el rango de las coordenadas) y achicarlo a la mitad, como en una búsqueda binaria. La complejidad bajaría a **O(n · log(R / precisión))** y dejaría de depender del tamaño de las coordenadas.
- **Calcular el cambio de costo en O(1)** en lugar de recalcular `f` completa: al mover la oficina una distancia `d` hacia la derecha, `f` cambia en `d · (pueblos a la izquierda - pueblos a la derecha)`. Con los pueblos ordenados, cada paso cuesta O(1).

## 7. Conclusión

El algoritmo funciona porque la función de costo es convexa: ir mejorando de a pasos y achicar el paso cuando se estanca converge siempre al óptimo. Sin embargo, no es eficiente, porque su costo depende del valor de las coordenadas y el resultado es aproximado. Como la solución es la **mediana**, lo más eficiente es calcularla directamente con **quickselect en O(n) esperado**.