# Лаборатори №12 — Загварт суурилсан тест ба мини Model Checker

**Оюутны нэр:** С.Туяацэцэг
**Оюутны код:** B210910804

## A. FSM загвар

Бохь зарагч машины төлөвүүдийг Mermaid stateDiagram ашиглан дүрсэлсэн.

```mermaid
stateDiagram-v2
    [*] --> IDLE : new GumballMachine(n) [n > 0]
    [*] --> SOLD_OUT : new GumballMachine(n) [n == 0]

    IDLE --> READY : insertCoin / true
    IDLE --> IDLE : ejectCoin / false
    IDLE --> IDLE : turnCrank / false
    IDLE --> IDLE : refill(n) [n > 0] / true

    READY --> READY : insertCoin / false
    READY --> IDLE : ejectCoin / true
    READY --> IDLE : turnCrank [gumballs > 1] / true
    READY --> SOLD_OUT : turnCrank [gumballs == 1] / true
    READY --> READY : refill(n) [n > 0] / true

    SOLD_OUT --> SOLD_OUT : insertCoin / false
    SOLD_OUT --> SOLD_OUT : ejectCoin / false
    SOLD_OUT --> SOLD_OUT : turnCrank / false
    SOLD_OUT --> IDLE : refill(n) [n > 0] / true
```

### Шилжилтийн тайлбар

Машин нийт 13 шилжилттэй. IDLE төлөвөөс 4, READY төлөвөөс 5, SOLD_OUT төлөвөөс 4 шилжилт хийгдэнэ.

READY төлөвт turnCrank үйлдэл хийхэд үлдэгдэл нэгээс их бол IDLE, яг нэг бол SOLD_OUT төлөвт шилжинэ.

`refill(n)` үйлдэлд `n <= 0` бол машин төлөв, үлдэгдлээ өөрчлөхгүй бөгөөд false буцаана.

Машины инвариантууд:

- I1: gumballs >= 0
- I2: state == SOLD_OUT зөвхөн gumballs == 0 үед
- I3: hasCoin == true зөвхөн state == READY үед
```
