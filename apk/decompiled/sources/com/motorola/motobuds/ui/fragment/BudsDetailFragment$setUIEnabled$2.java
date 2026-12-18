package com.motorola.motobuds.ui.fragment;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.motobuds.common.Utils;
import java.util.Set;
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
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.fragment.BudsDetailFragment$setUIEnabled$2", f = "BudsDetailFragment.kt", l = {}, m = "invokeSuspend", v = 2)
final class BudsDetailFragment$setUIEnabled$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BudsDetailFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailFragment$setUIEnabled$2(BudsDetailFragment budsDetailFragment, Continuation continuation) {
        super(2, continuation);
        this.j = budsDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailFragment$setUIEnabled$2(this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BudsDetailFragment$setUIEnabled$2 budsDetailFragment$setUIEnabled$2 = (BudsDetailFragment$setUIEnabled$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        budsDetailFragment$setUIEnabled$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        BudsDetailFragment budsDetailFragment = this.j;
        boolean zD = budsDetailFragment.D();
        Unit unit = Unit.a;
        if (zD) {
            FragmentManager fragmentManager = budsDetailFragment.z;
            if (!(fragmentManager == null ? false : fragmentManager.U())) {
                BudsDetailFragmentDirections.ActionsLaunchOobOtaFragment actionsLaunchOobOtaFragment = new BudsDetailFragmentDirections.ActionsLaunchOobOtaFragment(budsDetailFragment.x0().a);
                Set set = Utils.a;
                Utils.D(FragmentKt.a(budsDetailFragment), actionsLaunchOobOtaFragment);
            }
        }
        return unit;
    }
}
