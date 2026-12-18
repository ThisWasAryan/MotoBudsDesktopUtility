package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\b\"\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/snapshots/StateMapMutableIterator;", "K", "V", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
abstract class StateMapMutableIterator<K, V> {
    public final SnapshotStateMap f;
    public final Iterator g;
    public int h;
    public Map.Entry i;
    public Map.Entry j;

    public StateMapMutableIterator(SnapshotStateMap snapshotStateMap, Iterator it) {
        this.f = snapshotStateMap;
        this.g = it;
        this.h = snapshotStateMap.a().d;
        a();
    }

    public final void a() {
        this.i = this.j;
        Iterator it = this.g;
        this.j = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    public final boolean hasNext() {
        return this.j != null;
    }

    public final void remove() {
        SnapshotStateMap snapshotStateMap = this.f;
        if (snapshotStateMap.a().d != this.h) {
            j.b();
            return;
        }
        Map.Entry entry = this.i;
        if (entry == null) {
            throw new IllegalStateException();
        }
        snapshotStateMap.remove(entry.getKey());
        this.i = null;
        this.h = snapshotStateMap.a().d;
    }
}
