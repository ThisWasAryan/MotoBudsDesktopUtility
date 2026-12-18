package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.util.NonceKt$nonceGeneratorJob$1", f = "Nonce.kt", l = {108}, m = "invokeSuspend", v = 1)
public final class NonceKt$nonceGeneratorJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Channel j;
    public String[] k;
    public SecureRandom l;
    public SecureRandom m;
    public Random n;
    public byte[] o;
    public byte[] p;
    public long q;
    public long r;
    public int s;
    public int t;
    public int u;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NonceKt$nonceGeneratorJob$1(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NonceKt$nonceGeneratorJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e6 A[Catch: all -> 0x0028, LOOP:0: B:40:0x00e4->B:41:0x00e6, LOOP_END, TryCatch #4 {, blocks: (B:6:0x0023, B:39:0x00dc, B:41:0x00e6, B:42:0x00f0, B:44:0x00ff, B:46:0x0113, B:48:0x0120, B:49:0x0131, B:51:0x013e, B:52:0x014f, B:45:0x0110), top: B:87:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ff A[Catch: all -> 0x0028, TryCatch #4 {, blocks: (B:6:0x0023, B:39:0x00dc, B:41:0x00e6, B:42:0x00f0, B:44:0x00ff, B:46:0x0113, B:48:0x0120, B:49:0x0131, B:51:0x013e, B:52:0x014f, B:45:0x0110), top: B:87:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0110 A[Catch: all -> 0x0028, TryCatch #4 {, blocks: (B:6:0x0023, B:39:0x00dc, B:41:0x00e6, B:42:0x00f0, B:44:0x00ff, B:46:0x0113, B:48:0x0120, B:49:0x0131, B:51:0x013e, B:52:0x014f, B:45:0x0110), top: B:87:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0120 A[Catch: all -> 0x0028, LOOP:1: B:47:0x011e->B:48:0x0120, LOOP_END, TryCatch #4 {, blocks: (B:6:0x0023, B:39:0x00dc, B:41:0x00e6, B:42:0x00f0, B:44:0x00ff, B:46:0x0113, B:48:0x0120, B:49:0x0131, B:51:0x013e, B:52:0x014f, B:45:0x0110), top: B:87:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x013e A[Catch: all -> 0x0028, LOOP:2: B:50:0x013c->B:51:0x013e, LOOP_END, TryCatch #4 {, blocks: (B:6:0x0023, B:39:0x00dc, B:41:0x00e6, B:42:0x00f0, B:44:0x00ff, B:46:0x0113, B:48:0x0120, B:49:0x0131, B:51:0x013e, B:52:0x014f, B:45:0x0110), top: B:87:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0169 A[Catch: all -> 0x01b1, TryCatch #1 {all -> 0x01b1, blocks: (B:55:0x0161, B:58:0x0169, B:60:0x016f), top: B:81:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0191 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0192  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:81:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0152 -> B:54:0x015f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0192 -> B:64:0x01a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01b4 -> B:65:0x01ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.NonceKt$nonceGeneratorJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
