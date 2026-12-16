package com.example.starter

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/** Keep [onCreate] lightweight so the launch splash can hand off to the first screen quickly. */
@HiltAndroidApp
class StarterApplication : Application()
