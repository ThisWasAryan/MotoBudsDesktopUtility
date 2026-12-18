package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.CountedByteReadChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.io.bytestring.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lio/ktor/http/cio/MultipartEvent;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.cio.MultipartKt$parseMultipart$1", f = "Multipart.kt", l = {231, 234, 237, 238, 241, 248, 252, 259, 271, 272, 279, 279, 282, 284}, m = "invokeSuspend", v = 1)
final class MultipartKt$parseMultipart$1 extends SuspendLambda implements Function2<ProducerScope<? super MultipartEvent>, Continuation<? super Unit>, Object> {
    public CountedByteReadChannel j;
    public ByteString k;
    public Object l;
    public CompletableDeferred m;
    public HttpHeadersMap n;
    public long o;
    public long p;
    public long q;
    public int r;
    public /* synthetic */ Object s;
    public final /* synthetic */ ByteReadChannel t;
    public final /* synthetic */ ByteString u;
    public final /* synthetic */ Long v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipartKt$parseMultipart$1(ByteReadChannel byteReadChannel, ByteString byteString, Long l, Continuation continuation) {
        super(2, continuation);
        this.t = byteReadChannel;
        this.u = byteString;
        this.v = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MultipartKt$parseMultipart$1 multipartKt$parseMultipart$1 = new MultipartKt$parseMultipart$1(this.t, this.u, this.v, continuation);
        multipartKt$parseMultipart$1.s = obj;
        return multipartKt$parseMultipart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultipartKt$parseMultipart$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x0150 A[PHI: r0 r1 r2 r3 r5
  0x0150: PHI (r0v20 kotlinx.coroutines.channels.ProducerScope) = 
  (r0v1 kotlinx.coroutines.channels.ProducerScope)
  (r0v1 kotlinx.coroutines.channels.ProducerScope)
  (r0v1 kotlinx.coroutines.channels.ProducerScope)
  (r0v17 kotlinx.coroutines.channels.ProducerScope)
  (r0v22 kotlinx.coroutines.channels.ProducerScope)
 binds: [B:38:0x0136, B:40:0x014c, B:27:0x00cf, B:56:0x01a6, B:75:0x0226] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r1v26 kotlinx.io.bytestring.ByteString) = 
  (r1v6 kotlinx.io.bytestring.ByteString)
  (r1v6 kotlinx.io.bytestring.ByteString)
  (r1v8 kotlinx.io.bytestring.ByteString)
  (r1v22 kotlinx.io.bytestring.ByteString)
  (r1v27 kotlinx.io.bytestring.ByteString)
 binds: [B:38:0x0136, B:40:0x014c, B:27:0x00cf, B:56:0x01a6, B:75:0x0226] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r2v10 kotlinx.io.bytestring.ByteString) = 
  (r2v0 kotlinx.io.bytestring.ByteString)
  (r2v0 kotlinx.io.bytestring.ByteString)
  (r2v0 kotlinx.io.bytestring.ByteString)
  (r2v7 kotlinx.io.bytestring.ByteString)
  (r2v12 kotlinx.io.bytestring.ByteString)
 binds: [B:38:0x0136, B:40:0x014c, B:27:0x00cf, B:56:0x01a6, B:75:0x0226] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r3v24 long) = (r3v2 long), (r3v2 long), (r3v4 long), (r3v21 long), (r3v26 long) binds: [B:38:0x0136, B:40:0x014c, B:27:0x00cf, B:56:0x01a6, B:75:0x0226] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r5v23 io.ktor.utils.io.CountedByteReadChannel) = 
  (r5v1 io.ktor.utils.io.CountedByteReadChannel)
  (r5v1 io.ktor.utils.io.CountedByteReadChannel)
  (r5v3 io.ktor.utils.io.CountedByteReadChannel)
  (r5v19 io.ktor.utils.io.CountedByteReadChannel)
  (r5v24 io.ktor.utils.io.CountedByteReadChannel)
 binds: [B:38:0x0136, B:40:0x014c, B:27:0x00cf, B:56:0x01a6, B:75:0x0226] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0156  */
    /* JADX WARN: Code duplicated, block: B:47:0x0170 A[PHI: r0 r1 r2 r3 r5 r12
  0x0170: PHI (r0v19 kotlinx.coroutines.channels.ProducerScope) = (r0v1 kotlinx.coroutines.channels.ProducerScope), (r0v20 kotlinx.coroutines.channels.ProducerScope) binds: [B:26:0x00c2, B:45:0x016c] A[DONT_GENERATE, DONT_INLINE]
  0x0170: PHI (r1v25 kotlinx.io.bytestring.ByteString) = (r1v9 kotlinx.io.bytestring.ByteString), (r1v26 kotlinx.io.bytestring.ByteString) binds: [B:26:0x00c2, B:45:0x016c] A[DONT_GENERATE, DONT_INLINE]
  0x0170: PHI (r2v9 kotlinx.io.bytestring.ByteString) = (r2v0 kotlinx.io.bytestring.ByteString), (r2v10 kotlinx.io.bytestring.ByteString) binds: [B:26:0x00c2, B:45:0x016c] A[DONT_GENERATE, DONT_INLINE]
  0x0170: PHI (r3v23 long) = (r3v5 long), (r3v24 long) binds: [B:26:0x00c2, B:45:0x016c] A[DONT_GENERATE, DONT_INLINE]
  0x0170: PHI (r5v22 io.ktor.utils.io.CountedByteReadChannel) = (r5v4 io.ktor.utils.io.CountedByteReadChannel), (r5v23 io.ktor.utils.io.CountedByteReadChannel) binds: [B:26:0x00c2, B:45:0x016c] A[DONT_GENERATE, DONT_INLINE]
  0x0170: PHI (r12v33 java.lang.Object) = (r12v12 java.lang.Object), (r12v40 java.lang.Object) binds: [B:26:0x00c2, B:45:0x016c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0178  */
    /* JADX WARN: Code duplicated, block: B:52:0x018d A[PHI: r0 r1 r2 r3 r5
  0x018d: PHI (r0v18 kotlinx.coroutines.channels.ProducerScope) = (r0v1 kotlinx.coroutines.channels.ProducerScope), (r0v19 kotlinx.coroutines.channels.ProducerScope) binds: [B:25:0x00b7, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]
  0x018d: PHI (r1v24 kotlinx.io.bytestring.ByteString) = (r1v10 kotlinx.io.bytestring.ByteString), (r1v25 kotlinx.io.bytestring.ByteString) binds: [B:25:0x00b7, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]
  0x018d: PHI (r2v8 kotlinx.io.bytestring.ByteString) = (r2v0 kotlinx.io.bytestring.ByteString), (r2v9 kotlinx.io.bytestring.ByteString) binds: [B:25:0x00b7, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]
  0x018d: PHI (r3v22 long) = (r3v6 long), (r3v23 long) binds: [B:25:0x00b7, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]
  0x018d: PHI (r5v21 io.ktor.utils.io.CountedByteReadChannel) = (r5v5 io.ktor.utils.io.CountedByteReadChannel), (r5v22 io.ktor.utils.io.CountedByteReadChannel) binds: [B:25:0x00b7, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x01a0 A[PHI: r0 r1 r2 r3 r5 r12
  0x01a0: PHI (r0v17 kotlinx.coroutines.channels.ProducerScope) = (r0v1 kotlinx.coroutines.channels.ProducerScope), (r0v18 kotlinx.coroutines.channels.ProducerScope) binds: [B:24:0x00aa, B:53:0x019c] A[DONT_GENERATE, DONT_INLINE]
  0x01a0: PHI (r1v22 kotlinx.io.bytestring.ByteString) = (r1v11 kotlinx.io.bytestring.ByteString), (r1v24 kotlinx.io.bytestring.ByteString) binds: [B:24:0x00aa, B:53:0x019c] A[DONT_GENERATE, DONT_INLINE]
  0x01a0: PHI (r2v7 kotlinx.io.bytestring.ByteString) = (r2v0 kotlinx.io.bytestring.ByteString), (r2v8 kotlinx.io.bytestring.ByteString) binds: [B:24:0x00aa, B:53:0x019c] A[DONT_GENERATE, DONT_INLINE]
  0x01a0: PHI (r3v21 long) = (r3v7 long), (r3v22 long) binds: [B:24:0x00aa, B:53:0x019c] A[DONT_GENERATE, DONT_INLINE]
  0x01a0: PHI (r5v19 io.ktor.utils.io.CountedByteReadChannel) = (r5v6 io.ktor.utils.io.CountedByteReadChannel), (r5v21 io.ktor.utils.io.CountedByteReadChannel) binds: [B:24:0x00aa, B:53:0x019c] A[DONT_GENERATE, DONT_INLINE]
  0x01a0: PHI (r12v26 java.lang.Object) = (r12v13 java.lang.Object), (r12v32 java.lang.Object) binds: [B:24:0x00aa, B:53:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x01a6 -> B:42:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0224 -> B:133:0x0226). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt$parseMultipart$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
