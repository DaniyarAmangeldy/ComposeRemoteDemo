pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()

        // Добавляем репозиторий с экспериментальными сборками AndroidX
        maven { url = java.net.URI("https://androidx.dev/snapshots/builds") }
        // Точный URL официального dev-репозитория AndroidX
        maven { url = java.net.URI("https://maven.pkg.jetbrains.space/public/p/compose/main") }
        // Альтернативный репозиторий пре-релизов Google
        maven { url = java.net.URI("https://androidx.dev/storage/compose-compiler/repository/") }
    }
}
rootProject.name = "backend"
