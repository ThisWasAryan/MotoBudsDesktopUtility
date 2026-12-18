package androidx.appsearch.platformstorage.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class AppSearchVersionUtil {
    public static volatile long a = -1;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    public static class ApiHelperForQ {
        @DoNotInline
        public static String a(PackageManager packageManager) {
            return packageManager.getModuleInfo("com.android.appsearch", 1).getPackageName();
        }

        @DoNotInline
        public static long b(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }
    }

    public static long a(Context context) {
        context.getClass();
        if (a != -1) {
            return a;
        }
        synchronized (AppSearchVersionUtil.class) {
            if (a == -1) {
                long jB = 0;
                try {
                    PackageManager packageManager = context.getPackageManager();
                    String strA = ApiHelperForQ.a(packageManager);
                    if (strA != null) {
                        jB = ApiHelperForQ.b(packageManager.getPackageInfo(strA, 1073741824));
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                a = jB;
            }
        }
        return a;
    }

    public static boolean b() {
        int i = Build.VERSION.SDK_INT;
        if (i < 36) {
            return i >= 35 && Build.VERSION.CODENAME.equals("Baklava");
        }
        return true;
    }
}
