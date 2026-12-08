plugins {
    id("multiloader-loader")
    id("net.neoforged.moddev") version "2.0.150"
}

version = "neoforge-${project.property("mod_version")}+${project.property("minecraft_version")}"

base {
    archivesName = "${project.property("archives_base_name")}"
}

neoForge {
    version = "${project.property("neoforge_version")}"

    accessTransformers.from(project.file("src/main/resources/META-INF/accesstransformer.cfg"))

    runs {
        register("client") {
            client()
            ideName = "NeoForge Client (${project.path})"
            gameDirectory = project.file("run")
        }
        register("server") {
            server()
            ideName = "NeoForge Server (${project.path})"
            gameDirectory = project.file("run")
        }
    }

    mods {
        register("antixray") {
            sourceSet(sourceSets.main.get())
        }
    }
}

dependencies {
    implementation(jarJar("com.moandjiezana.toml:toml4j:${project.property("toml_version")}")!!)
}

publishMods {
    file.set(tasks.jar.get().archiveFile)

    displayName.set("AntiXray ${version.get()}")
    modLoaders.addAll("neoforge")

    curseforge {
        projectId.set("560511")
    }
}
