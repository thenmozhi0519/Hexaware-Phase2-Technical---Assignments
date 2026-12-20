# Day 2 - Logistics Network and Delivery Windows (Set 3)

Business scenario: A courier company is optimising hub-to-hub routing and delivery-window planning across a national network.

## Algorithm choice for every task

| Task | Problem | Data structure / pattern | Time | Space | Why this choice |
|---|---|---|---|---|---|
| 1 | Store hub codes, search, insert, tree height | Binary Search Tree (BST) | Insert/Search: O(h), where h = height. Balanced O(log n), sorted input O(n) | O(n) | BST keeps hub codes in order, so search skips half of the tree at every step. Its speed depends on the height. |
| 2 | Parcel tracking lookup and same-hub double scan check | HashMap (LinkedHashMap) | O(n) for the full pass, O(1) average per lookup | O(n) | HashMap gives direct lookup by tracking number. Key "parcel@hub" with a counter finds repeats in one pass, without comparing every pair. |
| 3 | 10 hubs, fewest hops, reachable hubs | Graph (adjacency list) with BFS and DFS | O(V + E) | O(V + E) | Hubs and routes are a graph. BFS explores level by level, so the first time it reaches a hub is the fewest-hops route. DFS goes deep and visits every hub reachable from DEL. |
| 4 | 4-hour window with highest average | Sliding window | O(n) | O(1) | Instead of adding 4 numbers again for every window, add the new hour and remove the old hour. |
| 5 | Route description palindrome | Two pointers | O(n) | O(n) for the cleaned list of codes | One pointer from the start and one from the end move towards each other and compare hub codes. Case and separators are removed first. |

(V = number of hubs, E = number of routes, n = number of items)

## Task 1 - Effect of sorted input

The same 10 hub codes were inserted in two orders:

| Insertion order | Tree height | Steps to find PUN |
|---|---|---|
| Mixed (HYD, CHE, MUM, BLR, DEL, KOL, PUN, AHM, JAI, LKO) | 4 | 3 |
| Sorted (AHM, BLR, CHE, DEL, ... PUN) | 10 | 10 |

When the input is already sorted, every new code goes to the right side, so the tree becomes a straight line like a linked list. Height becomes n and search becomes O(n) instead of O(log n). This is why self-balancing trees (like AVL or Red-Black) exist.

## Task 3 - Graph used (10 hubs, 13 routes)

```mermaid
graph LR
    DEL --- JAI
    DEL --- LKO
    DEL --- AHM
    JAI --- AHM
    LKO --- KOL
    AHM --- MUM
    MUM --- PUN
    PUN --- BLR
    PUN --- HYD
    BLR --- CHE
    BLR --- HYD
    HYD --- KOL
    CHE --- KOL
```

Adjacency list:

```
DEL : JAI LKO AHM
MUM : AHM PUN
BLR : PUN CHE HYD
CHE : BLR KOL
HYD : PUN BLR KOL
KOL : LKO HYD CHE
PUN : MUM BLR HYD
AHM : DEL JAI MUM
JAI : DEL AHM
LKO : DEL KOL
```

Adjacency list was chosen over an adjacency matrix because the network is sparse (13 routes out of 45 possible pairs), so it saves memory and visiting neighbours is faster.

BFS result example: DEL to CHE = DEL -> LKO -> KOL -> CHE (3 hops). The other path DEL -> AHM -> MUM -> PUN -> BLR -> CHE needs 5 hops, so BFS correctly picks the shorter one.

## Task 5 - Palindrome meaning

A route is treated as a sequence of hub codes. "DEL > mum > BLR > MUM > del" becomes [del, mum, blr, mum, del] after removing case and separators, and it reads the same from both ends, so it is a palindrome.

## What I learned

- A BST is fast only when it stays balanced. Sorted input makes it a straight line.
- HashMap lookup is O(1) on average, so duplicate checks need only one pass.
- BFS gives the fewest hops, DFS is used to find everything reachable.
- Sliding window and two pointers turn repeated work into a single pass.
