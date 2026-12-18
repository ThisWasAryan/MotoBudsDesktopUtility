package com.motorola.motobuds.widget;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.widget.WidgetUpdateHandler$updateAncSelection$1", f = "WidgetUpdateHandler.kt", l = {308, 311}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class WidgetUpdateHandler$updateAncSelection$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ WidgetUtil.BudData k;
    public final /* synthetic */ int l;
    public final /* synthetic */ WidgetUpdateHandler m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetUpdateHandler$updateAncSelection$1(WidgetUtil.BudData budData, int i, WidgetUpdateHandler widgetUpdateHandler, Continuation continuation) {
        super(2, continuation);
        this.k = budData;
        this.l = i;
        this.m = widgetUpdateHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WidgetUpdateHandler$updateAncSelection$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WidgetUpdateHandler$updateAncSelection$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (r8 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
    
        if (r1.f(r8, r7) == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r7.j
            java.lang.String r2 = "mBudsDatabaseManager"
            com.motorola.motobuds.widget.WidgetUpdateHandler r3 = r7.m
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L1f
            if (r1 == r5) goto L1b
            if (r1 != r4) goto L15
            kotlin.ResultKt.b(r8)
            goto L57
        L15:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r6
        L1b:
            kotlin.ResultKt.b(r8)
            goto L37
        L1f:
            kotlin.ResultKt.b(r8)
            com.motorola.motobuds.widget.WidgetUtil$BudData r8 = r7.k
            java.lang.String r8 = r8.getAddress()
            if (r8 == 0) goto L3e
            com.motorola.buds.core.database.BudsDatabaseManager r1 = r3.j
            if (r1 == 0) goto L3a
            r7.j = r5
            java.lang.Object r8 = r1.a(r8, r7)
            if (r8 != r0) goto L37
            goto L52
        L37:
            com.motorola.buds.core.database.entities.BudsEntity r8 = (com.motorola.buds.core.database.entities.BudsEntity) r8
            goto L3f
        L3a:
            kotlin.jvm.internal.Intrinsics.f(r2)
            throw r6
        L3e:
            r8 = r6
        L3f:
            if (r8 == 0) goto L57
            int r1 = r7.l
            r8.setAncMode(r1)
            com.motorola.buds.core.database.BudsDatabaseManager r1 = r3.j
            if (r1 == 0) goto L53
            r7.j = r4
            java.lang.Object r7 = r1.f(r8, r7)
            if (r7 != r0) goto L57
        L52:
            return r0
        L53:
            kotlin.jvm.internal.Intrinsics.f(r2)
            throw r6
        L57:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.widget.WidgetUpdateHandler$updateAncSelection$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
