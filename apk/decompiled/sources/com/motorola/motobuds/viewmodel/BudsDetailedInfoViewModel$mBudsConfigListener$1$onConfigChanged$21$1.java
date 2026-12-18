package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.MutableLiveData;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.budslib.kmp.sdk.constant.configs.DangerDetectionConfig;
import defpackage.j;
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
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$21$1", f = "BudsDetailedInfoViewModel.kt", l = {2389}, m = "invokeSuspend", v = 2)
final class BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$21$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ BudsDetailedInfoViewModel k;
    public final /* synthetic */ DangerDetectionConfig l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$21$1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, DangerDetectionConfig dangerDetectionConfig, String str, Continuation continuation) {
        super(2, continuation);
        this.k = budsDetailedInfoViewModel;
        this.l = dangerDetectionConfig;
        this.m = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$21$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$21$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        Unit unit = Unit.a;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.k;
        MutableLiveData mutableLiveData = budsDetailedInfoViewModel.z0;
        DangerDetectionConfig dangerDetectionConfig = this.l;
        mutableLiveData.i(dangerDetectionConfig);
        int i2 = dangerDetectionConfig.c == 1 ? 1 : 0;
        BudsDatabaseManager budsDatabaseManagerC = budsDetailedInfoViewModel.C();
        this.j = 1;
        Object objF = budsDatabaseManagerC.a.f(this.m, i2, this);
        if (objF != coroutineSingletons) {
            objF = unit;
        }
        return objF == coroutineSingletons ? coroutineSingletons : unit;
    }
}
