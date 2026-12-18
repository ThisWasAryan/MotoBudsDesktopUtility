package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel", f = "BudsDetailedInfoViewModel.kt", l = {747, 748}, m = "ensureCachedFirmwareDeviceLoaded", v = 2)
final class BudsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1 extends ContinuationImpl {
    public String i;
    public ScanBudsEntity j;
    public /* synthetic */ Object k;
    public final /* synthetic */ BudsDetailedInfoViewModel l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$ensureCachedFirmwareDeviceLoaded$1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = budsDetailedInfoViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        return BudsDetailedInfoViewModel.o(this.l, null, this);
    }
}
