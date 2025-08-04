package drawingTool;

import java.awt.Color;
import java.awt.Graphics;

public class EyeColorDecorator extends AntDecorator {
    private Color eyeColor;
    
    public EyeColorDecorator(AntComponent antComponent, Color eyeColor) {
        super(antComponent);
        this.eyeColor = eyeColor;
    }
    
    // IMPLEMENTATION of abstract draw() method from AntDecorator
    @Override
    public void draw() {
        // This is where the concrete implementation goes
        if (antComponent instanceof DecoratedAnt) {
            DecoratedAnt ant = (DecoratedAnt) antComponent;
            this.drawAt(ant.getX(), ant.getY());
        } else if (antComponent instanceof AntDecorator) {
            // Handle nested decorators by getting the base ant
            DecoratedAnt baseAnt = extractBaseAnt(antComponent);
            if (baseAnt != null) {
                this.drawAt(baseAnt.getX(), baseAnt.getY());
            }
        } else {
            // Fallback to original behavior
            antComponent.draw();
        }
    }
    
    // IMPLEMENTATION of abstract drawAt() method from AntDecorator
    @Override
    public void drawAt(int left, int bottom) {
        // First draw the base ant
        antComponent.drawAt(left, bottom);
        
        // Then draw the colored eyes (decorator-specific functionality)
        drawColoredEyes(left, bottom);
    }
    
    // Decorator-specific method
    private void drawColoredEyes(int left, int bottom) {
        Graphics g = Drawing.pen();
        if (g == null) return;
        
        DecoratedAnt ant = extractBaseAnt(antComponent);
        if (ant == null) return;
        
        double scale = ant.getSize().getScale();
        
        // Calculate head position based on pose
        int headBottom, headLeft;
        switch (ant.getPose()) {
            case STANDING:
                headBottom = bottom - (int)(85 * scale);
                headLeft = left;
                break;
            case WALKING:
                headBottom = bottom - (int)(100 * scale);
                headLeft = left + (int)(5 * scale) * 2;
                break;
            default: // NORMAL
                headBottom = bottom - (int)(95 * scale);
                headLeft = left;
                break;
        }
        
        int scaledHeadLength = (int)(ant.getHeadLength() * scale);
        int scaledHeadWidth = (int)(ant.getHeadWidth() * scale);
        
        // Calculate eye positions (same as Head.java)
        int eye1X = headLeft - scaledHeadWidth / 3;
        int eye2X = headLeft + scaledHeadWidth / 6;
        int eyeOffsetY = (int)(15 * scale);
        int eyeY = headBottom - scaledHeadLength + eyeOffsetY;
        
        int eyeSize = (int)(10 * scale);
        
        // Draw colored eyes
        g.setColor(eyeColor);
        int x1 = eye1X - eyeSize / 2;
        int y1 = eyeY - eyeSize / 2;
        int x2 = eye2X - eyeSize / 2;
        int y2 = eyeY - eyeSize / 2;
        
        g.fillOval(x1, y1, eyeSize, eyeSize);
        g.fillOval(x2, y2, eyeSize, eyeSize);
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + ", " + getColorName(eyeColor) + " Eyes";
    }
    
    private String getColorName(Color color) {
        if (color.equals(Color.RED)) return "Red";
        if (color.equals(Color.BLUE)) return "Blue";
        if (color.equals(Color.GREEN)) return "Green";
        if (color.equals(Color.YELLOW)) return "Yellow";
        if (color.equals(Color.PINK)) return "Pink";
        if (color.equals(Color.MAGENTA)) return "Magenta";
        return "Colored";
    }
}