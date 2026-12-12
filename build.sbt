val scala3Version = "3.6.2"

ThisBuild / scalaVersion := scala3Version

lazy val root = (project in file("."))
  .settings(
    name := "lambda-interpreter",
    libraryDependencies += "org.typelevel" %% "cats-parse" % "1.1.0"
  )
