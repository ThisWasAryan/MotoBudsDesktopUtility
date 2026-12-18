package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarDetectionConfig;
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
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$3$1", f = "BudsDetailedInfoViewModel.kt", l = {2080, 2083}, m = "invokeSuspend", v = 2)
final class BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ BudsDetailedInfoViewModel k;
    public final /* synthetic */ String l;
    public final /* synthetic */ InEarDetectionConfig m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$3$1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, String str, InEarDetectionConfig inEarDetectionConfig, Continuation continuation) {
        super(2, continuation);
        this.k = budsDetailedInfoViewModel;
        this.l = str;
        this.m = inEarDetectionConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$3$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r1.f(r7, r6) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r6.j
            com.motorola.budslib.kmp.sdk.constant.configs.InEarDetectionConfig r2 = r6.m
            r3 = 2
            com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel r4 = r6.k
            r5 = 1
            if (r1 == 0) goto L1f
            if (r1 == r5) goto L1b
            if (r1 != r3) goto L14
            kotlin.ResultKt.b(r7)
            goto L47
        L14:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            r6 = 0
            return r6
        L1b:
            kotlin.ResultKt.b(r7)
            goto L31
        L1f:
            kotlin.ResultKt.b(r7)
            com.motorola.buds.core.database.BudsDatabaseManager r7 = r4.C()
            r6.j = r5
            java.lang.String r1 = r6.l
            java.lang.Object r7 = r7.a(r1, r6)
            if (r7 != r0) goto L31
            goto L46
        L31:
            com.motorola.buds.core.database.entities.BudsEntity r7 = (com.motorola.buds.core.database.entities.BudsEntity) r7
            if (r7 == 0) goto L56
            int r1 = r2.b
            r7.setInEarConfig(r1)
            com.motorola.buds.core.database.BudsDatabaseManager r1 = r4.C()
            r6.j = r3
            java.lang.Object r6 = r1.f(r7, r6)
            if (r6 != r0) goto L47
        L46:
            return r0
        L47:
            androidx.lifecycle.MutableLiveData r6 = r4.B
            int r7 = r2.b
            if (r7 != r5) goto L4e
            goto L4f
        L4e:
            r5 = 0
        L4f:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r5)
            r6.i(r7)
        L56:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
