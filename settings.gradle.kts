rootProject.name = "demo"
dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }

}
include(":api:admin")
include(":common:captcha")
include(":common:redis")