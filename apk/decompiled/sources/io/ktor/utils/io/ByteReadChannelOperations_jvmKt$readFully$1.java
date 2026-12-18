package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", l = {136}, m = "readFully", v = 1)
final class ByteReadChannelOperations_jvmKt$readFully$1 extends ContinuationImpl {
    public ByteReadChannel i;
    public ByteBuffer j;
    public /* synthetic */ Object k;
    public int l;

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0038 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0039 -> B:15:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            r5.k = r6
            int r0 = r5.l
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r5.l = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L20
            if (r0 != r3) goto L1a
            java.nio.ByteBuffer r0 = r5.j
            io.ktor.utils.io.ByteReadChannel r2 = r5.i
            kotlin.ResultKt.b(r6)
            goto L3d
        L1a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r5)
            return r2
        L20:
            kotlin.ResultKt.b(r6)
            r6 = r2
        L24:
            boolean r0 = r2.hasRemaining()
            if (r0 == 0) goto L6c
            r5.i = r6
            r5.j = r2
            r5.l = r3
            io.ktor.utils.io.ByteReadChannel$Companion r0 = io.ktor.utils.io.ByteReadChannel.a
            java.lang.Object r0 = r6.e(r3, r5)
            if (r0 != r1) goto L39
            return r1
        L39:
            r4 = r2
            r2 = r6
            r6 = r0
            r0 = r4
        L3d:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L4f
            kotlinx.io.Buffer r6 = r2.getD()
            kotlinx.io.SourcesJvmKt.a(r6, r0)
            r6 = r2
            r2 = r0
            goto L24
        L4f:
            java.io.EOFException r5 = new java.io.EOFException
            int r6 = r0.remaining()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Not enough bytes available: expected "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = " more bytes"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.<init>(r6)
            throw r5
        L6c:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readFully$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
