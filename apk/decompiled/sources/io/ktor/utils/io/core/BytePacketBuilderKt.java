package io.ktor.utils.io.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.io.Sink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*>\b\u0007\u0010\n\"\u00020\u00002\u00020\u0000B0\b\u0001\u0012\b\b\u0002\u0012\u0004\b\b(\u0003\u0012\"\b\u0004\u0012\u001e\b\u000bB\u001a\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\f\b\b\u0012\b\b\fJ\u0004\b\b(\t¨\u0006\u000b"}, d2 = {"Lkotlinx/io/Sink;", "Lkotlin/Deprecated;", "message", "\n    We're migrating to the new kotlinx-io library.\n    This declaration is deprecated and will be removed in Ktor 4.0.0\n    If you have any problems with migration, please contact us in \n    https://youtrack.jetbrains.com/issue/KTOR-6030/Migrate-to-new-kotlinx.io-library\n    ", "replaceWith", "Lkotlin/ReplaceWith;", "expression", "Sink", "imports", "kotlinx.io.Sink", "BytePacketBuilder", "ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BytePacketBuilderKt {
    public static void a(Sink sink, byte[] bArr) {
        int length = bArr.length;
        sink.getClass();
        bArr.getClass();
        sink.write(bArr, 0, length);
    }
}
