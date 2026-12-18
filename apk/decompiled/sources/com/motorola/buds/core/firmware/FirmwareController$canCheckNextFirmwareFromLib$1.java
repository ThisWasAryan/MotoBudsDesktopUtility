package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareController", f = "FirmwareController.kt", l = {636}, m = "canCheckNextFirmwareFromLib", v = 2)
final class FirmwareController$canCheckNextFirmwareFromLib$1 extends ContinuationImpl {
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ FirmwareController k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareController$canCheckNextFirmwareFromLib$1(FirmwareController firmwareController, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = firmwareController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return FirmwareController.a(this.k, null, false, this);
    }
}
