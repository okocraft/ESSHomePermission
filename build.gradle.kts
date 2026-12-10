plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
    maven("https://repo.essentialsx.net/releases/")
}

paperPlugin {
    paper(libs.platform.paper)
    jarName = "ESSHomePermission-${project.version}"
}

dependencies {
    compileOnly(libs.essentialsx) {
        exclude(group = "org.bstats", module = "bstats-bukkit")
    }
}
