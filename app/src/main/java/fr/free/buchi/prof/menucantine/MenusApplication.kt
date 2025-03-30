package fr.free.buchi.prof.menucantine

import android.app.Application
import fr.free.buchi.prof.menucantine.data.AppContainer
import fr.free.buchi.prof.menucantine.data.DefaultAppContainer

class AmphibiansApplication : Application() {
    /** AppContainer instance used by the rest of classes to obtain dependencies */
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
