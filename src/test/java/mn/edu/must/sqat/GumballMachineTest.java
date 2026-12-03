package mn.edu.must.sqat;

// FSM-ийн үндсэн шилжилтүүдийг шалгах тестүүд.
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GumballMachineTest {

    @Test
    void initialWithGumballs() {
        GumballMachine m = new GumballMachine(3);
        assertEquals(GumballMachine.State.IDLE, m.getState());
        assertEquals(3, m.getGumballs());
        assertFalse(m.hasCoin());
    }

    @Test
    void initialWithoutGumballs() {
        GumballMachine m = new GumballMachine(0);
        assertEquals(GumballMachine.State.SOLD_OUT, m.getState());
        assertEquals(0, m.getGumballs());
        assertFalse(m.hasCoin());
    }

    @Test
    void idleInsertCoin() {
        GumballMachine m = new GumballMachine(3);
        assertTrue(m.insertCoin());
        assertEquals(GumballMachine.State.READY, m.getState());
        assertTrue(m.hasCoin());
    }

    @Test
    void idleEjectCoin() {
        GumballMachine m = new GumballMachine(3);
        assertFalse(m.ejectCoin());
        assertEquals(GumballMachine.State.IDLE, m.getState());
        assertEquals(3, m.getGumballs());
    }

    @Test
    void idleTurnCrank() {
        GumballMachine m = new GumballMachine(3);
        assertFalse(m.turnCrank());
        assertEquals(GumballMachine.State.IDLE, m.getState());
        assertEquals(0, m.getDispensed());
    }

    @Test
    void idleRefill() {
        GumballMachine m = new GumballMachine(3);
        assertTrue(m.refill(2));
        assertEquals(GumballMachine.State.IDLE, m.getState());
        assertEquals(5, m.getGumballs());
    }

    @Test
    void readyInsertCoin() {
        GumballMachine m = new GumballMachine(3);
        m.insertCoin();

        assertFalse(m.insertCoin());
        assertEquals(GumballMachine.State.READY, m.getState());
        assertTrue(m.hasCoin());
    }

    @Test
    void readyEjectCoin() {
        GumballMachine m = new GumballMachine(3);
        m.insertCoin();

        assertTrue(m.ejectCoin());
        assertEquals(GumballMachine.State.IDLE, m.getState());
        assertFalse(m.hasCoin());
    }

    @Test
    void readyTurnCrankMoreThanOne() {
        GumballMachine m = new GumballMachine(3);
        m.insertCoin();

        assertTrue(m.turnCrank());
        assertEquals(GumballMachine.State.IDLE, m.getState());
        assertEquals(2, m.getGumballs());
        assertEquals(1, m.getDispensed());
    }

    @Test
    void readyTurnCrankLastOne() {
        GumballMachine m = new GumballMachine(1);
        m.insertCoin();

        assertTrue(m.turnCrank());
        assertEquals(GumballMachine.State.SOLD_OUT, m.getState());
        assertEquals(0, m.getGumballs());
        assertEquals(1, m.getDispensed());
    }

    @Test
    void readyRefill() {
        GumballMachine m = new GumballMachine(3);
        m.insertCoin();

        assertTrue(m.refill(2));
        assertEquals(GumballMachine.State.READY, m.getState());
        assertEquals(5, m.getGumballs());
        assertTrue(m.hasCoin());
    }

    @Test
    void soldOutInsertCoin() {
        GumballMachine m = new GumballMachine(0);
        assertFalse(m.insertCoin());
        assertEquals(GumballMachine.State.SOLD_OUT, m.getState());
        assertFalse(m.hasCoin());
    }

    @Test
    void soldOutEjectCoin() {
        GumballMachine m = new GumballMachine(0);
        assertFalse(m.ejectCoin());
        assertEquals(GumballMachine.State.SOLD_OUT, m.getState());
        assertEquals(0, m.getGumballs());
    }

    @Test
    void soldOutTurnCrank() {
        GumballMachine m = new GumballMachine(0);
        assertFalse(m.turnCrank());
        assertEquals(GumballMachine.State.SOLD_OUT, m.getState());
        assertEquals(0, m.getDispensed());
    }

    @Test
    void soldOutRefill() {
        GumballMachine m = new GumballMachine(0);
        assertTrue(m.refill(2));
        assertEquals(GumballMachine.State.IDLE, m.getState());
        assertEquals(2, m.getGumballs());
        assertFalse(m.hasCoin());
    }

    @Test
    void lastGumballShouldClearCoin() {
        GumballMachine m = new GumballMachine(1);

        assertTrue(m.insertCoin());
        assertTrue(m.turnCrank());

        assertEquals(GumballMachine.State.SOLD_OUT, m.getState());
        assertEquals(0, m.getGumballs());
        assertEquals(1, m.getDispensed());
        assertFalse(m.hasCoin());
    }

}
