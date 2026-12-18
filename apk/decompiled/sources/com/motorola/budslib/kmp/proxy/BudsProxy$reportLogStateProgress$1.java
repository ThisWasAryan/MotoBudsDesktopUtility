package com.motorola.budslib.kmp.proxy;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.DeviceClientImpl$registerBudsLogStateListener$kmpListener$1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.budslib.kmp.proxy.BudsProxy$reportLogStateProgress$1", f = "BudsProxy.kt", l = {}, m = "invokeSuspend", v = 2)
final class BudsProxy$reportLogStateProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BudsProxy j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsProxy$reportLogStateProgress$1(BudsProxy budsProxy, int i, Continuation continuation) {
        super(2, continuation);
        this.j = budsProxy;
        this.k = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsProxy$reportLogStateProgress$1(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BudsProxy$reportLogStateProgress$1 budsProxy$reportLogStateProgress$1 = (BudsProxy$reportLogStateProgress$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        budsProxy$reportLogStateProgress$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        BudsProxy budsProxy = this.j;
        DeviceClientImpl$registerBudsLogStateListener$kmpListener$1 deviceClientImpl$registerBudsLogStateListener$kmpListener$1 = budsProxy.w;
        if (deviceClientImpl$registerBudsLogStateListener$kmpListener$1 != null) {
            deviceClientImpl$registerBudsLogStateListener$kmpListener$1.d(budsProxy.a, this.k);
        }
        return Unit.a;
    }
}
