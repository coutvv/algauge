
plugins {
    id("org.springframework.boot") version "3.0.5"
    id("org.jetbrains.kotlin.jvm") version "1.9.20-Beta2"
}
apply(plugin = "io.spring.dependency-management")

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}
group = "com.lomovtsev"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // https://mvnrepository.com/artifact/com.google.guava/guava
    implementation("com.google.guava:guava:33.4.8-jre")
    
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.8.1")
    testImplementation("org.junit.jupiter:junit-jupiter:5.8.1")
    testImplementation("org.junit.jupiter:junit-jupiter-engine:5.8.1")

    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    implementation("log4j:log4j:1.2.17")
    // https://mvnrepository.com/artifact/org.mnode.ical4j/ical4j
    implementation("org.mnode.ical4j:ical4j:4.0.0-rc1")
    implementation("net.sf.biweekly:biweekly:0.6.7")

    // https://mvnrepository.com/artifact/org.threeten/threeten-extra
    implementation("org.threeten:threeten-extra:1.7.2")

    implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.5.0")

    // https://mvnrepository.com/artifact/org.graphstream/gs-core
    implementation("org.graphstream:gs-core:2.0")
    // https://mvnrepository.com/artifact/org.graphstream/gs-ui-swing
    implementation("org.graphstream:gs-ui-swing:2.0")


    // https://mvnrepository.com/artifact/org.projectlombok/lombok
    compileOnly("org.projectlombok:lombok:1.18.34")
// https://mvnrepository.com/artifact/org.dhatim/fastexcel
    implementation("org.dhatim:fastexcel:0.18.3")
// https://mvnrepository.com/artifact/org.dhatim/fastexcel-reader
    implementation("org.dhatim:fastexcel-reader:0.18.3")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0-RC")
}

tasks.test {
    useJUnitPlatform()
}
