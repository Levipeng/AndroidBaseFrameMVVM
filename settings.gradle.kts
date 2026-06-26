pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven { url = java.net.URI.create("https://maven.google.com") }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // JitPack（ARouter / AutoSize / BRVAH / PermissionX）
        maven { url=java.net.URI.create( "https://jitpack.io" )}

        // 腾讯 TBS
        maven { url =java.net.URI.create("https://mirrors.tencent.com/nexus/repository/maven-public/") }
        gradlePluginPortal()
        maven { url = java.net.URI.create("https://maven.google.com") }
    }
}

rootProject.name = "AndroidBaseFrameMVVM"

include(
    ":app",
    ":lib_base",
    ":lib_common",
    ":module_home"
)
include(":module_main")
include(":module_sub")
include(":module_me")
