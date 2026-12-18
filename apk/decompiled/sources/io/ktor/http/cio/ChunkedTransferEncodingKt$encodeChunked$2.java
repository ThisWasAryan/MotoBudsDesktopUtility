package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", l = {244, 204, 209, 215, 215}, m = "encodeChunked", v = 1)
final class ChunkedTransferEncodingKt$encodeChunked$2 extends ContinuationImpl {
    public ByteWriteChannel i;
    public ByteReadChannel j;
    public Object k;
    public Ref.IntRef l;
    public Buffer m;
    public Segment n;
    public Ref.IntRef o;
    public int p;
    public /* synthetic */ Object q;
    public int r;

    /* JADX WARN: Code duplicated, block: B:114:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[LOOP:0: B:101:0x0088->B:116:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x008e A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:33:0x0088, B:35:0x008e, B:37:0x0094, B:39:0x009e, B:78:0x015b, B:80:0x015f, B:83:0x016a, B:92:0x0195), top: B:101:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009e A[Catch: all -> 0x00c0, TRY_LEAVE, TryCatch #0 {all -> 0x00c0, blocks: (B:33:0x0088, B:35:0x008e, B:37:0x0094, B:39:0x009e, B:78:0x015b, B:80:0x015f, B:83:0x016a, B:92:0x0195), top: B:101:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[Catch: all -> 0x014e, TryCatch #6 {all -> 0x014e, blocks: (B:47:0x00c6, B:49:0x00cc, B:51:0x00de, B:53:0x00eb, B:55:0x00f8, B:75:0x0150, B:76:0x0157), top: B:111:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00de A[Catch: all -> 0x014e, TryCatch #6 {all -> 0x014e, blocks: (B:47:0x00c6, B:49:0x00cc, B:51:0x00de, B:53:0x00eb, B:55:0x00f8, B:75:0x0150, B:76:0x0157), top: B:111:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00eb A[Catch: all -> 0x014e, TryCatch #6 {all -> 0x014e, blocks: (B:47:0x00c6, B:49:0x00cc, B:51:0x00de, B:53:0x00eb, B:55:0x00f8, B:75:0x0150, B:76:0x0157), top: B:111:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8 A[Catch: all -> 0x014e, TRY_LEAVE, TryCatch #6 {all -> 0x014e, blocks: (B:47:0x00c6, B:49:0x00cc, B:51:0x00de, B:53:0x00eb, B:55:0x00f8, B:75:0x0150, B:76:0x0157), top: B:111:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0112  */
    /* JADX WARN: Code duplicated, block: B:62:0x0128  */
    /* JADX WARN: Code duplicated, block: B:63:0x012a A[Catch: all -> 0x0135, TryCatch #2 {all -> 0x0135, blocks: (B:60:0x011c, B:63:0x012a, B:65:0x0130, B:68:0x0139, B:69:0x0140, B:70:0x0141, B:71:0x0148), top: B:104:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0130 A[Catch: all -> 0x0135, TryCatch #2 {all -> 0x0135, blocks: (B:60:0x011c, B:63:0x012a, B:65:0x0130, B:68:0x0139, B:69:0x0140, B:70:0x0141, B:71:0x0148), top: B:104:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0139 A[Catch: all -> 0x0135, TryCatch #2 {all -> 0x0135, blocks: (B:60:0x011c, B:63:0x012a, B:65:0x0130, B:68:0x0139, B:69:0x0140, B:70:0x0141, B:71:0x0148), top: B:104:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0141 A[Catch: all -> 0x0135, TryCatch #2 {all -> 0x0135, blocks: (B:60:0x011c, B:63:0x012a, B:65:0x0130, B:68:0x0139, B:69:0x0140, B:70:0x0141, B:71:0x0148), top: B:104:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0150 A[Catch: all -> 0x014e, TRY_ENTER, TryCatch #6 {all -> 0x014e, blocks: (B:47:0x00c6, B:49:0x00cc, B:51:0x00de, B:53:0x00eb, B:55:0x00f8, B:75:0x0150, B:76:0x0157), top: B:111:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0158  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00eb -> B:104:0x011c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0112 -> B:59:0x0117). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0158 -> B:101:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:70:0x0141
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
