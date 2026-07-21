plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.example.project220"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.project220"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.firebase.database)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // ပြင်ဆင်လိုက်သည့် အပိုင်းများ 👇
    implementation("com.github.bumptech.glide:glide:4.16.0") // စာလုံးပေါင်းပြင်ပြီး version မြှင့်ထားပါတယ်
    implementation("com.google.code.gson:gson:2.10.1")
    implementation("io.coil-kt:coil-compose:2.6.0")

    // စာလုံးပေါင်းပြင်ဆင်ပြီး BOM သုံးထား၍ version ဖြုတ်ထားပါသည်
    implementation("androidx.compose.foundation:foundation")

    // BOM သုံးထားသည့်အတွက် version မလိုဘဲ မှန်ကန်သော package အမည်ဖြင့် ပြင်ဆင်ထားပါသည်
    implementation("androidx.compose.runtime:runtime-livedata")

    implementation("com.google.accompanist:accompanist-pager:0.28.0")
    implementation("com.google.accompanist:accompanist-pager-indicators:0.28.0")

    // Compose အတွက် ViewModel Dependency
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.0")

    // (အဆင်ပြေရင် collectAsStateWithLifecycle အတွက်ပါ တခါတည်း ထည့်ထားပါ)
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.0")
}