package com.google.android.material.color;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import androidx.core.os.BuildCompat;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class DynamicColors {
    public static final Map a;
    public static final Map b;

    /* JADX INFO: renamed from: com.google.android.material.color.DynamicColors$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements DeviceSupportCondition {
        @Override // com.google.android.material.color.DynamicColors.DeviceSupportCondition
        public final boolean a() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.color.DynamicColors$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 implements DeviceSupportCondition {
        public Long a;

        @Override // com.google.android.material.color.DynamicColors.DeviceSupportCondition
        public final boolean a() {
            if (this.a == null) {
                try {
                    Method declaredMethod = Build.class.getDeclaredMethod("getLong", String.class);
                    declaredMethod.setAccessible(true);
                    Long l = (Long) declaredMethod.invoke(null, "ro.build.version.oneui");
                    l.longValue();
                    this.a = l;
                } catch (Exception unused) {
                    this.a = -1L;
                }
            }
            return this.a.longValue() >= 40100;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface DeviceSupportCondition {
        boolean a();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface OnAppliedCallback {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface Precondition {
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        HashMap map = new HashMap();
        map.put("fcnt", anonymousClass1);
        map.put("google", anonymousClass1);
        map.put("hmd global", anonymousClass1);
        map.put("infinix", anonymousClass1);
        map.put("infinix mobility limited", anonymousClass1);
        map.put("itel", anonymousClass1);
        map.put("kyocera", anonymousClass1);
        map.put("lenovo", anonymousClass1);
        map.put("lge", anonymousClass1);
        map.put("meizu", anonymousClass1);
        map.put("motorola", anonymousClass1);
        map.put("nothing", anonymousClass1);
        map.put("oneplus", anonymousClass1);
        map.put("oppo", anonymousClass1);
        map.put("realme", anonymousClass1);
        map.put("robolectric", anonymousClass1);
        map.put("samsung", anonymousClass2);
        map.put("sharp", anonymousClass1);
        map.put("shift", anonymousClass1);
        map.put("sony", anonymousClass1);
        map.put("tcl", anonymousClass1);
        map.put("tecno", anonymousClass1);
        map.put("tecno mobile limited", anonymousClass1);
        map.put("vivo", anonymousClass1);
        map.put("wingtech", anonymousClass1);
        map.put("xiaomi", anonymousClass1);
        a = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("asus", anonymousClass1);
        map2.put("jio", anonymousClass1);
        b = Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class DynamicColorsActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
        /* JADX WARN: Code duplicated, block: B:10:0x002d  */
        /* JADX WARN: Code duplicated, block: B:8:0x001b  */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPreCreated(Activity activity, Bundle bundle) {
            Locale locale;
            DeviceSupportCondition deviceSupportCondition;
            Map map = DynamicColors.a;
            int i = BuildCompat.a;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 33) {
                if (i2 < 32) {
                    Map map2 = DynamicColors.a;
                    String str = Build.MANUFACTURER;
                    locale = Locale.ROOT;
                    deviceSupportCondition = (DeviceSupportCondition) map2.get(str.toLowerCase(locale));
                    if (deviceSupportCondition == null) {
                        deviceSupportCondition = (DeviceSupportCondition) DynamicColors.b.get(Build.BRAND.toLowerCase(locale));
                    }
                    if (deviceSupportCondition != null) {
                        return;
                    } else {
                        return;
                    }
                }
                Build.VERSION.CODENAME.getClass();
                if (!BuildCompat.a("Tiramisu")) {
                    Map map3 = DynamicColors.a;
                    String str2 = Build.MANUFACTURER;
                    locale = Locale.ROOT;
                    deviceSupportCondition = (DeviceSupportCondition) map3.get(str2.toLowerCase(locale));
                    if (deviceSupportCondition == null) {
                        deviceSupportCondition = (DeviceSupportCondition) DynamicColors.b.get(Build.BRAND.toLowerCase(locale));
                    }
                    if (deviceSupportCondition != null || !deviceSupportCondition.a()) {
                        return;
                    }
                }
            }
            throw null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
