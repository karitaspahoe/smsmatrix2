buildscript {
	repositories {
		google()
		mavenCentral()
	}
	dependencies {
		classpath(libs.gradle)
		classpath(libs.kotlin.gradle.plugin)
		classpath(libs.compose.compiler.gradle.plugin)
	}
}

plugins {
	id("org.sonarqube") version "7.6.0.18749"
}

sonar {
	properties {
		property("sonar.projectKey", "karitaspahoe_smsmatrix2")
		property("sonar.organization", "karitaspahoe")
		property("sonar.host.url", "https://sonarcloud.io")
	}
}

tasks.register<Delete>("clean") {
	delete(rootProject.layout.buildDirectory)
}