plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral()
}

val seleniumVersion = "4.13.0"
val testngVersion = "7.8.0"
val appiumVersion = "8.5.1"
val webdrivermanagerVersion = "5.6.2"
val slf4jVersion = "2.0.9"

dependencies {
    testImplementation("org.seleniumhq.selenium:selenium-java:${seleniumVersion}")
    testImplementation("io.github.bonigarcia:webdrivermanager:${webdrivermanagerVersion}")
    testImplementation("io.appium:java-client:${appiumVersion}")
    testImplementation("org.slf4j:slf4j-simple:${slf4jVersion}")
    testImplementation("org.testng:testng:${testngVersion}")
}

tasks.test {
    useTestNG {
        suites("src/test/resources/testng.xml")
    }

    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = true
    }
}

tasks.withType<Test>().configureEach {

    when {
        project.hasProperty("all") -> {
            useTestNG {
                suites("src/test/resources/testng.xml")
            }
        }
    }
}