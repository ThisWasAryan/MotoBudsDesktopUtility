package io.ktor.client.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import io.ktor.client.content.ProgressListener;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.utils.ByteChannelUtilsKt$observable$1", f = "ByteChannelUtils.kt", l = {DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER, 24, 26, DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class ByteChannelUtilsKt$observable$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
    public ObjectPool j;
    public Object k;
    public ProgressListener l;
    public Long m;
    public Object n;
    public byte[] o;
    public int p;
    public int q;
    public int r;
    public long s;
    public int t;
    public /* synthetic */ Object u;
    public final /* synthetic */ ByteReadChannel v;
    public final /* synthetic */ ProgressListener w;
    public final /* synthetic */ Long x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannelUtilsKt$observable$1(ByteReadChannel byteReadChannel, ProgressListener progressListener, Long l, Continuation continuation) {
        super(2, continuation);
        this.v = byteReadChannel;
        this.w = progressListener;
        this.x = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ByteChannelUtilsKt$observable$1 byteChannelUtilsKt$observable$1 = new ByteChannelUtilsKt$observable$1(this.v, this.w, this.x, continuation);
        byteChannelUtilsKt$observable$1.u = obj;
        return byteChannelUtilsKt$observable$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ByteChannelUtilsKt$observable$1) create((WriterScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00df A[Catch: all -> 0x0159, TryCatch #3 {all -> 0x0159, blocks: (B:33:0x00d9, B:35:0x00df, B:38:0x00fe, B:40:0x0106, B:44:0x012f, B:51:0x015d, B:55:0x016c, B:31:0x00c8), top: B:70:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fe A[Catch: all -> 0x0159, PHI: r3 r4 r5 r6 r7 r8 r9 r10 r11 r12 r13 r14 r16
  0x00fe: PHI (r3v4 io.ktor.utils.io.pool.ObjectPool) = (r3v5 io.ktor.utils.io.pool.ObjectPool), (r3v10 io.ktor.utils.io.pool.ObjectPool) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r4v3 java.lang.Object) = (r4v4 java.lang.Object), (r4v8 java.lang.Object) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r5v4 int) = (r5v5 int), (r5v7 int) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r6v5 int) = (r6v7 int), (r6v9 int) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r7v5 byte[]) = (r7v7 byte[]), (r7v10 byte[]) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r8v3 int) = (r8v5 int), (r8v0 int) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r9v1 int) = (r9v4 int), (r9v0 int) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r10v3 java.lang.Object) = (r10v8 java.lang.Object), (r10v10 java.lang.Object) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r11v3 java.lang.Long) = (r11v4 java.lang.Long), (r11v6 java.lang.Long) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r12v3 io.ktor.client.content.ProgressListener) = (r12v5 io.ktor.client.content.ProgressListener), (r12v7 io.ktor.client.content.ProgressListener) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r13v2 io.ktor.utils.io.ByteReadChannel) = (r13v3 io.ktor.utils.io.ByteReadChannel), (r13v6 io.ktor.utils.io.ByteReadChannel) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r14v5 long) = (r14v6 long), (r14v9 long) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r16v2 long) = (r16v3 long), (r16v5 long) binds: [B:36:0x00fa, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0159, blocks: (B:33:0x00d9, B:35:0x00df, B:38:0x00fe, B:40:0x0106, B:44:0x012f, B:51:0x015d, B:55:0x016c, B:31:0x00c8), top: B:70:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0106 A[Catch: all -> 0x0159, TryCatch #3 {all -> 0x0159, blocks: (B:33:0x00d9, B:35:0x00df, B:38:0x00fe, B:40:0x0106, B:44:0x012f, B:51:0x015d, B:55:0x016c, B:31:0x00c8), top: B:70:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0127  */
    /* JADX WARN: Code duplicated, block: B:43:0x0129  */
    /* JADX WARN: Code duplicated, block: B:46:0x0150  */
    /* JADX WARN: Code duplicated, block: B:47:0x0151  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0104 -> B:33:0x00d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0151 -> B:48:0x0156). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.utils.ByteChannelUtilsKt$observable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
