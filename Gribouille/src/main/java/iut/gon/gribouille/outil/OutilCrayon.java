package iut.gon.gribouille.outil;

import iut.gon.gribouille.controller.Controller;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;

public class OutilCrayon extends Outil {
	
	private Trace trace;
	
	
	public OutilCrayon(Controller controller) {
		super(controller);
	}

	@Override
	public void onMousePress(MouseEvent event) {
			trace = new Trace(controller.epaisseur.get(),controller.couleur.getValue().toString(),event.getX(),event.getY());
			controller.dessin.addFigure(trace);
	}

	@Override
	public void onMouseDrag(MouseEvent event) {
		trace.addPoint(event.getX(),event.getY());
		controller.dessinPartieController.canvas.getGraphicsContext2D().strokeLine(trace.getPoints().get(trace.getPoints().size()-2).getX(), trace.getPoints().get(trace.getPoints().size()-2).getY(), event.getX(), event.getY());
	}




}
