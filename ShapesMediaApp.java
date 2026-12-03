import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.scene.shape.*;
import javafx.scene.paint.Color;
import javafx.scene.effect.*;
import javafx.scene.media.*;
import javafx.geometry.Pos;
import java.io.File;
public class ShapesMediaApp extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    public void start(Stage stage) {
        Circle sun = new Circle(35, Color.DARKORANGE);
        Rectangle satellite = new Rectangle(65, 50, Color.MEDIUMPURPLE);
        Polygon spaceship = new Polygon(40, 0, 0, 85, 40, 63, 80, 85);
        spaceship.setFill(Color.SKYBLUE);
        Glow glow = new Glow(1.0);
        DropShadow shadow = new DropShadow(5, 15, 15, Color.BLACK);
        sun.setEffect(glow);
        satellite.setEffect(shadow);
        Button glowButton = new Button("Solar Glow");
        Button shadowButton = new Button("Satellite Shadow");
        glowButton.setOnAction(e -> {
            if (sun.getEffect() == null)
                sun.setEffect(glow);
            else
                sun.setEffect(null);
        });
        shadowButton.setOnAction(e -> {
            if (satellite.getEffect() == null)
                satellite.setEffect(shadow);
            else
                satellite.setEffect(null);
        });
        Slider slider = new Slider(20, 60, 35);
        sun.radiusProperty().bind(slider.valueProperty());
        Media media = new Media(new File("music.mp3").toURI().toString());
        MediaPlayer player = new MediaPlayer(media);
        Button play = new Button("Play");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");
        play.setOnAction(e -> player.play());
        pause.setOnAction(e -> player.pause());
        stop.setOnAction(e -> player.stop());
        HBox shapes = new HBox(40, sun, satellite, spaceship);
        HBox effects = new HBox(15, glowButton, shadowButton);
        HBox controls = new HBox(15, play, pause, stop);
        shapes.setAlignment(Pos.CENTER);
        shapes.setMinHeight(150);
        effects.setAlignment(Pos.CENTER);
        controls.setAlignment(Pos.CENTER);
        VBox vbox = new VBox(15, shapes, effects, slider, controls);
        vbox.setAlignment(Pos.CENTER);
        stage.setScene(new Scene(vbox, 500, 400));
        stage.setTitle("Cosmic Sound");
        stage.show();
    }
}
