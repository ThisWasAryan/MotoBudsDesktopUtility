package androidx.compose.runtime.collection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0000\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/collection/IdentityArraySet;", "", "T", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class IdentityArraySet<T> implements Set<T>, KMappedMarker {
    public int f;
    public Object[] g = new Object[16];

    /* JADX INFO: renamed from: androidx.compose.runtime.collection.IdentityArraySet$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010(\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/runtime/collection/IdentityArraySet$iterator$1", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public final class AnonymousClass1 implements Iterator<Object>, KMappedMarker {
        public int f;

        public AnonymousClass1() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f < IdentityArraySet.this.f;
        }

        @Override // java.util.Iterator
        public final Object next() {
            Object[] objArr = IdentityArraySet.this.g;
            int i = this.f;
            this.f = i + 1;
            Object obj = objArr[i];
            obj.getClass();
            return obj;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.collection.IdentityArraySet$toString$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    final class C01641 extends Lambda implements Function1<Object, CharSequence> {
        public static final C01641 g = new C01641(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object i(Object obj) {
            return obj.toString();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        int iC;
        int i = this.f;
        Object[] objArr = this.g;
        if (i > 0) {
            iC = c(obj);
            if (iC >= 0) {
                return false;
            }
        } else {
            iC = -1;
        }
        int i2 = -(iC + 1);
        if (i == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            ArraysKt.m(i2 + 1, i2, i, objArr, objArr2);
            ArraysKt.p(0, i2, 6, objArr, objArr2);
            this.g = objArr2;
        } else {
            ArraysKt.m(i2 + 1, i2, i, objArr, objArr);
        }
        this.g[i2] = obj;
        this.f++;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b(Collection collection) {
        Object[] objArr;
        int i;
        Object obj;
        if (collection.isEmpty()) {
            return;
        }
        if (!(collection instanceof IdentityArraySet)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
            return;
        }
        Object[] objArr2 = this.g;
        IdentityArraySet identityArraySet = (IdentityArraySet) collection;
        Object[] objArr3 = identityArraySet.g;
        int i2 = this.f;
        int i3 = identityArraySet.f;
        int i4 = i2 + i3;
        boolean z = objArr2.length < i4;
        boolean z2 = i2 == 0 || System.identityHashCode(objArr2[i2 + (-1)]) < System.identityHashCode(objArr3[0]);
        if (!z && z2) {
            ArraysKt.m(i2, 0, i3, objArr3, objArr2);
            this.f += i3;
            return;
        }
        if (z) {
            objArr = new Object[i2 > i3 ? i2 * 2 : i3 * 2];
        } else {
            objArr = objArr2;
        }
        int i5 = i2 - 1;
        int i6 = i3 - 1;
        int i7 = i4 - 1;
        while (true) {
            if (i5 < 0 && i6 < 0) {
                break;
            }
            if (i5 < 0) {
                i = i6 - 1;
                obj = objArr3[i6];
            } else if (i6 < 0) {
                i = i6;
                obj = objArr2[i5];
                i5--;
            } else {
                Object obj2 = objArr2[i5];
                Object obj3 = objArr3[i6];
                int iIdentityHashCode = System.identityHashCode(obj2);
                int iIdentityHashCode2 = System.identityHashCode(obj3);
                if (iIdentityHashCode > iIdentityHashCode2) {
                    i5--;
                } else {
                    if (iIdentityHashCode >= iIdentityHashCode2) {
                        if (obj2 == obj3) {
                            i5--;
                            i6--;
                        } else {
                            int i8 = i5 - 1;
                            while (true) {
                                if (i8 >= 0) {
                                    int i9 = i8 - 1;
                                    Object obj4 = objArr2[i8];
                                    if (System.identityHashCode(obj4) == iIdentityHashCode2) {
                                        if (obj3 == obj4) {
                                            i6--;
                                        } else {
                                            i8 = i9;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i = i6 - 1;
                    obj = obj3;
                }
                i = i6;
                obj = obj2;
            }
            objArr[i7] = obj;
            i6 = i;
            i7--;
        }
        if (i7 >= 0) {
            ArraysKt.m(0, i7 + 1, i4, objArr, objArr);
        }
        int i10 = i4 - (i7 + 1);
        Arrays.fill(objArr, i10, i4, (Object) null);
        this.g = objArr;
        this.f = i10;
    }

    public final int c(Object obj) {
        Object obj2;
        int i = this.f - 1;
        int iIdentityHashCode = System.identityHashCode(obj);
        Object[] objArr = this.g;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            Object obj3 = objArr[i3];
            int iIdentityHashCode2 = System.identityHashCode(obj3);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i2 = i3 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj3 == obj) {
                        return i3;
                    }
                    Object[] objArr2 = this.g;
                    int i4 = this.f;
                    for (int i5 = i3 - 1; -1 < i5; i5--) {
                        Object obj4 = objArr2[i5];
                        if (obj4 == obj) {
                            return i5;
                        }
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            break;
                        }
                    }
                    do {
                        i3++;
                        if (i3 >= i4) {
                            return -(i4 + 1);
                        }
                        obj2 = objArr2[i3];
                        if (obj2 == obj) {
                            return i3;
                        }
                    } while (System.identityHashCode(obj2) == iIdentityHashCode);
                    return -(i3 + 1);
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        Object[] objArr = this.g;
        ArraysKt.t(0, objArr.length, null, objArr);
        this.f = 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return obj != null && c(obj) >= 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean e() {
        return this.f > 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new AnonymousClass1();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        int iC = c(obj);
        Object[] objArr = this.g;
        int i = this.f;
        if (iC < 0) {
            return false;
        }
        int i2 = i - 1;
        if (iC < i2) {
            ArraysKt.m(iC, iC + 1, i, objArr, objArr);
        }
        objArr[i2] = null;
        this.f--;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.a(this);
    }

    public final String toString() {
        return CollectionsKt.D(this, null, "[", "]", C01641.g, 25);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return CollectionToArray.b(this, objArr);
    }
}
