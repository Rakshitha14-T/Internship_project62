package com.mindmatrix.core.common.security

/**
 * Central place to document security conventions for the MindMatrix project.
 *
 * API KEY RULES:
 * 1. Never hardcode API keys in source files.
 * 2. Store keys in local.properties (already git-ignored).
 * 3. Expose only to the module that needs them via BuildConfig.
 *
 * Example local.properties:
 *   MAPS_API_KEY=YOUR_KEY_HERE
 *   WEB_CLIENT_ID=YOUR_CLIENT_ID.apps.googleusercontent.com
 *
 * Example build.gradle.kts usage (in app-paryavaran or app-kashtakala):
 *   secrets {
 *       propertiesFileName = "local.properties"
 *   }
 *   android {
 *       buildFeatures { buildConfig = true }
 *       defaultConfig {
 *           buildConfigField("String", "WEB_CLIENT_ID",
 *               "\"${localProperties["WEB_CLIENT_ID"]}\"")
 *       }
 *   }
 *
 * FIREBASE RULES:
 * - firestore.rules and storage.rules live in the project root.
 * - Always use Firebase Auth UID to scope reads/writes.
 *
 * Example Firestore rule:
 *   match /users/{userId} {
 *       allow read, write: if request.auth.uid == userId;
 *   }
 */
object SecurityConventions
