package mn.edu.must.sqat;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExplorerTest {

    @Test
    void checkAllSequences() {
        String[] events = {"insertCoin", "ejectCoin", "turnCrank", "refill(2)"};
        int checked = 0;
        int violations = 0;
        String firstExample = "";

        for (int depth = 0; depth <= 5; depth++) {
            int combinations = (int) Math.pow(4, depth);

            for (int initial : new int[]{0, 1, 3}) {
                for (int number = 0; number < combinations; number++) {
                    GumballMachine m = new GumballMachine(initial);
                    StringBuilder sequence = new StringBuilder();
                    int value = number;

                    for (int i = 0; i < depth; i++) {
                        int event = value % 4;
                        value /= 4;

                        if (i > 0) sequence.append(" -> ");
                        sequence.append(events[event]);

                        switch (event) {
                            case 0 -> m.insertCoin();
                            case 1 -> m.ejectCoin();
                            case 2 -> m.turnCrank();
                            case 3 -> m.refill(2);
                        }
                    }

                    checked++;

                    boolean i1 = m.getGumballs() >= 0;
                    boolean i2 = (m.getState() == GumballMachine.State.SOLD_OUT)
                            == (m.getGumballs() == 0);
                    boolean i3 = m.hasCoin()
                            == (m.getState() == GumballMachine.State.READY);

                    if (!i1 || !i2 || !i3) {
                        violations++;

                        if (firstExample.isEmpty()) {
                            firstExample = "Initial=" + initial
                                    + ", sequence=[" + sequence + "]"
                                    + ", I1=" + i1
                                    + ", I2=" + i2
                                    + ", I3=" + i3;
                        }
                    }
                }
            }
        }

        System.out.println("Checked sequences: " + checked);
        System.out.println("Violations: " + violations);
        System.out.println("Shortest counterexample: " + firstExample);

        assertEquals(4095, checked);
        assertEquals(0, violations, "Invariant violation found");
    }
}
