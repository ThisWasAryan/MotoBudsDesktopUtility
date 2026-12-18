package coil3.network.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"coil-network-core_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class SingleParameterLazyKt {
    public static final SingleParameterLazy a(Function1 function1) {
        SingleParameterLazy singleParameterLazy = new SingleParameterLazy();
        singleParameterLazy.a = function1;
        singleParameterLazy.b = UNINITIALIZED.a;
        return singleParameterLazy;
    }
}
