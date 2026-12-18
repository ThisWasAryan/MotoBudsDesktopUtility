package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.tooling.CompositionData;
import androidx.compose.runtime.tooling.CompositionGroup;
import defpackage.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/SlotTable;", "Landroidx/compose/runtime/tooling/CompositionData;", "", "Landroidx/compose/runtime/tooling/CompositionGroup;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SlotTable implements CompositionData, Iterable<CompositionGroup>, KMappedMarker {
    public int g;
    public int i;
    public int j;
    public boolean k;
    public int l;
    public HashMap n;
    public int[] f = new int[0];
    public Object[] h = new Object[0];
    public ArrayList m = new ArrayList();

    public final int b(Anchor anchor) {
        if (this.k) {
            ComposerKt.c("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        int i = anchor.a;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        j.x("Anchor refers to a group that was removed");
        return 0;
    }

    public final SlotReader c() {
        if (this.k) {
            j.m("Cannot read while a writer is pending");
            return null;
        }
        this.j++;
        return new SlotReader(this);
    }

    public final SlotWriter e() {
        if (this.k) {
            ComposerKt.c("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.j > 0) {
            ComposerKt.c("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.k = true;
        this.l++;
        return new SlotWriter(this);
    }

    public final boolean g(Anchor anchor) {
        int iJ;
        int i = anchor.a;
        return i != Integer.MIN_VALUE && (iJ = SlotTableKt.j(this.m, i, this.g)) >= 0 && Intrinsics.a(this.m.get(iJ), anchor);
    }

    @Override // java.lang.Iterable
    public final Iterator<CompositionGroup> iterator() {
        return new GroupIterator(this, 0, this.g);
    }
}
