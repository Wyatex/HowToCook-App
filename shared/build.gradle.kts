import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }
    
    jvm()
    
    js {
        browser()
    }
    
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
    }
    
    androidLibrary {
       namespace = "com.wyatex.how_to_cook.shared"
       compileSdk = libs.versions.android.compileSdk.get().toInt()
       minSdk = libs.versions.android.minSdk.get().toInt()
    
       compilerOptions {
           jvmTarget = JvmTarget.JVM_11
       }
       androidResources {
           enable = true
       }
       withHostTest {
           isIncludeAndroidResources = true
       }
    }
    
    sourceSets {
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.navigation.compose)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.markdown.renderer)
            implementation(compose.materialIconsExtended)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        jsMain.dependencies {
            implementation(libs.wrappers.browser)
        }
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)
}

tasks.register("generateResourceIndex") {
    val resDir = file("src/commonMain/composeResources/files/HowToCookResource")
    inputs.dir(resDir)
    val outputFile = file("src/commonMain/composeResources/files/index.json")
    outputs.file(outputFile)

    doLast {
        if (!resDir.exists()) return@doLast
        val files = resDir.walkTopDown().filter { it.isFile && it.name != "index.json" }.map { 
            it.toRelativeString(resDir).replace('\\', '/')
        }.toList()
        
        val jsonContent = "{\n  \"resources\": [\n" + 
            files.joinToString(",\n") { "    \"HowToCookResource/$it\"" } + 
            "\n  ]\n}"
        outputFile.writeText(jsonContent)
        println("Resource index generated at $outputFile")
    }
}

tasks.matching { it.name.contains("generateComposeResClass") || it.name.contains("processResources") || it.name.contains("copyNonXmlValueResources") }.configureEach {
    dependsOn("generateResourceIndex")
}