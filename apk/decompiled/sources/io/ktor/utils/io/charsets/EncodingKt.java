package io.ktor.utils.io.charsets;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.io.Utf8Kt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EncodingKt {
    public static final String a(CharsetDecoder charsetDecoder, Source source) {
        charsetDecoder.getClass();
        source.getClass();
        StringBuilder sb = new StringBuilder((int) Math.min(2147483647L, source.getH().h));
        Charset charset = charsetDecoder.charset();
        charset.getClass();
        if (charset.equals(Charsets.a)) {
            sb.append((CharSequence) Utf8Kt.c(source));
        } else {
            long j = source.getH().h;
            byte[] bArrD = SourcesKt.d(source, -1);
            Charset charset2 = charsetDecoder.charset();
            charset2.getClass();
            sb.append((CharSequence) new String(bArrD, charset2));
        }
        return sb.toString();
    }

    public static final void b(CharsetEncoder charsetEncoder, Sink sink, CharSequence charSequence, int i, int i2) throws CharacterCodingException {
        charsetEncoder.getClass();
        sink.getClass();
        charSequence.getClass();
        if (i >= i2) {
            return;
        }
        do {
            byte[] bArrA = CharsetJVMKt.a(charsetEncoder, charSequence, i, i2);
            sink.write(bArrA, 0, bArrA.length);
            int length = bArrA.length;
            if (length < 0) {
                j.m("Check failed.");
                return;
            }
            i += length;
        } while (i < i2);
    }
}
