import model.ShapeModel;
import view.ShapeView;
import controller.ShapeController;

public class lab3 {

    public static void main(String[] args) {

        ShapeModel model = new ShapeModel();
        ShapeView view = new ShapeView();

        ShapeController controller =
                new ShapeController(model, view);

        controller.run();
    }
}