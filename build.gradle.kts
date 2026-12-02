plugins {
    kotlin("jvm") version "2.4.20"
    application
}

application {
    // Run a specific day with: ./gradlew run -PmainClass=Day01Kt
    mainClass = providers.gradleProperty("mainClass").orElse("Day01Kt")
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.9.3"
    }
}
