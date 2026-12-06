plugins { id("com.android.application") }
android {
    namespace = "com.html2apk.app77979"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.html2apk.app77979"
        minSdk = 16
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }
}
