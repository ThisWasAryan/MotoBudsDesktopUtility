package androidx.compose.runtime.collection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u0003:\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/collection/MutableVector;", "T", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "MutableVectorList", "SubList", "VectorListIterator", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MutableVector<T> implements RandomAccess {
    public Object[] f;
    public List g;
    public int h = 0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/collection/MutableVector$VectorListIterator;", "T", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class VectorListIterator<T> implements ListIterator<T>, KMutableListIterator {
        public final List f;
        public int g;

        public VectorListIterator(int i, List list) {
            this.f = list;
            this.g = i;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            this.f.add(this.g, obj);
            this.g++;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.g < this.f.size();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.g > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            int i = this.g;
            this.g = i + 1;
            return this.f.get(i);
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.g;
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            int i = this.g - 1;
            this.g = i;
            return this.f.get(i);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.g - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            int i = this.g - 1;
            this.g = i;
            this.f.remove(i);
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            this.f.set(this.g, obj);
        }
    }

    public MutableVector(Object[] objArr) {
        this.f = objArr;
    }

    public final void b(int i, Object obj) {
        k(this.h + 1);
        Object[] objArr = this.f;
        int i2 = this.h;
        if (i != i2) {
            ArraysKt.m(i + 1, i, i2, objArr, objArr);
        }
        objArr[i] = obj;
        this.h++;
    }

    public final void c(Object obj) {
        k(this.h + 1);
        Object[] objArr = this.f;
        int i = this.h;
        objArr[i] = obj;
        this.h = i + 1;
    }

    public final void d(int i, MutableVector mutableVector) {
        if (mutableVector.m()) {
            return;
        }
        k(this.h + mutableVector.h);
        Object[] objArr = this.f;
        int i2 = this.h;
        if (i != i2) {
            ArraysKt.m(mutableVector.h + i, i, i2, objArr, objArr);
        }
        ArraysKt.m(i, 0, mutableVector.h, mutableVector.f, objArr);
        this.h += mutableVector.h;
    }

    public final void e(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        k(list.size() + this.h);
        Object[] objArr = this.f;
        if (i != this.h) {
            ArraysKt.m(list.size() + i, i, this.h, objArr, objArr);
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = list.get(i2);
        }
        this.h = list.size() + this.h;
    }

    public final boolean f(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        k(collection.size() + this.h);
        Object[] objArr = this.f;
        if (i != this.h) {
            ArraysKt.m(collection.size() + i, i, this.h, objArr, objArr);
        }
        for (T t : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.e0();
                throw null;
            }
            objArr[i2 + i] = t;
            i2 = i3;
        }
        this.h = collection.size() + this.h;
        return true;
    }

    public final List g() {
        List list = this.g;
        if (list != null) {
            return list;
        }
        MutableVectorList mutableVectorList = new MutableVectorList(this);
        this.g = mutableVectorList;
        return mutableVectorList;
    }

    public final void h() {
        Object[] objArr = this.f;
        int i = this.h;
        while (true) {
            i--;
            if (-1 >= i) {
                this.h = 0;
                return;
            }
            objArr[i] = null;
        }
    }

    public final boolean j(Object obj) {
        int i = this.h - 1;
        if (i >= 0) {
            for (int i2 = 0; !Intrinsics.a(this.f[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final void k(int i) {
        Object[] objArr = this.f;
        if (objArr.length < i) {
            this.f = Arrays.copyOf(objArr, Math.max(i, objArr.length * 2));
        }
    }

    public final int l(Object obj) {
        int i = this.h;
        if (i <= 0) {
            return -1;
        }
        Object[] objArr = this.f;
        int i2 = 0;
        while (!Intrinsics.a(obj, objArr[i2])) {
            i2++;
            if (i2 >= i) {
                return -1;
            }
        }
        return i2;
    }

    public final boolean m() {
        return this.h == 0;
    }

    public final boolean n() {
        return this.h != 0;
    }

    public final boolean o(Object obj) {
        int iL = l(obj);
        if (iL < 0) {
            return false;
        }
        p(iL);
        return true;
    }

    public final Object p(int i) {
        Object[] objArr = this.f;
        Object obj = objArr[i];
        int i2 = this.h;
        if (i != i2 - 1) {
            ArraysKt.m(i, i + 1, i2, objArr, objArr);
        }
        int i3 = this.h - 1;
        this.h = i3;
        objArr[i3] = null;
        return obj;
    }

    public final void q(int i, int i2) {
        if (i2 > i) {
            int i3 = this.h;
            if (i2 < i3) {
                Object[] objArr = this.f;
                ArraysKt.m(i, i2, i3, objArr, objArr);
            }
            int i4 = this.h;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.f[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.h = i5;
        }
    }

    public final Object r(int i, Object obj) {
        Object[] objArr = this.f;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final void s(Comparator comparator) {
        Arrays.sort(this.f, 0, this.h, comparator);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/collection/MutableVector$MutableVectorList;", "T", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class MutableVectorList<T> implements List<T>, KMutableList {
        public final MutableVector f;

        public MutableVectorList(MutableVector mutableVector) {
            this.f = mutableVector;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(Object obj) {
            this.f.c(obj);
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection collection) {
            MutableVector mutableVector = this.f;
            return mutableVector.f(mutableVector.h, collection);
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            this.f.h();
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            return this.f.j(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!this.f.j(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final Object get(int i) {
            MutableVectorKt.a(i, this);
            return this.f.f[i];
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            return this.f.l(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.f.m();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return new VectorListIterator(0, this);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            MutableVector mutableVector = this.f;
            int i = mutableVector.h;
            if (i <= 0) {
                return -1;
            }
            int i2 = i - 1;
            Object[] objArr = mutableVector.f;
            while (!Intrinsics.a(obj, objArr[i2])) {
                i2--;
                if (i2 < 0) {
                    return -1;
                }
            }
            return i2;
        }

        @Override // java.util.List
        public final ListIterator listIterator() {
            return new VectorListIterator(0, this);
        }

        @Override // java.util.List
        public final Object remove(int i) {
            MutableVectorKt.a(i, this);
            return this.f.p(i);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            MutableVector mutableVector = this.f;
            int i = mutableVector.h;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                mutableVector.o(it.next());
            }
            return i != mutableVector.h;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection collection) {
            MutableVector mutableVector = this.f;
            int i = mutableVector.h;
            for (int i2 = i - 1; -1 < i2; i2--) {
                if (!collection.contains(mutableVector.f[i2])) {
                    mutableVector.p(i2);
                }
            }
            return i != mutableVector.h;
        }

        @Override // java.util.List
        public final Object set(int i, Object obj) {
            MutableVectorKt.a(i, this);
            return this.f.r(i, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f.h;
        }

        @Override // java.util.List
        public final List subList(int i, int i2) {
            MutableVectorKt.b(this, i, i2);
            return new SubList(this, i, i2);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return CollectionToArray.a(this);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray(Object[] objArr) {
            return CollectionToArray.b(this, objArr);
        }

        @Override // java.util.List
        public final void add(int i, Object obj) {
            this.f.b(i, obj);
        }

        @Override // java.util.List
        public final ListIterator listIterator(int i) {
            return new VectorListIterator(i, this);
        }

        @Override // java.util.List
        public final boolean addAll(int i, Collection collection) {
            return this.f.f(i, collection);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            return this.f.o(obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/collection/MutableVector$SubList;", "T", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class SubList<T> implements List<T>, KMutableList {
        public final List f;
        public final int g;
        public int h;

        public SubList(List list, int i, int i2) {
            this.f = list;
            this.g = i;
            this.h = i2;
        }

        @Override // java.util.List
        public final void add(int i, Object obj) {
            this.f.add(i + this.g, obj);
            this.h++;
        }

        @Override // java.util.List
        public final boolean addAll(int i, Collection collection) {
            this.f.addAll(i + this.g, collection);
            this.h = collection.size() + this.h;
            return collection.size() > 0;
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            int i = this.h - 1;
            int i2 = this.g;
            if (i2 <= i) {
                while (true) {
                    this.f.remove(i);
                    if (i == i2) {
                        break;
                    } else {
                        i--;
                    }
                }
            }
            this.h = i2;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            int i = this.h;
            for (int i2 = this.g; i2 < i; i2++) {
                if (Intrinsics.a(this.f.get(i2), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final Object get(int i) {
            MutableVectorKt.a(i, this);
            return this.f.get(i + this.g);
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            int i = this.h;
            int i2 = this.g;
            for (int i3 = i2; i3 < i; i3++) {
                if (Intrinsics.a(this.f.get(i3), obj)) {
                    return i3 - i2;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.h == this.g;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return new VectorListIterator(0, this);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            int i = this.h - 1;
            int i2 = this.g;
            if (i2 > i) {
                return -1;
            }
            while (!Intrinsics.a(this.f.get(i), obj)) {
                if (i == i2) {
                    return -1;
                }
                i--;
            }
            return i - i2;
        }

        @Override // java.util.List
        public final ListIterator listIterator() {
            return new VectorListIterator(0, this);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            int i = this.h;
            for (int i2 = this.g; i2 < i; i2++) {
                List list = this.f;
                if (Intrinsics.a(list.get(i2), obj)) {
                    list.remove(i2);
                    this.h--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection collection) {
            int i = this.h;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i != this.h;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection collection) {
            int i = this.h;
            int i2 = i - 1;
            int i3 = this.g;
            if (i3 <= i2) {
                while (true) {
                    List list = this.f;
                    if (!collection.contains(list.get(i2))) {
                        list.remove(i2);
                        this.h--;
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2--;
                }
            }
            return i != this.h;
        }

        @Override // java.util.List
        public final Object set(int i, Object obj) {
            MutableVectorKt.a(i, this);
            return this.f.set(i + this.g, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.h - this.g;
        }

        @Override // java.util.List
        public final List subList(int i, int i2) {
            MutableVectorKt.b(this, i, i2);
            return new SubList(this, i, i2);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return CollectionToArray.a(this);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray(Object[] objArr) {
            return CollectionToArray.b(this, objArr);
        }

        @Override // java.util.List
        public final ListIterator listIterator(int i) {
            return new VectorListIterator(i, this);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(Object obj) {
            int i = this.h;
            this.h = i + 1;
            this.f.add(i, obj);
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection collection) {
            this.f.addAll(this.h, collection);
            this.h = collection.size() + this.h;
            return collection.size() > 0;
        }

        @Override // java.util.List
        public final Object remove(int i) {
            MutableVectorKt.a(i, this);
            Object objRemove = this.f.remove(i + this.g);
            this.h--;
            return objRemove;
        }
    }
}
