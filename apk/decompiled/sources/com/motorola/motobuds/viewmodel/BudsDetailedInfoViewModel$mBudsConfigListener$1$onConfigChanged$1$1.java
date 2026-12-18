package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.sdk.constant.configs.NoiseConfig;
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
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$1$1", f = "BudsDetailedInfoViewModel.kt", l = {2007, 2019}, m = "invokeSuspend", v = 2)
final class BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public int k;
    public final /* synthetic */ BudsDetailedInfoViewModel l;
    public final /* synthetic */ NoiseConfig m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$1$1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, NoiseConfig noiseConfig, String str, Continuation continuation) {
        super(2, continuation);
        this.l = budsDetailedInfoViewModel;
        this.m = noiseConfig;
        this.n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$1$1(this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0098, code lost:
    
        if (r2.f(r11, r10) == r0) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r10.k
            r2 = 0
            java.lang.String r3 = r10.n
            r4 = 2
            com.motorola.budslib.kmp.sdk.constant.configs.NoiseConfig r5 = r10.m
            com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel r6 = r10.l
            r7 = 1
            if (r1 == 0) goto L24
            if (r1 == r7) goto L1e
            if (r1 != r4) goto L18
            kotlin.ResultKt.b(r11)
            goto L9b
        L18:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r10)
            return r2
        L1e:
            int r1 = r10.j
            kotlin.ResultKt.b(r11)
            goto L6c
        L24:
            kotlin.ResultKt.b(r11)
            androidx.lifecycle.MutableLiveData r11 = r6.k
            com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$AncState r1 = new com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$AncState
            int r8 = r5.b
            int r9 = r5.c
            r1.<init>(r8, r9)
            r11.i(r1)
            com.motorola.motobuds.features.BudsFeatureManager r11 = r6.j
            androidx.databinding.ObservableField r1 = r6.n1
            java.lang.Object r1 = r1.g
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.motorola.motobuds.features.BudsFeature r8 = com.motorola.motobuds.features.BudsFeature.ADAPTIVE_HEARING
            boolean r11 = r11.f(r1, r8, r2)
            if (r11 == 0) goto L52
            int r11 = r5.b
            if (r11 != r7) goto L52
            int r11 = r5.c
            r1 = 3
            if (r11 != r1) goto L52
            r1 = r7
            goto L54
        L52:
            r11 = 0
            r1 = r11
        L54:
            androidx.lifecycle.MutableLiveData r11 = r6.A
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r11.i(r2)
            com.motorola.buds.core.database.BudsDatabaseManager r11 = r6.C()
            r10.j = r1
            r10.k = r7
            java.lang.Object r11 = r11.a(r3, r10)
            if (r11 != r0) goto L6c
            goto L9a
        L6c:
            com.motorola.buds.core.database.entities.BudsEntity r11 = (com.motorola.buds.core.database.entities.BudsEntity) r11
            if (r11 == 0) goto L9b
            int r2 = r5.c
            r11.setAncType(r2)
            com.motorola.motobuds.DeviceClientImpl r2 = r6.E()
            com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig r2 = r2.w(r3)
            if (r2 == 0) goto L8c
            int r3 = r2.b
            if (r3 != r7) goto L8c
            int r2 = r2.c
            if (r2 != r7) goto L8c
            int r2 = r5.b
            r11.setAncMode(r2)
        L8c:
            com.motorola.buds.core.database.BudsDatabaseManager r2 = r6.C()
            r10.j = r1
            r10.k = r4
            java.lang.Object r10 = r2.f(r11, r10)
            if (r10 != r0) goto L9b
        L9a:
            return r0
        L9b:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$mBudsConfigListener$1$onConfigChanged$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
