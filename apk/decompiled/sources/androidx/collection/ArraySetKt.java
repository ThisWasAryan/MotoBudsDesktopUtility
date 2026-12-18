package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"collection"}, k = 2, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class ArraySetKt {
    public static final int a(ArraySet arraySet, Object obj, int i) {
        int i2 = arraySet.h;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iA = ContainerHelpersKt.a(i2, i, arraySet.f);
            if (iA < 0 || Intrinsics.a(obj, arraySet.g[iA])) {
                return iA;
            }
            int i3 = iA + 1;
            while (i3 < i2 && arraySet.f[i3] == i) {
                if (Intrinsics.a(obj, arraySet.g[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iA - 1; i4 >= 0 && arraySet.f[i4] == i; i4--) {
                if (Intrinsics.a(obj, arraySet.g[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            j.b();
            return 0;
        }
    }
}
