package drawingTool;

import java.awt.Color;
import java.awt.Graphics;

public class BowTieDecorator extends AntDecorator {
    private Color bowTieColor;
    
    public BowTieDecorator(AntComponent antComponent, Color bowTieColor) {
        super(antComponent);
        this.bowTieColor = bowTieColor;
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
        
        // Then draw the bow tie (decorator-specific functionality)
        drawBowTie(left, bottom);
    }
    
    // Decorator-specific method
    private void drawBowTie(int left, int bottom) {
        Graphics g = Drawing.pen();
        if (g == null) return;
        
        g.setColor(bowTieColor);
        
        DecoratedAnt ant = extractBaseAnt(antComponent);
        if (ant == null) return;
        
        double scale = ant.getSize().getScale();
        
        // Calculate neck position based on pose
        int neckBottom, neckLeft;
        switch (ant.getPose()) {
            case STANDING:
                neckBottom = bottom - (int)(65 * scale);
                neckLeft = left;
                break;
            case WALKING:
                neckBottom = bottom - (int)(75 * scale);
                neckLeft = left + (int)(5 * scale);
                break;
            default: // NORMAL
                neckBottom = bottom - (int)(70 * scale);
                neckLeft = left;
                break;
        }
        
        int bowTieWidth = (int)(20 * scale);
        int bowTieHeight = (int)(8 * scale);
        
        // Draw bow tie as a polygon (bow shape)
        int[] xPoints = {neckLeft - bowTieWidth/2, neckLeft - bowTieWidth/4, neckLeft, 
                        neckLeft + bowTieWidth/4, neckLeft + bowTieWidth/2, neckLeft + bowTieWidth/4, 
                        neckLeft, neckLeft - bowTieWidth/4};
        int[] yPoints = {neckBottom - bowTieHeight/2, neckBottom - bowTieHeight/4, neckBottom, 
                        neckBottom - bowTieHeight/4, neckBottom - bowTieHeight/2, 
                        neckBottom + bowTieHeight/4, neckBottom, neckBottom + bowTieHeight/4};
        
        g.fillPolygon(xPoints, yPoints, 8);
        
        // Draw center knot
        g.setColor(bowTieColor.darker());
        g.fillRect(neckLeft - (int)(2 * scale), neckBottom - (int)(3 * scale), 
                  (int)(4 * scale), (int)(6 * scale));
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + ", " + getColorName(bowTieColor) + " Bow Tie";
    }
    
    private String getColorName(Color color) {
        if (color.equals(Color.RED)) return "Red";
        if (color.equals(Color.BLUE)) return "Blue";
        if (color.equals(Color.GREEN)) return "Green";
        if (color.equals(Color.YELLOW)) return "Yellow";
        if (color.equals(Color.BLACK)) return "Black";
        return "Colored";
    }
}