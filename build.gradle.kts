import com.github.spotbugs.snom.Confidence
import com.github.spotbugs.snom.Effort

plugins {
    id("java")
    alias(libs.plugins.run.paper)
    alias(libs.plugins.resource.factory)
    alias(libs.plugins.shadow)
    alias(libs.plugins.spotless)
    alias(libs.plugins.open.java.format)
    alias(libs.plugins.spotbugs)
}

group = "com.mrivanplays"
// The build number of GitHub Actions, or "unknown" for local builds
version = "1.0-b" + providers.environmentVariable("GITHUB_RUN_NUMBER").getOrElse("unknown")

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://eldonexus.de/repository/maven-public/")
}

dependencies {
    // deps
    compileOnly(libs.paper.api)
    compileOnly(libs.annotationconfig.yaml)

    // APs
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    compileOnly(libs.strokk.commands.annotations)
    annotationProcessor(libs.strokk.commands.processor)
}

spotless {
    java {
        // The open-java-format plugin adds its formatter here by itself
        licenseHeaderFile("license-header.txt")
    }
}

spotbugs {
    toolVersion = libs.versions.spotbugs.tool
    effort = Effort.MAX
    reportLevel = Confidence.LOW
    excludeFilter = file("spotbugs-exclude.xml")
}

tasks {
    runServer {
        minecraftVersion(libs.versions.minecraft.get())
        jvmArgs("-Xmx2G", "-Xms2G", "-Dcom.mojang.eula.agree=true")
    }
}

bukkitPluginYaml {
    name = rootProject.name
    main = "com.mrivanplays.exampleplugin.ExamplePlugin"
    apiVersion = libs.versions.minecraft.get()
    authors.add("Ivan Pekov")
    website = "https://mrivanplays.com/"
    libraries.add("com.mrivanplays:annotationconfig-yaml:" + libs.versions.annotationconfig.get())
}
