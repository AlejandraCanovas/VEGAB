plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktor)
    alias(libs.plugins.kotlin.plugin.serialization)
}

kotlin {
    jvmToolchain(21)
    //jvmToolchain(24)
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<JavaExec> {
    systemProperty("file.encoding", "UTF-8")
    jvmArgs = listOf("-Dfile.encoding=UTF-8", "-Dconsole.encoding=UTF-8")
}

group = "ies.sequeros"
version = "0.0.1"

application {
    mainClass = "io.ktor.server.netty.EngineMain"
    applicationDefaultJvmArgs = listOf(
        "-Dfile.encoding=UTF-8"
    )
}

dependencies {
    dependencies {
        // Ktor Server - VERSIONES EXPLÍCITAS
        implementation("io.ktor:ktor-server-core-jvm:2.3.7")
        implementation("io.ktor:ktor-server-netty-jvm:2.3.7")
        implementation("io.ktor:ktor-server-content-negotiation-jvm:2.3.7")
        implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:2.3.7")
        implementation("io.ktor:ktor-server-status-pages-jvm:2.3.7")
        implementation("io.ktor:ktor-server-config-yaml:2.3.7")

        // Logging
        implementation("ch.qos.logback:logback-classic:1.4.14")

        // Testing
        testImplementation("io.ktor:ktor-server-test-host-jvm:2.3.7")
        testImplementation("org.jetbrains.kotlin:kotlin-test-junit:1.9.22")

        // Koin (Inyección de dependencias)
        implementation("io.insert-koin:koin-ktor:3.5.6")
        implementation("io.insert-koin:koin-logger-slf4j:3.5.6")

        // Hibernate & Database
        implementation("org.hibernate.orm:hibernate-core:6.4.4.Final")
        implementation("org.hibernate.orm:hibernate-hikaricp:6.4.4.Final")
        implementation("jakarta.persistence:jakarta.persistence-api:3.1.0")
        implementation("org.postgresql:postgresql:42.7.3")
    }
}
