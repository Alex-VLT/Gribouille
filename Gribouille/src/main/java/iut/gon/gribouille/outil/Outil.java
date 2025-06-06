package iut.gon.gribouille.outil;

import iut.gon.gribouille.controller.Controller;
import javafx.scene.input.MouseEvent;

public abstract class Outil {
	public abstract void onMousePress(MouseEvent event);
	
	public abstract void onMouseDrag(MouseEvent event);
	
	protected Controller controller;

    public Outil(Controller controller) {
        this.controller = controller;
    }
    
    
}
