package com.roxx.vcam

import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam

class CameraHook : IXposedHookLoadPackage {
    override fun handleLoadPackage(lpparam: LoadPackageParam) {
        if (lpparam.packageName == "android" || lpparam.packageName == "com.android.camera") {
            try {
                val cameraManagerClass = XposedHelpers.findClass("android.hardware.camera2.CameraManager", lpparam.classLoader)
                XposedBridge.hookAllMethods(cameraManagerClass, "openCamera", object : XC_MethodHook() {
                    override fun beforeHookedMethod(param: MethodHookParam) {
                        // Hook logic to inject virtual camera surface
                        XposedBridge.log("ROXX VCam: Camera Open Intercepted")
                    }
                })
            } catch (e: Exception) {
                XposedBridge.log("ROXX VCam Error: ${e.message}")
            }
        }
    }
}
