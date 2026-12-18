package com.motorola.motobuds.common;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.utils.MotoAiUtilKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.repository.GestureRepositoryImpl;
import defpackage.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/common/QuantumUtils;", "", "QuantumDeviceInfo", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class QuantumUtils {
    public static final String a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/QuantumUtils$QuantumDeviceInfo;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class QuantumDeviceInfo {
        public final boolean a;
        public final String b;
        public final List c;

        public QuantumDeviceInfo(boolean z, String str, ArrayList arrayList) {
            this.a = z;
            this.b = str;
            this.c = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QuantumDeviceInfo)) {
                return false;
            }
            QuantumDeviceInfo quantumDeviceInfo = (QuantumDeviceInfo) obj;
            return this.a == quantumDeviceInfo.a && this.b.equals(quantumDeviceInfo.b) && Intrinsics.a(this.c, quantumDeviceInfo.c);
        }

        public final int hashCode() {
            int iE = l.e(this.b, Boolean.hashCode(this.a) * 31, 31);
            List list = this.c;
            return iE + (list == null ? 0 : list.hashCode());
        }

        public final String toString() {
            return "QuantumDeviceInfo(isQuantumDevice=" + this.a + ", action=" + this.b + ", resolveInfoList=" + this.c + ")";
        }
    }

    static {
        boolean z = Logger.a;
        a = Logger.Companion.a();
    }

    public static int a(GestureRepositoryImpl gestureRepositoryImpl) {
        int iB = gestureRepositoryImpl != null ? gestureRepositoryImpl.b() : R.string.moto_ai_title;
        return (iB == R.string.quantum_motorola_title || iB == R.string.quantum_lenovo_title) ? R.string.qira : R.string.moto_ai_title;
    }

    public static Intent b(Context context) {
        String str;
        ResolveInfo resolveInfo;
        ActivityInfo activityInfo;
        Intent intent = new Intent("com.lenovo.qira.action.QUICK_LAUNCH");
        intent.setPackage("com.lenovo.qira");
        intent.putExtra("source", "BUDS");
        intent.putExtra("origin", "oobe");
        if (context.getPackageManager().resolveActivity(intent, 0) != null) {
            return intent;
        }
        QuantumDeviceInfo quantumDeviceInfoC = c(context);
        String str2 = quantumDeviceInfoC.b;
        if (quantumDeviceInfoC.a && str2.length() > 0) {
            List list = quantumDeviceInfoC.c;
            if (list == null || (resolveInfo = (ResolveInfo) CollectionsKt.y(list)) == null || (activityInfo = resolveInfo.activityInfo) == null || (str = activityInfo.packageName) == null) {
                str = "com.lenovo.qira";
            }
            if (str.equals("com.lenovo.qira") || str2.equals("com.lenovo.qira.action.QUANTUM_QUICK_ACTION")) {
                Intent intent2 = new Intent(str2);
                intent2.setPackage("com.lenovo.qira");
                intent2.putExtra("source", "BUDS");
                intent2.putExtra("origin", "oobe");
                if (context.getPackageManager().resolveActivity(intent2, 0) != null) {
                    return intent2;
                }
            }
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.lenovo.qira");
        if (launchIntentForPackage == null) {
            return null;
        }
        launchIntentForPackage.putExtra("source", "BUDS");
        launchIntentForPackage.putExtra("origin", "oobe");
        return launchIntentForPackage;
    }

    public static QuantumDeviceInfo c(Context context) {
        Object next;
        boolean zIsEmpty;
        List listH = CollectionsKt.H("com.lenovo.qira.action.QUANTUM_QUICK_ACTION", "com.motorola.uxcore.action.QUANTUM_QUICK_ACTION");
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        Iterator it = listH.iterator();
        ArrayList arrayList = null;
        List<ResolveInfo> list = null;
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Intent intent = new Intent((String) next);
            List<ResolveInfo> listQueryIntentActivities = Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(128L)) : packageManager.queryIntentActivities(intent, 128);
            listQueryIntentActivities.getClass();
            zIsEmpty = listQueryIntentActivities.isEmpty();
            if (!zIsEmpty) {
                list = listQueryIntentActivities;
            }
        } while (zIsEmpty);
        String str = (String) next;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                String str2 = ((ResolveInfo) obj).activityInfo.packageName;
                str2.getClass();
                if (MotoAiUtilKt.a(context, str2)) {
                    arrayList.add(obj);
                }
            }
        }
        boolean z = (str == null || arrayList == null || arrayList.isEmpty()) ? false : true;
        Log.i(a, "isQuantumDevice : " + z);
        if (str == null) {
            str = "";
        }
        return new QuantumDeviceInfo(z, str, arrayList);
    }

    public static boolean d(Context context) {
        try {
            ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getApplicationInfo("com.lenovo.qira", PackageManager.ApplicationInfoFlags.of(0L)) : context.getPackageManager().getApplicationInfo("com.lenovo.qira", 0);
            applicationInfo.getClass();
            return applicationInfo.enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    public static boolean e(Context context, String str) {
        int i;
        Object next;
        Set set = Utils.a;
        boolean z = Utils.t() || Utils.r(context);
        MotoBudsModel.i.getClass();
        if (str.length() == 0) {
            i = 0;
        } else {
            Iterator it = ((AbstractList) MotoBudsModel.k).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((MotoBudsModel) next).f.equalsIgnoreCase(str));
            MotoBudsModel motoBudsModel = (MotoBudsModel) next;
            if (motoBudsModel != null) {
                i = motoBudsModel.h;
            } else {
                i = 0;
            }
        }
        return z && (i >= 2);
    }
}
