package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareController$updateLastUpdatedTime$1", f = "FirmwareController.kt", l = {868, 872}, m = "invokeSuspend", v = 2)
final class FirmwareController$updateLastUpdatedTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ FirmwareController k;
    public final /* synthetic */ FirmwareDevice l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareController$updateLastUpdatedTime$1(FirmwareController firmwareController, FirmwareDevice firmwareDevice, Continuation continuation) {
        super(2, continuation);
        this.k = firmwareController;
        this.l = firmwareDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareController$updateLastUpdatedTime$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareController$updateLastUpdatedTime$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r0.f(r8, r7) == r1) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            com.motorola.buds.core.firmware.FirmwareController r0 = r7.k
            com.motorola.buds.core.database.BudsDatabaseManager r0 = r0.d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r7.j
            com.motorola.buds.core.firmware.FirmwareDevice r3 = r7.l
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L21
            if (r2 == r5) goto L1d
            if (r2 != r4) goto L16
            kotlin.ResultKt.b(r8)
            goto L4e
        L16:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            r7 = 0
            return r7
        L1d:
            kotlin.ResultKt.b(r8)
            goto L31
        L21:
            kotlin.ResultKt.b(r8)
            com.motorola.budslib.kmp.models.CommonBluetoothDevice r8 = r3.a
            java.lang.String r8 = r8.a
            r7.j = r5
            java.lang.Object r8 = r0.b(r8, r7)
            if (r8 != r1) goto L31
            goto L4d
        L31:
            com.motorola.buds.core.database.entities.FirmwareEntity r8 = (com.motorola.buds.core.database.entities.FirmwareEntity) r8
            if (r8 == 0) goto L65
            kotlinx.datetime.Instant r2 = kotlinx.datetime.Clock.System.a()
            long r5 = r2.a()
            r8.setLastUpdated(r5)
            r5 = 0
            r8.setLastChecked(r5)
            r7.j = r4
            java.lang.Object r7 = r0.f(r8, r7)
            if (r7 != r1) goto L4e
        L4d:
            return r1
        L4e:
            com.motorola.budslib.kmp.models.CommonBluetoothDevice r7 = r3.a
            java.lang.String r7 = r7.a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Database updated: lastUpdated for "
            r8.<init>(r0)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "FirmwareController"
            com.motorola.budslib.kmp.BudsLogger.a(r8, r7)
        L65:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.buds.core.firmware.FirmwareController$updateLastUpdatedTime$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
