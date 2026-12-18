package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import defpackage.y5;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorMutableIterator;", "T", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractListIterator;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PersistentVectorMutableIterator<T> extends AbstractListIterator<T> implements ListIterator<T>, KMutableListIterator {
    public final PersistentVectorBuilder h;
    public int i;
    public TrieIterator j;
    public int k;

    public PersistentVectorMutableIterator(PersistentVectorBuilder persistentVectorBuilder, int i) {
        super(i, persistentVectorBuilder.m);
        this.h = persistentVectorBuilder;
        this.i = persistentVectorBuilder.h();
        this.k = -1;
        b();
    }

    public final void a() {
        if (this.i == this.h.h()) {
            return;
        }
        j.b();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.f;
        PersistentVectorBuilder persistentVectorBuilder = this.h;
        persistentVectorBuilder.add(i, obj);
        this.f++;
        this.g = persistentVectorBuilder.getM();
        this.i = persistentVectorBuilder.h();
        this.k = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        PersistentVectorBuilder persistentVectorBuilder = this.h;
        Object[] objArr = persistentVectorBuilder.k;
        if (objArr == null) {
            this.j = null;
            return;
        }
        int i = (persistentVectorBuilder.m - 1) & (-32);
        int i2 = this.f;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (persistentVectorBuilder.i / 5) + 1;
        TrieIterator trieIterator = this.j;
        if (trieIterator == null) {
            this.j = new TrieIterator(objArr, i2, i, i3);
            return;
        }
        trieIterator.f = i2;
        trieIterator.g = i;
        trieIterator.h = i3;
        if (trieIterator.i.length < i3) {
            trieIterator.i = new Object[i3];
        }
        trieIterator.i[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        trieIterator.j = r0;
        trieIterator.b(i2 - r0, 1);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            y5.n();
            return null;
        }
        int i = this.f;
        this.k = i;
        TrieIterator trieIterator = this.j;
        PersistentVectorBuilder persistentVectorBuilder = this.h;
        if (trieIterator == null) {
            Object[] objArr = persistentVectorBuilder.l;
            this.f = i + 1;
            return objArr[i];
        }
        if (trieIterator.hasNext()) {
            this.f++;
            return trieIterator.next();
        }
        Object[] objArr2 = persistentVectorBuilder.l;
        int i2 = this.f;
        this.f = i2 + 1;
        return objArr2[i2 - trieIterator.g];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            y5.n();
            return null;
        }
        int i = this.f;
        this.k = i - 1;
        TrieIterator trieIterator = this.j;
        PersistentVectorBuilder persistentVectorBuilder = this.h;
        if (trieIterator == null) {
            Object[] objArr = persistentVectorBuilder.l;
            int i2 = i - 1;
            this.f = i2;
            return objArr[i2];
        }
        int i3 = trieIterator.g;
        if (i <= i3) {
            this.f = i - 1;
            return trieIterator.previous();
        }
        Object[] objArr2 = persistentVectorBuilder.l;
        int i4 = i - 1;
        this.f = i4;
        return objArr2[i4 - i3];
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.k;
        if (i == -1) {
            throw new IllegalStateException();
        }
        PersistentVectorBuilder persistentVectorBuilder = this.h;
        persistentVectorBuilder.c(i);
        int i2 = this.k;
        if (i2 < this.f) {
            this.f = i2;
        }
        this.g = persistentVectorBuilder.getM();
        this.i = persistentVectorBuilder.h();
        this.k = -1;
        b();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.k;
        if (i == -1) {
            throw new IllegalStateException();
        }
        PersistentVectorBuilder persistentVectorBuilder = this.h;
        persistentVectorBuilder.set(i, obj);
        this.i = persistentVectorBuilder.h();
        b();
    }
}
