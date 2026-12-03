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

## C. Мини Bounded Model Checker

### C1. Model Checker-ийн хэрэгжүүлэлт

`ExplorerTest.java` файлд JUnit ашиглан хязгаарлагдмал гүнтэй Model Checker хэрэгжүүлсэн.

Checker нь дараах дөрвөн үйлдлийг ашигласан.

- `insertCoin`
- `ejectCoin`
- `turnCrank`
- `refill(2)`

Эхний бохины тоог `0`, `1`, `3` гэж авч, үйлдлүүдийн дарааллыг гүн `0–5` хүртэл өсгөж шалгасан.

Нэг эхлэлийн хувьд 1365 дараалал, гурван эхлэлийн хувьд нийт **4095 дараалал** шалгасан.

### C2. Шалгасан инвариантууд

| Инвариант | Нөхцөл | Тайлбар |
|---|---|---|
| I1 | `gumballs >= 0` | Бохины тоо сөрөг болохгүй |
| I2 | `(state == SOLD_OUT) == (gumballs == 0)` | Бохь дууссан төлөв үлдэгдэлтэй тохирно |
| I3 | `hasCoin == (state == READY)` | Зоос орсон эсэх нь READY төлөвтэй тохирно |

### C3. Анхны шалгалтын үр дүн

| Үзүүлэлт | Үр дүн |
|---|---|
| Шалгасан дараалал | 4095 |
| Зөрчилтэй дараалал | 196 |
| Зөрчилгүй дараалал | 3899 |
| Үр дүн | BUILD FAILURE |

**Хамгийн богино сөрөг жишээ:**

```text
Initial=1
sequence=[insertCoin -> turnCrank]
I1=true
I2=true
I3=false
```

Машиныг нэг бохьтой эхлүүлж, эхлээд `insertCoin`, дараа нь `turnCrank` үйлдэл хийхэд I3 инвариант зөрчигдсөн.

Энэ дарааллын дараа машин `SOLD_OUT` төлөвт шилжсэн боловч `hasCoin` талбар төлөвтэйгээ тохироогүй байна. Үүнийг `I3=false` гэсэн үр дүн баталж байна.

### C4. B хэсгийн тестүүд яагаад алдааг илрүүлээгүй вэ?

B хэсгийн 15 тест бүгд PASS болсон. Тэдгээр нь шилжилт бүрийн очих төлөв, буцаах утга болон бохины үлдэгдлийг шалгасан.

Гэвч `readyTurnCrankLastOne` тестэд `hasCoin`-ийн утгыг шалгаагүй. Иймээс машин `SOLD_OUT` төлөвт шилжсэн ч зоосны төлөв буруу үлдсэнийг илрүүлээгүй.

Харин Model Checker нь бүх богино дараалалд I1, I2, I3 инвариантуудыг шалгасан тул уг алдааг илрүүлсэн.

### C5. Дүгнэлт

Шилжилтийн тестүүд тодорхой оролт болон төлөвийн өөрчлөлтийг шалгадаг. Харин bounded model checker нь заасан гүн хүртэлх бүх боломжит дарааллыг шалгаж, төлөвийн инвариант зөрчигдөх эсэхийг тодорхойлдог.

Энэ туршилтаар шилжилтийн тестүүд 100% PASS байсан ч 4095 дарааллаас 196-д инвариант зөрчигдөж байгааг тогтоосон.

**Нотолгоо:** [Model Checker-ийн бүтэн гаралт](results/checker-bug.txt)

## D. Алдааг засах ба дахин баталгаажуулах

### D1. Регресс тест — засвараас өмнө

C хэсгийн Model Checker дараах хамгийн богино сөрөг жишээг илрүүлсэн.

`Initial=1 → insertCoin → turnCrank`

Энэ дарааллыг `lastGumballShouldClearCoin` нэртэй JUnit регресс тест болгож нэмсэн. Тест нь сүүлийн бохь зарагдсаны дараа `SOLD_OUT` төлөвт шилжиж, `hasCoin()` утга `false` болж байгааг шалгана.

Эх кодыг засахаас өмнө регресс тестийг ажиллуулж алдааг дахин илрүүлэх зорилготой.

**Бодит үр дүн:**

```text
Tests run: 16, Failures: 1, Errors: 0, Skipped: 0
GumballMachineTest.lastGumballShouldClearCoin:153
expected: <false> but was: <true>
BUILD FAILURE
```

Алдааны шалтгаан нь бохь дууссан үед зоосны төлөв цэвэрлэгдээгүй явдал юм. Энэ нь I3 инвариант (`hasCoin == (state == READY)`) зөрчигдөхөд хүргэсэн.

Нотолгоо: [Регресс тестийн улаан үр дүн](results/mvn-test-regression-red.txt).

### D2. Алдааг зассан ба дахин шалгасан нь

Model Checker-ийн олсон `Initial=1 → insertCoin → turnCrank` сөрөг жишээгээр алдааны шалтгааныг тодорхойлсон.

`GumballMachine.java` файлын `turnCrank()` функцэд сүүлийн бохь зарагдах үед машин `SOLD_OUT` төлөвт шилжсэн боловч `hasCoin` талбарыг цэвэрлээгүй байсан.

Үүнийг дараах байдлаар зассан:

```java
} else {
    hasCoin = false;
    state = State.SOLD_OUT;
}
```

**Засварын өмнөх ба дараах харьцуулалт**

| Үзүүлэлт | Засварын өмнө | Засварын дараа |
|---|---|---|
| Шалгасан дараалал | 4095 | 4095 |
| Инвариантын зөрчил | 196 | 0 |
| Регресс тест | FAIL | PASS |
| JUnit тест | 16 тест, 1 failure | 17 тест, 0 failure |
| Үр дүн | BUILD FAILURE | BUILD SUCCESS |

Засварын дараа `ExplorerTest` нь 4095 дарааллыг шалгаж, зөрчил илрүүлээгүй. Мөн `mvn clean test` ажиллуулахад 17 тест бүгд амжилттай болсон.

**Нотолгоо:**

- [Засварын өмнөх checker](results/checker-bug.txt)
- [Улаан регресс тест](results/mvn-test-regression-red.txt)
- [Засварын дараах checker](results/checker-clean.txt)
- [Эцсийн JUnit тест](results/mvn-test-final.txt)

### D3. Bounded Model Checking-ийн хязгаарлалт

Model Checker нь дөрвөн төрлийн event, гурван эхлэлийн утга, гүн 0–5 хүртэлх бүх дарааллыг шалгасан. Энэ хүрээнд зөрчил илрээгүй нь сонгосон инвариантууд эдгээр дараалалд хадгалагдсаныг харуулна.
Гэхдээ гүн 5-аас урт дараалал, бусад эхлэлийн утга болон өөр event-ийн параметрүүдийг шалгаагүй. Иймээс зөвхөн энэ үр дүнгээр программ бүх нөхцөлд алдаагүй гэж батлах боломжгүй.