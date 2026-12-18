package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.HomeActivityViewModel$getScannedDevices$1$1", f = "HomeActivityViewModel.kt", l = {72}, m = "emit", v = 2)
final class HomeActivityViewModel$getScannedDevices$1$1$emit$1 extends ContinuationImpl {
    public ArrayList i;
    public /* synthetic */ Object j;
    public final /* synthetic */ HomeActivityViewModel$getScannedDevices$1.AnonymousClass1 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$getScannedDevices$1$1$emit$1(HomeActivityViewModel$getScannedDevices$1.AnonymousClass1 anonymousClass1, Continuation continuation) {
        super(continuation);
        this.k = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.k.emit(null, this);
    }
}
