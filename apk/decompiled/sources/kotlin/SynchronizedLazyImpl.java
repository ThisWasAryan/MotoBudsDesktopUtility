package kotlin;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/SynchronizedLazyImpl;", "T", "Lkotlin/Lazy;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class SynchronizedLazyImpl<T> implements Lazy<T>, Serializable {
    public Function0 f;
    public volatile Object g;
    public final Object h;

    public SynchronizedLazyImpl(Function0 function0) {
        function0.getClass();
        this.f = function0;
        this.g = UNINITIALIZED_VALUE.a;
        this.h = this;
    }

    @Override // kotlin.Lazy
    public final boolean d() {
        return this.g != UNINITIALIZED_VALUE.a;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.g;
        UNINITIALIZED_VALUE uninitialized_value = UNINITIALIZED_VALUE.a;
        if (obj != uninitialized_value) {
            return obj;
        }
        synchronized (this.h) {
            objInvoke = this.g;
            if (objInvoke == uninitialized_value) {
                Function0 function0 = this.f;
                function0.getClass();
                objInvoke = function0.invoke();
                this.g = objInvoke;
                this.f = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return d() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
