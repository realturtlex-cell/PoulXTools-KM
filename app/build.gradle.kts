plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }

android {
    namespace = "com.poulx.tools"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.poulx.tools"
        minSdk = 30
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
