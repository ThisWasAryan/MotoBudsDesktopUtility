package com.motorola.buds.core.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"buds-core_release"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoAiUtilKt {
    public static final boolean a(Context context, String str) {
        if (str != null && str.length() != 0) {
            try {
                PackageManager packageManager = context.getPackageManager();
                ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getApplicationInfo(str, PackageManager.ApplicationInfoFlags.of(0L)) : packageManager.getApplicationInfo(str, 0);
                applicationInfo.getClass();
                int i = applicationInfo.flags;
                boolean z = (i & 1) != 0;
                boolean z2 = (i & 128) != 0;
                if (z || z2) {
                    return true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    public static final boolean b(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getApplicationInfo("com.motorola.motosignature.app", PackageManager.ApplicationInfoFlags.of(0L)) : packageManager.getApplicationInfo("com.motorola.motosignature.app", 0);
            applicationInfo.getClass();
            return (applicationInfo.flags & 1) > 0;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static final boolean c(Context context) {
        Object obj;
        List<ResolveInfo> listQueryIntentActivities;
        List listH = CollectionsKt.H("com.lenovo.qira.action.QUANTUM_QUICK_ACTION", "com.motorola.uxcore.action.QUANTUM_QUICK_ACTION");
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        Iterator it = listH.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Intent intent = new Intent((String) next);
            if (Build.VERSION.SDK_INT >= 33) {
                listQueryIntentActivities = packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(128L));
                listQueryIntentActivities.getClass();
            } else {
                listQueryIntentActivities = packageManager.queryIntentActivities(intent, 128);
                listQueryIntentActivities.getClass();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listQueryIntentActivities) {
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                if (a(context, activityInfo != null ? activityInfo.packageName : null)) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                obj = next;
                break;
            }
        }
        return ((String) obj) != null;
    }
}
