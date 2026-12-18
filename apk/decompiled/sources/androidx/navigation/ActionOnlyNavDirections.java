package androidx.navigation;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.os.BundleKt;
import defpackage.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/ActionOnlyNavDirections;", "Landroidx/navigation/NavDirections;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final /* data */ class ActionOnlyNavDirections implements NavDirections {
    public final int a;
    public final Bundle b;

    public ActionOnlyNavDirections(int i) {
        this.a = i;
        Pair[] pairArr = new Pair[0];
        this.b = BundleKt.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    @Override // androidx.navigation.NavDirections
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Bundle getB() {
        return this.b;
    }

    @Override // androidx.navigation.NavDirections
    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getA() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ActionOnlyNavDirections.class.equals(obj.getClass()) && this.a == ((ActionOnlyNavDirections) obj).a;
    }

    public final int hashCode() {
        return 31 + this.a;
    }

    public final String toString() {
        return l.n(new StringBuilder("ActionOnlyNavDirections(actionId="), this.a, ')');
    }
}
