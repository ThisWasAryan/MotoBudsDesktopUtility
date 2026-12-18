package com.motorola.cn.cta.ctadialog;

import android.content.Context;
import android.os.Build;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class CommonUtils {
    public static boolean a(Context context) {
        if (Build.VERSION.SDK_INT >= 35) {
            try {
                if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion >= 35) {
                    return true;
                }
            } catch (Exception e) {
                Log.e("CommonUtils", "isAppTargetSdkOnV get target sdk version exception", e);
            }
        }
        return false;
    }
}
