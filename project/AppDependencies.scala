import sbt.*

object AppDependencies {

  private val bootstrapPlayVersion: String = "10.10.0"
  private val domainVersion: String        = "13.0.0"
  private lazy val logbackVersion          = "1.6.8"

  private val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc" %% "bootstrap-frontend-play-30" % bootstrapPlayVersion,
    "uk.gov.hmrc" %% "play-frontend-hmrc-play-30" % "13.19.0",
    "uk.gov.hmrc" %% "domain-play-30"             % domainVersion,
    "uk.gov.hmrc" %% "tax-year"                   % "6.0.0"
  )

  private val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc" %% "bootstrap-test-play-30" % bootstrapPlayVersion,
    "uk.gov.hmrc" %% "domain-test-play-30"    % domainVersion,
    "org.jsoup"    % "jsoup"                  % "1.24.1"
  ).map(_ % Test)

  // Temporary overrides to address CVE-2026-104721.
  // Remove once Play/Bootstrap includes patched Logback dependencies.
  val overrides: Seq[ModuleID] = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion,
    "ch.qos.logback" % "logback-core"    % logbackVersion
  )

  def apply(): Seq[ModuleID] = compile ++ test

}
