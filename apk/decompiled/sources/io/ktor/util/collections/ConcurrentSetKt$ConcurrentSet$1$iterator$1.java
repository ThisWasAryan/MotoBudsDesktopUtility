package io.ktor.util.collections;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010)\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"io/ktor/util/collections/ConcurrentSetKt$ConcurrentSet$1$iterator$1", "", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ConcurrentSetKt$ConcurrentSet$1$iterator$1 implements Iterator<Object>, KMutableIterator {
    public final Iterator f;
    public Object g;
    public final /* synthetic */ ConcurrentSetKt$ConcurrentSet$1 h;

    public ConcurrentSetKt$ConcurrentSet$1$iterator$1(ConcurrentSetKt$ConcurrentSet$1 concurrentSetKt$ConcurrentSet$1) {
        this.h = concurrentSetKt$ConcurrentSet$1;
        this.f = concurrentSetKt$ConcurrentSet$1.f.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.f.next();
        this.g = next;
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        Object obj = this.g;
        if (obj == null) {
            j.m("next() has not been called");
        } else {
            this.h.f.remove(obj);
            this.g = null;
        }
    }
}
