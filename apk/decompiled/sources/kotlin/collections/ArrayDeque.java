package kotlin.collections;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/collections/ArrayDeque;", "E", "Lkotlin/collections/AbstractMutableList;", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ArrayDeque<E> extends AbstractMutableList<E> {
    public static final Object[] i = new Object[0];
    public int f;
    public Object[] g;
    public int h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/collections/ArrayDeque$Companion;", "", "", "emptyElementData", "[Ljava/lang/Object;", "", "defaultMinCapacity", "I", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public ArrayDeque(int i2) {
        Object[] objArr;
        if (i2 == 0) {
            objArr = i;
        } else {
            if (i2 <= 0) {
                j.x(wa.e(i2, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i2];
        }
        this.g = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int length;
        AbstractList.Companion.c(i2, this.h);
        if (i2 == this.h) {
            addLast(obj);
            return;
        }
        if (i2 == 0) {
            addFirst(obj);
            return;
        }
        o();
        g(this.h + 1);
        int iN = n(this.f + i2);
        int i3 = this.h;
        if (i2 < ((i3 + 1) >> 1)) {
            if (iN == 0) {
                Object[] objArr = this.g;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iN - 1;
            }
            int length2 = this.f;
            if (length2 == 0) {
                Object[] objArr2 = this.g;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i4 = length2 - 1;
            int i5 = this.f;
            Object[] objArr3 = this.g;
            if (length >= i5) {
                objArr3[i4] = objArr3[i5];
                ArraysKt.m(i5, i5 + 1, length + 1, objArr3, objArr3);
            } else {
                ArraysKt.m(i5 - 1, i5, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.g;
                objArr4[objArr4.length - 1] = objArr4[0];
                ArraysKt.m(0, 1, length + 1, objArr4, objArr4);
            }
            this.g[length] = obj;
            this.f = i4;
        } else {
            int iN2 = n(i3 + this.f);
            Object[] objArr5 = this.g;
            if (iN < iN2) {
                ArraysKt.m(iN + 1, iN, iN2, objArr5, objArr5);
            } else {
                ArraysKt.m(1, 0, iN2, objArr5, objArr5);
                Object[] objArr6 = this.g;
                objArr6[0] = objArr6[objArr6.length - 1];
                ArraysKt.m(iN + 1, iN, objArr6.length - 1, objArr6, objArr6);
            }
            this.g[iN] = obj;
        }
        this.h++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        collection.getClass();
        AbstractList.Companion.c(i2, this.h);
        if (collection.isEmpty()) {
            return false;
        }
        if (i2 == this.h) {
            return addAll(collection);
        }
        o();
        g(collection.size() + this.h);
        int iN = n(this.h + this.f);
        int iN2 = n(this.f + i2);
        int size = collection.size();
        if (i2 >= ((this.h + 1) >> 1)) {
            int i3 = iN2 + size;
            Object[] objArr = this.g;
            if (iN2 < iN) {
                int i4 = size + iN;
                if (i4 <= objArr.length) {
                    ArraysKt.m(i3, iN2, iN, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    ArraysKt.m(i3 - objArr.length, iN2, iN, objArr, objArr);
                } else {
                    int length = iN - (i4 - objArr.length);
                    ArraysKt.m(0, length, iN, objArr, objArr);
                    Object[] objArr2 = this.g;
                    ArraysKt.m(i3, iN2, length, objArr2, objArr2);
                }
            } else {
                ArraysKt.m(size, 0, iN, objArr, objArr);
                Object[] objArr3 = this.g;
                if (i3 >= objArr3.length) {
                    ArraysKt.m(i3 - objArr3.length, iN2, objArr3.length, objArr3, objArr3);
                } else {
                    ArraysKt.m(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.g;
                    ArraysKt.m(i3, iN2, objArr4.length - size, objArr4, objArr4);
                }
            }
            e(iN2, collection);
            return true;
        }
        int i5 = this.f;
        int length2 = i5 - size;
        Object[] objArr5 = this.g;
        if (iN2 < i5) {
            ArraysKt.m(length2, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.g;
            if (size >= iN2) {
                ArraysKt.m(objArr6.length - size, 0, iN2, objArr6, objArr6);
            } else {
                ArraysKt.m(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.g;
                ArraysKt.m(0, size, iN2, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            ArraysKt.m(length2, i5, iN2, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i6 = iN2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                ArraysKt.m(length2, i5, iN2, objArr5, objArr5);
            } else {
                ArraysKt.m(length2, i5, i5 + length3, objArr5, objArr5);
                Object[] objArr8 = this.g;
                ArraysKt.m(0, this.f + length3, iN2, objArr8, objArr8);
            }
        }
        this.f = length2;
        e(l(iN2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        o();
        g(this.h + 1);
        int length = this.f;
        if (length == 0) {
            Object[] objArr = this.g;
            objArr.getClass();
            length = objArr.length;
        }
        int i2 = length - 1;
        this.f = i2;
        this.g[i2] = obj;
        this.h++;
    }

    public final void addLast(Object obj) {
        o();
        g(getG() + 1);
        this.g[n(getG() + this.f)] = obj;
        this.h = getG() + 1;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getG() {
        return this.h;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final Object c(int i2) {
        AbstractList.Companion.b(i2, this.h);
        if (i2 == getG() - 1) {
            return removeLast();
        }
        if (i2 == 0) {
            return removeFirst();
        }
        o();
        int iN = n(this.f + i2);
        Object[] objArr = this.g;
        Object obj = objArr[iN];
        int i3 = this.h >> 1;
        int i4 = this.f;
        if (i2 < i3) {
            if (iN >= i4) {
                ArraysKt.m(i4 + 1, i4, iN, objArr, objArr);
            } else {
                ArraysKt.m(1, 0, iN, objArr, objArr);
                Object[] objArr2 = this.g;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.f;
                ArraysKt.m(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.g;
            int i6 = this.f;
            objArr3[i6] = null;
            this.f = j(i6);
        } else {
            int iN2 = n((getG() - 1) + i4);
            Object[] objArr4 = this.g;
            if (iN <= iN2) {
                ArraysKt.m(iN, iN + 1, iN2 + 1, objArr4, objArr4);
            } else {
                ArraysKt.m(iN, iN + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.g;
                objArr5[objArr5.length - 1] = objArr5[0];
                ArraysKt.m(0, 1, iN2 + 1, objArr5, objArr5);
            }
            this.g[iN2] = null;
        }
        this.h--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            o();
            m(this.f, n(getG() + this.f));
        }
        this.f = 0;
        this.h = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i2, Collection collection) {
        Iterator<E> it = collection.iterator();
        int length = this.g.length;
        while (i2 < length && it.hasNext()) {
            this.g[i2] = it.next();
            i2++;
        }
        int i3 = this.f;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.g[i4] = it.next();
        }
        this.h = collection.size() + this.h;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.g[this.f];
        }
        j.z("ArrayDeque is empty.");
        return null;
    }

    public final void g(int i2) {
        if (i2 < 0) {
            j.m("Deque is too big.");
            return;
        }
        Object[] objArr = this.g;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == i) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.g = new Object[i2];
            return;
        }
        Object[] objArr2 = new Object[AbstractList.Companion.e(objArr.length, i2)];
        Object[] objArr3 = this.g;
        ArraysKt.m(0, this.f, objArr3.length, objArr3, objArr2);
        Object[] objArr4 = this.g;
        int length = objArr4.length;
        int i3 = this.f;
        ArraysKt.m(length - i3, 0, i3, objArr4, objArr2);
        this.f = 0;
        this.g = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        AbstractList.Companion.b(i2, this.h);
        return this.g[n(this.f + i2)];
    }

    public final Object h() {
        if (isEmpty()) {
            return null;
        }
        return this.g[this.f];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i2;
        int iN = n(getG() + this.f);
        int length = this.f;
        if (length < iN) {
            while (length < iN) {
                if (Intrinsics.a(obj, this.g[length])) {
                    i2 = this.f;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.f) < iN) {
            return -1;
        }
        int length2 = this.g.length;
        while (length < length2) {
            if (Intrinsics.a(obj, this.g[length])) {
                i2 = this.f;
            } else {
                length++;
            }
        }
        for (int i3 = 0; i3 < iN; i3++) {
            if (Intrinsics.a(obj, this.g[i3])) {
                length = i3 + this.g.length;
                i2 = this.f;
            }
        }
        return -1;
        return length - i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return getG() == 0;
    }

    public final int j(int i2) {
        Object[] objArr = this.g;
        objArr.getClass();
        if (i2 == objArr.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    public final Object k() {
        if (isEmpty()) {
            return null;
        }
        return this.g[n((size() - 1) + this.f)];
    }

    public final int l(int i2) {
        return i2 < 0 ? i2 + this.g.length : i2;
    }

    public final Object last() {
        if (isEmpty()) {
            j.z("ArrayDeque is empty.");
            return null;
        }
        return this.g[n((size() - 1) + this.f)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i2;
        int iN = n(this.h + this.f);
        int i3 = this.f;
        if (i3 < iN) {
            length = iN - 1;
            if (i3 <= length) {
                while (!Intrinsics.a(obj, this.g[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                i2 = this.f;
                return length - i2;
            }
            return -1;
        }
        if (!isEmpty() && this.f >= iN) {
            do {
                iN--;
                objArr = this.g;
                if (-1 >= iN) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i4 = this.f;
                    if (i4 <= length) {
                        while (!Intrinsics.a(obj, this.g[length])) {
                            if (length != i4) {
                                length--;
                            }
                        }
                        i2 = this.f;
                    }
                }
                return length - i2;
            } while (!Intrinsics.a(obj, objArr[iN]));
            length = iN + this.g.length;
            i2 = this.f;
            return length - i2;
        }
        return -1;
    }

    public final void m(int i2, int i3) {
        Object[] objArr = this.g;
        if (i2 < i3) {
            ArraysKt.t(i2, i3, null, objArr);
        } else {
            ArraysKt.t(i2, objArr.length, null, objArr);
            ArraysKt.t(0, i3, null, this.g);
        }
    }

    public final int n(int i2) {
        Object[] objArr = this.g;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    public final void o() {
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        c(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iN;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.g.length != 0) {
            int iN2 = n(getG() + this.f);
            int i2 = this.f;
            if (i2 < iN2) {
                iN = i2;
                while (true) {
                    objArr = this.g;
                    if (i2 >= iN2) {
                        break;
                    }
                    Object obj = objArr[i2];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.g[iN] = obj;
                        iN++;
                    }
                    i2++;
                }
                ArraysKt.t(iN, iN2, null, objArr);
            } else {
                int length = this.g.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.g;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.g[i3] = obj2;
                        i3++;
                    }
                    i2++;
                }
                iN = n(i3);
                for (int i4 = 0; i4 < iN2; i4++) {
                    Object[] objArr3 = this.g;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.g[iN] = obj3;
                        iN = j(iN);
                    }
                }
                z = z2;
            }
            if (z) {
                o();
                this.h = l(iN - this.f);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            j.z("ArrayDeque is empty.");
            return null;
        }
        o();
        Object[] objArr = this.g;
        int i2 = this.f;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f = j(i2);
        this.h = getG() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            j.z("ArrayDeque is empty.");
            return null;
        }
        o();
        int iN = n((size() - 1) + this.f);
        Object[] objArr = this.g;
        Object obj = objArr[iN];
        objArr[iN] = null;
        this.h = getG() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        AbstractList.Companion.d(i2, i3, this.h);
        int i4 = i3 - i2;
        if (i4 == 0) {
            return;
        }
        if (i4 == this.h) {
            clear();
            return;
        }
        if (i4 == 1) {
            c(i2);
            return;
        }
        o();
        int i5 = this.h - i3;
        int i6 = this.f;
        if (i2 < i5) {
            int iN = n((i2 - 1) + i6);
            int iN2 = n(this.f + (i3 - 1));
            while (i2 > 0) {
                int i7 = iN + 1;
                int iMin = Math.min(i2, Math.min(i7, iN2 + 1));
                Object[] objArr = this.g;
                int i8 = iN2 - iMin;
                int i9 = iN - iMin;
                ArraysKt.m(i8 + 1, i9 + 1, i7, objArr, objArr);
                iN = l(i9);
                iN2 = l(i8);
                i2 -= iMin;
            }
            int iN3 = n(this.f + i4);
            m(this.f, iN3);
            this.f = iN3;
        } else {
            int iN4 = n(i6 + i3);
            int iN5 = n(this.f + i2);
            int i10 = this.h;
            while (true) {
                i10 -= i3;
                if (i10 <= 0) {
                    break;
                }
                Object[] objArr2 = this.g;
                i3 = Math.min(i10, Math.min(objArr2.length - iN4, objArr2.length - iN5));
                Object[] objArr3 = this.g;
                int i11 = iN4 + i3;
                ArraysKt.m(iN5, iN4, i11, objArr3, objArr3);
                iN4 = n(i11);
                iN5 = n(iN5 + i3);
            }
            int iN6 = n(this.h + this.f);
            m(l(iN6 - i4), iN6);
        }
        this.h -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iN;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.g.length != 0) {
            int iN2 = n(getG() + this.f);
            int i2 = this.f;
            if (i2 < iN2) {
                iN = i2;
                while (true) {
                    objArr = this.g;
                    if (i2 >= iN2) {
                        break;
                    }
                    Object obj = objArr[i2];
                    if (collection.contains(obj)) {
                        this.g[iN] = obj;
                        iN++;
                    } else {
                        z = true;
                    }
                    i2++;
                }
                ArraysKt.t(iN, iN2, null, objArr);
            } else {
                int length = this.g.length;
                boolean z2 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr2 = this.g;
                    Object obj2 = objArr2[i2];
                    objArr2[i2] = null;
                    if (collection.contains(obj2)) {
                        this.g[i3] = obj2;
                        i3++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                iN = n(i3);
                for (int i4 = 0; i4 < iN2; i4++) {
                    Object[] objArr3 = this.g;
                    Object obj3 = objArr3[i4];
                    objArr3[i4] = null;
                    if (collection.contains(obj3)) {
                        this.g[iN] = obj3;
                        iN = j(iN);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                o();
                this.h = l(iN - this.f);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        AbstractList.Companion.b(i2, this.h);
        int iN = n(this.f + i2);
        Object[] objArr = this.g;
        Object obj2 = objArr[iN];
        objArr[iN] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i2 = this.h;
        if (length < i2) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iN = n(this.h + this.f);
        int i3 = this.f;
        if (i3 < iN) {
            ArraysKt.p(i3, iN, 2, this.g, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.g;
            ArraysKt.m(0, this.f, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.g;
            ArraysKt.m(objArr3.length - this.f, 0, iN, objArr3, objArr);
        }
        int i4 = this.h;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    public ArrayDeque() {
        this.g = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[getG()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        o();
        g(collection.size() + getG());
        e(n(getG() + this.f), collection);
        return true;
    }
}
