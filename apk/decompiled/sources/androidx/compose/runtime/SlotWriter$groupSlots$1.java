package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010(\n\u0002\u0010\u0000\n\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/compose/runtime/SlotWriter$groupSlots$1", "", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SlotWriter$groupSlots$1 implements Iterator<Object>, KMappedMarker {
    public int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ SlotWriter h;

    public SlotWriter$groupSlots$1(int i, int i2, SlotWriter slotWriter) {
        this.g = i2;
        this.h = slotWriter;
        this.f = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f < this.g;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            return null;
        }
        SlotWriter slotWriter = this.h;
        Object[] objArr = slotWriter.c;
        int i = this.f;
        this.f = i + 1;
        return objArr[slotWriter.g(i)];
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
