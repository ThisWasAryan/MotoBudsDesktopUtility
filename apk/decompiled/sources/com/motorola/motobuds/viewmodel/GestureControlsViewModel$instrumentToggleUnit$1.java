package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.GestureControlsViewModel", f = "GestureControlsViewModel.kt", l = {417, 437}, m = "instrumentToggleUnit", v = 2)
final class GestureControlsViewModel$instrumentToggleUnit$1 extends ContinuationImpl {
    public ToggleUnit i;
    public /* synthetic */ Object j;
    public final /* synthetic */ GestureControlsViewModel k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureControlsViewModel$instrumentToggleUnit$1(GestureControlsViewModel gestureControlsViewModel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = gestureControlsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return GestureControlsViewModel.o(this.k, null, this);
    }
}
