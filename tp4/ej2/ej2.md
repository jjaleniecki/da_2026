# Familias en mesas: asignación por flujo máximo

## Enunciado

Hay `f` familias; la familia `i` tiene `m_i` integrantes. Hay `q` mesas; la mesa `j` tiene capacidad para `a_j` personas. Se quiere sentar a todos de modo que **no haya dos miembros de la misma familia en la misma mesa**. Mostrar cómo hacerlo (o probar que es imposible) con **flujo máximo**, e indicar la complejidad computacional.

Notación: `M = m_1 + m_2 + ... + m_f` es el total de personas.

---

## 1. Modelo como red de flujo

Se construye una red dirigida con:

| Elemento | Descripción |
|---|---|
| Fuente `s` | Origen del flujo |
| Nodos `F_1, ..., F_f` | Uno por familia |
| Nodos `T_1, ..., T_q` | Uno por mesa |
| Sumidero `t` | Destino del flujo |

**Aristas y capacidades:**

| Arista | Capacidad | Significado |
|---|---|---|
| `s → F_i` | `m_i` | La familia `i` tiene `m_i` personas para ubicar |
| `F_i → T_j` | **1** | A lo sumo **una** persona de la familia `i` en la mesa `j` |
| `T_j → t` | `a_j` | La mesa `j` admite como máximo `a_j` personas |

```
            m_1          1                 a_1
       ┌── F_1 ──────────────── T_1 ──────────┐
       │        ╲        ╱                     │
  s ───┼── F_2 ──────────────── T_2 ──────────┼──► t
       │        ╱        ╲                     │
       └── F_f ──────────────── T_q ──────────┘
            m_f                       a_q
```

La clave es la capacidad **1** en las aristas intermedias: es lo que impide que dos miembros de una misma familia compartan mesa.

---

## 2. Regla de decisión

> **Se pueden sentar todos si y solo si el flujo máximo de `s` a `t` es igual a `M`.**

### Demostración

**(⇐) Si el flujo máximo es `M`, hay una asignación válida.**

- Todas las aristas `s → F_i` están saturadas (suman `M`), así que por cada familia salen exactamente `m_i` unidades.
- Por el **teorema de integralidad**, si todas las capacidades son enteras existe un flujo máximo entero. Entonces el flujo en cada `F_i → T_j` es 0 o 1.
- Si `flujo(F_i → T_j) = 1`, sentamos a un integrante de la familia `i` en la mesa `j`.
- Por conservación de flujo en `F_i`, salen exactamente `m_i` unidades, o sea que los `m_i` integrantes quedan ubicados, cada uno en una mesa distinta (porque cada arista lleva a lo sumo 1).
- Por conservación en `T_j` y la capacidad `a_j`, la mesa `j` recibe a lo sumo `a_j` personas.

**(⇒) Si existe una asignación válida, el flujo máximo es `M`.**

- Se define el flujo: `flujo(F_i → T_j) = 1` si hay alguien de la familia `i` en la mesa `j`, y 0 si no.
- Se completa con `flujo(s → F_i) = m_i` y `flujo(T_j → t) =` cantidad de personas en la mesa `j`.
- Es un flujo factible de valor `M`, y como `M` es el límite superior (capacidad del corte `{s}`), es máximo. ∎

---

## 3. Cómo mostrar que NO se puede (corte mínimo)

Por el teorema **flujo máximo = corte mínimo**, si el flujo máximo es menor que `M` existe un corte `(S, S̄)` de capacidad menor que `M` que certifica la imposibilidad.

Sea `A` el conjunto de familias y `B` el de mesas que quedan del lado de `s`. La capacidad del corte es:

```
cap(A, B) = Σ_{i ∉ A} m_i  +  |A| · (q − |B|)  +  Σ_{j ∈ B} a_j
```

Para un `A` fijo, el mejor `B` pone en `B` las mesas con `a_j < |A|`, y se obtiene:

```
min_B cap(A, B) = Σ_{i ∉ A} m_i + Σ_j min(a_j, |A|)
```

Por lo tanto, **hay asignación si y solo si para todo subconjunto `A` de familias:**

```
Σ_{i ∈ A} m_i  ≤  Σ_{j=1..q} min(a_j, |A|)
```

Como para un tamaño `k = |A|` el caso más exigente es tomar las `k` familias más grandes, basta verificar, ordenando `m_(1) ≥ m_(2) ≥ ... ≥ m_(f)`:

```
Para cada k = 1, ..., f:   m_(1) + ... + m_(k)  ≤  Σ_j min(a_j, k)
```

**Casos particulares (condiciones necesarias):**

- `k = 1`: `max_i m_i ≤ q`. Una familia no puede ser más grande que la cantidad de mesas.
- `k = f`: `M ≤ Σ_j a_j`. La capacidad total debe alcanzar para todos.

---

## 4. Ejemplos

### Ejemplo con solución

`f = 3`, `m = (3, 2, 2)`, `q = 3`, `a = (3, 2, 2)`, `M = 7`.

Verificación: `k=1`: `3 ≤ 3`; `k=2`: `5 ≤ 2+2+2`... con `min(a_j,2) = 2+2+2 = 6`, entonces `5 ≤ 6`; `k=3`: `7 ≤ 3+2+2 = 7`. Se cumple.

El flujo máximo es 7 y una asignación posible es:

| Mesa | Capacidad | Ocupantes |
|---|---|---|
| T_1 | 3 | un integrante de F_1, uno de F_2, uno de F_3 |
| T_2 | 2 | un integrante de F_1, uno de F_3 |
| T_3 | 2 | un integrante de F_1, uno de F_2 |

### Ejemplo sin solución

`f = 2`, `m = (4, 1)`, `q = 3`, `a = (3, 3, 3)`.

Para `k = 1`: `m_1 = 4 > q = 3`. El corte `{s, F_2, todo lo demás}` tiene capacidad menor que `M = 5` (la arista `s → F_1` queda del lado cortado con 3 aristas de capacidad 1 que salen de `F_1`), y el flujo máximo es 4. No existe asignación.

---

## 5. Algoritmo

1. Construir la red (sección 1).
2. Calcular el flujo máximo (Ford-Fulkerson con caminos aumentantes, Edmonds-Karp o Dinic).
3. Si el flujo `= M`, leer la asignación de las aristas `F_i → T_j` con flujo 1.
4. Si el flujo `< M`, no existe asignación. El corte mínimo (nodos alcanzables desde `s` en el grafo residual) es el certificado.

---

## 6. Complejidad computacional

**Tamaño de la red:**

- Vértices: `V = f + q + 2`.
- Aristas: `E = f + f·q + q = O(f·q)`.
- Valor del flujo máximo: a lo sumo `M`.

**Construcción de la red:** `O(f·q)`.

**Cálculo del flujo máximo:**

| Algoritmo | Cota general | Para esta red |
|---|---|---|
| Ford-Fulkerson (caminos aumentantes, DFS/BFS) | `O(E · M)` | `O(f · q · M)` |
| Edmonds-Karp (BFS) | `O(V · E²)` | `O((f+q)(f·q)²)` |
| Dinic | `O(V² · E)` | `O((f+q)² · f·q)` |

- Ford-Fulkerson: cada camino aumentante cuesta `O(E)` y cada uno aumenta el flujo en al menos 1, por lo que hay a lo sumo `M` iteraciones.
- Edmonds-Karp y Dinic no dependen de `M`: son **fuertemente polinomiales**.
- Como las aristas del medio tienen capacidad unitaria, Dinic en la práctica se comporta mucho mejor que su cota general.

**Clase de complejidad:** el problema pertenece a **P**. Se resuelve en tiempo polinomial en `f` y `q` (y con Edmonds-Karp o Dinic, sin depender de `M`).

**Verificación alternativa:** chequear la condición de la sección 3 cuesta `O(f log f + f·q)` (ordenar las familias y calcular `Σ_j min(a_j, k)` para cada `k`). Esto decide si existe solución sin construir la asignación.

---

## 7. Resumen

| Pregunta | Respuesta |
|---|---|
| Modelo | Red `s → familias → mesas → t` con capacidades `m_i`, `1`, `a_j` |
| Existe asignación si y solo si | flujo máximo `= M = Σ m_i` |
| Asignación | aristas `F_i → T_j` con flujo 1 |
| Imposibilidad | corte mínimo de capacidad `< M` |
| Condición equivalente | para todo `k`: suma de las `k` familias mayores `≤ Σ_j min(a_j, k)` |
| Complejidad | **P**; `O(f·q·M)` con Ford-Fulkerson, `O((f+q)²·f·q)` con Dinic |
