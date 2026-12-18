package com.motorola.metrics.worker;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.metrics.models.OptinSentStatus;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.metrics.worker.OptinWorker", f = "OptinWorker.kt", l = {50, 62}, m = "doWork", v = 2)
final class OptinWorker$doWork$1 extends ContinuationImpl {
    public int i;
    public Iterator j;
    public String k;
    public OptinSentStatus l;
    public /* synthetic */ Object m;
    public final /* synthetic */ OptinWorker n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptinWorker$doWork$1(OptinWorker optinWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = optinWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.b(this);
    }
}
