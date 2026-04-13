import TabbedPackage.TabFactory;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

public class UnitTesting {

    @Test
    void testCreateDashboard() {
        JPanel panel = TabFactory.createDashboard();

        assertNotNull(panel);
        assertEquals(BorderLayout.class, panel.getLayout().getClass());

        Component[] components = panel.getComponents();
        assertTrue(components.length >= 2);
    }

    @Test
    void testCreateInputForm() {
        JPanel panel = TabFactory.createInputForm();

        assertNotNull(panel);
        assertEquals(GridLayout.class, panel.getLayout().getClass());

        // Expect at least 5 components (labels, fields, button)
        assertTrue(panel.getComponentCount() >= 5);
    }

    @Test
    void testCreateDataLog() {
        JPanel panel = TabFactory.createDataLog();

        assertNotNull(panel);
        assertEquals(BorderLayout.class, panel.getLayout().getClass());

        Component comp = panel.getComponent(0);
        assertTrue(comp instanceof JScrollPane);
    }

    @Test
    void testCreateSettings() {
        JPanel panel = TabFactory.createSettings();

        assertNotNull(panel);

        boolean hasCheckbox = false;
        boolean hasSlider = false;

        for (Component c : panel.getComponents()) {
            if (c instanceof JCheckBox) hasCheckbox = true;
            if (c instanceof JSlider) hasSlider = true;
        }

        assertTrue(hasCheckbox);
        assertTrue(hasSlider);
    }

    @Test
    void testCreateAboutSection() {
        JPanel panel = TabFactory.createAboutSection();

        assertNotNull(panel);
        assertEquals(1, panel.getComponentCount());
        assertTrue(panel.getComponent(0) instanceof JLabel);
    }
}

