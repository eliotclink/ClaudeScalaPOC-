ThisBuild / scalaVersion := "3.8.3"
ThisBuild / version      := "0.1.0"
ThisBuild / organization := "com.example"

lazy val root = (project in file("."))
  .settings(
    name := "scala-weed-simulator",
    libraryDependencies ++= Seq(
      "org.apache.pekko" %% "pekko-actor-typed" % "1.3.0",
      "org.apache.pekko" %% "pekko-slf4j"       % "1.3.0",
      "ch.qos.logback"   %  "logback-classic"   % "1.4.14",
      "org.scalatest"    %% "scalatest"          % "3.2.19" % Test
    )
  )
