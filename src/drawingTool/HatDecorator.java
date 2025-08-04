package drawingTool;

import java.awt.Color;
import java.awt.Graphics;

public class HatDecorator extends AntDecorator {
    private Color hatColor;
    
    public HatDecorator(AntComponent antComponent, Color hatColor) {
        super(antComponent);
        this.hatColor = hatColor;
    }
    
    // IMPLEMENTATION of abstract draw() method from AntDecorator
    // NOTE: This same implementation should be used in ALL concrete decorators
    @Override
    public void draw() {
        if (antComponent instanceof DecoratedAnt) {
            DecoratedAnt ant = (DecoratedAnt) antComponent;
            this.drawAt(ant.getX(), ant.getY());
        } else if (antComponent instanceof AntDecorator) {
            DecoratedAnt baseAnt = extractBaseAnt(antComponent);
            if (baseAnt != null) {
                this.drawAt(baseAnt.getX(), baseAnt.getY());
            }
        } else {
            antComponent.draw();
        }
    }
    
    // IMPLEMENTATION of abstract drawAt() method from AntDecorator
    @Override
    public void drawAt(int left, int bottom) {
        // First draw the base ant
        antComponent.drawAt(left, bottom);
        
        // Then draw the hat (decorator-specific functionality)
        drawHat(left, bottom);
    }
    
    // Decorator-specific method
    private void drawHat(int left, int bottom) {
        // Hat drawing implementation here...
        Graphics g = Drawing.pen();
        if (g == null) return;
        
        g.setColor(hatColor);
        
        DecoratedAnt ant = extractBaseAnt(antComponent);
        if (ant == null) return;
        
        // Hat drawing logic...
        // (Keep your existing hat drawing code here)
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + ", " + getColorName(hatColor) + " Hat";
    }
    
    private String getColorName(Color color) {
        if (color.equals(Color.BLACK)) return "Black";
        if (color.equals(Color.BLUE)) return "Blue";
        if (color.equals(Color.RED)) return "Red";
        return "Colored";
    }
}