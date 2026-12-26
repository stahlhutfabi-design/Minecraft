package dev.voxelplatform.launcher;

import dev.voxelplatform.core.AppDirectories;
import dev.voxelplatform.database.ApplicationDatabase;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class LauncherApp extends Application {
    private ApplicationDatabase database;
    private StackPane content;

    @Override
    public void start(Stage stage) {
        AppDirectories directories = AppDirectories.fromSystem();
        database = new ApplicationDatabase(directories);

        BorderPane root = new BorderPane();
        root.setLeft(createSidebar());

        content = new StackPane();
        content.setPadding(new Insets(32));
        content.getChildren().add(createHomeView());
        root.setCenter(content);

        Scene scene = new Scene(root, 1180, 720);
        scene.getStylesheets().add(getClass().getResource("/launcher.css").toExternalForm());
        stage.setTitle("Voxel Platform");
        stage.setMinWidth(980);
        stage.setMinHeight(620);
        stage.setScene(scene);
        stage.setOnHidden(event -> database.close());
        stage.show();
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(8);
        sidebar.getStyleClass().add("sidebar");
        sidebar.setPrefWidth(220);
        sidebar.setPadding(new Insets(20, 12, 20, 12));

        Label brand = new Label("VOXEL PLATFORM");
        brand.getStyleClass().add("brand");
        sidebar.getChildren().addAll(
                brand,
                new Separator(),
                navButton("Home", "home"),
                navButton("Profiles", "profiles"),
                navButton("Mods", "mods"),
                navButton("Modpacks", "modpacks"),
                navButton("Servers", "servers"),
                navButton("Multiplayer", "multiplayer"),
                navButton("Downloads", "downloads"),
                navButton("Settings", "settings")
        );
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        Button account = new Button("No account signed in");
        account.getStyleClass().add("account");
        sidebar.getChildren().addAll(spacer, account);
        return sidebar;
    }

    private Button navButton(String title, String view) {
        Button button = new Button(title);
        button.getStyleClass().add("nav-button");
        button.setMaxWidth(Double.MAX_VALUE);
        button.setOnAction(event -> showView(view));
        return button;
    }

    private void showView(String view) {
        Pane pane = switch (view) {
            case "profiles" -> createPlaceholderView("Game Profiles",
                    "Create isolated Minecraft installations, loaders and mod sets.");
            case "mods" -> createPlaceholderView("Mod Manager",
                    "CurseForge and Modrinth integrations will be added in later phases.");
            case "modpacks" -> createPlaceholderView("Modpacks",
                    "Import and export CurseForge and Modrinth modpack formats.");
            case "servers" -> createPlaceholderView("Server Manager",
                    "Create and monitor genuine Minecraft dedicated servers.");
            case "multiplayer" -> createPlaceholderView("Multiplayer",
                    "Direct servers, private friend servers and connection diagnostics.");
            case "downloads" -> createPlaceholderView("Downloads",
                    "No active downloads.");
            case "settings" -> createPlaceholderView("Settings",
                    "Java runtimes, memory allocation, directories and API credentials.");
            default -> createHomeView();
        };
        content.getChildren().setAll(pane);
    }

    private VBox createHomeView() {
        VBox view = new VBox(18);
        view.getStyleClass().add("page");

        Label heading = new Label("PLAY");
        heading.getStyleClass().add("page-title");

        HBox profileCard = new HBox(18);
        profileCard.getStyleClass().add("profile-card");
        profileCard.setAlignment(Pos.CENTER_LEFT);

        VBox profile = new VBox(5);
        Label name = new Label("No profile selected");
        name.getStyleClass().add("profile-name");
        Label details = new Label("Create a profile to install and launch Minecraft");
        details.getStyleClass().add("muted");
        profile.getChildren().addAll(name, details);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Button play = new Button("Create profile");
        play.getStyleClass().add("play-button");
        play.setOnAction(event -> showView("profiles"));
        profileCard.getChildren().addAll(profile, spacer, play);

        view.getChildren().addAll(heading, profileCard);
        return view;
    }

    private VBox createPlaceholderView(String title, String description) {
        VBox view = new VBox(12);
        view.getStyleClass().add("page");
        Label heading = new Label(title);
        heading.getStyleClass().add("page-title");
        Label body = new Label(description);
        body.getStyleClass().add("muted");
        view.getChildren().addAll(heading, body);
        return view;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
