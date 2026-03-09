plugins {
	kotlin("jvm") version "2.3.0"
	application
}

application {
	mainClass = "com.tomrenner.MainKt"
}

group = "com.tomrenner"
version = "1.0-SNAPSHOT"

repositories {
	mavenCentral()
}

dependencies {
	testImplementation(kotlin("test"))
}

kotlin {
	jvmToolchain(25)
}

tasks.test {
	useJUnitPlatform()
}