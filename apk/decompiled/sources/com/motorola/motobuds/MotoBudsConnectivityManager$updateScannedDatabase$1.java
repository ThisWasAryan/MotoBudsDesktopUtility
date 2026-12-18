package com.motorola.motobuds;

import androidx.compose.foundation.layout.WindowInsetsSides;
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
@DebugMetadata(c = "com.motorola.motobuds.MotoBudsConnectivityManager$updateScannedDatabase$1", f = "MotoBudsConnectivityManager.kt", l = {538, 543}, m = "invokeSuspend", v = 2)
final class MotoBudsConnectivityManager$updateScannedDatabase$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ MotoBudsConnectivityManager k;
    public final /* synthetic */ ScanBudsEntity l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsConnectivityManager$updateScannedDatabase$1(MotoBudsConnectivityManager motoBudsConnectivityManager, ScanBudsEntity scanBudsEntity, Continuation continuation) {
        super(2, continuation);
        this.k = motoBudsConnectivityManager;
        this.l = scanBudsEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudsConnectivityManager$updateScannedDatabase$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MotoBudsConnectivityManager$updateScannedDatabase$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r8.f(r6, r7) == r0) goto L20;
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
            r2 = 0
            r3 = 2
            r4 = 1
            com.motorola.motobuds.MotoBudsConnectivityManager r5 = r7.k
            com.motorola.buds.core.database.entities.ScanBudsEntity r6 = r7.l
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L15
            kotlin.ResultKt.b(r8)
            goto L51
        L15:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r2
        L1b:
            kotlin.ResultKt.b(r8)
            goto L33
        L1f:
            kotlin.ResultKt.b(r8)
            com.motorola.buds.core.database.BudsDatabaseManager r8 = r5.j()
            java.lang.String r1 = r6.getPublicAddress()
            r7.j = r4
            java.lang.Object r8 = r8.c(r1, r7)
            if (r8 != r0) goto L33
            goto L50
        L33:
            com.motorola.buds.core.database.entities.ScanBudsEntity r8 = (com.motorola.buds.core.database.entities.ScanBudsEntity) r8
            if (r8 == 0) goto L44
            java.lang.String r8 = r8.getDeviceName()
            boolean r1 = kotlin.text.StringsKt.B(r8)
            if (r1 != 0) goto L44
            r6.setDeviceName(r8)
        L44:
            com.motorola.buds.core.database.BudsDatabaseManager r8 = r5.j()
            r7.j = r3
            java.lang.Object r7 = r8.f(r6, r7)
            if (r7 != r0) goto L51
        L50:
            return r0
        L51:
            com.motorola.motobuds.common.MotoBudsPreferencesManager r7 = r5.c
            if (r7 == 0) goto L88
            java.lang.String r8 = r6.getPublicAddress()
            java.lang.String r0 = r6.getCapability()
            r8.getClass()
            r0.getClass()
            android.content.SharedPreferences r7 = r7.f()
            android.content.SharedPreferences$Editor r7 = r7.edit()
            android.content.SharedPreferences$Editor r7 = r7.putString(r8, r0)
            r7.apply()
            java.lang.String r7 = com.motorola.motobuds.MotoBudsConnectivityManager.z
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "updateScannedDatabase: entity: "
            r8.<init>(r0)
            r8.append(r6)
            java.lang.String r8 = r8.toString()
            android.util.Log.d(r7, r8)
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L88:
            java.lang.String r7 = "mMotoBudsPreferencesManager"
            kotlin.jvm.internal.Intrinsics.f(r7)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.MotoBudsConnectivityManager$updateScannedDatabase$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
