package androidx.collection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0000\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/collection/IndexBasedArrayIterator;", "T", "", "collection"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class IndexBasedArrayIterator<T> implements Iterator<T>, KMutableIterator {
    public int f;
    public int g;
    public boolean h;

    public IndexBasedArrayIterator(int i) {
        this.f = i;
    }

    public abstract Object a(int i);

    public abstract void b(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.g < this.f;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            y5.n();
            return null;
        }
        Object objA = a(this.g);
        this.g++;
        this.h = true;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.h) {
            j.m("Call next() before removing an element.");
            return;
        }
        int i = this.g - 1;
        this.g = i;
        b(i);
        this.f--;
        this.h = false;
    }
}
