package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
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
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$updateBudsName$1", f = "BudsDetailedInfoViewModel.kt", l = {769, 770, 773, 777}, m = "invokeSuspend", v = 2)
final class BudsDetailedInfoViewModel$updateBudsName$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public BudsEntity j;
    public ScanBudsEntity k;
    public int l;
    public final /* synthetic */ BudsDetailedInfoViewModel m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$updateBudsName$1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, String str, Continuation continuation) {
        super(2, continuation);
        this.m = budsDetailedInfoViewModel;
        this.n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoViewModel$updateBudsName$1(this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BudsDetailedInfoViewModel$updateBudsName$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[DONT_INVERT, PHI: r10
  0x0076: PHI (r10v8 com.motorola.buds.core.database.entities.ScanBudsEntity) = 
  (r10v7 com.motorola.buds.core.database.entities.ScanBudsEntity)
  (r10v9 com.motorola.buds.core.database.entities.ScanBudsEntity)
 binds: [B:21:0x005e, B:26:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        if (r1.f(r10, r9) == r0) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r9.l
            java.lang.String r2 = r9.n
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel r8 = r9.m
            if (r1 == 0) goto L32
            if (r1 == r6) goto L2e
            if (r1 == r5) goto L28
            if (r1 == r4) goto L22
            if (r1 != r3) goto L1c
            kotlin.ResultKt.b(r10)
            goto L8c
        L1c:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r9)
            return r7
        L22:
            com.motorola.buds.core.database.entities.ScanBudsEntity r1 = r9.k
            kotlin.ResultKt.b(r10)
            goto L75
        L28:
            com.motorola.buds.core.database.entities.BudsEntity r1 = r9.j
            kotlin.ResultKt.b(r10)
            goto L5c
        L2e:
            kotlin.ResultKt.b(r10)
            goto L46
        L32:
            kotlin.ResultKt.b(r10)
            com.motorola.buds.core.database.BudsDatabaseManager r10 = r8.C()
            java.lang.String r1 = defpackage.e3.g(r8)
            r9.l = r6
            java.lang.Object r10 = r10.a(r1, r9)
            if (r10 != r0) goto L46
            goto L8b
        L46:
            r1 = r10
            com.motorola.buds.core.database.entities.BudsEntity r1 = (com.motorola.buds.core.database.entities.BudsEntity) r1
            com.motorola.buds.core.database.BudsDatabaseManager r10 = r8.C()
            java.lang.String r6 = defpackage.e3.g(r8)
            r9.j = r1
            r9.l = r5
            java.lang.Object r10 = r10.c(r6, r9)
            if (r10 != r0) goto L5c
            goto L8b
        L5c:
            com.motorola.buds.core.database.entities.ScanBudsEntity r10 = (com.motorola.buds.core.database.entities.ScanBudsEntity) r10
            if (r1 == 0) goto L76
            r1.setPersonalizedName(r2)
            com.motorola.buds.core.database.BudsDatabaseManager r5 = r8.C()
            r9.j = r7
            r9.k = r10
            r9.l = r4
            java.lang.Object r1 = r5.f(r1, r9)
            if (r1 != r0) goto L74
            goto L8b
        L74:
            r1 = r10
        L75:
            r10 = r1
        L76:
            if (r10 == 0) goto L8c
            r10.setDeviceName(r2)
            com.motorola.buds.core.database.BudsDatabaseManager r1 = r8.C()
            r9.j = r7
            r9.k = r7
            r9.l = r3
            java.lang.Object r9 = r1.f(r10, r9)
            if (r9 != r0) goto L8c
        L8b:
            return r0
        L8c:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$updateBudsName$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
