package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.sdk.constant.configs.BassEnhancementConfig;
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
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$15$1", f = "BudsDetailedInfoViewModel.kt", l = {2315, 2320}, m = "invokeSuspend", v = 2)
final class BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$15$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ BudsDetailedInfoViewModel k;
    public final /* synthetic */ String l;
    public final /* synthetic */ BassEnhancementConfig m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$15$1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, String str, BassEnhancementConfig bassEnhancementConfig, Continuation continuation) {
        super(2, continuation);
        this.k = budsDetailedInfoViewModel;
        this.l = str;
        this.m = bassEnhancementConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$15$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$15$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r1.f(r9, r8) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r8.j
            r2 = 2
            com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel r3 = r8.k
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.b(r9)
            goto L67
        L12:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            r8 = 0
            return r8
        L19:
            kotlin.ResultKt.b(r9)
            goto L2f
        L1d:
            kotlin.ResultKt.b(r9)
            com.motorola.buds.core.database.BudsDatabaseManager r9 = r3.C()
            r8.j = r4
            java.lang.String r1 = r8.l
            java.lang.Object r9 = r9.a(r1, r8)
            if (r9 != r0) goto L2f
            goto L66
        L2f:
            com.motorola.buds.core.database.entities.BudsEntity r9 = (com.motorola.buds.core.database.entities.BudsEntity) r9
            if (r9 == 0) goto L67
            androidx.lifecycle.MutableLiveData r1 = r3.Y
            com.motorola.budslib.kmp.sdk.constant.configs.BassEnhancementConfig r5 = r8.m
            int r6 = r5.b
            r7 = 0
            if (r6 != r4) goto L3e
            r6 = r4
            goto L3f
        L3e:
            r6 = r7
        L3f:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r1.i(r6)
            androidx.lifecycle.MutableLiveData r1 = r3.R
            int r6 = r5.c
            if (r6 != r4) goto L4d
            goto L4e
        L4d:
            r4 = r7
        L4e:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r1.i(r4)
            int r1 = r5.c
            r9.setBassEnhancement(r1)
            com.motorola.buds.core.database.BudsDatabaseManager r1 = r3.C()
            r8.j = r2
            java.lang.Object r8 = r1.f(r9, r8)
            if (r8 != r0) goto L67
        L66:
            return r0
        L67:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$15$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
