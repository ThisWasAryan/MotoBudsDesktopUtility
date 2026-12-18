package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.Headers;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.charsets.EncodingKt;
import io.ktor.utils.io.charsets.MalformedInputException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.io.Buffer;
import kotlinx.io.RawSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/ktor/client/plugins/logging/LogBodyFilterKt$BinaryLogBodyFilter$1", "Lio/ktor/client/plugins/logging/CommonLogBodyFilter;", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LogBodyFilterKt$BinaryLogBodyFilter$1 implements CommonLogBodyFilter {
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:57:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0123 A[LOOP:0: B:58:0x0121->B:59:0x0123, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x0132  */
    /* JADX WARN: Code duplicated, block: B:64:0x013b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x0144 A[EDGE_INSN: B:67:0x0144->B:68:0x0145 BREAK  A[LOOP:1: B:61:0x0130->B:66:0x013f]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0147  */
    /* JADX WARN: Code duplicated, block: B:70:0x014f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0171  */
    /* JADX WARN: Code duplicated, block: B:76:0x017a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0180  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x013f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // io.ktor.client.plugins.logging.CommonLogBodyFilter
    public final Object c(Long l, ContentType contentType, Headers headers, ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        LogBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1 logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1;
        Charset charsetA;
        byte[] bArr;
        Object objL;
        Object obj;
        Charset charset;
        byte[] bArr2;
        Long l2;
        int i;
        ContentType contentType2;
        Charset charsetA2;
        int iIntValue;
        String strA;
        int i2;
        Buffer buffer;
        ContentType contentType3;
        Buffer buffer2;
        int length;
        int i3;
        int i4;
        int length2;
        int i5;
        Charset charsetA3;
        ContentType contentType4 = contentType;
        ByteReadChannel byteReadChannel2 = byteReadChannel;
        if (continuationImpl instanceof LogBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1) {
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1 = (LogBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1) continuationImpl;
            int i6 = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.s;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.s = i6 - Integer.MIN_VALUE;
            } else {
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1 = new LogBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1(this, continuationImpl);
            }
        } else {
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1 = new LogBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1(this, continuationImpl);
        }
        Object objM = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.q;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i7 = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.s;
        if (i7 != 0) {
            if (i7 == 1) {
                contentType2 = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.j;
                ResultKt.b(objM);
                Buffer buffer3 = (Buffer) objM;
                charsetA2 = ContentTypesKt.a(contentType2);
                if (charsetA2 == null) {
                    charsetA2 = Charsets.a;
                }
                return new BodyFilterResult.BufferContent(buffer3, charsetA2);
            }
            if (i7 == 2) {
                i = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.p;
                byte[] bArr3 = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.m;
                Charset charset2 = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.l;
                ByteReadChannel byteReadChannel3 = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.k;
                ContentType contentType5 = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.j;
                l2 = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.i;
                ResultKt.b(objM);
                bArr2 = bArr3;
                contentType4 = contentType5;
                obj = objM;
                charset = charset2;
                byteReadChannel2 = byteReadChannel3;
                iIntValue = ((Number) obj).intValue();
                if (iIntValue < 1) {
                    return BodyFilterResult.Empty.a;
                }
                Buffer buffer4 = new Buffer();
                bArr2.getClass();
                buffer4.write(bArr2, 0, iIntValue);
                try {
                    CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
                    charsetDecoderNewDecoder.getClass();
                    strA = EncodingKt.a(charsetDecoderNewDecoder, buffer4);
                } catch (MalformedInputException unused) {
                    strA = "";
                    i = 1;
                }
                if (i != 0) {
                    i2 = i;
                    break;
                }
                length = strA.length();
                i3 = -1;
                for (i4 = 0; i4 < length; i4++) {
                    strA.charAt(i4);
                    i3++;
                }
                length2 = strA.length();
                i5 = 0;
                while (true) {
                    if (i5 >= length2) {
                        i2 = i;
                        break;
                    }
                    if (strA.charAt(i5) != 65533 && i5 != i3) {
                        i2 = 1;
                        break;
                    }
                    i5++;
                }
                if (i2 != 0) {
                    return new BodyFilterResult.Skip("binary", l2);
                }
                buffer = new Buffer();
                buffer.write(bArr2, 0, iIntValue);
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.i = null;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.j = contentType4;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.k = null;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.l = null;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.m = null;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.n = buffer;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.o = buffer;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.p = i2;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.s = 3;
                objM = ByteReadChannelOperationsKt.m(byteReadChannel2, logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1);
                if (objM != coroutineSingletons) {
                    contentType3 = contentType4;
                    buffer2 = buffer;
                }
                return coroutineSingletons;
            }
            if (i7 != 3) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            buffer = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.o;
            buffer2 = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.n;
            contentType3 = logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.j;
            ResultKt.b(objM);
            buffer.J0((RawSource) objM);
            if (contentType3 != null || (charsetA3 = ContentTypesKt.a(contentType3)) == null) {
                charsetA3 = Charsets.a;
            }
            return new BodyFilterResult.BufferContent(buffer2, charsetA3);
        }
        ResultKt.b(objM);
        if (headers.contains("Content-Encoding")) {
            return new BodyFilterResult.Skip("encoded", l);
        }
        if (contentType4 != null) {
            Set set = ContentTypesKt.a;
            String str = contentType4.c;
            if (!Intrinsics.a(str, "text")) {
                if (Intrinsics.a(str, "application")) {
                    Set set2 = ContentTypesKt.a;
                    String lowerCase = contentType4.d.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (set2.contains(lowerCase)) {
                    }
                }
                if (contentType4 != null || (charsetA = ContentTypesKt.a(contentType4)) == null) {
                }
                bArr = new byte[1024];
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.i = l;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.j = contentType4;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.k = byteReadChannel2;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.l = charsetA;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.m = bArr;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.p = 0;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.s = 2;
                objL = ByteReadChannelOperationsKt.l(byteReadChannel2, bArr, 1024, logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1);
                if (objL != coroutineSingletons) {
                    obj = objL;
                    charset = charsetA;
                    bArr2 = bArr;
                    l2 = l;
                    i = 0;
                    iIntValue = ((Number) obj).intValue();
                    if (iIntValue < 1) {
                        return BodyFilterResult.Empty.a;
                    }
                    Buffer buffer5 = new Buffer();
                    bArr2.getClass();
                    buffer5.write(bArr2, 0, iIntValue);
                    CharsetDecoder charsetDecoderNewDecoder2 = charset.newDecoder();
                    charsetDecoderNewDecoder2.getClass();
                    strA = EncodingKt.a(charsetDecoderNewDecoder2, buffer5);
                    if (i != 0) {
                        i2 = i;
                        break;
                    }
                    length = strA.length();
                    i3 = -1;
                    while (i4 < length) {
                        strA.charAt(i4);
                        i3++;
                    }
                    length2 = strA.length();
                    i5 = 0;
                    while (true) {
                        if (i5 >= length2) {
                            i2 = i;
                            break;
                        }
                        if (strA.charAt(i5) != 65533) {
                        }
                        i5++;
                    }
                    if (i2 != 0) {
                        return new BodyFilterResult.Skip("binary", l2);
                    }
                    buffer = new Buffer();
                    buffer.write(bArr2, 0, iIntValue);
                    logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.i = null;
                    logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.j = contentType4;
                    logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.k = null;
                    logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.l = null;
                    logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.m = null;
                    logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.n = buffer;
                    logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.o = buffer;
                    logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.p = i2;
                    logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.s = 3;
                    objM = ByteReadChannelOperationsKt.m(byteReadChannel2, logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1);
                    if (objM != coroutineSingletons) {
                        contentType3 = contentType4;
                        buffer2 = buffer;
                        buffer.J0((RawSource) objM);
                        if (contentType3 != null) {
                            charsetA3 = Charsets.a;
                        } else {
                            charsetA3 = Charsets.a;
                        }
                        return new BodyFilterResult.BufferContent(buffer2, charsetA3);
                    }
                }
            }
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.i = null;
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.j = contentType4;
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.k = null;
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.s = 1;
            objM = ByteReadChannelOperationsKt.m(byteReadChannel2, logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1);
            if (objM != coroutineSingletons) {
                contentType2 = contentType4;
                Buffer buffer6 = (Buffer) objM;
                charsetA2 = ContentTypesKt.a(contentType2);
                if (charsetA2 == null) {
                    charsetA2 = Charsets.a;
                }
                return new BodyFilterResult.BufferContent(buffer6, charsetA2);
            }
        } else {
            charsetA = contentType4 != null ? Charsets.a : Charsets.a;
            bArr = new byte[1024];
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.i = l;
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.j = contentType4;
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.k = byteReadChannel2;
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.l = charsetA;
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.m = bArr;
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.p = 0;
            logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.s = 2;
            objL = ByteReadChannelOperationsKt.l(byteReadChannel2, bArr, 1024, logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1);
            if (objL != coroutineSingletons) {
                obj = objL;
                charset = charsetA;
                bArr2 = bArr;
                l2 = l;
                i = 0;
                iIntValue = ((Number) obj).intValue();
                if (iIntValue < 1) {
                    return BodyFilterResult.Empty.a;
                }
                Buffer buffer7 = new Buffer();
                bArr2.getClass();
                buffer7.write(bArr2, 0, iIntValue);
                CharsetDecoder charsetDecoderNewDecoder3 = charset.newDecoder();
                charsetDecoderNewDecoder3.getClass();
                strA = EncodingKt.a(charsetDecoderNewDecoder3, buffer7);
                if (i != 0) {
                    i2 = i;
                    break;
                }
                length = strA.length();
                i3 = -1;
                while (i4 < length) {
                    strA.charAt(i4);
                    i3++;
                }
                length2 = strA.length();
                i5 = 0;
                while (true) {
                    if (i5 >= length2) {
                        i2 = i;
                        break;
                    }
                    if (strA.charAt(i5) != 65533) {
                    }
                    i5++;
                }
                if (i2 != 0) {
                    return new BodyFilterResult.Skip("binary", l2);
                }
                buffer = new Buffer();
                buffer.write(bArr2, 0, iIntValue);
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.i = null;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.j = contentType4;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.k = null;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.l = null;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.m = null;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.n = buffer;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.o = buffer;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.p = i2;
                logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1.s = 3;
                objM = ByteReadChannelOperationsKt.m(byteReadChannel2, logBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1);
                if (objM != coroutineSingletons) {
                    contentType3 = contentType4;
                    buffer2 = buffer;
                    buffer.J0((RawSource) objM);
                    if (contentType3 != null) {
                        charsetA3 = Charsets.a;
                    } else {
                        charsetA3 = Charsets.a;
                    }
                    return new BodyFilterResult.BufferContent(buffer2, charsetA3);
                }
            }
        }
        return coroutineSingletons;
    }
}
