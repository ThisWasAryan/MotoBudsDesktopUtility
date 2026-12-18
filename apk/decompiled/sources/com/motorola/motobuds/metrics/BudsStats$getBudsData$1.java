package com.motorola.motobuds.metrics;

import android.bluetooth.BluetoothDevice;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.BudsMetricsEntity;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.metrics.BudsStats", f = "BudsStats.kt", l = {87, 88, 89, 118}, m = "getBudsData", v = 2)
final class BudsStats$getBudsData$1 extends ContinuationImpl {
    public BluetoothDevice i;
    public BudsMetricsEntity j;
    public BudsEntity k;
    public /* synthetic */ Object l;
    public final /* synthetic */ BudsStats m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsStats$getBudsData$1(BudsStats budsStats, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = budsStats;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        String str = BudsStats.h;
        return this.m.a(null, this);
    }
}
