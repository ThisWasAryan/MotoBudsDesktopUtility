package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/snapshots/StateListIterator;", "T", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class StateListIterator<T> implements ListIterator<T>, KMutableListIterator {
    public final SnapshotStateList f;
    public int g;
    public int h = -1;
    public int i;

    public StateListIterator(SnapshotStateList snapshotStateList, int i) {
        this.f = snapshotStateList;
        this.g = i - 1;
        this.i = snapshotStateList.e();
    }

    public final void a() {
        if (this.f.e() == this.i) {
            return;
        }
        j.b();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.g + 1;
        SnapshotStateList snapshotStateList = this.f;
        snapshotStateList.add(i, obj);
        this.h = -1;
        this.g++;
        this.i = snapshotStateList.e();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.g < this.f.size() - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.g >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i = this.g + 1;
        this.h = i;
        SnapshotStateList snapshotStateList = this.f;
        SnapshotStateListKt.a(i, snapshotStateList.size());
        Object obj = snapshotStateList.get(i);
        this.g = i;
        return obj;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.g + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        int i = this.g;
        SnapshotStateList snapshotStateList = this.f;
        SnapshotStateListKt.a(i, snapshotStateList.size());
        int i2 = this.g;
        this.h = i2;
        Object obj = snapshotStateList.get(i2);
        this.g--;
        return obj;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.g;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.g;
        SnapshotStateList snapshotStateList = this.f;
        snapshotStateList.remove(i);
        this.g--;
        this.h = -1;
        this.i = snapshotStateList.e();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.h;
        if (i < 0) {
            j.m("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
            return;
        }
        SnapshotStateList snapshotStateList = this.f;
        snapshotStateList.set(i, obj);
        this.i = snapshotStateList.e();
    }
}
