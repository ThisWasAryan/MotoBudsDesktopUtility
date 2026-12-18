package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", l = {64, 65, 67, 71, 72, 73, 80, 80}, m = "decodeChunked", v = 1)
final class ChunkedTransferEncodingKt$decodeChunked$2 extends ContinuationImpl {
    public ByteReadChannel i;
    public ByteWriteChannel j;
    public Throwable k;
    public long l;
    public long m;
    public /* synthetic */ Object n;
    public int o;

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[PHI: r1 r5 r7 r11
  0x0073: PHI (r1v12 io.ktor.utils.io.ByteWriteChannel) = (r1v5 io.ktor.utils.io.ByteWriteChannel), (r1v13 io.ktor.utils.io.ByteWriteChannel) binds: [B:27:0x0070, B:39:0x00ab] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r5v7 io.ktor.utils.io.ByteReadChannel) = (r5v2 io.ktor.utils.io.ByteReadChannel), (r5v9 io.ktor.utils.io.ByteReadChannel) binds: [B:27:0x0070, B:39:0x00ab] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r7v10 long) = (r7v3 long), (r7v11 long) binds: [B:27:0x0070, B:39:0x00ab] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r11v12 java.lang.Object) = (r11v4 java.lang.Object), (r11v23 java.lang.Object) binds: [B:27:0x0070, B:39:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x0096 A[Catch: all -> 0x0044, PHI: r1 r5 r7 r11
  0x0096: PHI (r1v13 io.ktor.utils.io.ByteWriteChannel) = (r1v4 io.ktor.utils.io.ByteWriteChannel), (r1v14 io.ktor.utils.io.ByteWriteChannel) binds: [B:30:0x007b, B:34:0x0092] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r5v9 io.ktor.utils.io.ByteReadChannel) = (r5v1 io.ktor.utils.io.ByteReadChannel), (r5v10 io.ktor.utils.io.ByteReadChannel) binds: [B:30:0x007b, B:34:0x0092] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r7v11 long) = (r7v2 long), (r7v12 long) binds: [B:30:0x007b, B:34:0x0092] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r11v19 java.lang.Object) = (r11v4 java.lang.Object), (r11v25 java.lang.Object) binds: [B:30:0x007b, B:34:0x0092] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:33:0x0085, B:36:0x0096, B:38:0x009e, B:41:0x00af, B:43:0x00b9, B:46:0x00cb, B:49:0x00dd, B:52:0x00ef, B:18:0x004f, B:21:0x005c, B:24:0x0065, B:27:0x0070, B:30:0x007b), top: B:69:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009e A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:33:0x0085, B:36:0x0096, B:38:0x009e, B:41:0x00af, B:43:0x00b9, B:46:0x00cb, B:49:0x00dd, B:52:0x00ef, B:18:0x004f, B:21:0x005c, B:24:0x0065, B:27:0x0070, B:30:0x007b), top: B:69:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b9 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:33:0x0085, B:36:0x0096, B:38:0x009e, B:41:0x00af, B:43:0x00b9, B:46:0x00cb, B:49:0x00dd, B:52:0x00ef, B:18:0x004f, B:21:0x005c, B:24:0x0065, B:27:0x0070, B:30:0x007b), top: B:69:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:33:0x0085, B:36:0x0096, B:38:0x009e, B:41:0x00af, B:43:0x00b9, B:46:0x00cb, B:49:0x00dd, B:52:0x00ef, B:18:0x004f, B:21:0x005c, B:24:0x0065, B:27:0x0070, B:30:0x007b), top: B:69:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd A[Catch: all -> 0x0044, PHI: r1 r5 r7 r9
  0x00dd: PHI (r1v11 io.ktor.utils.io.ByteWriteChannel) = (r1v7 io.ktor.utils.io.ByteWriteChannel), (r1v12 io.ktor.utils.io.ByteWriteChannel) binds: [B:21:0x005c, B:47:0x00da] A[DONT_GENERATE, DONT_INLINE]
  0x00dd: PHI (r5v6 long) = (r5v3 long), (r5v8 long) binds: [B:21:0x005c, B:47:0x00da] A[DONT_GENERATE, DONT_INLINE]
  0x00dd: PHI (r7v9 long) = (r7v5 long), (r7v10 long) binds: [B:21:0x005c, B:47:0x00da] A[DONT_GENERATE, DONT_INLINE]
  0x00dd: PHI (r9v3 io.ktor.utils.io.ByteReadChannel) = (r9v0 io.ktor.utils.io.ByteReadChannel), (r9v4 io.ktor.utils.io.ByteReadChannel) binds: [B:21:0x005c, B:47:0x00da] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:33:0x0085, B:36:0x0096, B:38:0x009e, B:41:0x00af, B:43:0x00b9, B:46:0x00cb, B:49:0x00dd, B:52:0x00ef, B:18:0x004f, B:21:0x005c, B:24:0x0065, B:27:0x0070, B:30:0x007b), top: B:69:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef A[Catch: all -> 0x0044, PHI: r1 r5 r7 r9
  0x00ef: PHI (r1v10 io.ktor.utils.io.ByteWriteChannel) = (r1v8 io.ktor.utils.io.ByteWriteChannel), (r1v11 io.ktor.utils.io.ByteWriteChannel) binds: [B:18:0x004f, B:50:0x00ec] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r5v5 long) = (r5v4 long), (r5v6 long) binds: [B:18:0x004f, B:50:0x00ec] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r7v8 long) = (r7v6 long), (r7v9 long) binds: [B:18:0x004f, B:50:0x00ec] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r9v2 io.ktor.utils.io.ByteReadChannel) = (r9v1 io.ktor.utils.io.ByteReadChannel), (r9v3 io.ktor.utils.io.ByteReadChannel) binds: [B:18:0x004f, B:50:0x00ec] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:33:0x0085, B:36:0x0096, B:38:0x009e, B:41:0x00af, B:43:0x00b9, B:46:0x00cb, B:49:0x00dd, B:52:0x00ef, B:18:0x004f, B:21:0x005c, B:24:0x0065, B:27:0x0070, B:30:0x007b), top: B:69:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0104 A[PHI: r1 r7
  0x0104: PHI (r1v9 io.ktor.utils.io.ByteWriteChannel) = 
  (r1v6 io.ktor.utils.io.ByteWriteChannel)
  (r1v12 io.ktor.utils.io.ByteWriteChannel)
  (r1v13 io.ktor.utils.io.ByteWriteChannel)
 binds: [B:24:0x0065, B:44:0x00c8, B:37:0x009c] A[DONT_GENERATE, DONT_INLINE]
  0x0104: PHI (r7v7 long) = (r7v4 long), (r7v10 long), (r7v11 long) binds: [B:24:0x0065, B:44:0x00c8, B:37:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fe, code lost:
    
        if (r1.g(r10) == r0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0111, code lost:
    
        if (r1.h(r10) == r0) goto L66;
     */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0122: IPUT (r7 I:long), (r10 I:io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2) (LINE:291) io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2.l long, block:B:64:0x011c */
    /* JADX WARN: Type inference failed for: r1v2, types: [int, io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    jadx.core.utils.exceptions.JadxRuntimeException: Not class type: int
    	at jadx.core.dex.info.ClassInfo.checkClassType(ClassInfo.java:59)
    	at jadx.core.dex.info.ClassInfo.fromType(ClassInfo.java:32)
    	at jadx.core.dex.nodes.RootNode.resolveClass(RootNode.java:509)
    	at jadx.core.dex.nodes.utils.TypeUtils.getClassTypeVars(TypeUtils.java:53)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:175)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00fe -> B:55:0x0101). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
