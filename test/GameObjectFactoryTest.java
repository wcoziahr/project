package test;
import static org.junit.Assert.*;
import org.junit.Test;

import coziahr.GameObject;
import coziahr.GameObjectFactory;
import coziahr.Type_B_GameObject;

public class GameObjectFactoryTest {

    @Test
    public void createTypeB_returnsTypeBInstanceWithCorrectPosition() {
        GameObject g = GameObjectFactory.create(GameObjectFactory.Type.B, 42, 99);
        assertNotNull(g);
        assertTrue(g instanceof Type_B_GameObject);
        assertEquals(42, g.getX());
        assertEquals(99, g.getY());
    }

    @Test
    public void createAllTypes_notNull() {
        assertNotNull(GameObjectFactory.create(GameObjectFactory.Type.A, 1, 1));
        assertNotNull(GameObjectFactory.create(GameObjectFactory.Type.B, 2, 2));
        assertNotNull(GameObjectFactory.create(GameObjectFactory.Type.C, 3, 3));
        assertNotNull(GameObjectFactory.create(GameObjectFactory.Type.D, 4, 4));
    }
}