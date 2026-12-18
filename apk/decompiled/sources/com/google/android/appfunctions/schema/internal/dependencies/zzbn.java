package com.google.android.appfunctions.schema.internal.dependencies;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzbn implements Iterator {
    public final Iterator f;

    public zzbn(Iterator it) {
        this.f = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f.next();
        return entry.getValue() instanceof zzbo ? new zzbm(entry) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f.remove();
    }
}
