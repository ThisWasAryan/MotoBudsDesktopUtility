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
@DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareController$checkAndDownloadOTA$1", f = "FirmwareController.kt", l = {136, 140, 145}, m = "invokeSuspend", v = 2)
final class FirmwareController$checkAndDownloadOTA$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ FirmwareController k;
    public final /* synthetic */ FirmwareDevice l;
    public final /* synthetic */ boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareController$checkAndDownloadOTA$1(FirmwareController firmwareController, FirmwareDevice firmwareDevice, boolean z, Continuation continuation) {
        super(2, continuation);
        this.k = firmwareController;
        this.l = firmwareDevice;
        this.m = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareController$checkAndDownloadOTA$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareController$checkAndDownloadOTA$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
    
        if (com.motorola.buds.core.firmware.FirmwareController.c(r8, r7, true, r10) == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r10.j
            r2 = 3
            r3 = 2
            boolean r4 = r10.m
            java.lang.String r5 = "FirmwareController"
            r6 = 1
            com.motorola.buds.core.firmware.FirmwareDevice r7 = r10.l
            com.motorola.buds.core.firmware.FirmwareController r8 = r10.k
            if (r1 == 0) goto L2a
            if (r1 == r6) goto L26
            if (r1 == r3) goto L17
            if (r1 != r2) goto L1f
        L17:
            kotlin.ResultKt.b(r11)     // Catch: java.lang.Exception -> L1c
            goto Lad
        L1c:
            r10 = move-exception
            goto L95
        L1f:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r10)
            r10 = 0
            return r10
        L26:
            kotlin.ResultKt.b(r11)     // Catch: java.lang.Exception -> L1c
            goto L6b
        L2a:
            kotlin.ResultKt.b(r11)
            com.motorola.budslib.kmp.models.CommonBluetoothDevice r11 = r7.a
            java.lang.String r11 = r11.a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r9 = "checkAndDownloadOTA requested for "
            r1.<init>(r9)
            r1.append(r11)
            java.lang.String r11 = " (UserInitiated: "
            r1.append(r11)
            r1.append(r4)
            java.lang.String r11 = ")"
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            android.util.Log.i(r5, r11)
            com.motorola.budslib.kmp.models.CommonBluetoothDevice r11 = r7.a
            java.lang.String r11 = r11.a
            com.motorola.buds.core.firmware.FirmwareController$OTAFirmwareState r1 = com.motorola.buds.core.firmware.FirmwareController.OTAFirmwareState.g
            r8.v(r11, r1)
            h6 r11 = new h6
            r1 = 14
            r11.<init>(r7, r1)
            r8.m(r11)
            r10.j = r6     // Catch: java.lang.Exception -> L1c
            java.lang.Object r11 = com.motorola.buds.core.firmware.FirmwareController.a(r8, r7, r4, r10)     // Catch: java.lang.Exception -> L1c
            if (r11 != r0) goto L6b
            goto L94
        L6b:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Exception -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Exception -> L1c
            if (r11 == 0) goto L87
            java.lang.String r11 = "Cooling period over or user initiated. Checking cloud..."
            com.motorola.budslib.kmp.BudsLogger.a(r5, r11)     // Catch: java.lang.Exception -> L1c
            boolean r11 = com.motorola.buds.core.firmware.FirmwareController.b(r8, r7, r4)     // Catch: java.lang.Exception -> L1c
            if (r11 != 0) goto Lad
            r10.j = r3     // Catch: java.lang.Exception -> L1c
            java.lang.Object r10 = com.motorola.buds.core.firmware.FirmwareController.c(r8, r7, r6, r10)     // Catch: java.lang.Exception -> L1c
            if (r10 != r0) goto Lad
            goto L94
        L87:
            java.lang.String r11 = "Cooling period active. Checking local assets fallback..."
            com.motorola.budslib.kmp.BudsLogger.a(r5, r11)     // Catch: java.lang.Exception -> L1c
            r10.j = r2     // Catch: java.lang.Exception -> L1c
            java.lang.Object r10 = com.motorola.buds.core.firmware.FirmwareController.c(r8, r7, r6, r10)     // Catch: java.lang.Exception -> L1c
            if (r10 != r0) goto Lad
        L94:
            return r0
        L95:
            java.lang.String r11 = "Update check failed"
            android.util.Log.e(r5, r11, r10)
            com.motorola.budslib.kmp.models.CommonBluetoothDevice r10 = r7.a
            java.lang.String r10 = r10.a
            com.motorola.buds.core.firmware.FirmwareController$OTAFirmwareState r11 = com.motorola.buds.core.firmware.FirmwareController.OTAFirmwareState.i
            r8.v(r10, r11)
            h6 r10 = new h6
            r11 = 15
            r10.<init>(r7, r11)
            r8.m(r10)
        Lad:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.buds.core.firmware.FirmwareController$checkAndDownloadOTA$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
