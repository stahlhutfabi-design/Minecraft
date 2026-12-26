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

tasks.jar {
    manifest {
        attributes(
            "Main-Class" to "dev.voxelplatform.launcher.LauncherApp",
            "Implementation-Title" to "Voxel Platform",
            "Implementation-Version" to project.version
        )
    }
}

val packageInput = layout.buildDirectory.dir("jpackage/input")

tasks.register<Copy>("prepareJpackage") {
    dependsOn(tasks.jar)
    from(tasks.jar)
    from(configurations.runtimeClasspath)
    into(packageInput)
}

tasks.register<Exec>("packageAppImage") {
    group = "distribution"
    description = "Creates a standalone Linux app image."
    dependsOn("prepareJpackage")

    val output = layout.buildDirectory.dir("dist/VoxelPlatform")
    val input = packageInput
    val launcherJar = tasks.jar.get().archiveFileName.get()
    val javaExecutable = providers.environmentVariable("JAVA_HOME")
        .map { "$it/bin/jpackage" }
        .orElse("jpackage")

    commandLine(
        javaExecutable.get(),
        "--type", "app-image",
        "--name", "VoxelPlatform",
        "--input", input.get().asFile.absolutePath,
        "--module-path", input.get().asFile.absolutePath,
        "--add-modules",
        "java.base,java.desktop,java.logging,java.naming,java.sql,javafx.base,javafx.controls,javafx.fxml,javafx.graphics",
        "--main-jar", launcherJar,
        "--main-class", "dev.voxelplatform.launcher.LauncherApp",
        "--dest", layout.buildDirectory.dir("dist").get().asFile.absolutePath
    )
    doFirst {
        delete(layout.buildDirectory.dir("dist").get())
    }
}
