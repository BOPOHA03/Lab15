package org.example;

import java.util.Objects;

/**
 * Класс-сущность "Электроинструмент".
 */
public class PowerTool {
    private String model;
    private String handy;          // одноручное / двуручное
    private String origin;         // страна производства
    private String powerConsumption; // низкое, среднее, высокое
    private int performance;       // производительность (ед/час)
    private String battery;        // наличие аккумулятора
    private String material;

    // конструкторы
    public PowerTool() {}

    public PowerTool(String model, String handy, String origin,
                     String powerConsumption, int performance,
                     String battery, String material) {
        this.model = model;
        this.handy = handy;
        this.origin = origin;
        this.powerConsumption = powerConsumption;
        this.performance = performance;
        this.battery = battery;
        this.material = material;
    }

    // геттеры и сеттеры
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getHandy() { return handy; }
    public void setHandy(String handy) { this.handy = handy; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getPowerConsumption() { return powerConsumption; }
    public void setPowerConsumption(String powerConsumption) { this.powerConsumption = powerConsumption; }
    public int getPerformance() { return performance; }
    public void setPerformance(int performance) { this.performance = performance; }
    public String getBattery() { return battery; }
    public void setBattery(String battery) { this.battery = battery; }
    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PowerTool that = (PowerTool) o;
        return performance == that.performance &&
                Objects.equals(model, that.model) &&
                Objects.equals(handy, that.handy) &&
                Objects.equals(origin, that.origin) &&
                Objects.equals(powerConsumption, that.powerConsumption) &&
                Objects.equals(battery, that.battery) &&
                Objects.equals(material, that.material);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, handy, origin, powerConsumption, performance, battery, material);
    }

    @Override
    public String toString() {
        return String.format("PowerTool{model='%s', origin='%s', power=%s, perf=%d}",
                model, origin, powerConsumption, performance);
    }
}
