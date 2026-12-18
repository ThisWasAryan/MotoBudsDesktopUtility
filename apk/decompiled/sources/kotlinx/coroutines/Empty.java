package kotlinx.coroutines;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/Empty;", "Lkotlinx/coroutines/Incomplete;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
final class Empty implements Incomplete {
    public final boolean f;

    public Empty(boolean z) {
        this.f = z;
    }

    @Override // kotlinx.coroutines.Incomplete
    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    @Override // kotlinx.coroutines.Incomplete
    /* JADX INFO: renamed from: c */
    public final NodeList getF() {
        return null;
    }

    public final String toString() {
        return l.o(new StringBuilder("Empty{"), this.f ? "Active" : "New", '}');
    }
}
