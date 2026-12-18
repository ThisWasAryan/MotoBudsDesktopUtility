package com.motorola.motobuds.widget;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BudsEntity;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.widget.WidgetUtil$getBudName$1", f = "WidgetUtil.kt", l = {414}, m = "invokeSuspend", v = 2)
final class WidgetUtil$getBudName$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ BudsDatabaseManager k;
    public final /* synthetic */ WidgetUtil.BudData l;
    public final /* synthetic */ Ref.ObjectRef m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetUtil$getBudName$1(BudsDatabaseManager budsDatabaseManager, WidgetUtil.BudData budData, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.k = budsDatabaseManager;
        this.l = budData;
        this.m = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WidgetUtil$getBudName$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WidgetUtil$getBudName$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        WidgetUtil.BudData budData = this.l;
        if (i == 0) {
            ResultKt.b(obj);
            String address = budData.getAddress();
            this.j = 1;
            obj = this.k.a(address, this);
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
        Ref.ObjectRef objectRef = this.m;
        if (budsEntity == null || budsEntity.getPersonalizedName().length() <= 0) {
            objectRef.f = budData.getName();
        } else {
            objectRef.f = budsEntity.getPersonalizedName();
        }
        return Unit.a;
    }
}
