package com.motorola.buds.core.analytics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.analytics.FirmwareAnalyticsController", f = "FirmwareAnalyticsController.kt", l = {406}, m = "completeSession", v = 2)
final class FirmwareAnalyticsController$completeSession$1 extends ContinuationImpl {
    public String i;
    public Object j;
    public MutexImpl k;
    public /* synthetic */ Object l;
    public final /* synthetic */ FirmwareAnalyticsController m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareAnalyticsController$completeSession$1(FirmwareAnalyticsController firmwareAnalyticsController, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = firmwareAnalyticsController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        return FirmwareAnalyticsController.a(this.m, null, null, this);
    }
}
