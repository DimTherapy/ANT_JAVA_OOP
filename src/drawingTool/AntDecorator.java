package drawingTool;

import java.awt.Point;

public abstract class AntDecorator implements AntComponent {
    protected AntComponent antComponent;
    
    public AntDecorator(AntComponent antComponent) {
        this.antComponent = antComponent;
    }
    
    // ABSTRACT METHOD - Must be implemented by concrete decorators
    @Override
    public abstract void draw();
    
    // ABSTRACT METHOD - Must be implemented by concrete decorators  
    @Override
    public abstract void drawAt(int left, int bottom);
    
    // Concrete methods that all decorators can share
    @Override
    public Point address() {
        return antComponent.address();
    }
    
    @Override
    public int width() {
        return antComponent.width();
    }
    
    @Override
    public int height() {
        return antComponent.height();
    }
    
    @Override
    public String getDescription() {
        return antComponent.getDescription();
    }
    
    protected AntComponent getAntComponent() {
        return antComponent;
    }
    
    // Helper method for concrete decorators to use
    protected DecoratedAnt extractBaseAnt(AntComponent component) {
        while (component instanceof AntDecorator) {
            component = ((AntDecorator) component).getAntComponent();
        }
        return (component instanceof DecoratedAnt) ? (DecoratedAnt) component : null;
    }
}