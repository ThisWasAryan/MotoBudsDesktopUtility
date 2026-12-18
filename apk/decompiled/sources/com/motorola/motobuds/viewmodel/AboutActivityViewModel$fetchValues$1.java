package com.motorola.motobuds.viewmodel;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.MutableLiveData;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.HardwareDetails;
import com.motorola.motobuds.common.Logger;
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
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.AboutActivityViewModel$fetchValues$1", f = "AboutActivityViewModel.kt", l = {47}, m = "invokeSuspend", v = 2)
final class AboutActivityViewModel$fetchValues$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ AboutActivityViewModel k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AboutActivityViewModel$fetchValues$1(AboutActivityViewModel aboutActivityViewModel, String str, Continuation continuation) {
        super(2, continuation);
        this.k = aboutActivityViewModel;
        this.l = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AboutActivityViewModel$fetchValues$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AboutActivityViewModel$fetchValues$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BudsEntity budsEntityA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        AboutActivityViewModel aboutActivityViewModel = this.k;
        if (i == 0) {
            ResultKt.b(obj);
            BudsDatabaseManager budsDatabaseManager = aboutActivityViewModel.g;
            this.j = 1;
            obj = budsDatabaseManager.a(this.l, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        BudsEntity budsEntity = (BudsEntity) obj;
        MutableLiveData mutableLiveData = aboutActivityViewModel.i;
        if (budsEntity == null) {
            BudsEntity.INSTANCE.getClass();
            budsEntityA = BudsEntity.Companion.a();
        } else {
            budsEntityA = budsEntity;
        }
        mutableLiveData.i(budsEntityA);
        try {
            HardwareDetails hardwareDetails = (HardwareDetails) aboutActivityViewModel.k.b(HardwareDetails.class, budsEntity != null ? budsEntity.getHardwareInfo() : null);
            boolean z = Logger.a;
            Log.d(Logger.Companion.a(), "hardwareDetails = " + hardwareDetails);
            aboutActivityViewModel.h.i(hardwareDetails);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
