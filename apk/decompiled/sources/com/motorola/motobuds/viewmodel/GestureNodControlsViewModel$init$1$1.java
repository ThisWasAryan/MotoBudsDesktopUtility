package com.motorola.motobuds.viewmodel;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.MutableLiveData;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.budslib.kmp.sdk.constant.infos.PrimaryEarbud;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.data.GestureOboeOffSettings;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.GestureNodControlsViewModel$init$1$1", f = "GestureNodControlsViewModel.kt", l = {68}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class GestureNodControlsViewModel$init$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ GestureNodControlsViewModel k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureNodControlsViewModel$init$1$1(GestureNodControlsViewModel gestureNodControlsViewModel, String str, Continuation continuation) {
        super(2, continuation);
        this.k = gestureNodControlsViewModel;
        this.l = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureNodControlsViewModel$init$1$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GestureNodControlsViewModel$init$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int[] iArr;
        Integer numA;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        PrimaryEarbud primaryEarbudY;
        GestureNodControlsViewModel gestureNodControlsViewModel = this.k;
        MutableLiveData mutableLiveData = gestureNodControlsViewModel.o;
        MutableLiveData mutableLiveData2 = gestureNodControlsViewModel.k;
        MutableLiveData mutableLiveData3 = gestureNodControlsViewModel.n;
        MutableLiveData mutableLiveData4 = gestureNodControlsViewModel.j;
        DeviceClientImpl deviceClientImpl = gestureNodControlsViewModel.h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        String str = this.l;
        Integer numA2 = null;
        if (i == 0) {
            ResultKt.b(obj);
            BudsDatabaseManager budsDatabaseManager = gestureNodControlsViewModel.i;
            this.j = 1;
            obj = budsDatabaseManager.a(str, this);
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
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "values in DB for nodgesture upAndDown " + (budsEntity != null ? new Integer(budsEntity.getUpAndDown()) : null) + " and sideToSide " + (budsEntity != null ? new Integer(budsEntity.getSideToSide()) : null) + " ");
        gestureNodControlsViewModel.l = deviceClientImpl.A(str);
        GestureOboeOffSettings gestureOboeOffSettings = budsEntity != null ? new GestureOboeOffSettings(5, budsEntity.getSideToSide()) : null;
        GestureOboeOffSettings gestureOboeOffSettings2 = budsEntity != null ? new GestureOboeOffSettings(4, budsEntity.getUpAndDown()) : null;
        String str2 = gestureNodControlsViewModel.m;
        Integer num = (str2 == null || (primaryEarbudY = deviceClientImpl.y(str2)) == null) ? null : new Integer(primaryEarbudY.a);
        Log.d(Logger.Companion.a(), "primary bud is " + num);
        if (num != null && num.intValue() == 0) {
            ToggleConfigs toggleConfigs = gestureNodControlsViewModel.l;
            if (toggleConfigs == null || (iArr4 = toggleConfigs.b) == null) {
                numA = null;
            } else {
                numA = ArraysKt.A(iArr4, 5);
            }
        } else {
            ToggleConfigs toggleConfigs2 = gestureNodControlsViewModel.l;
            if (toggleConfigs2 == null || (iArr = toggleConfigs2.c) == null) {
                numA = null;
            } else {
                numA = ArraysKt.A(iArr, 5);
            }
        }
        if (num != null && num.intValue() == 0) {
            ToggleConfigs toggleConfigs3 = gestureNodControlsViewModel.l;
            if (toggleConfigs3 != null && (iArr3 = toggleConfigs3.b) != null) {
                numA2 = ArraysKt.A(iArr3, 4);
            }
        } else {
            ToggleConfigs toggleConfigs4 = gestureNodControlsViewModel.l;
            if (toggleConfigs4 != null && (iArr2 = toggleConfigs4.c) != null) {
                numA2 = ArraysKt.A(iArr2, 4);
            }
        }
        Log.d(Logger.Companion.a(), "tagbud init " + ((num != null && num.intValue() == 0) ? "left" : "r") + " value side to side " + numA + " up and down " + numA2);
        if ((numA != null && numA.intValue() == 5) || (numA != null && numA.intValue() == 6)) {
            mutableLiveData4.i(Boolean.TRUE);
            mutableLiveData3.i(numA);
        } else {
            mutableLiveData4.i(Boolean.FALSE);
            mutableLiveData3.i(new Integer(gestureOboeOffSettings != null ? gestureOboeOffSettings.b : 6));
        }
        if ((numA2 != null && numA2.intValue() == 5) || (numA2 != null && numA2.intValue() == 6)) {
            mutableLiveData2.i(Boolean.TRUE);
            mutableLiveData.i(numA2);
        } else {
            mutableLiveData2.i(Boolean.FALSE);
            mutableLiveData.i(new Integer(gestureOboeOffSettings2 != null ? gestureOboeOffSettings2.b : 5));
        }
        return Unit.a;
    }
}
