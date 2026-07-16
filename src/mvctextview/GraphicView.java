package mvctextview;

import java.util.Observable;
import java.util.Observer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

/** Draws the triangle and refreshes whenever its model changes. */
public class GraphicView extends Pane implements Observer {
    private static final double PADDING = 45.0;

    private final RightTriangle target;
    private final Canvas canvas = new Canvas();

    public GraphicView(RightTriangle target) {
        this.target = target;
        target.addObserver(this);

        setPrefSize(360, 280);
        setMinSize(240, 200);
        getChildren().add(canvas);

        canvas.widthProperty().bind(widthProperty());
        canvas.heightProperty().bind(heightProperty());
        widthProperty().addListener((observable, oldValue, newValue) -> draw());
        heightProperty().addListener((observable, oldValue, newValue) -> draw());
    }

    @Override
    public void update(Observable model, Object argument) {
        draw();
    }

    private void draw() {
        double width = getWidth();
        double height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }

        GraphicsContext graphics = canvas.getGraphicsContext2D();
        graphics.clearRect(0, 0, width, height);

        double base = target.getBase();
        double triangleHeight = target.getHeight();
        double availableWidth = Math.max(1, width - 2 * PADDING);
        double availableHeight = Math.max(1, height - 2 * PADDING);
        double scale = Math.min(
                availableWidth / Math.max(base, 1),
                availableHeight / Math.max(triangleHeight, 1));

        double drawnBase = base * scale;
        double drawnHeight = triangleHeight * scale;
        double left = PADDING;
        double bottom = height - PADDING;

        graphics.setFill(Color.LIGHTSKYBLUE);
        graphics.fillPolygon(
                new double[]{left, left + drawnBase, left},
                new double[]{bottom, bottom, bottom - drawnHeight}, 3);
        graphics.setStroke(Color.DARKBLUE);
        graphics.setLineWidth(2);
        graphics.strokePolygon(
                new double[]{left, left + drawnBase, left},
                new double[]{bottom, bottom, bottom - drawnHeight}, 3);

        graphics.setFill(Color.BLACK);
        graphics.fillText("base = " + base, left + drawnBase / 2 - 25, bottom + 20);
        graphics.fillText("height = " + triangleHeight, 5, bottom - drawnHeight / 2);
        graphics.fillText("hypotenuse = " + target.getHypotenuse(),
                left + drawnBase / 2, bottom - drawnHeight / 2 - 8);

        double markerSize = Math.min(16, Math.min(drawnBase, drawnHeight) / 3);
        if (markerSize > 2) {
            graphics.strokePolyline(
                    new double[]{left, left + markerSize, left + markerSize},
                    new double[]{bottom - markerSize, bottom - markerSize, bottom}, 3);
        }
    }
}
