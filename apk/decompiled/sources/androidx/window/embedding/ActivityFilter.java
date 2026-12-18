package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.core.ActivityComponentInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ActivityFilter;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class ActivityFilter {
    public final ActivityComponentInfo a;

    public ActivityFilter(ComponentName componentName) {
        ActivityComponentInfo activityComponentInfo = new ActivityComponentInfo(componentName);
        this.a = activityComponentInfo;
        MatcherUtils.d(activityComponentInfo.a, activityComponentInfo.b);
    }

    public final boolean a(Activity activity) {
        activity.getClass();
        return MatcherUtils.b(activity, this.a);
    }

    public final boolean b(Intent intent) {
        intent.getClass();
        return MatcherUtils.c(intent, this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActivityFilter) {
            return Intrinsics.a(this.a, ((ActivityFilter) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "ActivityFilter(componentName=" + this.a + ", intentAction=null)";
    }
}
