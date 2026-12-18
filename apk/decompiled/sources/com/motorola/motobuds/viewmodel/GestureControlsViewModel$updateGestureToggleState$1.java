package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.GestureControlsViewModel$updateGestureToggleState$1", f = "GestureControlsViewModel.kt", l = {348, 349, 354}, m = "invokeSuspend", v = 2)
final class GestureControlsViewModel$updateGestureToggleState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ GestureControlsViewModel k;
    public final /* synthetic */ Integer l;
    public final /* synthetic */ Integer m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureControlsViewModel$updateGestureToggleState$1(GestureControlsViewModel gestureControlsViewModel, Integer num, Integer num2, String str, Continuation continuation) {
        super(2, continuation);
        this.k = gestureControlsViewModel;
        this.l = num;
        this.m = num2;
        this.n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GestureControlsViewModel$updateGestureToggleState$1(this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GestureControlsViewModel$updateGestureToggleState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BudsDatabaseManager budsDatabaseManager;
        Object objD;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        Unit unit = Unit.a;
        int i2 = 0;
        Integer num = this.m;
        Integer num2 = this.l;
        GestureControlsViewModel gestureControlsViewModel = this.k;
        if (i == 0) {
            ResultKt.b(obj);
            ToggleUnit toggleUnit = new ToggleUnit(0, num2.intValue(), num.intValue());
            this.j = 1;
            if (GestureControlsViewModel.o(gestureControlsViewModel, toggleUnit, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            ResultKt.b(obj);
        } else if (i == 2) {
            ResultKt.b(obj);
            if (num2 != null && num2.intValue() == 6) {
                if (num != null && num.intValue() == 18) {
                    i2 = 1;
                }
                budsDatabaseManager = gestureControlsViewModel.w;
                if (budsDatabaseManager != null) {
                    Intrinsics.f("mBudsDatabaseManager");
                    throw null;
                }
                this.j = 3;
                objD = budsDatabaseManager.a.d(this.n, i2, this);
                if (objD != coroutineSingletons) {
                    objD = unit;
                }
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 3) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        return unit;
        ToggleUnit toggleUnit2 = new ToggleUnit(1, num2.intValue(), num.intValue());
        this.j = 2;
        if (GestureControlsViewModel.o(gestureControlsViewModel, toggleUnit2, this) != coroutineSingletons) {
            if (num2 != null) {
                if (num != null) {
                    i2 = 1;
                }
                budsDatabaseManager = gestureControlsViewModel.w;
                if (budsDatabaseManager != null) {
                    Intrinsics.f("mBudsDatabaseManager");
                    throw null;
                }
                this.j = 3;
                objD = budsDatabaseManager.a.d(this.n, i2, this);
                if (objD != coroutineSingletons) {
                    objD = unit;
                }
                if (objD == coroutineSingletons) {
                }
            }
            return unit;
        }
        return coroutineSingletons;
    }
}
