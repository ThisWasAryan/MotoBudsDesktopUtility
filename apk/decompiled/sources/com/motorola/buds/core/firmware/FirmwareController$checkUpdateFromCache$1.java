package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareController", f = "FirmwareController.kt", l = {684, 733, 734, 735, 736, 737}, m = "checkUpdateFromCache", v = 2)
final class FirmwareController$checkUpdateFromCache$1 extends ContinuationImpl {
    public FirmwareDevice i;
    public FirmwareCache j;
    public Ref.ObjectRef k;
    public String l;
    public String m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public long r;
    public int s;
    public int t;
    public /* synthetic */ Object u;
    public final /* synthetic */ FirmwareController v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareController$checkUpdateFromCache$1(FirmwareController firmwareController, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.v = firmwareController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Integer.MIN_VALUE;
        return FirmwareController.c(this.v, null, false, this);
    }
}
