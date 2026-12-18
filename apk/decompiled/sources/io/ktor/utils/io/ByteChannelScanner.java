package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlinx.io.Buffer;
import kotlinx.io.Source;
import kotlinx.io.bytestring.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/ByteChannelScanner;", "", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ByteChannelScanner {
    public final ByteReadChannel a;
    public final ByteString b;
    public final ByteWriteChannel c;
    public final long d;
    public final Source e;
    public final int[] f;
    public final Buffer g;
    public long h;
    public int i;

    public ByteChannelScanner(ByteReadChannel byteReadChannel, ByteString byteString, ByteWriteChannel byteWriteChannel, long j) {
        byteReadChannel.getClass();
        byteString.getClass();
        byteWriteChannel.getClass();
        this.a = byteReadChannel;
        this.b = byteString;
        this.c = byteWriteChannel;
        this.d = j;
        byte[] bArr = byteString.f;
        if (bArr.length <= 0) {
            j.x("Empty match string not permitted for scanning");
            throw null;
        }
        this.e = byteReadChannel.getB();
        int[] iArr = new int[bArr.length];
        int length = bArr.length;
        int i = 0;
        for (int i2 = 1; i2 < length; i2++) {
            while (i > 0 && byteString.a(i2) != byteString.a(i)) {
                i = iArr[i - 1];
            }
            if (byteString.a(i2) == byteString.a(i)) {
                i++;
            }
            iArr[i2] = i;
        }
        this.f = iArr;
        this.g = new Buffer();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008e -> B:19:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1
            if (r0 == 0) goto L13
            r0 = r13
            io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1 r0 = (io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1 r0 = new io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.i
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.k
            kotlin.Unit r3 = kotlin.Unit.a
            r4 = 3
            r5 = 2
            r6 = 1
            kotlinx.io.Source r7 = r12.e
            if (r2 == 0) goto L3c
            if (r2 == r6) goto L38
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L31
            kotlin.ResultKt.b(r13)
            return r3
        L31:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r12)
            r12 = 0
            return r12
        L38:
            kotlin.ResultKt.b(r13)
            goto L52
        L3c:
            kotlin.ResultKt.b(r13)
        L3f:
            boolean r13 = r7.o()
            if (r13 == 0) goto L5a
            r0.k = r6
            io.ktor.utils.io.ByteReadChannel$Companion r13 = io.ktor.utils.io.ByteReadChannel.a
            io.ktor.utils.io.ByteReadChannel r13 = r12.a
            java.lang.Object r13 = r13.e(r6, r0)
            if (r13 != r1) goto L52
            goto Lae
        L52:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Laf
        L5a:
            kotlinx.io.bytestring.ByteString r13 = r12.b
            r2 = 0
            byte r13 = r13.a(r2)
            r8 = 0
            r2 = 6
            long r8 = kotlinx.io.SourcesKt.a(r7, r13, r8, r2)
            r10 = -1
            int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            io.ktor.utils.io.ByteWriteChannel r2 = r12.c
            if (r13 != 0) goto L91
            r7.getClass()
            r13 = r7
            kotlinx.io.Buffer r13 = (kotlinx.io.Buffer) r13
            long r8 = r13.h
            r12.b(r8)
            long r8 = r12.h
            kotlinx.io.Sink r10 = r2.j()
            long r10 = r13.g(r10)
            long r10 = r10 + r8
            r12.h = r10
            r0.k = r5
            java.lang.Object r13 = io.ktor.utils.io.ByteWriteChannelKt.b(r2, r0)
            if (r13 != r1) goto L3f
            goto Lae
        L91:
            r12.b(r8)
            long r5 = r12.h
            kotlinx.io.Sink r13 = r2.j()
            r13.getClass()
            kotlinx.io.Buffer r13 = (kotlinx.io.Buffer) r13
            long r7 = r7.w0(r13, r8)
            long r7 = r7 + r5
            r12.h = r7
            r0.k = r4
            java.lang.Object r12 = io.ktor.utils.io.ByteWriteChannelKt.b(r2, r0)
            if (r12 != r1) goto Laf
        Lae:
            return r1
        Laf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteChannelScanner.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void b(long j) throws IOException {
        long j2 = this.h + j;
        long j3 = this.d;
        if (j2 <= j3) {
            return;
        }
        StringBuilder sbI = wa.i(j3, "Limit of ", " bytes exceeded while searching for \"");
        ByteString byteString = this.b;
        byteString.getClass();
        sbI.append(StringsKt.M(StringsKt.p(byteString.f), "\n", "\\n"));
        sbI.append('\"');
        throw new IOException(sbI.toString());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082 A[ADDED_TO_REGION, EDGE_INSN: B:51:0x0082->B:37:0x0082 BREAK  A[LOOP:0: B:32:0x006e->B:36:0x0078], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003f -> B:27:0x005a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004b -> B:22:0x004e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(kotlin.coroutines.jvm.internal.ContinuationImpl r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteChannelScanner.c(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069 A[PHI: r10 r11
  0x0069: PHI (r10v3 boolean) = (r10v6 boolean), (r10v8 boolean) binds: [B:24:0x0066, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0069: PHI (r11v4 java.lang.Object) = (r11v14 java.lang.Object), (r11v1 java.lang.Object) binds: [B:24:0x0066, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4 A[PHI: r10
  0x00c4: PHI (r10v2 boolean) = (r10v3 boolean), (r10v6 boolean) binds: [B:27:0x006f, B:22:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf A[PHI: r10
  0x00cf: PHI (r10v1 boolean) = (r10v2 boolean), (r10v9 boolean) binds: [B:38:0x00cc, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        if (r2.g(r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d7, code lost:
    
        if (r11 == r1) goto L42;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x0098, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d7 -> B:43:0x00da). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(boolean r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteChannelScanner.d(boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
