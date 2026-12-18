package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.main.InstallStatusInfo;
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
@DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareController$handleStatusUpdate$1", f = "FirmwareController.kt", l = {499, 507}, m = "invokeSuspend", v = 2)
final class FirmwareController$handleStatusUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ FirmwareController k;
    public final /* synthetic */ FirmwareDevice l;
    public final /* synthetic */ long m;
    public final /* synthetic */ InstallStatusInfo n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareController$handleStatusUpdate$1(FirmwareController firmwareController, FirmwareDevice firmwareDevice, long j, InstallStatusInfo installStatusInfo, Continuation continuation) {
        super(2, continuation);
        this.k = firmwareController;
        this.l = firmwareDevice;
        this.m = j;
        this.n = installStatusInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareController$handleStatusUpdate$1(this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareController$handleStatusUpdate$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f4 A[Catch: Exception -> 0x00f8, TRY_LEAVE, TryCatch #4 {Exception -> 0x00f8, blocks: (B:33:0x00ee, B:35:0x00f4), top: B:129:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    /* JADX WARN: Code duplicated, block: B:46:0x014f A[Catch: Exception -> 0x01d3, TryCatch #5 {Exception -> 0x01d3, blocks: (B:43:0x012e, B:44:0x0149, B:46:0x014f, B:48:0x015d), top: B:131:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x015d A[Catch: Exception -> 0x01d3, TRY_LEAVE, TryCatch #5 {Exception -> 0x01d3, blocks: (B:43:0x012e, B:44:0x0149, B:46:0x014f, B:48:0x015d), top: B:131:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:52:0x017e A[Catch: Exception -> 0x019a, TRY_LEAVE, TryCatch #1 {Exception -> 0x019a, blocks: (B:50:0x0178, B:52:0x017e), top: B:123:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x019d A[Catch: Exception -> 0x0198, TryCatch #3 {Exception -> 0x0198, blocks: (B:54:0x0190, B:61:0x019d, B:63:0x01a4, B:65:0x01aa, B:66:0x01ad, B:71:0x01c0, B:78:0x01cd, B:79:0x01d2, B:68:0x01b2, B:70:0x01bd, B:76:0x01c9, B:77:0x01cc, B:69:0x01ba), top: B:127:0x0190, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x021b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0220  */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0228, code lost:
    
        if (com.motorola.buds.core.firmware.FirmwareController.c(r7, r6, false, r29) == r2) goto L95;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00cb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00dd, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x017e, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.buds.core.firmware.FirmwareController$handleStatusUpdate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
