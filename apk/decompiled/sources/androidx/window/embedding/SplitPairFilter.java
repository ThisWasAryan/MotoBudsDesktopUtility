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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/SplitPairFilter;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class SplitPairFilter {
    public final ActivityComponentInfo a;
    public final ActivityComponentInfo b;

    public SplitPairFilter(ComponentName componentName, ComponentName componentName2) {
        ActivityComponentInfo activityComponentInfo = new ActivityComponentInfo(componentName);
        ActivityComponentInfo activityComponentInfo2 = new ActivityComponentInfo(componentName2);
        this.a = activityComponentInfo;
        this.b = activityComponentInfo2;
        MatcherUtils.d(activityComponentInfo.a, activityComponentInfo.b);
        MatcherUtils.d(activityComponentInfo2.a, activityComponentInfo2.b);
    }

    public final boolean a(Activity activity, Intent intent) {
        activity.getClass();
        intent.getClass();
        return MatcherUtils.b(activity, this.a) && MatcherUtils.c(intent, this.b);
    }

    public final boolean b(Activity activity, Activity activity2) {
        activity.getClass();
        activity2.getClass();
        return MatcherUtils.b(activity, this.a) && MatcherUtils.b(activity2, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!SplitPairFilter.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        SplitPairFilter splitPairFilter = (SplitPairFilter) obj;
        return Intrinsics.a(this.a, splitPairFilter.a) && Intrinsics.a(this.b, splitPairFilter.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SplitPairFilter{primaryActivityName=");
        ActivityComponentInfo activityComponentInfo = this.a;
        sb.append(new ComponentName(activityComponentInfo.a, activityComponentInfo.b));
        sb.append(", secondaryActivityName=");
        ActivityComponentInfo activityComponentInfo2 = this.b;
        sb.append(new ComponentName(activityComponentInfo2.a, activityComponentInfo2.b));
        sb.append(", secondaryActivityAction=null}");
        return sb.toString();
    }
}
