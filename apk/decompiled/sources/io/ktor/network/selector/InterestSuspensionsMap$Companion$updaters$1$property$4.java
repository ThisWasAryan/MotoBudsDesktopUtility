package io.ktor.network.selector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* synthetic */ class InterestSuspensionsMap$Companion$updaters$1$property$4 extends MutablePropertyReference1Impl {
    public static final InterestSuspensionsMap$Companion$updaters$1$property$4 n = new InterestSuspensionsMap$Companion$updaters$1$property$4(InterestSuspensionsMap.class, "connectHandlerReference", "getConnectHandlerReference()Lkotlinx/coroutines/CancellableContinuation;", 0);

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
    public final Object get(Object obj) {
        return ((InterestSuspensionsMap) obj).connectHandlerReference;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
    public final void n(Object obj, Object obj2) {
        ((InterestSuspensionsMap) obj).connectHandlerReference = (CancellableContinuation) obj2;
    }
}
