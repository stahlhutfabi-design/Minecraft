plugins {
    application
}

application {
    mainClass.set("dev.voxelplatform.launcher.LauncherApp")
}

dependencies {
    implementation(project(":core"))
    implementation(project(":database"))
    implementation(project(":api"))
    implementation("org.openjfx:javafx-base:21.0.5:linux")
    implementation("org.openjfx:javafx-graphics:21.0.5:linux")
    implementation("org.openjfx:javafx-controls:21.0.5:linux")
    implementation("org.openjfx:javafx-fxml:21.0.5:linux")
}
