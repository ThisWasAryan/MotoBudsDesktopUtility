package com.motorola.metrics.repository;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.metrics.repository.MetricsRepository", f = "MetricsRepository.kt", l = {87}, m = "uploadMetricsInstantly", v = 2)
final class MetricsRepository$uploadMetricsInstantly$1 extends ContinuationImpl {
    public Context i;
    public /* synthetic */ Object j;
    public final /* synthetic */ MetricsRepository k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsRepository$uploadMetricsInstantly$1(MetricsRepository metricsRepository, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = metricsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.k.y(null, null, this);
    }
}
