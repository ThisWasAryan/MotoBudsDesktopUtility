package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.wa;
import defpackage.x3;
import io.ktor.utils.io.core.ByteReadPacketKt;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.io.Utf8Kt;
import kotlinx.io.bytestring.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ByteReadChannelOperationsKt {
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object A(StringBuilder sb, int i, ContinuationImpl continuationImpl) throws EOFException {
        ByteReadChannelOperationsKt$readUTF8LineTo$2 byteReadChannelOperationsKt$readUTF8LineTo$2;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readUTF8LineTo$2) {
            byteReadChannelOperationsKt$readUTF8LineTo$2 = (ByteReadChannelOperationsKt$readUTF8LineTo$2) continuationImpl;
            int i2 = byteReadChannelOperationsKt$readUTF8LineTo$2.j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readUTF8LineTo$2.j = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readUTF8LineTo$2 = new ByteReadChannelOperationsKt$readUTF8LineTo$2(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readUTF8LineTo$2 = new ByteReadChannelOperationsKt$readUTF8LineTo$2(continuationImpl);
        }
        ByteReadChannelOperationsKt$readUTF8LineTo$2 byteReadChannelOperationsKt$readUTF8LineTo$3 = byteReadChannelOperationsKt$readUTF8LineTo$2;
        Object objT = byteReadChannelOperationsKt$readUTF8LineTo$3.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = byteReadChannelOperationsKt$readUTF8LineTo$3.j;
        try {
            if (i3 == 0) {
                ResultKt.b(objT);
                List list = LineEndingMode.b;
                LineEnding lineEnding = (i | 1) == i ? LineEnding.g : LineEnding.f;
                byteReadChannelOperationsKt$readUTF8LineTo$3.j = 1;
                objT = t(null, sb, 0L, lineEnding, byteReadChannelOperationsKt$readUTF8LineTo$3);
                if (objT == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(objT);
            }
            return Boolean.valueOf(((Number) objT).longValue() >= 0);
        } catch (EOFException e) {
            String message = e.getMessage();
            if (message == null || !StringsKt.S(message, "Unexpected end of stream after reading", false)) {
                throw e;
            }
            return Boolean.TRUE;
        }
    }

    public static final ReaderJob B(CoroutineContext coroutineContext, Function2 function2) {
        coroutineContext.getClass();
        ByteChannel byteChannel = new ByteChannel(false);
        Job jobC = BuildersKt.c(GlobalScope.f, coroutineContext, null, new ByteReadChannelOperationsKt$reader$job$1(function2, byteChannel, null), 2);
        ((JobSupport) jobC).L0(new x3(byteChannel, 0));
        return new ReaderJob(new CloseHookByteWriteChannel(byteChannel, new ByteReadChannelOperationsKt$reader$1(jobC, null)), jobC);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (d(r6, r7, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object C(io.ktor.utils.io.ByteReadChannel r6, kotlinx.io.bytestring.ByteString r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1 r0 = (io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.l
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            kotlin.ResultKt.b(r8)
            goto L63
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r3
        L31:
            kotlinx.io.bytestring.ByteString r7 = r0.j
            io.ktor.utils.io.ByteReadChannel r6 = r0.i
            kotlin.ResultKt.b(r8)
            goto L4c
        L39:
            kotlin.ResultKt.b(r8)
            byte[] r8 = r7.f
            int r8 = r8.length
            r0.i = r6
            r0.j = r7
            r0.l = r5
            java.lang.Comparable r8 = k(r6, r8, r0)
            if (r8 != r1) goto L4c
            goto L62
        L4c:
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r7)
            if (r8 == 0) goto L66
            byte[] r7 = r7.f
            int r7 = r7.length
            long r7 = (long) r7
            r0.i = r3
            r0.j = r3
            r0.l = r4
            java.lang.Object r6 = d(r6, r7, r0)
            if (r6 != r1) goto L63
        L62:
            return r1
        L63:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L66:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.C(io.ktor.utils.io.ByteReadChannel, kotlinx.io.bytestring.ByteString, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v2, types: [byte[], java.io.Serializable] */
    public static final Serializable D(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$toByteArray$1 byteReadChannelOperationsKt$toByteArray$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$toByteArray$1) {
            byteReadChannelOperationsKt$toByteArray$1 = (ByteReadChannelOperationsKt$toByteArray$1) continuationImpl;
            int i = byteReadChannelOperationsKt$toByteArray$1.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$toByteArray$1.j = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$toByteArray$1 = new ByteReadChannelOperationsKt$toByteArray$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$toByteArray$1 = new ByteReadChannelOperationsKt$toByteArray$1(continuationImpl);
        }
        Object objM = byteReadChannelOperationsKt$toByteArray$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$toByteArray$1.j;
        if (i2 == 0) {
            ResultKt.b(objM);
            byteReadChannelOperationsKt$toByteArray$1.j = 1;
            objM = m(byteReadChannel, byteReadChannelOperationsKt$toByteArray$1);
            if (objM == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objM);
        }
        Buffer buffer = (Buffer) objM;
        return SourcesKt.c(buffer, (int) buffer.h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ByteReadChannel byteReadChannel, int i, ContinuationImpl continuationImpl) throws EOFException {
        ByteReadChannelOperationsKt$awaitUntilReadable$1 byteReadChannelOperationsKt$awaitUntilReadable$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$awaitUntilReadable$1) {
            byteReadChannelOperationsKt$awaitUntilReadable$1 = (ByteReadChannelOperationsKt$awaitUntilReadable$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$awaitUntilReadable$1.j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$awaitUntilReadable$1.j = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$awaitUntilReadable$1 = new ByteReadChannelOperationsKt$awaitUntilReadable$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$awaitUntilReadable$1 = new ByteReadChannelOperationsKt$awaitUntilReadable$1(continuationImpl);
        }
        Object objE = byteReadChannelOperationsKt$awaitUntilReadable$1.i;
        Object obj = CoroutineSingletons.f;
        int i3 = byteReadChannelOperationsKt$awaitUntilReadable$1.j;
        if (i3 == 0) {
            ResultKt.b(objE);
            byteReadChannelOperationsKt$awaitUntilReadable$1.j = 1;
            objE = byteReadChannel.e(i, byteReadChannelOperationsKt$awaitUntilReadable$1);
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objE);
        }
        if (((Boolean) objE).booleanValue()) {
            return Unit.a;
        }
        throw new EOFException("Not enough data available");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r1.e(r7, r13) == r2) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
    
        if (r0 == r2) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v5, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00cb -> B:20:0x0050). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(io.ktor.utils.io.ByteReadChannel r17, io.ktor.utils.io.ByteWriteChannel r18, long r19, kotlin.coroutines.jvm.internal.ContinuationImpl r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.b(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006f A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:27:0x0069, B:29:0x006f), top: B:52:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:
    
        if (r11.e(1, r1) == r2) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v5, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x009d -> B:20:0x004c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(io.ktor.utils.io.ByteReadChannel r16, io.ktor.utils.io.SinkByteWriteChannel r17, kotlin.coroutines.jvm.internal.ContinuationImpl r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.c(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.SinkByteWriteChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0048 -> B:26:0x005f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    public static final Object d(ByteReadChannel byteReadChannel, long j, ContinuationImpl continuationImpl) throws EOFException {
        ByteReadChannelOperationsKt$discard$1 byteReadChannelOperationsKt$discard$1;
        long j2;
        ByteReadChannel byteReadChannel2;
        long j3;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$discard$1) {
            byteReadChannelOperationsKt$discard$1 = (ByteReadChannelOperationsKt$discard$1) continuationImpl;
            int i = byteReadChannelOperationsKt$discard$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$discard$1.m = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$discard$1 = new ByteReadChannelOperationsKt$discard$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$discard$1 = new ByteReadChannelOperationsKt$discard$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$discard$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$discard$1.m;
        if (i2 == 0) {
            ResultKt.b(obj);
            j2 = j;
            if (j > 0 || byteReadChannel.f()) {
                return new Long(j2 - j);
            }
            if (g(byteReadChannel) == 0) {
                byteReadChannelOperationsKt$discard$1.i = byteReadChannel;
                byteReadChannelOperationsKt$discard$1.j = j2;
                byteReadChannelOperationsKt$discard$1.k = j;
                byteReadChannelOperationsKt$discard$1.m = 1;
                if (byteReadChannel.e(1, byteReadChannelOperationsKt$discard$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                byteReadChannel2 = byteReadChannel;
                j3 = j;
            }
            long jMin = Math.min(j, ByteReadPacketKt.b(byteReadChannel.getD()));
            ByteReadPacketKt.a(byteReadChannel.getD(), jMin);
            j -= jMin;
            if (j > 0) {
            }
            return new Long(j2 - j);
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j3 = byteReadChannelOperationsKt$discard$1.k;
        j2 = byteReadChannelOperationsKt$discard$1.j;
        byteReadChannel2 = byteReadChannelOperationsKt$discard$1.i;
        ResultKt.b(obj);
        long j4 = j3;
        byteReadChannel = byteReadChannel2;
        j = j4;
        long jMin2 = Math.min(j, ByteReadPacketKt.b(byteReadChannel.getD()));
        ByteReadPacketKt.a(byteReadChannel.getD(), jMin2);
        j -= jMin2;
        if (j > 0) {
        }
        return new Long(j2 - j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(ByteReadChannel byteReadChannel, long j, ContinuationImpl continuationImpl) throws EOFException {
        ByteReadChannelOperationsKt$discardExact$1 byteReadChannelOperationsKt$discardExact$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$discardExact$1) {
            byteReadChannelOperationsKt$discardExact$1 = (ByteReadChannelOperationsKt$discardExact$1) continuationImpl;
            int i = byteReadChannelOperationsKt$discardExact$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$discardExact$1.k = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$discardExact$1 = new ByteReadChannelOperationsKt$discardExact$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$discardExact$1 = new ByteReadChannelOperationsKt$discardExact$1(continuationImpl);
        }
        Object objD = byteReadChannelOperationsKt$discardExact$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$discardExact$1.k;
        if (i2 == 0) {
            ResultKt.b(objD);
            byteReadChannelOperationsKt$discardExact$1.i = j;
            byteReadChannelOperationsKt$discardExact$1.k = 1;
            objD = d(byteReadChannel, j, byteReadChannelOperationsKt$discardExact$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = byteReadChannelOperationsKt$discardExact$1.i;
            ResultKt.b(objD);
        }
        if (((Number) objD).longValue() >= j) {
            return Unit.a;
        }
        throw new EOFException(wa.f(j, "Unable to discard ", " bytes"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$exhausted$1 byteReadChannelOperationsKt$exhausted$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$exhausted$1) {
            byteReadChannelOperationsKt$exhausted$1 = (ByteReadChannelOperationsKt$exhausted$1) continuationImpl;
            int i = byteReadChannelOperationsKt$exhausted$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$exhausted$1.k = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$exhausted$1 = new ByteReadChannelOperationsKt$exhausted$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$exhausted$1 = new ByteReadChannelOperationsKt$exhausted$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$exhausted$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$exhausted$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (byteReadChannel.getD().o()) {
                byteReadChannelOperationsKt$exhausted$1.i = byteReadChannel;
                byteReadChannelOperationsKt$exhausted$1.k = 1;
                if (byteReadChannel.e(1, byteReadChannelOperationsKt$exhausted$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = byteReadChannelOperationsKt$exhausted$1.i;
            ResultKt.b(obj);
        }
        return Boolean.valueOf(byteReadChannel.getD().o());
    }

    public static final int g(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        Buffer b = byteReadChannel.getD();
        b.getClass();
        return (int) b.h;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:105:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:107:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:112:0x031e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0323  */
    /* JADX WARN: Code duplicated, block: B:115:0x0333  */
    /* JADX WARN: Code duplicated, block: B:118:0x0345  */
    /* JADX WARN: Code duplicated, block: B:120:0x0352  */
    /* JADX WARN: Code duplicated, block: B:122:0x0356  */
    /* JADX WARN: Code duplicated, block: B:127:0x0377  */
    /* JADX WARN: Code duplicated, block: B:131:0x038b  */
    /* JADX WARN: Code duplicated, block: B:133:0x0393  */
    /* JADX WARN: Code duplicated, block: B:135:0x0399  */
    /* JADX WARN: Code duplicated, block: B:137:0x039f  */
    /* JADX WARN: Code duplicated, block: B:139:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0131  */
    /* JADX WARN: Code duplicated, block: B:73:0x0231  */
    /* JADX WARN: Code duplicated, block: B:75:0x0239  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:96:0x02d3  */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02b3, code lost:
    
        r10 = r3;
        r3 = r2;
        r2 = r10;
        r13 = r4;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:139:0x03a9, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x02a0 -> B:20:0x0084). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(io.ktor.utils.io.ByteReadChannel r31, java.lang.Appendable r32, long r33, boolean r35, boolean r36, kotlin.coroutines.jvm.internal.ContinuationImpl r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.h(io.ktor.utils.io.ByteReadChannel, java.lang.Appendable, long, boolean, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[PHI: r10 r12
  0x0057: PHI (r10v4 kotlinx.io.Source) = (r10v0 kotlinx.io.Source), (r10v6 kotlinx.io.Source) binds: [B:15:0x003f, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x0057: PHI (r12v2 boolean) = (r12v0 boolean), (r12v3 boolean) binds: [B:15:0x003f, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(Source source, ByteReadChannel byteReadChannel, boolean z, ContinuationImpl continuationImpl) throws EOFException {
        ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1 byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1) {
            byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1 = (ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1) continuationImpl;
            int i = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.l = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1 = new ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1 = new ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1(continuationImpl);
        }
        Object objE = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.k;
        Object obj = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.l;
        if (i2 == 0) {
            ResultKt.b(objE);
            if (ByteReadPacketKt.b(source) < 2) {
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.i = source;
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.j = z;
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.l = 1;
                objE = byteReadChannel.e(2, byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1);
                if (objE == obj) {
                    return obj;
                }
            } else if (source.getH().a(1L) == 10) {
                ByteReadPacketKt.a(source, 2L);
                return Boolean.TRUE;
            }
            if (z) {
                return Boolean.FALSE;
            }
            ByteReadPacketKt.a(source, 1L);
            return Boolean.TRUE;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.j;
        source = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.i;
        ResultKt.b(objE);
        if (((Boolean) objE).booleanValue()) {
            if (source.getH().a(1L) == 10) {
                ByteReadPacketKt.a(source, 2L);
                return Boolean.TRUE;
            }
        }
        if (z) {
            return Boolean.FALSE;
        }
        ByteReadPacketKt.a(source, 1L);
        return Boolean.TRUE;
    }

    public static final void j(Source source, Appendable appendable, Ref.LongRef longRef, long j) throws IOException {
        if (j > 0) {
            source.getClass();
            source.z(j);
            String strA = Utf8Kt.a(source.getH(), j);
            appendable.append(strA);
            longRef.f += (long) strA.length();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Comparable k(ByteReadChannel byteReadChannel, int i, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$peek$1 byteReadChannelOperationsKt$peek$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$peek$1) {
            byteReadChannelOperationsKt$peek$1 = (ByteReadChannelOperationsKt$peek$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$peek$1.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$peek$1.l = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$peek$1 = new ByteReadChannelOperationsKt$peek$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$peek$1 = new ByteReadChannelOperationsKt$peek$1(continuationImpl);
        }
        Object objE = byteReadChannelOperationsKt$peek$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = byteReadChannelOperationsKt$peek$1.l;
        if (i3 == 0) {
            ResultKt.b(objE);
            if (!byteReadChannel.f()) {
                byteReadChannelOperationsKt$peek$1.i = byteReadChannel;
                byteReadChannelOperationsKt$peek$1.j = i;
                byteReadChannelOperationsKt$peek$1.l = 1;
                objE = byteReadChannel.e(i, byteReadChannelOperationsKt$peek$1);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return null;
        }
        if (i3 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = byteReadChannelOperationsKt$peek$1.j;
        byteReadChannel = byteReadChannelOperationsKt$peek$1.i;
        ResultKt.b(objE);
        if (((Boolean) objE).booleanValue()) {
            return new ByteString(SourcesKt.c(byteReadChannel.getD().peek(), i));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(ByteReadChannel byteReadChannel, byte[] bArr, int i, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readAvailable$1 byteReadChannelOperationsKt$readAvailable$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readAvailable$1) {
            byteReadChannelOperationsKt$readAvailable$1 = (ByteReadChannelOperationsKt$readAvailable$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$readAvailable$1.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readAvailable$1.m = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readAvailable$1 = new ByteReadChannelOperationsKt$readAvailable$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readAvailable$1 = new ByteReadChannelOperationsKt$readAvailable$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readAvailable$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = byteReadChannelOperationsKt$readAvailable$1.m;
        if (i3 == 0) {
            ResultKt.b(obj);
            if (byteReadChannel.f()) {
                return new Integer(-1);
            }
            if (byteReadChannel.getD().o()) {
                byteReadChannelOperationsKt$readAvailable$1.i = byteReadChannel;
                byteReadChannelOperationsKt$readAvailable$1.j = bArr;
                byteReadChannelOperationsKt$readAvailable$1.k = i;
                byteReadChannelOperationsKt$readAvailable$1.m = 1;
                if (byteReadChannel.e(1, byteReadChannelOperationsKt$readAvailable$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = byteReadChannelOperationsKt$readAvailable$1.k;
            bArr = byteReadChannelOperationsKt$readAvailable$1.j;
            byteReadChannel = byteReadChannelOperationsKt$readAvailable$1.i;
            ResultKt.b(obj);
        }
        if (byteReadChannel.f()) {
            return new Integer(-1);
        }
        Buffer b = byteReadChannel.getD();
        b.getClass();
        bArr.getClass();
        int iE0 = b.e0(bArr, 0, i);
        return new Integer(iE0 != -1 ? iE0 : 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readBuffer$1 byteReadChannelOperationsKt$readBuffer$1;
        Buffer buffer;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readBuffer$1) {
            byteReadChannelOperationsKt$readBuffer$1 = (ByteReadChannelOperationsKt$readBuffer$1) continuationImpl;
            int i = byteReadChannelOperationsKt$readBuffer$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readBuffer$1.l = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readBuffer$1 = new ByteReadChannelOperationsKt$readBuffer$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readBuffer$1 = new ByteReadChannelOperationsKt$readBuffer$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readBuffer$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$readBuffer$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            buffer = new Buffer();
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Buffer buffer2 = byteReadChannelOperationsKt$readBuffer$1.j;
            ByteReadChannel byteReadChannel2 = byteReadChannelOperationsKt$readBuffer$1.i;
            ResultKt.b(obj);
            buffer = buffer2;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.f()) {
            buffer.J0(byteReadChannel.getD());
            byteReadChannelOperationsKt$readBuffer$1.i = byteReadChannel;
            byteReadChannelOperationsKt$readBuffer$1.j = buffer;
            byteReadChannelOperationsKt$readBuffer$1.l = 1;
            if (byteReadChannel.e(1, byteReadChannelOperationsKt$readBuffer$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        Throwable thC = byteReadChannel.c();
        if (thC == null) {
            return buffer;
        }
        throw thC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object n(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) throws EOFException {
        ByteReadChannelOperationsKt$readByte$1 byteReadChannelOperationsKt$readByte$1;
        Source b;
        Source source;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readByte$1) {
            byteReadChannelOperationsKt$readByte$1 = (ByteReadChannelOperationsKt$readByte$1) continuationImpl;
            int i = byteReadChannelOperationsKt$readByte$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readByte$1.k = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readByte$1 = new ByteReadChannelOperationsKt$readByte$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readByte$1 = new ByteReadChannelOperationsKt$readByte$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readByte$1.j;
        Object obj2 = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$readByte$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            b = byteReadChannel.getD();
            if (b.o()) {
                byteReadChannelOperationsKt$readByte$1.i = b;
                byteReadChannelOperationsKt$readByte$1.k = 1;
                Object objE = byteReadChannel.e(1, byteReadChannelOperationsKt$readByte$1);
                if (objE == obj2) {
                    return obj2;
                }
                obj = objE;
                source = b;
            }
            return Byte.valueOf(b.readByte());
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        source = byteReadChannelOperationsKt$readByte$1.i;
        ResultKt.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            throw new EOFException("Not enough data available");
        }
        b = source;
        return Byte.valueOf(b.readByte());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005a -> B:30:0x0071). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x006d -> B:29:0x006f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object o(io.ktor.utils.io.ByteReadChannel r8, byte[] r9, int r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            boolean r0 = r11 instanceof io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1 r0 = (io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.m
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.n
            java.lang.String r3 = "Channel is already closed"
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L31
            int r8 = r0.l
            int r9 = r0.k
            byte[] r10 = r0.j
            io.ktor.utils.io.ByteReadChannel r2 = r0.i
            kotlin.ResultKt.b(r11)
            goto L6f
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            r8 = 0
            return r8
        L38:
            kotlin.ResultKt.b(r11)
            if (r10 <= 0) goto L4a
            boolean r11 = r8.f()
            if (r11 != 0) goto L44
            goto L4a
        L44:
            java.io.EOFException r8 = new java.io.EOFException
            r8.<init>(r3)
            throw r8
        L4a:
            r11 = 0
            r7 = r9
            r9 = r8
            r8 = r11
            r11 = r10
            r10 = r7
        L50:
            if (r8 >= r11) goto L96
            kotlinx.io.Buffer r2 = r9.getD()
            boolean r2 = r2.o()
            if (r2 == 0) goto L71
            r0.i = r9
            r0.j = r10
            r0.k = r11
            r0.l = r8
            r0.n = r4
            java.lang.Object r2 = r9.e(r4, r0)
            if (r2 != r1) goto L6d
            return r1
        L6d:
            r2 = r9
            r9 = r11
        L6f:
            r11 = r9
            r9 = r2
        L71:
            boolean r2 = r9.f()
            if (r2 != 0) goto L90
            int r2 = r11 - r8
            kotlinx.io.Buffer r5 = r9.getD()
            long r5 = io.ktor.utils.io.core.ByteReadPacketKt.b(r5)
            int r5 = (int) r5
            int r2 = java.lang.Math.min(r2, r5)
            kotlinx.io.Buffer r5 = r9.getD()
            int r2 = r2 + r8
            kotlinx.io.SourcesKt.e(r5, r10, r8, r2)
            r8 = r2
            goto L50
        L90:
            java.io.EOFException r8 = new java.io.EOFException
            r8.<init>(r3)
            throw r8
        L96:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.o(io.ktor.utils.io.ByteReadChannel, byte[], int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object p(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readInt$1 byteReadChannelOperationsKt$readInt$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readInt$1) {
            byteReadChannelOperationsKt$readInt$1 = (ByteReadChannelOperationsKt$readInt$1) continuationImpl;
            int i = byteReadChannelOperationsKt$readInt$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readInt$1.k = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readInt$1 = new ByteReadChannelOperationsKt$readInt$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readInt$1 = new ByteReadChannelOperationsKt$readInt$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readInt$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$readInt$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            byteReadChannelOperationsKt$readInt$1.i = byteReadChannel;
            byteReadChannelOperationsKt$readInt$1.k = 1;
            if (a(byteReadChannel, 4, byteReadChannelOperationsKt$readInt$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = byteReadChannelOperationsKt$readInt$1.i;
            ResultKt.b(obj);
        }
        return new Integer(byteReadChannel.getD().readInt());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object q(ByteReadChannel byteReadChannel, LineEnding lineEnding, ContinuationImpl continuationImpl) throws IOException {
        ByteReadChannelOperationsKt$readLine$1 byteReadChannelOperationsKt$readLine$1;
        StringBuilder sb;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readLine$1) {
            byteReadChannelOperationsKt$readLine$1 = (ByteReadChannelOperationsKt$readLine$1) continuationImpl;
            int i = byteReadChannelOperationsKt$readLine$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readLine$1.k = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readLine$1 = new ByteReadChannelOperationsKt$readLine$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readLine$1 = new ByteReadChannelOperationsKt$readLine$1(continuationImpl);
        }
        ByteReadChannelOperationsKt$readLine$1 byteReadChannelOperationsKt$readLine$2 = byteReadChannelOperationsKt$readLine$1;
        Object objH = byteReadChannelOperationsKt$readLine$2.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$readLine$2.k;
        if (i2 == 0) {
            ResultKt.b(objH);
            StringBuilder sb2 = new StringBuilder();
            byteReadChannelOperationsKt$readLine$2.i = sb2;
            byteReadChannelOperationsKt$readLine$2.k = 1;
            objH = h(byteReadChannel, sb2, Long.MAX_VALUE, lineEnding == LineEnding.g, false, byteReadChannelOperationsKt$readLine$2);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
            sb = sb2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sb = byteReadChannelOperationsKt$readLine$2.i;
            ResultKt.b(objH);
        }
        if (((Number) objH).longValue() >= 0) {
            return sb.toString();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object r(ByteReadChannel byteReadChannel, long j, LineEnding lineEnding, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readLineStrict$1 byteReadChannelOperationsKt$readLineStrict$1;
        StringBuilder sb;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readLineStrict$1) {
            byteReadChannelOperationsKt$readLineStrict$1 = (ByteReadChannelOperationsKt$readLineStrict$1) continuationImpl;
            int i = byteReadChannelOperationsKt$readLineStrict$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readLineStrict$1.k = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readLineStrict$1 = new ByteReadChannelOperationsKt$readLineStrict$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readLineStrict$1 = new ByteReadChannelOperationsKt$readLineStrict$1(continuationImpl);
        }
        ByteReadChannelOperationsKt$readLineStrict$1 byteReadChannelOperationsKt$readLineStrict$2 = byteReadChannelOperationsKt$readLineStrict$1;
        Object objT = byteReadChannelOperationsKt$readLineStrict$2.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$readLineStrict$2.k;
        if (i2 == 0) {
            ResultKt.b(objT);
            StringBuilder sb2 = new StringBuilder();
            byteReadChannelOperationsKt$readLineStrict$2.i = sb2;
            byteReadChannelOperationsKt$readLineStrict$2.k = 1;
            objT = t(byteReadChannel, sb2, j, lineEnding, byteReadChannelOperationsKt$readLineStrict$2);
            if (objT == coroutineSingletons) {
                return coroutineSingletons;
            }
            sb = sb2;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sb = byteReadChannelOperationsKt$readLineStrict$2.i;
            ResultKt.b(objT);
        }
        if (((Number) objT).longValue() >= 0) {
            return sb.toString();
        }
        return null;
    }

    public static final Object t(ByteReadChannel byteReadChannel, Appendable appendable, long j, LineEnding lineEnding, ContinuationImpl continuationImpl) {
        if (j >= 0) {
            return h(byteReadChannel, appendable, j, lineEnding == LineEnding.g, true, continuationImpl);
        }
        j.v(wa.f(j, "Limit (", ") should be non-negative"));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object v(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readLong$1 byteReadChannelOperationsKt$readLong$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readLong$1) {
            byteReadChannelOperationsKt$readLong$1 = (ByteReadChannelOperationsKt$readLong$1) continuationImpl;
            int i = byteReadChannelOperationsKt$readLong$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readLong$1.k = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readLong$1 = new ByteReadChannelOperationsKt$readLong$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readLong$1 = new ByteReadChannelOperationsKt$readLong$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readLong$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$readLong$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            byteReadChannelOperationsKt$readLong$1.i = byteReadChannel;
            byteReadChannelOperationsKt$readLong$1.k = 1;
            if (a(byteReadChannel, 8, byteReadChannelOperationsKt$readLong$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = byteReadChannelOperationsKt$readLong$1.i;
            ResultKt.b(obj);
        }
        return new Long(byteReadChannel.getD().readLong());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[PHI: r11 r12 r13
  0x0063: PHI (r11v5 io.ktor.utils.io.ByteReadChannel) = (r11v3 io.ktor.utils.io.ByteReadChannel), (r11v7 io.ktor.utils.io.ByteReadChannel) binds: [B:18:0x004e, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0063: PHI (r12v6 kotlinx.io.Buffer) = (r12v5 kotlinx.io.Buffer), (r12v7 kotlinx.io.Buffer) binds: [B:18:0x004e, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0063: PHI (r13v7 int) = (r13v6 int), (r13v8 int) binds: [B:18:0x004e, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004e -> B:24:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005f -> B:23:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object w(io.ktor.utils.io.ByteReadChannel r11, int r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            boolean r0 = r13 instanceof io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1
            if (r0 == 0) goto L13
            r0 = r13
            io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1 r0 = (io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.l
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            int r11 = r0.k
            kotlinx.io.Buffer r12 = r0.j
            io.ktor.utils.io.ByteReadChannel r2 = r0.i
            kotlin.ResultKt.b(r13)
            goto L61
        L2d:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r11)
            r11 = 0
            return r11
        L34:
            kotlin.ResultKt.b(r13)
            kotlinx.io.Buffer r13 = new kotlinx.io.Buffer
            r13.<init>()
            r10 = r13
            r13 = r12
            r12 = r10
        L3f:
            long r4 = r12.h
            long r6 = (long) r13
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L93
            kotlinx.io.Buffer r2 = r11.getD()
            boolean r2 = r2.o()
            if (r2 == 0) goto L63
            r0.i = r11
            r0.j = r12
            r0.k = r13
            r0.m = r3
            java.lang.Object r2 = r11.e(r3, r0)
            if (r2 != r1) goto L5f
            return r1
        L5f:
            r2 = r11
            r11 = r13
        L61:
            r13 = r11
            r11 = r2
        L63:
            boolean r2 = r11.f()
            if (r2 != 0) goto L93
            kotlinx.io.Buffer r2 = r11.getD()
            long r4 = io.ktor.utils.io.core.ByteReadPacketKt.b(r2)
            long r6 = (long) r13
            long r8 = r12.h
            long r8 = r6 - r8
            int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r2 <= 0) goto L85
            kotlinx.io.Buffer r2 = r11.getD()
            long r4 = r12.h
            long r6 = r6 - r4
            r2.c(r12, r6)
            goto L3f
        L85:
            kotlinx.io.Buffer r2 = r11.getD()
            long r4 = r2.g(r12)
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r4)
            goto L3f
        L93:
            long r0 = r12.h
            long r2 = (long) r13
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 < 0) goto L9b
            return r12
        L9b:
            java.io.EOFException r11 = new java.io.EOFException
            java.lang.String r0 = "Not enough data available, required "
            java.lang.String r1 = " bytes but only "
            java.lang.StringBuilder r13 = defpackage.e3.p(r0, r13, r1)
            long r0 = r12.h
            java.lang.String r12 = " available"
            java.lang.String r12 = defpackage.l.i(r0, r12, r13)
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.w(io.ktor.utils.io.ByteReadChannel, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object x(ByteReadChannel byteReadChannel, long j, ContinuationImpl continuationImpl) throws EOFException {
        ByteReadChannelOperationsKt$readRemaining$2 byteReadChannelOperationsKt$readRemaining$2;
        Sink buffer;
        long j2;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readRemaining$2) {
            byteReadChannelOperationsKt$readRemaining$2 = (ByteReadChannelOperationsKt$readRemaining$2) continuationImpl;
            int i = byteReadChannelOperationsKt$readRemaining$2.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readRemaining$2.n = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readRemaining$2 = new ByteReadChannelOperationsKt$readRemaining$2(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readRemaining$2 = new ByteReadChannelOperationsKt$readRemaining$2(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readRemaining$2.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$readRemaining$2.n;
        if (i2 == 0) {
            ResultKt.b(obj);
            buffer = new Buffer();
            j2 = j;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = byteReadChannelOperationsKt$readRemaining$2.l;
            j2 = byteReadChannelOperationsKt$readRemaining$2.k;
            Sink sink = byteReadChannelOperationsKt$readRemaining$2.j;
            ByteReadChannel byteReadChannel2 = byteReadChannelOperationsKt$readRemaining$2.i;
            ResultKt.b(obj);
            buffer = sink;
            j = j3;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.f()) {
            long jB = 0;
            if (j <= 0) {
                break;
            }
            if (j >= ByteReadPacketKt.b(byteReadChannel.getD())) {
                jB = j - ByteReadPacketKt.b(byteReadChannel.getD());
                new Long(byteReadChannel.getD().g(buffer));
            } else {
                byteReadChannel.getD().c(buffer, j);
            }
            byteReadChannelOperationsKt$readRemaining$2.i = byteReadChannel;
            byteReadChannelOperationsKt$readRemaining$2.j = buffer;
            byteReadChannelOperationsKt$readRemaining$2.k = j2;
            byteReadChannelOperationsKt$readRemaining$2.l = jB;
            byteReadChannelOperationsKt$readRemaining$2.n = 1;
            if (byteReadChannel.e(1, byteReadChannelOperationsKt$readRemaining$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            j = jB;
        }
        return buffer.getH();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object y(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readRemaining$1 byteReadChannelOperationsKt$readRemaining$1;
        Sink buffer;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readRemaining$1) {
            byteReadChannelOperationsKt$readRemaining$1 = (ByteReadChannelOperationsKt$readRemaining$1) continuationImpl;
            int i = byteReadChannelOperationsKt$readRemaining$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readRemaining$1.l = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readRemaining$1 = new ByteReadChannelOperationsKt$readRemaining$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readRemaining$1 = new ByteReadChannelOperationsKt$readRemaining$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readRemaining$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$readRemaining$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            buffer = new Buffer();
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Sink sink = byteReadChannelOperationsKt$readRemaining$1.j;
            ByteReadChannel byteReadChannel2 = byteReadChannelOperationsKt$readRemaining$1.i;
            ResultKt.b(obj);
            buffer = sink;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.f()) {
            buffer.J0(byteReadChannel.getD());
            byteReadChannelOperationsKt$readRemaining$1.i = byteReadChannel;
            byteReadChannelOperationsKt$readRemaining$1.j = buffer;
            byteReadChannelOperationsKt$readRemaining$1.l = 1;
            if (byteReadChannel.e(1, byteReadChannelOperationsKt$readRemaining$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        Throwable thC = byteReadChannel.c();
        if (thC == null) {
            return buffer.getH();
        }
        throw thC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object z(ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$readShort$1 byteReadChannelOperationsKt$readShort$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readShort$1) {
            byteReadChannelOperationsKt$readShort$1 = (ByteReadChannelOperationsKt$readShort$1) continuationImpl;
            int i = byteReadChannelOperationsKt$readShort$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readShort$1.k = i - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readShort$1 = new ByteReadChannelOperationsKt$readShort$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readShort$1 = new ByteReadChannelOperationsKt$readShort$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readShort$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = byteReadChannelOperationsKt$readShort$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            byteReadChannelOperationsKt$readShort$1.i = byteReadChannel;
            byteReadChannelOperationsKt$readShort$1.k = 1;
            if (a(byteReadChannel, 2, byteReadChannelOperationsKt$readShort$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = byteReadChannelOperationsKt$readShort$1.i;
            ResultKt.b(obj);
        }
        return new Short(byteReadChannel.getD().readShort());
    }
}
