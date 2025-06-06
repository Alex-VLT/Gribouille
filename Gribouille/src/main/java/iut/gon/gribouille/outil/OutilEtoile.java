package iut.gon.gribouille.outil;

import iut.gon.gribouille.controller.Controller;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;

public class OutilEtoile extends Outil {
	private Trace trace;
	
	
	public OutilEtoile(Controller controller) {	
		super(controller);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void onMoussPress(MouseEvent event) {
		trace = new Trace(controller.epaisseur.get(),"black",event.getX(),event.getY());
		controller.dessin.addFigure(trace);
	}

	@Override
	public void onMouseDrag(MouseEvent event) {
		trace.addPoint(event.getX(),event.getY());
		controller.dessinPartieController.canvas.getGraphicsContext2D().strokeLine(trace.getPoints().get(0).getX(), trace.getPoints().get(0).getY(), event.getX(), event.getY());
	}

}
