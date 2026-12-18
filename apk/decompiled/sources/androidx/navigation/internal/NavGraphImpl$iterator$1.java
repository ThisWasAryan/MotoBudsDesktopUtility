package androidx.navigation.internal;

import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayCompatKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.navigation.NavDestination;
import defpackage.j;
import defpackage.y5;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/navigation/internal/NavGraphImpl$iterator$1", "", "Landroidx/navigation/NavDestination;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NavGraphImpl$iterator$1 implements Iterator<NavDestination>, KMutableIterator {
    public int f = -1;
    public boolean g;
    public final /* synthetic */ NavGraphImpl h;

    public NavGraphImpl$iterator$1(NavGraphImpl navGraphImpl) {
        this.h = navGraphImpl;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f + 1 < this.h.b.f();
    }

    @Override // java.util.Iterator
    public final NavDestination next() {
        if (!hasNext()) {
            y5.n();
            return null;
        }
        this.g = true;
        SparseArrayCompat sparseArrayCompat = this.h.b;
        int i = this.f + 1;
        this.f = i;
        return (NavDestination) sparseArrayCompat.h(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.g) {
            j.m("You must call next() before you can remove an element");
            return;
        }
        SparseArrayCompat sparseArrayCompat = this.h.b;
        ((NavDestination) sparseArrayCompat.h(this.f)).h = null;
        int i = this.f;
        Object[] objArr = sparseArrayCompat.h;
        Object obj = objArr[i];
        Object obj2 = SparseArrayCompatKt.a;
        if (obj != obj2) {
            objArr[i] = obj2;
            sparseArrayCompat.f = true;
        }
        this.f = i - 1;
        this.g = false;
    }
}
