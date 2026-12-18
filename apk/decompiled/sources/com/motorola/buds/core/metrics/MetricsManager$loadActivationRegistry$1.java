package com.motorola.buds.core.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.metrics.MetricsManager", f = "MetricsManager.kt", l = {541}, m = "loadActivationRegistry", v = 2)
final class MetricsManager$loadActivationRegistry$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public final /* synthetic */ MetricsManager j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsManager$loadActivationRegistry$1(MetricsManager metricsManager, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.j = metricsManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return MetricsManager.c(this.j, this);
    }
}
