// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.detekt) apply false
}
// .githooks/ 配下の Git フック (pre-push で detekt を実行) を有効化する。
// clone 後の初回ビルドで自動的に設定されるため、各自の手動設定は不要。
val installGitHooks by tasks.registering(Exec::class) {
    group = "git hooks"
    description = "Configures git to use the hooks in .githooks/ (pre-push runs detekt)."
    val gitDir = layout.projectDirectory.dir(".git").asFile
    // CI ではフック不要 (GitHub Actions などは環境変数 CI=true を設定する)
    val isCi = providers.environmentVariable("CI").isPresent
    onlyIf { gitDir.exists() && !isCi }
    commandLine("git", "config", "core.hooksPath", ".githooks")
}
