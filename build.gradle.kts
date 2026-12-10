plugins {
  kotlin("jvm") version "2.5.0"
  id("dev.zacsweers.metro") version "1.6.1"
  application
}
application { mainClass.set("repro.ReproKt") }
