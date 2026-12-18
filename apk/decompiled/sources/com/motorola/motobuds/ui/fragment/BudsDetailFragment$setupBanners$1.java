package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.BudsDetailFragment$setupBanners$1", f = "BudsDetailFragment.kt", l = {318}, m = "invokeSuspend", v = 2)
final class BudsDetailFragment$setupBanners$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ BudsDetailFragment k;
    public final /* synthetic */ String l;
    public final /* synthetic */ boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailFragment$setupBanners$1(BudsDetailFragment budsDetailFragment, String str, boolean z, Continuation continuation) {
        super(2, continuation);
        this.k = budsDetailFragment;
        this.l = str;
        this.m = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailFragment$setupBanners$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((BudsDetailFragment$setupBanners$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        return CoroutineSingletons.f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i != 0) {
            if (i == 1) {
                throw l.u(obj);
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        String str = BudsDetailFragment.Q0;
        final BudsDetailFragment budsDetailFragment = this.k;
        SharedFlowImpl sharedFlowImpl = budsDetailFragment.B0().D0;
        final String str2 = this.l;
        final boolean z = this.m;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.motorola.motobuds.ui.fragment.BudsDetailFragment$setupBanners$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                e3.A("BudsDetailFragment: CDM permission granted ", BudsDetailFragment.Q0, zBooleanValue);
                boolean z2 = true;
                BudsDetailFragment budsDetailFragment2 = budsDetailFragment;
                if (zBooleanValue) {
                    budsDetailFragment2.H0 = true;
                }
                budsDetailFragment2.G0(str2, z);
                if (!budsDetailFragment2.H0 && !budsDetailFragment2.u0()) {
                    z2 = false;
                }
                budsDetailFragment2.K0(z2);
                return Unit.a;
            }
        };
        this.j = 1;
        sharedFlowImpl.getClass();
        SharedFlowImpl.n(sharedFlowImpl, flowCollector, this);
        return coroutineSingletons;
    }
}
