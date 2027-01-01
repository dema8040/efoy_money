package com.efoy.money

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application entry point for Hilt.
 * Firebase is initialized automatically by FirebaseInitProvider using
 * the resources generated from app/google-services.json.
 */
@HiltAndroidApp
class EfoyApplication : Application()
