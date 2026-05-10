ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.8.3"

lazy val root = (project in file("."))
  .settings(
    name := "hello-scala",
    libraryDependencies += "com.lihaoyi" %% "os-lib" % "0.11.8"
  )
