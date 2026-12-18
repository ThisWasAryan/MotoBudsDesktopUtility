package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractPersistentList;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PersistentVector<E> extends AbstractPersistentList<E> implements PersistentList<E> {
    public final Object[] f;
    public final Object[] g;
    public final int h;
    public final int i;

    public PersistentVector(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.f = objArr;
        this.g = objArr2;
        this.h = i;
        this.i = i2;
        if (getG() > 32) {
            int length = objArr2.length;
            return;
        }
        throw new IllegalArgumentException(("Trie-based persistent vector should have at least 33 elements, got " + getG()).toString());
    }

    public static Object[] c(Object[] objArr, int i, int i2, Object obj, ObjectRef objectRef) {
        int iA = UtilsKt.a(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iA == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            ArraysKt.m(iA + 1, iA, 31, objArr, objArrCopyOf);
            objectRef.a = objArr[31];
            objArrCopyOf[iA] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        Object obj2 = objArr[iA];
        obj2.getClass();
        objArrCopyOf2[iA] = c((Object[]) obj2, i3, i2, obj, objectRef);
        while (true) {
            iA++;
            if (iA >= 32 || objArrCopyOf2[iA] == null) {
                break;
            }
            Object obj3 = objArr[iA];
            obj3.getClass();
            objArrCopyOf2[iA] = c((Object[]) obj3, i3, 0, objectRef.a, objectRef);
        }
        return objArrCopyOf2;
    }

    public static Object[] g(Object[] objArr, int i, int i2, ObjectRef objectRef) {
        Object[] objArrG;
        int iA = UtilsKt.a(i2, i);
        if (i == 5) {
            objectRef.a = objArr[iA];
            objArrG = null;
        } else {
            Object obj = objArr[iA];
            obj.getClass();
            objArrG = g((Object[]) obj, i - 5, i2, objectRef);
        }
        if (objArrG == null && iA == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iA] = objArrG;
        return objArrCopyOf;
    }

    public static Object[] n(int i, int i2, Object obj, Object[] objArr) {
        int iA = UtilsKt.a(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[iA] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iA];
        obj2.getClass();
        objArrCopyOf[iA] = n(i - 5, i2, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList L0(Function1 function1) {
        PersistentVectorBuilder persistentVectorBuilder = new PersistentVectorBuilder(this, this.f, this.g, this.i);
        persistentVectorBuilder.C(function1);
        return persistentVectorBuilder.e();
    }

    @Override // java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList add(int i, Object obj) {
        int i2 = this.h;
        ListImplementation.b(i, i2);
        if (i == i2) {
            return add(obj);
        }
        int iM = m();
        Object[] objArr = this.f;
        if (i >= iM) {
            return e(i - iM, obj, objArr);
        }
        ObjectRef objectRef = new ObjectRef(null);
        return e(0, objectRef.a, c(objArr, this.i, i, obj, objectRef));
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getG() {
        return this.h;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentVectorBuilder builder() {
        return new PersistentVectorBuilder(this, this.f, this.g, this.i);
    }

    public final PersistentVector e(int i, Object obj, Object[] objArr) {
        int iM = m();
        int i2 = this.h;
        int i3 = i2 - iM;
        Object[] objArr2 = this.g;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            ArraysKt.m(i + 1, i, i3, objArr2, objArrCopyOf);
            objArrCopyOf[i] = obj;
            return new PersistentVector(objArr, objArrCopyOf, i2 + 1, this.i);
        }
        Object obj2 = objArr2[31];
        ArraysKt.m(i + 1, i, i3 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return h(objArr, objArrCopyOf, objArr3);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        ListImplementation.a(i, getG());
        if (m() <= i) {
            objArr = this.g;
        } else {
            Object[] objArr2 = this.f;
            for (int i2 = this.i; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[UtilsKt.a(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    public final PersistentVector h(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.h;
        int i2 = i >> 5;
        int i3 = this.i;
        if (i2 <= (1 << i3)) {
            return new PersistentVector(j(i3, objArr, objArr2), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new PersistentVector(j(i4, objArr4, objArr2), objArr3, i + 1, i4);
    }

    public final Object[] j(int i, Object[] objArr, Object[] objArr2) {
        int iA = UtilsKt.a(getG() - 1, i);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[iA] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iA] = j(i - 5, (Object[]) objArrCopyOf[iA], objArr2);
        return objArrCopyOf;
    }

    public final Object[] k(Object[] objArr, int i, int i2, ObjectRef objectRef) {
        int iA = UtilsKt.a(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iA == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            ArraysKt.m(iA, iA + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = objectRef.a;
            objectRef.a = objArr[iA];
            return objArrCopyOf;
        }
        int iA2 = objArr[31] == null ? UtilsKt.a(m() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = iA + 1;
        if (i4 <= iA2) {
            while (true) {
                Object obj = objArrCopyOf2[iA2];
                obj.getClass();
                objArrCopyOf2[iA2] = k((Object[]) obj, i3, 0, objectRef);
                if (iA2 == i4) {
                    break;
                }
                iA2--;
            }
        }
        Object obj2 = objArrCopyOf2[iA];
        obj2.getClass();
        objArrCopyOf2[iA] = k((Object[]) obj2, i3, i2, objectRef);
        return objArrCopyOf2;
    }

    public final AbstractPersistentList l(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.h - i;
        if (i4 != 1) {
            Object[] objArr2 = this.g;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                ArraysKt.m(i3, i3 + 1, i4, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i5] = null;
            return new PersistentVector(objArr, objArrCopyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new SmallPersistentVector(objArr);
        }
        ObjectRef objectRef = new ObjectRef(null);
        Object[] objArrG = g(objArr, i2, i - 1, objectRef);
        objArrG.getClass();
        Object obj = objectRef.a;
        obj.getClass();
        Object[] objArr3 = (Object[]) obj;
        if (objArrG[1] != null) {
            return new PersistentVector(objArrG, objArr3, i, i2);
        }
        Object obj2 = objArrG[0];
        obj2.getClass();
        return new PersistentVector((Object[]) obj2, objArr3, i, i2 - 5);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        ListImplementation.b(i, this.h);
        return new PersistentVectorIterator(i, this.h, (this.i / 5) + 1, this.f, this.g);
    }

    public final int m() {
        return (this.h - 1) & (-32);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList r0(int i) {
        ListImplementation.a(i, this.h);
        int iM = m();
        int i2 = this.i;
        Object[] objArr = this.f;
        return i >= iM ? l(objArr, iM, i2, i - iM) : l(k(objArr, i2, i, new ObjectRef(this.g[0])), iM, i2, 0);
    }

    @Override // kotlin.collections.AbstractList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList set(int i, Object obj) {
        int i2 = this.h;
        ListImplementation.a(i, i2);
        int iM = m();
        Object[] objArr = this.f;
        Object[] objArr2 = this.g;
        int i3 = this.i;
        if (iM > i) {
            return new PersistentVector(n(i3, i, obj, objArr), objArr2, i2, i3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i & 31] = obj;
        return new PersistentVector(objArr, objArrCopyOf, i2, i3);
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList add(Object obj) {
        int iM = m();
        int i = this.h;
        int i2 = i - iM;
        Object[] objArr = this.f;
        Object[] objArr2 = this.g;
        if (i2 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[i2] = obj;
            return new PersistentVector(objArr, objArrCopyOf, i + 1, this.i);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return h(objArr, objArr2, objArr3);
    }
}
