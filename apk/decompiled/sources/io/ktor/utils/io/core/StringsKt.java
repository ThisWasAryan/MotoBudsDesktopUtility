package io.ktor.utils.io.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import io.ktor.utils.io.charsets.EncodingKt;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.SegmentKt;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.Utf8Kt;
import kotlinx.io._UtilKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class StringsKt {
    public static String a(Source source, Charset charset, int i) {
        if ((i & 1) != 0) {
            charset = Charsets.a;
        }
        source.getClass();
        charset.getClass();
        return charset.equals(Charsets.a) ? Utf8Kt.c(source) : EncodingKt.a(charset.newDecoder(), source);
    }

    public static final byte[] b(String str, Charset charset) throws CharacterCodingException {
        str.getClass();
        charset.getClass();
        Charset charset2 = Charsets.a;
        if (!charset.equals(charset2)) {
            return CharsetJVMKt.a(charset.newEncoder(), str, 0, str.length());
        }
        int length = str.length();
        AbstractList.Companion.a(0, length, str.length());
        CharsetEncoder charsetEncoderNewEncoder = charset2.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str, 0, length));
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            int iRemaining = byteBufferEncode.remaining();
            byte[] bArrArray = byteBufferEncode.array();
            bArrArray.getClass();
            if (iRemaining == bArrArray.length) {
                byte[] bArrArray2 = byteBufferEncode.array();
                bArrArray2.getClass();
                return bArrArray2;
            }
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    public static void c(Sink sink, CharSequence charSequence) {
        long j;
        long j2;
        int length = charSequence.length();
        Charset charset = Charsets.a;
        sink.getClass();
        charSequence.getClass();
        charset.getClass();
        String string = charSequence.toString();
        string.getClass();
        _UtilKt.a(string.length(), 0L, length);
        Buffer h = sink.getH();
        int i = 0;
        while (i < length) {
            Ref.IntRef intRef = new Ref.IntRef();
            char cCharAt = string.charAt(i);
            intRef.f = cCharAt;
            if (cCharAt < 128) {
                Segment segmentI = h.i(1);
                byte[] bArr = segmentI.a;
                int i2 = -i;
                int iMin = Math.min(length, segmentI.a() + i);
                bArr[segmentI.c + i + i2] = (byte) intRef.f;
                i++;
                while (i < iMin) {
                    char cCharAt2 = string.charAt(i);
                    intRef.f = cCharAt2;
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[segmentI.c + i + i2] = (byte) cCharAt2;
                    i++;
                }
                int i3 = i2 + i;
                if (i3 == 1) {
                    segmentI.c += i3;
                    h.h += (long) i3;
                } else if (i3 < 0 || i3 > segmentI.a()) {
                    j.u(segmentI.a(), e3.p("Invalid number of bytes written: ", i3, ". Should be in 0.."));
                    return;
                } else if (i3 != 0) {
                    segmentI.c += i3;
                    h.h += (long) i3;
                } else if (SegmentKt.b(segmentI)) {
                    h.e();
                }
            } else {
                if (cCharAt < 2048) {
                    Segment segmentI2 = h.i(2);
                    int i4 = intRef.f;
                    byte[] bArr2 = segmentI2.a;
                    int i5 = segmentI2.c;
                    bArr2[i5] = (byte) ((i4 >> 6) | 192);
                    bArr2[i5 + 1] = (byte) ((i4 & 63) | 128);
                    segmentI2.c = i5 + 2;
                    j = h.h;
                    j2 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    Segment segmentI3 = h.i(3);
                    int i6 = intRef.f;
                    byte[] bArr3 = segmentI3.a;
                    int i7 = segmentI3.c;
                    bArr3[i7] = (byte) ((i6 >> 12) | 224);
                    bArr3[i7 + 1] = (byte) (((i6 >> 6) & 63) | 128);
                    bArr3[i7 + 2] = (byte) ((i6 & 63) | 128);
                    segmentI3.c = i7 + 3;
                    j = h.h;
                    j2 = 3;
                } else {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < length ? string.charAt(i8) : (char) 0;
                    int i9 = intRef.f;
                    if (i9 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        h.i0((byte) 63);
                        i = i8;
                    } else {
                        int i10 = (((i9 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        Segment segmentI4 = h.i(4);
                        byte[] bArr4 = segmentI4.a;
                        int i11 = segmentI4.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        segmentI4.c = i11 + 4;
                        h.h += 4;
                        i += 2;
                    }
                }
                h.h = j + j2;
                i++;
            }
        }
        sink.e1();
    }
}
