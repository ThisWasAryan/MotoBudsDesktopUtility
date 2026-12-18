package com.motorola.buds.core.analytics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.analytics.FirmwareAnalyticsController", f = "FirmwareAnalyticsController.kt", l = {311, 329}, m = "consolidateBudsFirmwareData", v = 2)
final class FirmwareAnalyticsController$consolidateBudsFirmwareData$1 extends ContinuationImpl {
    public String i;
    public Ref.IntRef j;
    public Ref.IntRef k;
    public Ref.IntRef l;
    public Ref.IntRef m;
    public Ref.BooleanRef n;
    public ArrayList o;
    public int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ FirmwareAnalyticsController r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareAnalyticsController$consolidateBudsFirmwareData$1(FirmwareAnalyticsController firmwareAnalyticsController, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = firmwareAnalyticsController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return FirmwareAnalyticsController.b(this.r, null, null, this);
    }
}
