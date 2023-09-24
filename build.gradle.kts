
plugins {
    id("org.springframework.boot") version "3.0.5"
    id("org.jetbrains.kotlin.jvm") version "1.9.20-Beta2"
}
apply(plugin = "io.spring.dependency-management")

group = "com.lomovtsev"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.8.1")
    testImplementation("org.junit.jupiter:junit-jupiter:5.8.1")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.8.1")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    implementation("log4j:log4j:1.2.17")

}