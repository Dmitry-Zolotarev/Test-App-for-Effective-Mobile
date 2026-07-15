package com.example.testtask

import android.app.Application
import com.example.testtask.data.di.dataModule
import com.example.testtask.feature.auth.di.authModule
import com.example.testtask.feature.courses.di.coursesModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class TestTaskApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@TestTaskApp)
            modules(
                dataModule,
                authModule,
                coursesModule
            )
        }
    }
}
