package kotlin.collections.builders;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import defpackage.y5;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\u00060\u0006j\u0002`\u0007:\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lkotlin/collections/builders/ListBuilder;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Companion", "Itr", "BuilderSubList", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ListBuilder<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable, KMutableList {
    public static final ListBuilder i;
    public Object[] f;
    public int g;
    public boolean h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/collections/builders/ListBuilder$Companion;", "", "Lkotlin/collections/builders/ListBuilder;", "", "Empty", "Lkotlin/collections/builders/ListBuilder;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/collections/builders/ListBuilder$Itr;", "E", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Itr<E> implements ListIterator<E>, KMutableListIterator {
        public final ListBuilder f;
        public int g;
        public int h = -1;
        public int i;

        public Itr(ListBuilder listBuilder, int i) {
            this.f = listBuilder;
            this.g = i;
            this.i = ((AbstractList) listBuilder).modCount;
        }

        public final void a() {
            if (((AbstractList) this.f).modCount == this.i) {
                return;
            }
            j.b();
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            a();
            int i = this.g;
            this.g = i + 1;
            ListBuilder listBuilder = this.f;
            listBuilder.add(i, obj);
            this.h = -1;
            this.i = ((AbstractList) listBuilder).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.g < this.f.g;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.g > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            a();
            int i = this.g;
            ListBuilder listBuilder = this.f;
            if (i >= listBuilder.g) {
                y5.n();
                return null;
            }
            this.g = i + 1;
            this.h = i;
            return listBuilder.f[i];
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.g;
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            a();
            int i = this.g;
            if (i <= 0) {
                y5.n();
                return null;
            }
            int i2 = i - 1;
            this.g = i2;
            this.h = i2;
            return this.f.f[i2];
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.g - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            a();
            int i = this.h;
            if (i == -1) {
                j.m("Call next() or previous() before removing element from the iterator.");
                return;
            }
            ListBuilder listBuilder = this.f;
            listBuilder.c(i);
            this.g = this.h;
            this.h = -1;
            this.i = ((AbstractList) listBuilder).modCount;
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            a();
            int i = this.h;
            if (i != -1) {
                this.f.set(i, obj);
            } else {
                j.m("Call next() or previous() before replacing element from the iterator.");
            }
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.h = true;
        i = listBuilder;
    }

    public ListBuilder(int i2) {
        if (i2 >= 0) {
            this.f = new Object[i2];
        } else {
            j.x("capacity must be non-negative.");
            throw null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        j();
        kotlin.collections.AbstractList.Companion.c(i2, this.g);
        ((AbstractList) this).modCount++;
        k(i2, 1);
        this.f[i2] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        collection.getClass();
        j();
        kotlin.collections.AbstractList.Companion.c(i2, this.g);
        int size = collection.size();
        g(i2, collection, size);
        return size > 0;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getM() {
        return this.g;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final Object c(int i2) {
        j();
        kotlin.collections.AbstractList.Companion.b(i2, this.g);
        return l(i2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        j();
        m(0, this.g);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f;
            int i2 = this.g;
            if (i2 == list.size()) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (Intrinsics.a(objArr[i3], list.get(i3))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void g(int i2, Collection collection, int i3) {
        ((AbstractList) this).modCount++;
        k(i2, i3);
        Iterator<E> it = collection.iterator();
        for (int i4 = 0; i4 < i3; i4++) {
            this.f[i2 + i4] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        kotlin.collections.AbstractList.Companion.b(i2, this.g);
        return this.f[i2];
    }

    public final void h(int i2, Object obj) {
        ((AbstractList) this).modCount++;
        k(i2, 1);
        this.f[i2] = obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f;
        int i2 = this.g;
        int iHashCode = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i2 = 0; i2 < this.g; i2++) {
            if (Intrinsics.a(this.f[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.g == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        if (this.h) {
            h9.b();
        }
    }

    public final void k(int i2, int i3) {
        int i4 = this.g + i3;
        if (i4 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f;
        if (i4 > objArr.length) {
            int iE = kotlin.collections.AbstractList.Companion.e(objArr.length, i4);
            Object[] objArr2 = this.f;
            objArr2.getClass();
            this.f = Arrays.copyOf(objArr2, iE);
        }
        Object[] objArr3 = this.f;
        ArraysKt.m(i2 + i3, i2, this.g, objArr3, objArr3);
        this.g += i3;
    }

    public final Object l(int i2) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f;
        Object obj = objArr[i2];
        ArraysKt.m(i2, i2 + 1, this.g, objArr, objArr);
        Object[] objArr2 = this.f;
        int i3 = this.g - 1;
        objArr2.getClass();
        objArr2[i3] = null;
        this.g--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i2 = this.g - 1; i2 >= 0; i2--) {
            if (Intrinsics.a(this.f[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        kotlin.collections.AbstractList.Companion.c(i2, this.g);
        return new Itr(this, i2);
    }

    public final void m(int i2, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f;
        ArraysKt.m(i2, i2 + i3, this.g, objArr, objArr);
        Object[] objArr2 = this.f;
        int i4 = this.g;
        ListBuilderKt.b(i4 - i3, i4, objArr2);
        this.g -= i3;
    }

    public final int n(int i2, int i3, Collection collection, boolean z) {
        Object[] objArr;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr = this.f;
            if (i4 >= i3) {
                break;
            }
            int i6 = i2 + i4;
            if (collection.contains(objArr[i6]) == z) {
                Object[] objArr2 = this.f;
                i4++;
                objArr2[i5 + i2] = objArr2[i6];
                i5++;
            } else {
                i4++;
            }
        }
        int i7 = i3 - i5;
        ArraysKt.m(i2 + i5, i3 + i2, this.g, objArr, objArr);
        Object[] objArr3 = this.f;
        int i8 = this.g;
        ListBuilderKt.b(i8 - i7, i8, objArr3);
        if (i7 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.g -= i7;
        return i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        j();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            c(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        j();
        return n(0, this.g, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        j();
        return n(0, this.g, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        j();
        kotlin.collections.AbstractList.Companion.b(i2, this.g);
        Object[] objArr = this.f;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i2, int i3) {
        kotlin.collections.AbstractList.Companion.d(i2, i3, this.g);
        return new BuilderSubList(this.f, i2, i3 - i2, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i2 = this.g;
        Object[] objArr2 = this.f;
        if (length < i2) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, 0, i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        ArraysKt.m(0, 0, i2, objArr2, objArr);
        int i3 = this.g;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return ListBuilderKt.a(this.f, 0, this.g, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00010\u00052\u00060\u0006j\u0002`\u0007:\u0001\b¨\u0006\t"}, d2 = {"Lkotlin/collections/builders/ListBuilder$BuilderSubList;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Itr", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class BuilderSubList<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable, KMutableList {
        public Object[] f;
        public final int g;
        public int h;
        public final BuilderSubList i;
        public final ListBuilder j;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/collections/builders/ListBuilder$BuilderSubList$Itr;", "E", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public static final class Itr<E> implements ListIterator<E>, KMutableListIterator {
            public final BuilderSubList f;
            public int g;
            public int h = -1;
            public int i;

            public Itr(BuilderSubList builderSubList, int i) {
                this.f = builderSubList;
                this.g = i;
                this.i = ((AbstractList) builderSubList).modCount;
            }

            public final void a() {
                if (((AbstractList) this.f.j).modCount == this.i) {
                    return;
                }
                j.b();
            }

            @Override // java.util.ListIterator
            public final void add(Object obj) {
                a();
                int i = this.g;
                this.g = i + 1;
                BuilderSubList builderSubList = this.f;
                builderSubList.add(i, obj);
                this.h = -1;
                this.i = ((AbstractList) builderSubList).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                return this.g < this.f.h;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return this.g > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final Object next() {
                a();
                int i = this.g;
                BuilderSubList builderSubList = this.f;
                if (i >= builderSubList.h) {
                    y5.n();
                    return null;
                }
                this.g = i + 1;
                this.h = i;
                return builderSubList.f[builderSubList.g + i];
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return this.g;
            }

            @Override // java.util.ListIterator
            public final Object previous() {
                a();
                int i = this.g;
                if (i <= 0) {
                    y5.n();
                    return null;
                }
                int i2 = i - 1;
                this.g = i2;
                this.h = i2;
                BuilderSubList builderSubList = this.f;
                return builderSubList.f[builderSubList.g + i2];
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return this.g - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                a();
                int i = this.h;
                if (i == -1) {
                    j.m("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                BuilderSubList builderSubList = this.f;
                builderSubList.c(i);
                this.g = this.h;
                this.h = -1;
                this.i = ((AbstractList) builderSubList).modCount;
            }

            @Override // java.util.ListIterator
            public final void set(Object obj) {
                a();
                int i = this.h;
                if (i != -1) {
                    this.f.set(i, obj);
                } else {
                    j.m("Call next() or previous() before replacing element from the iterator.");
                }
            }
        }

        public BuilderSubList(Object[] objArr, int i, int i2, BuilderSubList builderSubList, ListBuilder listBuilder) {
            objArr.getClass();
            listBuilder.getClass();
            this.f = objArr;
            this.g = i;
            this.h = i2;
            this.i = builderSubList;
            this.j = listBuilder;
            ((AbstractList) this).modCount = ((AbstractList) listBuilder).modCount;
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int i, Object obj) {
            k();
            j();
            kotlin.collections.AbstractList.Companion.c(i, this.h);
            h(this.g + i, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int i, Collection collection) {
            collection.getClass();
            k();
            j();
            kotlin.collections.AbstractList.Companion.c(i, this.h);
            int size = collection.size();
            g(this.g + i, collection, size);
            return size > 0;
        }

        @Override // kotlin.collections.AbstractMutableList
        /* JADX INFO: renamed from: b */
        public final int getM() {
            j();
            return this.h;
        }

        @Override // kotlin.collections.AbstractMutableList
        public final Object c(int i) {
            k();
            j();
            kotlin.collections.AbstractList.Companion.b(i, this.h);
            return l(this.g + i);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            k();
            j();
            m(this.g, this.h);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            j();
            if (obj == this) {
                return true;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                Object[] objArr = this.f;
                int i = this.h;
                if (i == list.size()) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (Intrinsics.a(objArr[this.g + i2], list.get(i2))) {
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public final void g(int i, Collection collection, int i2) {
            ((AbstractList) this).modCount++;
            ListBuilder listBuilder = this.j;
            BuilderSubList builderSubList = this.i;
            if (builderSubList != null) {
                builderSubList.g(i, collection, i2);
            } else {
                ListBuilder listBuilder2 = ListBuilder.i;
                listBuilder.g(i, collection, i2);
            }
            this.f = listBuilder.f;
            this.h += i2;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i) {
            j();
            kotlin.collections.AbstractList.Companion.b(i, this.h);
            return this.f[this.g + i];
        }

        public final void h(int i, Object obj) {
            ((AbstractList) this).modCount++;
            ListBuilder listBuilder = this.j;
            BuilderSubList builderSubList = this.i;
            if (builderSubList != null) {
                builderSubList.h(i, obj);
            } else {
                ListBuilder listBuilder2 = ListBuilder.i;
                listBuilder.h(i, obj);
            }
            this.f = listBuilder.f;
            this.h++;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            j();
            Object[] objArr = this.f;
            int i = this.h;
            int iHashCode = 1;
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[this.g + i2];
                iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            j();
            for (int i = 0; i < this.h; i++) {
                if (Intrinsics.a(this.f[this.g + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            j();
            return this.h == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator iterator() {
            return listIterator(0);
        }

        public final void j() {
            if (((AbstractList) this.j).modCount == ((AbstractList) this).modCount) {
                return;
            }
            j.b();
        }

        public final void k() {
            if (this.j.h) {
                h9.b();
            }
        }

        public final Object l(int i) {
            Object objL;
            ((AbstractList) this).modCount++;
            BuilderSubList builderSubList = this.i;
            if (builderSubList != null) {
                objL = builderSubList.l(i);
            } else {
                ListBuilder listBuilder = ListBuilder.i;
                objL = this.j.l(i);
            }
            this.h--;
            return objL;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            j();
            for (int i = this.h - 1; i >= 0; i--) {
                if (Intrinsics.a(this.f[this.g + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator listIterator(int i) {
            j();
            kotlin.collections.AbstractList.Companion.c(i, this.h);
            return new Itr(this, i);
        }

        public final void m(int i, int i2) {
            if (i2 > 0) {
                ((AbstractList) this).modCount++;
            }
            BuilderSubList builderSubList = this.i;
            if (builderSubList != null) {
                builderSubList.m(i, i2);
            } else {
                ListBuilder listBuilder = ListBuilder.i;
                this.j.m(i, i2);
            }
            this.h -= i2;
        }

        public final int n(int i, int i2, Collection collection, boolean z) {
            int iN;
            BuilderSubList builderSubList = this.i;
            if (builderSubList != null) {
                iN = builderSubList.n(i, i2, collection, z);
            } else {
                ListBuilder listBuilder = ListBuilder.i;
                iN = this.j.n(i, i2, collection, z);
            }
            if (iN > 0) {
                ((AbstractList) this).modCount++;
            }
            this.h -= iN;
            return iN;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(Object obj) {
            k();
            j();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                c(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean removeAll(Collection collection) {
            collection.getClass();
            k();
            j();
            return n(this.g, this.h, collection, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean retainAll(Collection collection) {
            collection.getClass();
            k();
            j();
            return n(this.g, this.h, collection, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i, Object obj) {
            k();
            j();
            kotlin.collections.AbstractList.Companion.b(i, this.h);
            Object[] objArr = this.f;
            int i2 = this.g + i;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List subList(int i, int i2) {
            kotlin.collections.AbstractList.Companion.d(i, i2, this.h);
            return new BuilderSubList(this.f, this.g + i, i2 - i, this, this.j);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray(Object[] objArr) {
            objArr.getClass();
            j();
            int length = objArr.length;
            int i = this.h;
            Object[] objArr2 = this.f;
            int i2 = this.g;
            if (length < i) {
                Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
                objArrCopyOfRange.getClass();
                return objArrCopyOfRange;
            }
            ArraysKt.m(0, i2, i + i2, objArr2, objArr);
            int i3 = this.h;
            if (i3 < objArr.length) {
                objArr[i3] = null;
            }
            return objArr;
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            j();
            return ListBuilderKt.a(this.f, this.g, this.h, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(Object obj) {
            k();
            j();
            h(this.g + this.h, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(Collection collection) {
            collection.getClass();
            k();
            j();
            int size = collection.size();
            g(this.g + this.h, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray() {
            j();
            Object[] objArr = this.f;
            int i = this.h;
            int i2 = this.g;
            return ArraysKt.s(i2, i + i2, objArr);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        j();
        int i2 = this.g;
        ((AbstractList) this).modCount++;
        k(i2, 1);
        this.f[i2] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        j();
        int size = collection.size();
        g(this.g, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return ArraysKt.s(0, this.g, this.f);
    }
}
