package com.motorola.motobuds.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.common.GestureNodBackgroundWorker", f = "GestureNodBackgroundWorker.kt", l = {122, 144}, m = "updateLocalToggleSettingOnOff", v = 2)
final class GestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1 extends ContinuationImpl {
    public String i;
    public int j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ GestureNodBackgroundWorker m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1(GestureNodBackgroundWorker gestureNodBackgroundWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = gestureNodBackgroundWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        String str = GestureNodBackgroundWorker.i;
        return this.m.e(null, 0, 0, this);
    }
}
