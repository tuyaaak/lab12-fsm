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
## B. FSM шилжилтийн тестүүд

### B1. Шилжилтийн хүснэгт

| № | Эх төлөв | Event | Guard | Очих төлөв | Тестийн нэр |
|---|---|---|---|---|---|
| 1 | Эхлэл | constructor | n > 0 | IDLE | `initialWithGumballs` |
| 2 | Эхлэл | constructor | n == 0 | SOLD_OUT | `initialWithoutGumballs` |
| 3 | IDLE | insertCoin | — | READY | `idleInsertCoin` |
| 4 | IDLE | ejectCoin | — | IDLE | `idleEjectCoin` |
| 5 | IDLE | turnCrank | — | IDLE | `idleTurnCrank` |
| 6 | IDLE | refill(2) | n > 0 | IDLE | `idleRefill` |
| 7 | READY | insertCoin | — | READY | `readyInsertCoin` |
| 8 | READY | ejectCoin | — | IDLE | `readyEjectCoin` |
| 9 | READY | turnCrank | gumballs > 1 | IDLE | `readyTurnCrankMoreThanOne` |
| 10 | READY | turnCrank | gumballs == 1 | SOLD_OUT | `readyTurnCrankLastOne` |
| 11 | READY | refill(2) | n > 0 | READY | `readyRefill` |
| 12 | SOLD_OUT | insertCoin | — | SOLD_OUT | `soldOutInsertCoin` |
| 13 | SOLD_OUT | ejectCoin | — | SOLD_OUT | `soldOutEjectCoin` |
| 14 | SOLD_OUT | turnCrank | — | SOLD_OUT | `soldOutTurnCrank` |
| 15 | SOLD_OUT | refill(2) | n > 0 | IDLE | `soldOutRefill` |

Нийт 13 үндсэн шилжилт болон эхлэлийн 2 нөхцөлд тусдаа тест боловсруулсан.

Нэмэлт guard: `refill(n <= 0)` үед `false` буцааж, төлөв болон үлдэгдэл өөрчлөгдөхгүй. Үүнийг нэмэлт тестээр шалгаж болно.

### B2. Туршилтын үр дүн

FSM-ийн 13 шилжилт болон эхлэлийн 2 нөхцөлийг тус тусад нь JUnit тестээр шалгасан.

- Tests run: 15
- Failures: 0
- Errors: 0
- Skipped: 0
- BUILD SUCCESS

[Хэсэг B-ийн тестийн бүтэн гаралт](results/mvn-test-B.txt)

### B3. Тест юу баталсан, юу баталж чадаагүй вэ?

Эдгээр тестүүд сонгосон шилжилт бүрд төлөв, буцаах утга болон бохины үлдэгдэл зөв байгааг шалгасан. Гэхдээ олон үйлдлийг дараалуулан хийх бүх боломжит нөхцөлийг шалгаагүй тул инвариантууд үргэлж хадгалагдана гэдгийг баталж чадахгүй. Иймээс дараагийн хэсэгт bounded model checker ашиглан гүн 5 хүртэлх бүх дарааллыг шалгана.

