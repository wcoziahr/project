package test;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import coziahr.Canvas;
import coziahr.GameObject;
import coziahr.GameObjectFactory;

import java.awt.Frame;
import java.awt.event.KeyEvent;

/**
 * Tests tab selection behavior by calling Canvas.keyReleased directly
 * (simulates pressing TAB).
 *
 * NOTE: Canvas constructor currently creates and shows a JFrame.
 * To avoid orphaned windows after tests, we dispose any open frames in @After.
 */
public class CanvasSelectionTest {

    private Canvas canvas;

    @Before
    public void setup() {
        canvas = new Canvas();
    }

    @After
    public void teardown() {
        // dispose any frames opened by Canvas to avoid test environment pollution
        for (Frame f : Frame.getFrames()) {
            f.dispose();
        }
    }

    @Test
    public void firstAddedIsSelected_thenTabSwitchesSelection() {
        GameObject a = GameObjectFactory.create(GameObjectFactory.Type.A, 10, 10);
        GameObject b = GameObjectFactory.create(GameObjectFactory.Type.B, 20, 20);
        canvas.addGameObject(a);
        canvas.addGameObject(b);

        // first added should be selected
        assertTrue(a.isSelected());
        assertFalse(b.isSelected());

        // simulate TAB key released on the canvas
        KeyEvent tabEvent = new KeyEvent(canvas, KeyEvent.KEY_RELEASED, System.currentTimeMillis(), 0, KeyEvent.VK_TAB, '\t');
        canvas.keyReleased(tabEvent);

        // selection should move to second
        assertFalse(a.isSelected());
        assertTrue(b.isSelected());
    }
}