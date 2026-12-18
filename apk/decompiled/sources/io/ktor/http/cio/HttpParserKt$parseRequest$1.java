package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.MutableRange;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", l = {DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER, 60}, m = "parseRequest", v = 1)
final class HttpParserKt$parseRequest$1 extends ContinuationImpl {
    public ByteReadChannel i;
    public CharArrayBuilder j;
    public MutableRange k;
    public HttpMethod l;
    public CharSequence m;
    public String n;
    public /* synthetic */ Object o;
    public int p;

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:23:0x0066, B:26:0x0074, B:28:0x007c, B:36:0x00a5, B:38:0x00b2, B:40:0x00b8, B:42:0x00be, B:53:0x00e6, B:54:0x00ed, B:55:0x00ee, B:56:0x00f5, B:57:0x00f6, B:58:0x0118, B:32:0x0092, B:34:0x009a, B:35:0x009f), top: B:64:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:28:0x007c A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:23:0x0066, B:26:0x0074, B:28:0x007c, B:36:0x00a5, B:38:0x00b2, B:40:0x00b8, B:42:0x00be, B:53:0x00e6, B:54:0x00ed, B:55:0x00ee, B:56:0x00f5, B:57:0x00f6, B:58:0x0118, B:32:0x0092, B:34:0x009a, B:35:0x009f), top: B:64:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:23:0x0066, B:26:0x0074, B:28:0x007c, B:36:0x00a5, B:38:0x00b2, B:40:0x00b8, B:42:0x00be, B:53:0x00e6, B:54:0x00ed, B:55:0x00ee, B:56:0x00f5, B:57:0x00f6, B:58:0x0118, B:32:0x0092, B:34:0x009a, B:35:0x009f), top: B:64:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:35:0x009f A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:23:0x0066, B:26:0x0074, B:28:0x007c, B:36:0x00a5, B:38:0x00b2, B:40:0x00b8, B:42:0x00be, B:53:0x00e6, B:54:0x00ed, B:55:0x00ee, B:56:0x00f5, B:57:0x00f6, B:58:0x0118, B:32:0x0092, B:34:0x009a, B:35:0x009f), top: B:64:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:23:0x0066, B:26:0x0074, B:28:0x007c, B:36:0x00a5, B:38:0x00b2, B:40:0x00b8, B:42:0x00be, B:53:0x00e6, B:54:0x00ed, B:55:0x00ee, B:56:0x00f5, B:57:0x00f6, B:58:0x0118, B:32:0x0092, B:34:0x009a, B:35:0x009f), top: B:64:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:23:0x0066, B:26:0x0074, B:28:0x007c, B:36:0x00a5, B:38:0x00b2, B:40:0x00b8, B:42:0x00be, B:53:0x00e6, B:54:0x00ed, B:55:0x00ee, B:56:0x00f5, B:57:0x00f6, B:58:0x0118, B:32:0x0092, B:34:0x009a, B:35:0x009f), top: B:64:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00be A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:23:0x0066, B:26:0x0074, B:28:0x007c, B:36:0x00a5, B:38:0x00b2, B:40:0x00b8, B:42:0x00be, B:53:0x00e6, B:54:0x00ed, B:55:0x00ee, B:56:0x00f5, B:57:0x00f6, B:58:0x0118, B:32:0x0092, B:34:0x009a, B:35:0x009f), top: B:64:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd A[Catch: all -> 0x00e3, TRY_LEAVE, TryCatch #1 {all -> 0x00e3, blocks: (B:46:0x00d7, B:49:0x00dd), top: B:65:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e6 A[Catch: all -> 0x0040, TRY_ENTER, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:23:0x0066, B:26:0x0074, B:28:0x007c, B:36:0x00a5, B:38:0x00b2, B:40:0x00b8, B:42:0x00be, B:53:0x00e6, B:54:0x00ed, B:55:0x00ee, B:56:0x00f5, B:57:0x00f6, B:58:0x0118, B:32:0x0092, B:34:0x009a, B:35:0x009f), top: B:64:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:23:0x0066, B:26:0x0074, B:28:0x007c, B:36:0x00a5, B:38:0x00b2, B:40:0x00b8, B:42:0x00be, B:53:0x00e6, B:54:0x00ed, B:55:0x00ee, B:56:0x00f5, B:57:0x00f6, B:58:0x0118, B:32:0x0092, B:34:0x009a, B:35:0x009f), top: B:64:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:23:0x0066, B:26:0x0074, B:28:0x007c, B:36:0x00a5, B:38:0x00b2, B:40:0x00b8, B:42:0x00be, B:53:0x00e6, B:54:0x00ed, B:55:0x00ee, B:56:0x00f5, B:57:0x00f6, B:58:0x0118, B:32:0x0092, B:34:0x009a, B:35:0x009f), top: B:64:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0063 -> B:23:0x0066). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpParserKt$parseRequest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
