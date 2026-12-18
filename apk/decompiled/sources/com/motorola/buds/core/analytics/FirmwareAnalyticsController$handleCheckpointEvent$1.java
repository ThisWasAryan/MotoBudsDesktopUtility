package com.motorola.buds.core.analytics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.models.CheckpointConfigResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.analytics.FirmwareAnalyticsController", f = "FirmwareAnalyticsController.kt", l = {406, 417, 428}, m = "handleCheckpointEvent", v = 2)
final class FirmwareAnalyticsController$handleCheckpointEvent$1 extends ContinuationImpl {
    public String i;
    public Object j;
    public CheckpointConfigResult k;
    public MutexImpl l;
    public /* synthetic */ Object m;
    public final /* synthetic */ FirmwareAnalyticsController n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareAnalyticsController$handleCheckpointEvent$1(FirmwareAnalyticsController firmwareAnalyticsController, Continuation continuation) {
        super(continuation);
        this.n = firmwareAnalyticsController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return FirmwareAnalyticsController.c(this.n, null, null, null, this);
    }
}
