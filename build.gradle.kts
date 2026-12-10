plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
    maven("https://repo.essentialsx.net/releases/")
    // The Paper API of this plugin is old: its POMs (and EssentialsX's) need spigot-api, which the filtered PaperMC repository of paper-plugin does not serve.
    maven("https://repo.papermc.io/repository/maven-public/")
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
