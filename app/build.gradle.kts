plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android { namespace="com.surveyingpro.demo"; compileSdk=35; defaultConfig { applicationId="com.surveyingpro.demo"; minSdk=23; targetSdk=28; versionCode=1; versionName="0.1" }; compileOptions { sourceCompatibility=JavaVersion.VERSION_17; targetCompatibility=JavaVersion.VERSION_17 }; kotlinOptions { jvmTarget="17" } }
