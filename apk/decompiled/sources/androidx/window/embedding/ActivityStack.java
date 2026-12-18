package androidx.window.embedding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ActivityStack;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class ActivityStack {
    public final List a;
    public final boolean b;
    public final androidx.window.extensions.embedding.ActivityStack.Token c;

    public ActivityStack(List list, boolean z, androidx.window.extensions.embedding.ActivityStack.Token token) {
        this.a = list;
        this.b = z;
        this.c = token;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityStack)) {
            return false;
        }
        ActivityStack activityStack = (ActivityStack) obj;
        return this.a.equals(activityStack.a) && this.b == activityStack.b && Intrinsics.a(this.c, activityStack.c);
    }

    public final int hashCode() {
        int iC = l.c(this.a.hashCode() * 31, 31, this.b);
        androidx.window.extensions.embedding.ActivityStack.Token token = this.c;
        return iC + (token != null ? token.hashCode() : 0);
    }

    public final String toString() {
        return "ActivityStack{activitiesInProcess=" + this.a + ", isEmpty=" + this.b + ", token=" + this.c + '}';
    }
}
