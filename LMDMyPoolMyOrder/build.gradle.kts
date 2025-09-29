plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)

}

android {
    namespace = "com.example.lmdmypoolmyorder"
    compileSdk = 36

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.navigation.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    //Navigation
    implementation(libs.androidx.navigation.compose)
    // Retrofit
    implementation(libs.retrofit)
    // Gson Converter
    implementation(libs.converter.gson)
    // OkHttp
    implementation(libs.okhttp)
    // OkHttp Logging Interceptor
    implementation(libs.logging.interceptor)
    // Koin
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)
    //Network
    implementation("com.github.Raghad-almehmadi:network_library:3")
    //Horizontal list library
    implementation("com.github.shsaudhrb:HorizontalList:0882e3c3a0")
    // vertical list library
    implementation("com.github.etharalrehaili4:verticallist:834045a12a")
    // location lib
    implementation("com.github.R-0515:core-location:-SNAPSHOT")
    //Login/Out
    implementation("com.github.shsaudhrb:Login-Logout:-SNAPSHOT")
}