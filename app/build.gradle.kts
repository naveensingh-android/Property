plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.app.property"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.app.property"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    // ⬇️ ADD THIS BLOCK ⬇️
    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    //sdp
    implementation(libs.sdp.android)
    implementation("com.google.android.flexbox:flexbox:3.0.0")
    //chart
    implementation(libs.mpandroidchart)
    //rangeSeekbar
    implementation (libs.rangeseekbar)

    implementation("androidx.media3:media3-exoplayer:1.2.0")
    implementation("androidx.media3:media3-ui:1.2.0")

    implementation("com.github.chrisbanes:PhotoView:2.3.0")

    implementation("com.google.android.flexbox:flexbox:3.0.0")

    implementation ("androidx.media3:media3-exoplayer:1.x.x")
    implementation ("androidx.media3:media3-ui:1.x.x")

    implementation ("com.google.android.material:material:1.x.x")

    implementation("com.github.prolificinteractive:material-calendarview:2.0.1")

    implementation ("com.jakewharton.threetenabp:threetenabp:1.4.4")

    implementation("androidx.activity:activity-ktx:1.8.2")
    implementation("androidx.fragment:fragment-ktx:1.6.2")
// For the UI (Sdp/Ssp)
    implementation("com.intuit.sdp:sdp-android:1.1.0")
    implementation("com.intuit.ssp:ssp-android:1.1.0")

    implementation("androidx.core:core-splashscreen:1.0.1")

    // Required for the advanced thumb styling
    implementation("com.google.android.material:material:1.12.0")

    implementation("androidx.cardview:cardview:1.0.0")

    implementation("com.daimajia.swipelayout:library:1.2.0@aar")
}