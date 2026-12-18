package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$2$1", f = "BudsDetailedInfoViewModel.kt", l = {2034, 2038}, m = "invokeSuspend", v = 2)
final class BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ BudsDetailedInfoViewModel k;
    public final /* synthetic */ String l;
    public final /* synthetic */ AdaptationStatusConfig m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$2$1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, String str, AdaptationStatusConfig adaptationStatusConfig, Continuation continuation) {
        super(2, continuation);
        this.k = budsDetailedInfoViewModel;
        this.l = str;
        this.m = adaptationStatusConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$2$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r1.f(r6, r5) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r5.j
            com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel r2 = r5.k
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L12
            kotlin.ResultKt.b(r6)
            goto L47
        L12:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r5)
            r5 = 0
            return r5
        L19:
            kotlin.ResultKt.b(r6)
            goto L2f
        L1d:
            kotlin.ResultKt.b(r6)
            com.motorola.buds.core.database.BudsDatabaseManager r6 = r2.C()
            r5.j = r4
            java.lang.String r1 = r5.l
            java.lang.Object r6 = r6.a(r1, r5)
            if (r6 != r0) goto L2f
            goto L46
        L2f:
            com.motorola.buds.core.database.entities.BudsEntity r6 = (com.motorola.buds.core.database.entities.BudsEntity) r6
            if (r6 == 0) goto L47
            com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig r1 = r5.m
            int r1 = r1.c
            r6.setAdaptionStatus(r1)
            com.motorola.buds.core.database.BudsDatabaseManager r1 = r2.C()
            r5.j = r3
            java.lang.Object r5 = r1.f(r6, r5)
            if (r5 != r0) goto L47
        L46:
            return r0
        L47:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
