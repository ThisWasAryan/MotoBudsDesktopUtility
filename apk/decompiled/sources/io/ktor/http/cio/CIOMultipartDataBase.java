package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import io.ktor.http.ContentType;
import io.ktor.http.cio.internals.UnsupportedMediaTypeExceptionCIO;
import io.ktor.http.content.MultiPartData;
import io.ktor.http.content.PartData;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.InternalAPI;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.io.bytestring.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/cio/CIOMultipartDataBase;", "Lio/ktor/http/content/MultiPartData;", "Lkotlinx/coroutines/CoroutineScope;", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CIOMultipartDataBase implements MultiPartData, CoroutineScope {
    public final CoroutineContext f;
    public PartData g;
    public final ReceiveChannel h;

    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    public CIOMultipartDataBase(CoroutineContext coroutineContext, ByteReadChannel byteReadChannel, String str, Long l) throws IOException {
        char c;
        coroutineContext.getClass();
        byteReadChannel.getClass();
        this.f = coroutineContext;
        ByteString byteString = MultipartKt.a;
        ContentType contentType = ContentType.MultiPart.a;
        boolean z = true;
        if (!StringsKt.Q(str, "multipart/", true)) {
            throw new UnsupportedMediaTypeExceptionCIO("Failed to parse multipart: Content-Type should be multipart/* but it is " + ((Object) str));
        }
        int length = str.length();
        int i = 0;
        char c2 = 0;
        int i2 = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            char cCharAt = str.charAt(i);
            if (c2 != 0) {
                if (c2 == 1) {
                    if (cCharAt != '=') {
                        if (cCharAt != ';') {
                            if (cCharAt != ',') {
                                if (cCharAt != ' ') {
                                    if (i2 == 0 && StringsKt.R(str, i, "boundary=", true)) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                c2 = 0;
                            }
                        } else {
                            i2 = 0;
                        }
                    } else {
                        c2 = 2;
                    }
                } else if (c2 != 2) {
                    if (c2 != 3) {
                        if (c2 == 4) {
                            c2 = 3;
                        }
                    } else if (cCharAt == '\"') {
                        c2 = 1;
                        i2 = 0;
                    } else if (cCharAt == '\\') {
                        c2 = 4;
                    }
                } else if (cCharAt == '\"') {
                    c2 = 3;
                } else if (cCharAt == ',') {
                    c2 = 0;
                } else if (cCharAt == ';') {
                    c2 = 1;
                    i2 = 0;
                }
            } else if (cCharAt == ';') {
                c2 = 1;
                i2 = 0;
            }
            i++;
        }
        if (i == -1) {
            y5.j("Failed to parse multipart: Content-Type's boundary parameter is missing");
            throw null;
        }
        int i3 = i + 9;
        byte[] bArr = new byte[74];
        Ref.IntRef intRef = new Ref.IntRef();
        MultipartKt.c(intRef, bArr, (byte) 13);
        MultipartKt.c(intRef, bArr, (byte) 10);
        MultipartKt.c(intRef, bArr, (byte) 45);
        MultipartKt.c(intRef, bArr, (byte) 45);
        int length2 = str.length();
        char c3 = 0;
        while (i3 < length2) {
            char cCharAt2 = str.charAt(i3);
            int i4 = cCharAt2 & 65535;
            if (i4 > 127) {
                CharsKt.b(16);
                String string = Integer.toString(i4, 16);
                string.getClass();
                throw new IOException("Failed to parse multipart: wrong boundary byte 0x" + string + " - should be 7bit character");
            }
            if (c3 == 0) {
                c = ';';
                if (cCharAt2 == ' ') {
                    continue;
                } else if (cCharAt2 == '\"') {
                    c3 = 2;
                } else {
                    if (cCharAt2 == ',' || cCharAt2 == ';') {
                        break;
                    }
                    MultipartKt.c(intRef, bArr, (byte) i4);
                    c3 = 1;
                }
                i3++;
                z = true;
            } else if (c3 == z) {
                if (cCharAt2 != ' ' && cCharAt2 != ',') {
                    c = ';';
                    if (cCharAt2 == ';') {
                        break;
                    }
                    MultipartKt.c(intRef, bArr, (byte) i4);
                    i3++;
                    z = true;
                } else {
                    break;
                }
            } else {
                if (c3 == 2) {
                    if (cCharAt2 == '\"') {
                        break;
                    } else if (cCharAt2 != '\\') {
                        MultipartKt.c(intRef, bArr, (byte) i4);
                    } else {
                        c3 = 3;
                    }
                } else if (c3 == 3) {
                    MultipartKt.c(intRef, bArr, (byte) i4);
                    c3 = 2;
                }
                c = ';';
                i3++;
                z = true;
            }
        }
        int i5 = intRef.f;
        if (i5 == 4) {
            y5.j("Empty multipart boundary is not allowed");
            throw null;
        }
        byte[] bArrR = ArraysKt.r(bArr, 0, i5);
        this.h = ProduceKt.c(this, 0, new MultipartKt$parseMultipart$1(byteReadChannel, new ByteString(bArrR, 0, bArrR.length), l, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0070, code lost:
    
        if (r7 == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0070 -> B:33:0x0073). Please report as a decompilation issue!!! */
    @Override // io.ktor.http.content.MultiPartData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.ktor.http.cio.CIOMultipartDataBase$readPart$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase$readPart$1) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPart$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.i
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.k
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2d
            kotlin.ResultKt.b(r7)
            return r7
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            r6 = 0
            return r6
        L34:
            kotlin.ResultKt.b(r7)
            goto L73
        L38:
            kotlin.ResultKt.b(r7)
            goto L4e
        L3c:
            kotlin.ResultKt.b(r7)
            io.ktor.http.content.PartData r7 = r6.g
            if (r7 == 0) goto L4e
            kotlin.jvm.functions.Function1 r7 = r7.c
            r0.k = r5
            java.lang.Object r7 = r7.i(r0)
            if (r7 != r1) goto L4e
            goto L72
        L4e:
            kotlinx.coroutines.channels.ReceiveChannel r7 = r6.h
            kotlinx.coroutines.channels.ChannelCoroutine r7 = (kotlinx.coroutines.channels.ChannelCoroutine) r7
            kotlinx.coroutines.channels.BufferedChannel r7 = r7.i
            java.lang.Object r7 = r7.l()
            java.lang.Object r7 = kotlinx.coroutines.channels.ChannelResult.b(r7)
            io.ktor.http.cio.MultipartEvent r7 = (io.ktor.http.cio.MultipartEvent) r7
            if (r7 != 0) goto L6a
            r0.k = r3
            java.lang.Object r6 = r6.e(r0)
            if (r6 != r1) goto L69
            goto L72
        L69:
            return r6
        L6a:
            r0.k = r4
            java.lang.Object r7 = r6.b(r7, r0)
            if (r7 != r1) goto L73
        L72:
            return r1
        L73:
            io.ktor.http.content.PartData r7 = (io.ktor.http.content.PartData) r7
            if (r7 == 0) goto L4e
            r6.g = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(MultipartEvent multipartEvent, ContinuationImpl continuationImpl) throws Throwable {
        CIOMultipartDataBase$eventToData$1 cIOMultipartDataBase$eventToData$1;
        if (continuationImpl instanceof CIOMultipartDataBase$eventToData$1) {
            cIOMultipartDataBase$eventToData$1 = (CIOMultipartDataBase$eventToData$1) continuationImpl;
            int i = cIOMultipartDataBase$eventToData$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                cIOMultipartDataBase$eventToData$1.m = i - Integer.MIN_VALUE;
            } else {
                cIOMultipartDataBase$eventToData$1 = new CIOMultipartDataBase$eventToData$1(this, continuationImpl);
            }
        } else {
            cIOMultipartDataBase$eventToData$1 = new CIOMultipartDataBase$eventToData$1(this, continuationImpl);
        }
        Object objD = cIOMultipartDataBase$eventToData$1.k;
        Object obj = CoroutineSingletons.f;
        int i2 = cIOMultipartDataBase$eventToData$1.m;
        try {
            if (i2 == 0) {
                ResultKt.b(objD);
                if (multipartEvent instanceof MultipartEvent.MultipartPart) {
                    cIOMultipartDataBase$eventToData$1.i = multipartEvent;
                    cIOMultipartDataBase$eventToData$1.m = 1;
                    objD = d((MultipartEvent.MultipartPart) multipartEvent, cIOMultipartDataBase$eventToData$1);
                    if (objD == obj) {
                    }
                } else {
                    cIOMultipartDataBase$eventToData$1.i = multipartEvent;
                    cIOMultipartDataBase$eventToData$1.m = 2;
                    if (multipartEvent.a(cIOMultipartDataBase$eventToData$1) != obj) {
                        return null;
                    }
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    MultipartEvent multipartEvent2 = cIOMultipartDataBase$eventToData$1.i;
                    ResultKt.b(objD);
                    return null;
                }
                if (i2 != 3) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Throwable th = cIOMultipartDataBase$eventToData$1.j;
                ResultKt.b(objD);
                throw th;
            }
            MultipartEvent multipartEvent3 = cIOMultipartDataBase$eventToData$1.i;
            ResultKt.b(objD);
            return (PartData) objD;
        } catch (Throwable th2) {
            cIOMultipartDataBase$eventToData$1.i = null;
            cIOMultipartDataBase$eventToData$1.j = th2;
            cIOMultipartDataBase$eventToData$1.m = 3;
            if (multipartEvent.a(cIOMultipartDataBase$eventToData$1) != obj) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d7, code lost:
    
        if (r12 == r14) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(io.ktor.http.cio.MultipartEvent.MultipartPart r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.d(io.ktor.http.cio.MultipartEvent$MultipartPart, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047 A[Catch: ClosedReceiveChannelException -> 0x0057, PHI: r7
  0x0047: PHI (r7v2 java.lang.Object) = (r7v8 java.lang.Object), (r7v1 java.lang.Object) binds: [B:20:0x0044, B:16:0x0031] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ClosedReceiveChannelException -> 0x0057, blocks: (B:12:0x0027, B:25:0x0052, B:19:0x0038, B:22:0x0047, B:16:0x0031), top: B:29:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x004f -> B:25:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.i
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r7)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L57
            goto L52
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r5
        L31:
            kotlin.ResultKt.b(r7)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L57
            goto L47
        L35:
            kotlin.ResultKt.b(r7)
        L38:
            kotlinx.coroutines.channels.ReceiveChannel r7 = r6.h     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L57
            r0.k = r4     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L57
            kotlinx.coroutines.channels.ChannelCoroutine r7 = (kotlinx.coroutines.channels.ChannelCoroutine) r7     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L57
            kotlinx.coroutines.channels.BufferedChannel r7 = r7.i     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L57
            java.lang.Object r7 = r7.n(r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L57
            if (r7 != r1) goto L47
            goto L51
        L47:
            io.ktor.http.cio.MultipartEvent r7 = (io.ktor.http.cio.MultipartEvent) r7     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L57
            r0.k = r3     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L57
            java.lang.Object r7 = r6.b(r7, r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L57
            if (r7 != r1) goto L52
        L51:
            return r1
        L52:
            io.ktor.http.content.PartData r7 = (io.ktor.http.content.PartData) r7     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L57
            if (r7 == 0) goto L38
            return r7
        L57:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.e(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getF() {
        return this.f;
    }
}
