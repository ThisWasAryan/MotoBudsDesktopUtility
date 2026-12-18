package androidx.navigation.fragment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.Observer;
import defpackage.n3;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class FragmentNavigator$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    public final /* synthetic */ n3 f;

    public FragmentNavigator$sam$androidx_lifecycle_Observer$0(n3 n3Var) {
        this.f = n3Var;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function a() {
        return this.f;
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void e(Object obj) {
        this.f.i(obj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return this.f == ((FunctionAdapter) obj).a();
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode();
    }
}
