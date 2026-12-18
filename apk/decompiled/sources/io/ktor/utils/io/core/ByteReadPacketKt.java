package io.ktor.utils.io.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.EOFException;
import kotlin.Metadata;
import kotlinx.io.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*>\b\u0007\u0010\n\"\u00020\u00002\u00020\u0000B0\b\u0001\u0012\b\b\u0002\u0012\u0004\b\b(\u0003\u0012\"\b\u0004\u0012\u001e\b\u000bB\u001a\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\f\b\b\u0012\b\b\fJ\u0004\b\b(\t¨\u0006\u000b"}, d2 = {"Lkotlinx/io/Source;", "Lkotlin/Deprecated;", "message", "Use Source instead", "replaceWith", "Lkotlin/ReplaceWith;", "expression", "Source", "imports", "kotlinx.io.Source", "ByteReadPacket", "ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ByteReadPacketKt {
    public static final long a(Source source, long j) throws EOFException {
        source.getClass();
        source.t(j);
        long jMin = Math.min(j, source.h().h);
        source.h().skip(jMin);
        return jMin;
    }

    public static final long b(Source source) {
        source.getClass();
        return source.h().h;
    }
}
