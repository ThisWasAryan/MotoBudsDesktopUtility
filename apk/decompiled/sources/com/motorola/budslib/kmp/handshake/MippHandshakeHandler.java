package com.motorola.budslib.kmp.handshake;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.bluetooth.BudsBluetoothTransport;
import com.motorola.budslib.kmp.bluetooth.gatt.AndroidBudsGattTransport;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import kotlin.Metadata;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/handshake/MippHandshakeHandler;", "", "Companion", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class MippHandshakeHandler {
    public final BudsBluetoothTransport a;
    public final CommonBluetoothDevice b;
    public final BufferedChannel c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\b\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/motorola/budslib/kmp/handshake/MippHandshakeHandler$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "HANDSHAKE_TIMEOUT_MS", "J", "", "OP_START_HANDSHAKE", "B", "OP_TRANSFER_PUBLIC_KEY", "OP_ECDH_FINISHED", "OP_MAC_EXCHANGE", "OP_SESSION_READY", "STATUS_SUCCESS", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public MippHandshakeHandler(AndroidBudsGattTransport androidBudsGattTransport, CommonBluetoothDevice commonBluetoothDevice) {
        androidBudsGattTransport.getClass();
        commonBluetoothDevice.getClass();
        this.a = androidBudsGattTransport;
        this.b = commonBluetoothDevice;
        this.c = ChannelKt.a(8, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0164  */
    /* JADX WARN: Code duplicated, block: B:56:0x016d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x033e, code lost:
    
        if (r1 == r5) goto L116;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 1005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.budslib.kmp.handshake.MippHandshakeHandler.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [byte[], java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r4v3, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007e -> B:24:0x0082). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable b(long r18, kotlin.jvm.functions.Function1 r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            r17 = this;
            r0 = r17
            r1 = r21
            boolean r2 = r1 instanceof com.motorola.budslib.kmp.handshake.MippHandshakeHandler$waitNotification$3
            if (r2 == 0) goto L17
            r2 = r1
            com.motorola.budslib.kmp.handshake.MippHandshakeHandler$waitNotification$3 r2 = (com.motorola.budslib.kmp.handshake.MippHandshakeHandler$waitNotification$3) r2
            int r3 = r2.n
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.n = r3
            goto L1c
        L17:
            com.motorola.budslib.kmp.handshake.MippHandshakeHandler$waitNotification$3 r2 = new com.motorola.budslib.kmp.handshake.MippHandshakeHandler$waitNotification$3
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.l
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r4 = r2.n
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L3a
            if (r4 != r5) goto L34
            long r7 = r2.j
            long r9 = r2.i
            kotlin.jvm.functions.Function1 r4 = r2.k
            kotlin.ResultKt.b(r1)
            r11 = r7
            r7 = r2
            goto L82
        L34:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r0)
            return r6
        L3a:
            kotlin.ResultKt.b(r1)
            kotlinx.datetime.Instant r1 = kotlinx.datetime.Clock.System.a()
            long r7 = r1.a()
            r4 = r20
            r8 = r7
            r7 = r2
            r1 = r18
        L4b:
            kotlinx.datetime.Instant r10 = kotlinx.datetime.Clock.System.a()
            long r10 = r10.a()
            long r10 = r10 - r8
            int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r10 >= 0) goto L97
            kotlinx.datetime.Instant r10 = kotlinx.datetime.Clock.System.a()
            long r10 = r10.a()
            long r10 = r10 - r8
            long r10 = r1 - r10
            r12 = 100
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r14 >= 0) goto L6a
            r10 = r12
        L6a:
            r7.k = r4
            r7.i = r1
            r7.j = r8
            r7.n = r5
            com.motorola.budslib.kmp.handshake.MippHandshakeHandler$waitNotification$2 r12 = new com.motorola.budslib.kmp.handshake.MippHandshakeHandler$waitNotification$2
            r12.<init>(r0, r6)
            java.lang.Object r10 = kotlinx.coroutines.TimeoutKt.c(r10, r12, r7)
            if (r10 != r3) goto L7e
            return r3
        L7e:
            r11 = r8
            r15 = r1
            r1 = r10
            r9 = r15
        L82:
            byte[] r1 = (byte[]) r1
            if (r1 != 0) goto L87
            goto L97
        L87:
            java.lang.Object r2 = r4.i(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L96
            r1 = r9
            r8 = r11
            goto L4b
        L96:
            return r1
        L97:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.budslib.kmp.handshake.MippHandshakeHandler.b(long, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.io.Serializable");
    }
}
