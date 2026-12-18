package androidx.compose.runtime.collection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\u00020\u0001¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/collection/IdentityArrayMap;", "", "Key", "Value", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class IdentityArrayMap<Key, Value> {
    public Object[] a = new Object[16];
    public Object[] b = new Object[16];
    public int c;

    public final int a(Object obj) {
        Object obj2;
        int iIdentityHashCode = System.identityHashCode(obj);
        int i = this.c - 1;
        Object[] objArr = this.a;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            Object obj3 = objArr[i3];
            int iIdentityHashCode2 = System.identityHashCode(obj3);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i2 = i3 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj == obj3) {
                        return i3;
                    }
                    Object[] objArr2 = this.a;
                    int i4 = this.c;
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

    public final void b(RecomposeScopeImpl recomposeScopeImpl, IdentityArraySet identityArraySet) {
        Object[] objArr = this.a;
        Object[] objArr2 = this.b;
        int i = this.c;
        int iA = a(recomposeScopeImpl);
        if (iA >= 0) {
            objArr2[iA] = identityArraySet;
            return;
        }
        int i2 = -(iA + 1);
        boolean z = i == objArr.length;
        Object[] objArr3 = z ? new Object[i * 2] : objArr;
        int i3 = i2 + 1;
        ArraysKt.m(i3, i2, i, objArr, objArr3);
        if (z) {
            ArraysKt.p(0, i2, 6, objArr, objArr3);
        }
        objArr3[i2] = recomposeScopeImpl;
        this.a = objArr3;
        Object[] objArr4 = z ? new Object[i * 2] : objArr2;
        ArraysKt.m(i3, i2, i, objArr2, objArr4);
        if (z) {
            ArraysKt.p(0, i2, 6, objArr2, objArr4);
        }
        objArr4[i2] = identityArraySet;
        this.b = objArr4;
        this.c++;
    }
}
