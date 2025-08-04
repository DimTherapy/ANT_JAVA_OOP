package drawingTool;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.AlphaComposite;

public class FaceColorDecorator extends AntDecorator {
    private Color faceColor;
    
    public FaceColorDecorator(AntComponent antComponent, Color faceColor) {
        super(antComponent);
        this.faceColor = faceColor;
    }
    
    // IMPLEMENTATION of abstract draw() method from AntDecorator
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
        
        // Then draw the colored face (decorator-specific functionality)
        drawColoredFace(left, bottom);
    }
    
    // Decorator-specific method
    private void drawColoredFace(int left, int bottom) {
        Graphics g = Drawing.pen();
        if (g == null) return;
        
        DecoratedAnt ant = extractBaseAnt(antComponent);
        if (ant == null) return;
        
        double scale = ant.getSize().getScale();
        int scaledHeadLength = (int)(ant.getHeadLength() * scale);
        int scaledHeadWidth = (int)(ant.getHeadWidth() * scale);
        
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
        
        int headX = headLeft - scaledHeadWidth / 2;
        int headY = headBottom - scaledHeadLength;
        
        Graphics2D g2d = (Graphics2D) g;
        
        // Save original composite
        AlphaComposite originalComposite = (AlphaComposite) g2d.getComposite();
        
        // Set transparency so face color doesn't completely hide eyes
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
        g2d.setColor(faceColor);
        g2d.fillOval(headX, headY, scaledHeadWidth, scaledHeadLength);
        
        // Restore original composite
        g2d.setComposite(originalComposite);
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + ", " + getColorName(faceColor) + " Face";
    }
    
    private String getColorName(Color color) {
        if (color.equals(Color.RED)) return "Red";
        if (color.equals(Color.BLUE)) return "Blue";
        if (color.equals(Color.GREEN)) return "Green";
        if (color.equals(Color.YELLOW)) return "Yellow";
        if (color.equals(Color.PINK)) return "Pink";
        return "Colored";
    }
}