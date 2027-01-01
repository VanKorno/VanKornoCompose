package com.vankorno.vankornocompose

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.addCallback
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.core.view.WindowCompat
import androidx.lifecycle.SavedStateViewModelFactory
import androidx.lifecycle.ViewModelProvider
import com.vankorno.vankornocompose.db.LibDbVals.TT_Misc
import com.vankorno.vankornocompose.launcher.LibAppLauncher.beforeFirstLaunch
import com.vankorno.vankornocompose.launcher.LibAppLauncher.beforeNotFirstLaunch
import com.vankorno.vankornocompose.navig.Navig
import com.vankorno.vankornocompose.navig.PopupOFF
import com.vankorno.vankornocompose.theme_main.CColor
import com.vankorno.vankornocompose.theme_main.LibMainScaffold
import com.vankorno.vankornocompose.values.LibGlobals2.libVm
import com.vankorno.vankornocompose.values.LibGlobals2.ops
import com.vankorno.vankornocompose.values.LibLambdas2.exitApp
import com.vankorno.vankornocompose.values.LibLambdas2.popupOFF
import com.vankorno.vankornocompose.values.LibLambdas2.popupON
import com.vankorno.vankornocompose.vm.LibViewModel
import com.vankorno.vankornodb.api.DbRuntime.dbh
import com.vankorno.vankornodb.get.tableExists
import com.vankorno.vankornohelpers.clipboard.LibClipboard
import com.vankorno.vankornohelpers.dLog
import com.vankorno.vankornohelpers.makeToast
import com.vankorno.vankornohelpers.values.IColor
import com.vankorno.vankornohelpers.values.LibGlobals.actExists
import com.vankorno.vankornohelpers.values.LibGlobals.actPaused
import com.vankorno.vankornohelpers.values.LibGlobals.actRunning
import com.vankorno.vankornohelpers.values.LibGlobals.appStarted
import com.vankorno.vankornohelpers.values.LibGlobals.configChangeJustHappened
import com.vankorno.vankornohelpers.values.LibLambdas.getClipboard
import com.vankorno.vankornohelpers.values.LibLambdas.hideKeyboard
import com.vankorno.vankornohelpers.values.LibLambdas.longToast
import com.vankorno.vankornohelpers.values.LibLambdas.minimizeApp
import com.vankorno.vankornohelpers.values.LibLambdas.setClipboard
import com.vankorno.vankornohelpers.values.LibLambdas.shortToast

private const val TAG = "MAIN Act."

abstract class LibMainActivity(                       val statusBarColor: Color = CColor.Black,
                                                       val underAppColor: Int = IColor.Black,
                                                          val typography: Typography = Typography(),
                                                   val usesMinuteUpdater: Boolean = true,
) : ComponentActivity() {
    
    private lateinit var minUpdateReceiver: BroadcastReceiver
    
    override fun onCreate(                                          savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        // region LOG
            dLog(TAG, "onCreate()")
        // endregion
        actExists = true
        
        enableEdgeToEdge()
        
        LibScreen().scrConfig(this, underAppColor)
        
        libVm = ViewModelProvider(this, SavedStateViewModelFactory(application, this))[LibViewModel::class.java]
        
        initLibLambdas()
        
        beforeStartup()
        startup(savedInstanceState)
        afterStartup()
        
        setBackBtn()
        
        setContent {
            LibMainScaffold(statusBarColor, typography) {
                AppUI()
            }
        }
        
        afterCompose()
    }
    
    /** Full override.
    */
    @Composable
    protected abstract fun AppUI()
    
    /** Full override.
    */
    protected open fun beforeStartup() {}
    /** Full override.
    */
    protected open fun startupFirstLaunch() {}
    /** Full override.
    */
    protected open fun startupNotFirstLaunch() {}
    /** Full override.
    */
    protected open fun startupLaunch() {}
    /** Full override.
    */
    protected open fun startupConfigChange() {}
    
    /** By default runs this:
     *   startupNotFirstLaunch()
     *   startupLaunch()
     */
    protected open fun startupAfterProcessDeath() {
        startupNotFirstLaunch()
        startupLaunch()
    }
    
    
    private fun startup(                                            savedInstanceState: Bundle?
    ) {
        when {
            savedInstanceState == null -> {
                // region LOG
                    dLog(TAG, "startup(): Full startup logic runs...")
                // endregion
                val miscTableExists = dbh.tableExists(TT_Misc)
                
                if (!miscTableExists) {
                    beforeFirstLaunch()
                    // region LOG
                        dLog(TAG, "startupFirstLaunch()")
                    // endregion
                    startupFirstLaunch()
                } else {
                    beforeNotFirstLaunch()
                    // region LOG
                        dLog(TAG, "startupFirstLaunch()")
                    // endregion
                    startupNotFirstLaunch()
                }
                // region LOG
                    dLog(TAG, "startupLaunch()")
                // endregion
                startupLaunch()
            }
            configChangeJustHappened -> {
                // region LOG
                    dLog(TAG, "startup(): Config change logic runs...")
                // endregion
                startupConfigChange()
            }
            else -> {
                // region LOG
                    dLog(TAG, "startup(): Starting after process death...")
                // endregion
                startupAfterProcessDeath()
            }
        }
        configChangeJustHappened = false // Just in case
        appStarted = true
    }
    /** Full override.
    */
    protected open fun afterStartup() {}
    /** Full override.
    */
    protected open fun afterCompose() {}
    /** Full override.
    */
    protected open fun beforePausing() {}
    /** Full override.
    */
    protected open fun afterPausing() {}
    /** Full override.
    */
    protected open fun beforeStart() {}
    /** Full override.
    */
    protected open fun afterStart() {}
    /** Full override.
    */
    protected open fun beforeStop() {}
    /** Full override.
    */
    protected open fun afterStop() {}
    /** Full override.
    */
    protected open fun beforeDestroy() {}
    /** Full override.
    */
    protected open fun afterDestroy() {}
    /** Full override.
    */
    protected open fun onResumeAfterPause() {}
    /** Full override.
    */
    protected open fun beforeResuming() {}
    /** Full override.
    */
    protected open fun afterResuming() {}
    /** Full override.
    */
    protected open fun beforePopupOFF() {}
    /** Full override.
    */
    protected open fun afterPopupOFF() {}
    /** Full override.
    */
    protected open fun beforeMinimizingApp() {}
    /** Full override.
    */
    protected open fun beforeForceExit() {}
    
    /** Full override.
     *  Has ops.async{} already
     */
    protected open fun doEveryMinute() {}
    
    
    
    private fun initLibLambdas() {
        minimizeApp = {
            // region LOG
                dLog(TAG, "minimizeApp()")
            // endregion
            beforeMinimizingApp()
            finishAffinity()
        }
        exitApp = {
            // region LOG
                dLog(TAG, "exitApp()")
            // endregion
            beforeForceExit()
            finishAndRemoveTask()
        }
        
        popupON = {
            hideKeyboard()
            libVm.popupState.value = it
        }
        popupOFF = {
            beforePopupOFF()
            hideKeyboard()
            libVm.popupState.value = PopupOFF
            afterPopupOFF()
        }
        
        longToast = { makeToast(this, it, Toast.LENGTH_LONG) }
        shortToast = { makeToast(this, it, Toast.LENGTH_SHORT) }
        
        getClipboard = { LibClipboard.getClipboard(this) }
        setClipboard = { LibClipboard.setClipboard(this, it) }
    }
    
    
    
    
    private fun setBackBtn() {
        onBackPressedDispatcher.addCallback(this) { Navig.goBack.async() }
    }
    
    
    override fun onPause() {
        // region LOG
            dLog(TAG, "onPause()")
        // endregion
        beforePausing()
        
        super.onPause()
        
        if (usesMinuteUpdater)
            unregisterReceiver(minUpdateReceiver)
        
        actRunning = false
        actPaused = true
        
        afterPausing()
    }
    
    override fun onStart() {
        beforeStart()
        super.onStart()
        afterStart()
    }
    
    override fun onStop() {
        // region LOG
            dLog(TAG, "onStop()")
        // endregion
        beforeStop()
        
        super.onStop()
        actRunning = false
        
        afterStop()
    }
    
    
    override fun onDestroy() {
        // region LOG
            dLog(TAG, "onDestroy()")
        // endregion
        beforeDestroy()
        
        super.onDestroy()
        
        actExists = false
        configChangeJustHappened = isChangingConfigurations
        
        afterDestroy()
    }
    
    
    override fun onResume() {
        // region LOG
            dLog(TAG, "onResume()")
        // endregion
        beforeResuming()
        
        super.onResume()
        
        if (usesMinuteUpdater)
            startMinUpdater()
        
        if (actPaused)
            onResumeAfterPause()
        
        actRunning = true
        actPaused = false
        
        afterResuming()
    }
    
    
    private fun startMinUpdater() {
        val intentFilter = IntentFilter()
        intentFilter.addAction(Intent.ACTION_TIME_TICK)
        minUpdateReceiver = object : BroadcastReceiver() {
            override fun onReceive(                                            context: Context,
                                                                                intent: Intent,
            ) {
                ops.async {
                    doEveryMinute()
                }
            }
        }
        registerReceiver(minUpdateReceiver, intentFilter)
    }
    
    
}
