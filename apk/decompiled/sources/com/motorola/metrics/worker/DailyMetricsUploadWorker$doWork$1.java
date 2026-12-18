package com.motorola.metrics.worker;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.metrics.worker.DailyMetricsUploadWorker", f = "DailyMetricsUploadWorker.kt", l = {65}, m = "doWork", v = 2)
final class DailyMetricsUploadWorker$doWork$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public final /* synthetic */ DailyMetricsUploadWorker j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyMetricsUploadWorker$doWork$1(DailyMetricsUploadWorker dailyMetricsUploadWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.j = dailyMetricsUploadWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return this.j.b(this);
    }
}
