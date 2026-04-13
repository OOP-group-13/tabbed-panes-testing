import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

public class IntegrationTesting {

    @Test
    void testFrameInitialization() {
        WorkingWithTabbed frame = new WorkingWithTabbed();

        assertEquals("Multi-Section Application", frame.getTitle());
        assertEquals(800, frame.getWidth());
        assertEquals(600, frame.getHeight());

        assertNotNull(frame.getJMenuBar());
    }

    @Test
    void testTabbedPaneExists() {
        WorkingWithTabbed frame = new WorkingWithTabbed();

        JTabbedPane tabbedPane = null;

        for (java.awt.Component comp : frame.getContentPane().getComponents()) {
            if (comp instanceof JTabbedPane) {
                tabbedPane = (JTabbedPane) comp;
                break;
            }
        }

        assertNotNull(tabbedPane);
        assertEquals(5, tabbedPane.getTabCount());
    }

    @Test
    void testTabTitles() {
        WorkingWithTabbed frame = new WorkingWithTabbed();

        JTabbedPane tabbedPane = (JTabbedPane) frame.getContentPane().getComponent(0);

        assertEquals("Dashboard", tabbedPane.getTitleAt(0));
        assertEquals("Registration", tabbedPane.getTitleAt(1));
        assertEquals("Records", tabbedPane.getTitleAt(2));
        assertEquals("Preferences", tabbedPane.getTitleAt(3));
        assertEquals("Help", tabbedPane.getTitleAt(4));
    }

    @Test
    void testMenuBar() {
        WorkingWithTabbed frame = new WorkingWithTabbed();

        JMenuBar menuBar = frame.getJMenuBar();
        assertNotNull(menuBar);

        JMenu fileMenu = menuBar.getMenu(0);
        assertEquals("File", fileMenu.getText());

        JMenuItem exitItem = fileMenu.getItem(0);
        assertEquals("Exit", exitItem.getText());
    }
}

