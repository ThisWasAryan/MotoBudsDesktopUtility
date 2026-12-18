package com.motorola.metrics.worker;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.metrics.models.MetricConfig;
import com.motorola.metrics.models.ServerResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.metrics.worker.InstantMetricsUploadWorker", f = "InstantMetricsUploadWorker.kt", l = {79, 99, 107, 114}, m = "uploadMetrics", v = 2)
final class InstantMetricsUploadWorker$uploadMetrics$1 extends ContinuationImpl {
    public String i;
    public List j;
    public MetricConfig k;
    public Iterator l;
    public List m;
    public ServerResponse n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public long t;
    public long u;
    public /* synthetic */ Object v;
    public final /* synthetic */ InstantMetricsUploadWorker w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstantMetricsUploadWorker$uploadMetrics$1(InstantMetricsUploadWorker instantMetricsUploadWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.w = instantMetricsUploadWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.c(null, this);
    }
}
