package com.motorola.motobuds.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.common.GestureNodBackgroundWorker", f = "GestureNodBackgroundWorker.kt", l = {101, 107, 110}, m = "checkAndUpdateHeadGestures", v = 2)
final class GestureNodBackgroundWorker$checkAndUpdateHeadGestures$1 extends ContinuationImpl {
    public String i;
    public ToggleConfigs j;
    public BudsEntity k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ GestureNodBackgroundWorker n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureNodBackgroundWorker$checkAndUpdateHeadGestures$1(GestureNodBackgroundWorker gestureNodBackgroundWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = gestureNodBackgroundWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return GestureNodBackgroundWorker.c(this.n, null, this);
    }
}
