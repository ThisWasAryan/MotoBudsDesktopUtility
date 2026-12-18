package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.core.ActivityComponentInfo;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/MatcherUtils;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MatcherUtils {
    /* JADX WARN: Code duplicated, block: B:27:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x004d A[RETURN] */
    public static boolean a(ActivityComponentInfo activityComponentInfo, ActivityComponentInfo activityComponentInfo2) {
        activityComponentInfo2.getClass();
        String str = activityComponentInfo2.b;
        String str2 = activityComponentInfo2.a;
        if (activityComponentInfo == null) {
            if (Intrinsics.a(str2, "*") && Intrinsics.a(str, "*")) {
                return true;
            }
            return false;
        }
        String str3 = activityComponentInfo.b;
        String str4 = activityComponentInfo.a;
        if (StringsKt.m(activityComponentInfo.toString(), "*", false)) {
            j.x("Wildcard can only be part of the rule.");
            return false;
        }
        boolean z = Intrinsics.a(str4, str2) || e(str4, str2);
        boolean z2 = Intrinsics.a(str3, str) || e(str3, str);
        if (z && z2) {
            return true;
        }
        return false;
    }

    public static boolean b(Activity activity, ActivityComponentInfo activityComponentInfo) {
        activity.getClass();
        activityComponentInfo.getClass();
        ComponentName componentName = activity.getComponentName();
        componentName.getClass();
        if (a(new ActivityComponentInfo(componentName), activityComponentInfo)) {
            return true;
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            return c(intent, activityComponentInfo);
        }
        return false;
    }

    public static boolean c(Intent intent, ActivityComponentInfo activityComponentInfo) {
        String str;
        intent.getClass();
        activityComponentInfo.getClass();
        String str2 = activityComponentInfo.a;
        ComponentName component = intent.getComponent();
        if (a(component != null ? new ActivityComponentInfo(component) : null, activityComponentInfo)) {
            return true;
        }
        if (intent.getComponent() == null && (str = intent.getPackage()) != null) {
            return (str.equals(str2) || e(str, str2)) && Intrinsics.a(activityComponentInfo.b, "*");
        }
        return false;
    }

    public static void d(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.length() <= 0) {
            j.x("Package name must not be empty");
            return;
        }
        if (str2.length() <= 0) {
            j.x("Activity class name must not be empty");
            return;
        }
        if (StringsKt.m(str, "*", false) && StringsKt.z(str, "*", 0, false, 6) != str.length() - 1) {
            j.x("Wildcard in package name is only allowed at the end.");
        } else {
            if (!StringsKt.m(str2, "*", false) || StringsKt.z(str2, "*", 0, false, 6) == str2.length() - 1) {
                return;
            }
            j.x("Wildcard in class name is only allowed at the end.");
        }
    }

    public static boolean e(String str, String str2) {
        if (!StringsKt.m(str2, "*", false)) {
            return false;
        }
        if (str2.equals("*")) {
            return true;
        }
        if (StringsKt.z(str2, "*", 0, false, 6) == StringsKt.E(str2, 6, "*") && StringsKt.t(str2, "*", false)) {
            return StringsKt.S(str, str2.substring(0, str2.length() - 1), false);
        }
        j.x("Name pattern with a wildcard must only contain a single wildcard in the end");
        return false;
    }
}
