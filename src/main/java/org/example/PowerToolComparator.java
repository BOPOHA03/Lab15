package org.example;

import java.util.Comparator;

/**
 * Компаратор для сортировки электроинструментов по производительности (по убыванию).
 */
public class PowerToolComparator implements Comparator<PowerTool> {
    @Override
    public int compare(PowerTool t1, PowerTool t2) {
        // сортировка по производительности (убывание)
        return Integer.compare(t2.getPerformance(), t1.getPerformance());
    }
}