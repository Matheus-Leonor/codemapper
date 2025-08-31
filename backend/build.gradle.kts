plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktor)
    alias(libs.plugins.kotlin.plugin.serialization)
    antlr
}

group = "com.codemapper"
version = "0.0.1"

application {
    mainClass = "io.ktor.server.cio.EngineMain"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(libs.ktor.server.call.logging)
    implementation(libs.ktor.server.content.negotiation)
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.ktor.server.cors)
    implementation(libs.ktor.server.cio)
    implementation(libs.logback.classic)

    // --- ANTLR ---
    antlr("org.antlr:antlr4:4.13.1")              // gera o código a partir dos .g4
    implementation("org.antlr:antlr4-runtime:4.13.1") // runtime necessário para usar o parser

    testImplementation(libs.ktor.server.test.host)
    testImplementation(libs.kotlin.test.junit)

}
/**
 * TASK GENERATE GRAMMAR SOURCE
 * Esse é um task especial criado pelo plugin antlr.
 * Ele serve para pegar seus arquivos .g4 (gramáticas do ANTLR) e gerar código Java/Kotlin (lexer, parser, visitor, listener, etc.).
 * Ele gera automaticamente algo como:
 *
 * build/generated-src/antlr/main/MyGrammarLexer.java
 * build/generated-src/antlr/main/MyGrammarParser.java
 * build/generated-src/antlr/main/MyGrammarBaseVisitor.java
 */

tasks.generateGrammarSource {
    maxHeapSize = "64m"
    arguments = listOf("-visitor", "-long-messages")
    outputDirectory = file("build/generated-src/antlr/main")
}

tasks.compileKotlin {
    dependsOn(tasks.generateGrammarSource)
}

/**
 * SOURCESETS
 * O Gradle só compila arquivos que estejam em pastas padrão (src/main/java, src/main/kotlin).
 * Como o ANTLR gera arquivos em build/generated-src/antlr/main, você precisa dizer pro Gradle:
 * 👉 “Ei, também compile essa pasta junto com o código principal”.
 */

sourceSets {
    main {
        java {
            srcDir("build/generated-src/antlr/main")
        }
        kotlin {
            srcDir("src/main/kotlin")
        }
    }
}

tasks.compileJava {
    dependsOn(tasks.generateGrammarSource)
}

tasks.compileTestKotlin {
    dependsOn(tasks.generateTestGrammarSource)
}
