package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.y5;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.MutableRange;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.CountedByteReadChannel;
import io.ktor.utils.io.core.StringsKt;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlinx.io.bytestring.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http-cio"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class MultipartKt {
    public static final ByteString a;
    public static final ByteString b;

    static {
        byte[] bArrB = StringsKt.b("\r\n", Charsets.a);
        a = new ByteString(bArrB, 0, bArrB.length);
        b = new ByteString(new byte[]{45, 45});
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a5, code lost:
    
        if (r5.g(r6) == r7) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(kotlinx.io.bytestring.ByteString r29, io.ktor.utils.io.CountedByteReadChannel r30, io.ktor.utils.io.ByteChannel r31, io.ktor.http.cio.HttpHeadersMap r32, long r33, kotlin.coroutines.jvm.internal.ContinuationImpl r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.a(kotlinx.io.bytestring.ByteString, io.ktor.utils.io.CountedByteReadChannel, io.ktor.utils.io.ByteChannel, io.ktor.http.cio.HttpHeadersMap, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(CountedByteReadChannel countedByteReadChannel, ContinuationImpl continuationImpl) throws Throwable {
        MultipartKt$parsePartHeadersImpl$1 multipartKt$parsePartHeadersImpl$1;
        Throwable th;
        CharArrayBuilder charArrayBuilder;
        if (continuationImpl instanceof MultipartKt$parsePartHeadersImpl$1) {
            multipartKt$parsePartHeadersImpl$1 = (MultipartKt$parsePartHeadersImpl$1) continuationImpl;
            int i = multipartKt$parsePartHeadersImpl$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                multipartKt$parsePartHeadersImpl$1.k = i - Integer.MIN_VALUE;
            } else {
                multipartKt$parsePartHeadersImpl$1 = new MultipartKt$parsePartHeadersImpl$1(continuationImpl);
            }
        } else {
            multipartKt$parsePartHeadersImpl$1 = new MultipartKt$parsePartHeadersImpl$1(continuationImpl);
        }
        Object obj = multipartKt$parsePartHeadersImpl$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = multipartKt$parsePartHeadersImpl$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder();
            try {
                multipartKt$parsePartHeadersImpl$1.i = charArrayBuilder2;
                multipartKt$parsePartHeadersImpl$1.k = 1;
                Object objC = HttpParserKt.c(countedByteReadChannel, charArrayBuilder2, new MutableRange(), multipartKt$parsePartHeadersImpl$1);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objC;
                charArrayBuilder = charArrayBuilder2;
            } catch (Throwable th2) {
                th = th2;
                charArrayBuilder = charArrayBuilder2;
                charArrayBuilder.h();
                throw th;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charArrayBuilder = multipartKt$parsePartHeadersImpl$1.i;
            try {
                ResultKt.b(obj);
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder.h();
                throw th;
            }
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) obj;
        if (httpHeadersMap != null) {
            return httpHeadersMap;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    public static final void c(Ref.IntRef intRef, byte[] bArr, byte b2) throws IOException {
        int i = intRef.f;
        if (i >= bArr.length) {
            y5.j("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        } else {
            intRef.f = i + 1;
            bArr[i] = b2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(ByteReadChannel byteReadChannel, ByteString byteString, ContinuationImpl continuationImpl) {
        MultipartKt$skipIfFoundReadCount$1 multipartKt$skipIfFoundReadCount$1;
        if (continuationImpl instanceof MultipartKt$skipIfFoundReadCount$1) {
            multipartKt$skipIfFoundReadCount$1 = (MultipartKt$skipIfFoundReadCount$1) continuationImpl;
            int i = multipartKt$skipIfFoundReadCount$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                multipartKt$skipIfFoundReadCount$1.k = i - Integer.MIN_VALUE;
            } else {
                multipartKt$skipIfFoundReadCount$1 = new MultipartKt$skipIfFoundReadCount$1(continuationImpl);
            }
        } else {
            multipartKt$skipIfFoundReadCount$1 = new MultipartKt$skipIfFoundReadCount$1(continuationImpl);
        }
        Object objC = multipartKt$skipIfFoundReadCount$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = multipartKt$skipIfFoundReadCount$1.k;
        if (i2 == 0) {
            ResultKt.b(objC);
            multipartKt$skipIfFoundReadCount$1.i = byteString;
            multipartKt$skipIfFoundReadCount$1.k = 1;
            objC = ByteReadChannelOperationsKt.C(byteReadChannel, byteString, multipartKt$skipIfFoundReadCount$1);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteString = multipartKt$skipIfFoundReadCount$1.i;
            ResultKt.b(objC);
        }
        return new Long(((Boolean) objC).booleanValue() ? byteString.f.length : 0L);
    }
}
