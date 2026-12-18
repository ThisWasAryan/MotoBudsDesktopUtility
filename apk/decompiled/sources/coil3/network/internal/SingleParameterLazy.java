package coil3.network.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00060\u0003j\u0002`\u0004¨\u0006\u0005"}, d2 = {"Lcoil3/network/internal/SingleParameterLazy;", "P", "T", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class SingleParameterLazy<P, T> {
    public Function1 a;
    public Object b;

    public final Object a(Object obj) {
        Object objI;
        Object obj2 = this.b;
        UNINITIALIZED uninitialized = UNINITIALIZED.a;
        if (obj2 != uninitialized) {
            return obj2;
        }
        synchronized (this) {
            objI = this.b;
            if (objI == uninitialized) {
                Function1 function1 = this.a;
                function1.getClass();
                objI = function1.i(obj);
                this.b = objI;
                this.a = null;
            }
        }
        return objI;
    }
}
