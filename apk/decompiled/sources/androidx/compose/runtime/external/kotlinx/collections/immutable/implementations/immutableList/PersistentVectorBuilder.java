package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import androidx.compose.runtime.internal.StabilityInferred;
import defpackage.j;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", "E", "Lkotlin/collections/AbstractMutableList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList$Builder;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PersistentVectorBuilder<E> extends AbstractMutableList<E> implements PersistentList.Builder<E> {
    public PersistentList f;
    public Object[] g;
    public Object[] h;
    public int i;
    public MutabilityOwnership j = new MutabilityOwnership();
    public Object[] k;
    public Object[] l;
    public int m;

    public PersistentVectorBuilder(AbstractPersistentList abstractPersistentList, Object[] objArr, Object[] objArr2, int i) {
        this.f = abstractPersistentList;
        this.g = objArr;
        this.h = objArr2;
        this.i = i;
        this.k = objArr;
        this.l = objArr2;
        this.m = abstractPersistentList.size();
    }

    public static void g(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final int A(Function1 function1, Object[] objArr, int i, ObjectRef objectRef) {
        Object[] objArrO = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) function1.i(obj)).booleanValue()) {
                if (!z) {
                    objArrO = o(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrO[i2] = obj;
                i2++;
            }
        }
        objectRef.a = objArrO;
        return i2;
    }

    public final int B(Function1 function1, int i, ObjectRef objectRef) {
        int iA = A(function1, this.l, i, objectRef);
        Object obj = objectRef.a;
        if (iA == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iA, i, (Object) null);
        this.l = objArr;
        this.m -= i - iA;
        return iA;
    }

    public final boolean C(Function1 function1) {
        int i;
        Function1 function2 = function1;
        int iJ = J();
        Object[] objArrS = null;
        ObjectRef objectRef = new ObjectRef(null);
        boolean z = false;
        if (this.k != null) {
            AbstractListIterator abstractListIteratorN = n(0);
            int iA = 32;
            while (iA == 32 && abstractListIteratorN.hasNext()) {
                iA = A(function2, (Object[]) abstractListIteratorN.next(), 32, objectRef);
            }
            if (iA == 32) {
                abstractListIteratorN.hasNext();
                int iB = B(function2, iJ, objectRef);
                if (iB == 0) {
                    u(this.m, this.i, this.k);
                }
                if (iB != iJ) {
                }
            } else {
                int iPreviousIndex = abstractListIteratorN.previousIndex() << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iZ = iA;
                while (abstractListIteratorN.hasNext()) {
                    iZ = z(function2, (Object[]) abstractListIteratorN.next(), 32, iZ, objectRef, arrayList2, arrayList);
                    function2 = function1;
                }
                int iZ2 = z(function1, this.l, iJ, iZ, objectRef, arrayList2, arrayList);
                Object obj = objectRef.a;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iZ2, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrV = this.k;
                if (zIsEmpty) {
                    objArrV.getClass();
                } else {
                    objArrV = v(objArrV, iPreviousIndex, this.i, arrayList.iterator());
                }
                int size = iPreviousIndex + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    j.x("invalid size");
                    return false;
                }
                if (size == 0) {
                    this.i = 0;
                } else {
                    int i2 = size - 1;
                    while (true) {
                        i = this.i;
                        if ((i2 >> i) != 0) {
                            break;
                        }
                        this.i = i - 5;
                        Object[] objArr2 = objArrV[0];
                        objArr2.getClass();
                        objArrV = objArr2;
                    }
                    objArrS = s(i2, i, objArrV);
                }
                this.k = objArrS;
                this.l = objArr;
                this.m = size + iZ2;
            }
            z = true;
        } else if (B(function2, iJ, objectRef) != iJ) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] D(Object[] objArr, int i, int i2, ObjectRef objectRef) {
        int iA = UtilsKt.a(i2, i);
        if (i == 0) {
            Object obj = objArr[iA];
            Object[] objArrO = o(objArr);
            ArraysKt.m(iA, iA + 1, 32, objArr, objArrO);
            objArrO[31] = objectRef.a;
            objectRef.a = obj;
            return objArrO;
        }
        int iA2 = objArr[31] == null ? UtilsKt.a(G() - 1, i) : 31;
        Object[] objArrO2 = o(objArr);
        int i3 = i - 5;
        int i4 = iA + 1;
        if (i4 <= iA2) {
            while (true) {
                Object obj2 = objArrO2[iA2];
                obj2.getClass();
                objArrO2[iA2] = D((Object[]) obj2, i3, 0, objectRef);
                if (iA2 == i4) {
                    break;
                }
                iA2--;
            }
        }
        Object obj3 = objArrO2[iA];
        obj3.getClass();
        objArrO2[iA] = D((Object[]) obj3, i3, i2, objectRef);
        return objArrO2;
    }

    public final Object E(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.m - i;
        Object[] objArr2 = this.l;
        if (i4 == 1) {
            Object obj = objArr2[0];
            u(i, i2, objArr);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrO = o(objArr2);
        ArraysKt.m(i3, i3 + 1, i4, objArr2, objArrO);
        objArrO[i4 - 1] = null;
        this.k = objArr;
        this.l = objArrO;
        this.m = (i + i4) - 1;
        this.i = i2;
        return obj2;
    }

    public final int G() {
        int i = this.m;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] H(Object[] objArr, int i, int i2, Object obj, ObjectRef objectRef) {
        int iA = UtilsKt.a(i2, i);
        Object[] objArrO = o(objArr);
        if (i != 0) {
            Object obj2 = objArrO[iA];
            obj2.getClass();
            objArrO[iA] = H((Object[]) obj2, i - 5, i2, obj, objectRef);
            return objArrO;
        }
        if (objArrO != objArr) {
            ((AbstractList) this).modCount++;
        }
        objectRef.a = objArrO[iA];
        objArrO[iA] = obj;
        return objArrO;
    }

    public final void I(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrQ;
        if (i3 < 1) {
            j.x("requires at least one nullBuffer");
            return;
        }
        Object[] objArrO = o(objArr);
        objArr2[0] = objArrO;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            ArraysKt.m(size + 1, i4, i2, objArrO, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrQ = objArrO;
            } else {
                objArrQ = q();
                i3--;
                objArr2[i3] = objArrQ;
            }
            int i7 = i2 - i6;
            ArraysKt.m(0, i7, i2, objArrO, objArr3);
            ArraysKt.m(size + 1, i4, i7, objArrO, objArrQ);
            objArr3 = objArrQ;
        }
        Iterator<E> it = collection.iterator();
        g(objArrO, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrQ2 = q();
            g(objArrQ2, 0, it);
            objArr2[i8] = objArrQ2;
        }
        g(objArr3, 0, it);
    }

    public final int J() {
        int i = this.m;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        ListImplementation.b(i, getM());
        if (i == getM()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iG = G();
        if (i >= iG) {
            l(i - iG, obj, this.k);
            return;
        }
        ObjectRef objectRef = new ObjectRef(null);
        Object[] objArr = this.k;
        objArr.getClass();
        l(0, objectRef.a, k(objArr, this.i, i, obj, objectRef));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrQ;
        ListImplementation.b(i, this.m);
        if (i == this.m) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.m - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.l;
            Object[] objArrO = o(objArr);
            ArraysKt.m(size2 + 1, i3, J(), objArr, objArrO);
            g(objArrO, i3, collection.iterator());
            this.l = objArrO;
            this.m = collection.size() + this.m;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iJ = J();
        int size3 = collection.size() + this.m;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= G()) {
            objArrQ = q();
            collection2 = collection;
            I(collection2, i, this.l, iJ, objArr2, size, objArrQ);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.l;
            if (size3 > iJ) {
                int i4 = size3 - iJ;
                Object[] objArrP = p(i4, objArr3);
                j(collection2, i, i4, objArr2, size, objArrP);
                objArr2 = objArr2;
                objArrQ = objArrP;
            } else {
                objArrQ = q();
                int i5 = iJ - size3;
                ArraysKt.m(0, i5, iJ, objArr3, objArrQ);
                int i6 = 32 - i5;
                Object[] objArrP2 = p(i6, this.l);
                int i7 = size - 1;
                objArr2[i7] = objArrP2;
                j(collection2, i, i6, objArr2, i7, objArrP2);
                collection2 = collection2;
            }
        }
        this.k = w(this.k, i2, objArr2);
        this.l = objArrQ;
        this.m = collection2.size() + this.m;
        return true;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getM() {
        return this.m;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final Object c(int i) {
        ListImplementation.a(i, getM());
        ((AbstractList) this).modCount++;
        int iG = G();
        if (i >= iG) {
            return E(this.k, iG, this.i, i - iG);
        }
        ObjectRef objectRef = new ObjectRef(this.l[0]);
        Object[] objArr = this.k;
        objArr.getClass();
        E(D(objArr, this.i, i, objectRef), iG, this.i, 0);
        return objectRef.a;
    }

    public final PersistentList e() {
        PersistentList persistentVector;
        Object[] objArr = this.k;
        if (objArr == this.g && this.l == this.h) {
            persistentVector = this.f;
        } else {
            this.j = new MutabilityOwnership();
            this.g = objArr;
            Object[] objArr2 = this.l;
            this.h = objArr2;
            if (objArr == null) {
                persistentVector = objArr2.length == 0 ? SmallPersistentVector.g : new SmallPersistentVector(Arrays.copyOf(objArr2, this.m));
            } else {
                persistentVector = new PersistentVector(objArr, objArr2, this.m, this.i);
            }
        }
        this.f = persistentVector;
        return persistentVector;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        ListImplementation.a(i, getM());
        if (G() <= i) {
            objArr = this.l;
        } else {
            Object[] objArr2 = this.k;
            objArr2.getClass();
            for (int i2 = this.i; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[UtilsKt.a(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    public final int h() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.k == null) {
            j.m("root is null");
            return;
        }
        int i4 = i >> 5;
        AbstractListIterator abstractListIteratorN = n(G() >> 5);
        int i5 = i3;
        Object[] objArrP = objArr2;
        while (abstractListIteratorN.previousIndex() != i4) {
            Object[] objArr3 = (Object[]) abstractListIteratorN.previous();
            ArraysKt.m(0, 32 - i2, 32, objArr3, objArrP);
            objArrP = p(i2, objArr3);
            i5--;
            objArr[i5] = objArrP;
        }
        Object[] objArr4 = (Object[]) abstractListIteratorN.previous();
        int iG = i3 - (((G() >> 5) - 1) - i4);
        if (iG < i3) {
            objArr2 = objArr[iG];
            objArr2.getClass();
        }
        I(collection, i, objArr4, 32, objArr, iG, objArr2);
    }

    public final Object[] k(Object[] objArr, int i, int i2, Object obj, ObjectRef objectRef) {
        Object obj2;
        int iA = UtilsKt.a(i2, i);
        if (i == 0) {
            objectRef.a = objArr[31];
            Object[] objArrO = o(objArr);
            ArraysKt.m(iA + 1, iA, 31, objArr, objArrO);
            objArrO[iA] = obj;
            return objArrO;
        }
        Object[] objArrO2 = o(objArr);
        int i3 = i - 5;
        Object obj3 = objArrO2[iA];
        obj3.getClass();
        objArrO2[iA] = k((Object[]) obj3, i3, i2, obj, objectRef);
        while (true) {
            iA++;
            if (iA >= 32 || (obj2 = objArrO2[iA]) == null) {
                break;
            }
            objArrO2[iA] = k((Object[]) obj2, i3, 0, objectRef.a, objectRef);
        }
        return objArrO2;
    }

    public final void l(int i, Object obj, Object[] objArr) {
        int iJ = J();
        Object[] objArrO = o(this.l);
        Object[] objArr2 = this.l;
        if (iJ >= 32) {
            Object obj2 = objArr2[31];
            ArraysKt.m(i + 1, i, 31, objArr2, objArrO);
            objArrO[i] = obj;
            x(objArr, objArrO, r(obj2));
            return;
        }
        ArraysKt.m(i + 1, i, iJ, objArr2, objArrO);
        objArrO[i] = obj;
        this.k = objArr;
        this.l = objArrO;
        this.m++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        ListImplementation.b(i, this.m);
        return new PersistentVectorMutableIterator(this, i);
    }

    public final boolean m(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.j;
    }

    public final AbstractListIterator n(int i) {
        Object[] objArr = this.k;
        if (objArr == null) {
            j.m("Invalid root");
            return null;
        }
        int iG = G() >> 5;
        ListImplementation.b(i, iG);
        int i2 = this.i;
        return i2 == 0 ? new SingleElementListIterator(i, objArr) : new TrieIterator(objArr, i, iG, i2 / 5);
    }

    public final Object[] o(Object[] objArr) {
        if (objArr == null) {
            return q();
        }
        if (m(objArr)) {
            return objArr;
        }
        Object[] objArrQ = q();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        ArraysKt.p(0, length, 6, objArr, objArrQ);
        return objArrQ;
    }

    public final Object[] p(int i, Object[] objArr) {
        if (m(objArr)) {
            ArraysKt.m(i, 0, 32 - i, objArr, objArr);
            return objArr;
        }
        Object[] objArrQ = q();
        ArraysKt.m(i, 0, 32 - i, objArr, objArrQ);
        return objArrQ;
    }

    public final Object[] q() {
        Object[] objArr = new Object[33];
        objArr[32] = this.j;
        return objArr;
    }

    public final Object[] r(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.j;
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(final Collection collection) {
        return C(new Function1<Object, Boolean>() { // from class: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder.removeAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                return Boolean.valueOf(collection.contains(obj));
            }
        });
    }

    public final Object[] s(int i, int i2, Object[] objArr) {
        if (i2 < 0) {
            j.x("shift should be positive");
            return null;
        }
        if (i2 == 0) {
            return objArr;
        }
        int iA = UtilsKt.a(i, i2);
        Object obj = objArr[iA];
        obj.getClass();
        Object objS = s(i, i2 - 5, (Object[]) obj);
        if (iA < 31) {
            int i3 = iA + 1;
            if (objArr[i3] != null) {
                if (m(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrQ = q();
                ArraysKt.m(0, 0, i3, objArr, objArrQ);
                objArr = objArrQ;
            }
        }
        if (objS == objArr[iA]) {
            return objArr;
        }
        Object[] objArrO = o(objArr);
        objArrO[iA] = objS;
        return objArrO;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        ListImplementation.a(i, getM());
        if (G() > i) {
            ObjectRef objectRef = new ObjectRef(null);
            Object[] objArr = this.k;
            objArr.getClass();
            this.k = H(objArr, this.i, i, obj, objectRef);
            return objectRef.a;
        }
        Object[] objArrO = o(this.l);
        if (objArrO != this.l) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrO[i2];
        objArrO[i2] = obj;
        this.l = objArrO;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i, int i2, ObjectRef objectRef) {
        Object[] objArrT;
        int iA = UtilsKt.a(i2 - 1, i);
        if (i == 5) {
            objectRef.a = objArr[iA];
            objArrT = null;
        } else {
            Object obj = objArr[iA];
            obj.getClass();
            objArrT = t((Object[]) obj, i - 5, i2, objectRef);
        }
        if (objArrT == null && iA == 0) {
            return null;
        }
        Object[] objArrO = o(objArr);
        objArrO[iA] = objArrT;
        return objArrO;
    }

    public final void u(int i, int i2, Object[] objArr) {
        if (i2 == 0) {
            this.k = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.l = objArr;
            this.m = i;
            this.i = i2;
            return;
        }
        ObjectRef objectRef = new ObjectRef(null);
        objArr.getClass();
        Object[] objArrT = t(objArr, i2, i, objectRef);
        objArrT.getClass();
        Object obj = objectRef.a;
        obj.getClass();
        this.l = (Object[]) obj;
        this.m = i;
        if (objArrT[1] == null) {
            this.k = (Object[]) objArrT[0];
            this.i = i2 - 5;
        } else {
            this.k = objArrT;
            this.i = i2;
        }
    }

    public final Object[] v(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            j.x("invalid buffersIterator");
            return null;
        }
        if (i2 < 0) {
            j.x("negative shift");
            return null;
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrO = o(objArr);
        int iA = UtilsKt.a(i, i2);
        int i3 = i2 - 5;
        objArrO[iA] = v((Object[]) objArrO[iA], i, i3, it);
        while (true) {
            iA++;
            if (iA >= 32 || !it.hasNext()) {
                break;
            }
            objArrO[iA] = v((Object[]) objArrO[iA], 0, i3, it);
        }
        return objArrO;
    }

    public final Object[] w(Object[] objArr, int i, Object[][] objArr2) {
        Iterator itA = ArrayIteratorKt.a(objArr2);
        int i2 = i >> 5;
        int i3 = this.i;
        Object[] objArrV = i2 < (1 << i3) ? v(objArr, i, i3, itA) : o(objArr);
        while (itA.hasNext()) {
            this.i += 5;
            objArrV = r(objArrV);
            int i4 = this.i;
            v(objArrV, 1 << i4, i4, itA);
        }
        return objArrV;
    }

    public final void x(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.m;
        int i2 = i >> 5;
        int i3 = this.i;
        if (i2 > (1 << i3)) {
            this.k = y(this.i + 5, r(objArr), objArr2);
            this.l = objArr3;
            this.i += 5;
            this.m++;
            return;
        }
        if (objArr == null) {
            this.k = objArr2;
            this.l = objArr3;
            this.m = i + 1;
        } else {
            this.k = y(i3, objArr, objArr2);
            this.l = objArr3;
            this.m++;
        }
    }

    public final Object[] y(int i, Object[] objArr, Object[] objArr2) {
        int iA = UtilsKt.a(getM() - 1, i);
        Object[] objArrO = o(objArr);
        if (i == 5) {
            objArrO[iA] = objArr2;
            return objArrO;
        }
        objArrO[iA] = y(i - 5, (Object[]) objArrO[iA], objArr2);
        return objArrO;
    }

    public final int z(Function1 function1, Object[] objArr, int i, int i2, ObjectRef objectRef, ArrayList arrayList, ArrayList arrayList2) {
        if (m(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = objectRef.a;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrQ = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) function1.i(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrQ = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : q();
                    i2 = 0;
                }
                objArrQ[i2] = obj2;
                i2++;
            }
        }
        objectRef.a = objArrQ;
        if (objArr2 != objArrQ) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iJ = J();
        if (iJ < 32) {
            Object[] objArrO = o(this.l);
            objArrO[iJ] = obj;
            this.l = objArrO;
            this.m = getM() + 1;
        } else {
            x(this.k, this.l, r(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iJ = J();
        Iterator<E> it = collection.iterator();
        if (32 - iJ >= collection.size()) {
            Object[] objArrO = o(this.l);
            g(objArrO, iJ, it);
            this.l = objArrO;
            this.m = collection.size() + this.m;
            return true;
        }
        int size = ((collection.size() + iJ) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrO2 = o(this.l);
        g(objArrO2, iJ, it);
        objArr[0] = objArrO2;
        for (int i = 1; i < size; i++) {
            Object[] objArrQ = q();
            g(objArrQ, 0, it);
            objArr[i] = objArrQ;
        }
        this.k = w(this.k, G(), objArr);
        Object[] objArrQ2 = q();
        g(objArrQ2, 0, it);
        this.l = objArrQ2;
        this.m = collection.size() + this.m;
        return true;
    }
}
