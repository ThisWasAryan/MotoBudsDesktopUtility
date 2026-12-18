package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.f1;
import defpackage.h9;
import defpackage.k;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.http.cio.internals.MutableRange;
import io.ktor.http.cio.internals.TokenizerKt;
import io.ktor.utils.io.LineEndingMode;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http-cio"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpParserKt {
    public static final Set a = ArraysKt.Z(new Character[]{'/', '?', '#', '@'});
    public static final AsciiCharTree b;

    static {
        List list = LineEndingMode.b;
        b = AsciiCharTree.Companion.a(CollectionsKt.H("HTTP/1.0", "HTTP/1.1"), new k(5), new f1(0));
    }

    public static final void a(CharArrayBuilder charArrayBuilder, char c) {
        throw new ParserException("Character with code " + (c & 255) + " is not allowed in header names, \n" + ((Object) charArrayBuilder));
    }

    public static final int b(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        int i = mutableRange.b;
        for (int i2 = mutableRange.a; i2 < i; i2++) {
            char cCharAt = charArrayBuilder.charAt(i2);
            if (cCharAt == ':' && i2 != mutableRange.a) {
                mutableRange.a = i2 + 1;
                return i2;
            }
            if (Intrinsics.b(cCharAt, 32) <= 0 || StringsKt.n("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                int i3 = mutableRange.a;
                if (cCharAt == ':') {
                    throw new ParserException("Empty header names are not allowed as per RFC7230.");
                }
                if (i2 == i3) {
                    throw new ParserException("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.");
                }
                a(charArrayBuilder, cCharAt);
                throw null;
            }
        }
        throw new ParserException("No colon in HTTP header in " + charArrayBuilder.subSequence(mutableRange.a, mutableRange.b).toString() + " in builder: \n" + ((Object) charArrayBuilder));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:23:0x006b, B:25:0x0077, B:29:0x007f, B:33:0x008c, B:36:0x0098, B:39:0x00a4, B:41:0x00a9, B:57:0x00d9, B:19:0x0055, B:44:0x00b2, B:53:0x00c8, B:54:0x00cb, B:55:0x00cc, B:56:0x00d1, B:58:0x00e7, B:59:0x00ee, B:60:0x00ef, B:62:0x00f7), top: B:66:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007f A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:23:0x006b, B:25:0x0077, B:29:0x007f, B:33:0x008c, B:36:0x0098, B:39:0x00a4, B:41:0x00a9, B:57:0x00d9, B:19:0x0055, B:44:0x00b2, B:53:0x00c8, B:54:0x00cb, B:55:0x00cc, B:56:0x00d1, B:58:0x00e7, B:59:0x00ee, B:60:0x00ef, B:62:0x00f7), top: B:66:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:23:0x006b, B:25:0x0077, B:29:0x007f, B:33:0x008c, B:36:0x0098, B:39:0x00a4, B:41:0x00a9, B:57:0x00d9, B:19:0x0055, B:44:0x00b2, B:53:0x00c8, B:54:0x00cb, B:55:0x00cc, B:56:0x00d1, B:58:0x00e7, B:59:0x00ee, B:60:0x00ef, B:62:0x00f7), top: B:66:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0098 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:23:0x006b, B:25:0x0077, B:29:0x007f, B:33:0x008c, B:36:0x0098, B:39:0x00a4, B:41:0x00a9, B:57:0x00d9, B:19:0x0055, B:44:0x00b2, B:53:0x00c8, B:54:0x00cb, B:55:0x00cc, B:56:0x00d1, B:58:0x00e7, B:59:0x00ee, B:60:0x00ef, B:62:0x00f7), top: B:66:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:23:0x006b, B:25:0x0077, B:29:0x007f, B:33:0x008c, B:36:0x0098, B:39:0x00a4, B:41:0x00a9, B:57:0x00d9, B:19:0x0055, B:44:0x00b2, B:53:0x00c8, B:54:0x00cb, B:55:0x00cc, B:56:0x00d1, B:58:0x00e7, B:59:0x00ee, B:60:0x00ef, B:62:0x00f7), top: B:66:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:23:0x006b, B:25:0x0077, B:29:0x007f, B:33:0x008c, B:36:0x0098, B:39:0x00a4, B:41:0x00a9, B:57:0x00d9, B:19:0x0055, B:44:0x00b2, B:53:0x00c8, B:54:0x00cb, B:55:0x00cc, B:56:0x00d1, B:58:0x00e7, B:59:0x00ee, B:60:0x00ef, B:62:0x00f7), top: B:66:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00a4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0066 -> B:66:0x006b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(io.ktor.utils.io.ByteReadChannel r17, io.ktor.http.cio.internals.CharArrayBuilder r18, io.ktor.http.cio.internals.MutableRange r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpParserKt.c(io.ktor.utils.io.ByteReadChannel, io.ktor.http.cio.internals.CharArrayBuilder, io.ktor.http.cio.internals.MutableRange, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final HttpMethod d(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        TokenizerKt.b(charArrayBuilder, mutableRange);
        HttpMethod httpMethod = (HttpMethod) CollectionsKt.X(AsciiCharTree.a(CharsKt.a, charArrayBuilder, mutableRange.a, mutableRange.b, new f1(12)));
        if (httpMethod != null) {
            mutableRange.a = httpMethod.a.length() + mutableRange.a;
            return httpMethod;
        }
        int iA = TokenizerKt.a(charArrayBuilder, mutableRange);
        CharSequence charSequenceSubSequence = charArrayBuilder.subSequence(mutableRange.a, iA);
        mutableRange.a = iA;
        return new HttpMethod(charSequenceSubSequence.toString());
    }

    public static final int e(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        TokenizerKt.b(charArrayBuilder, mutableRange);
        int i = mutableRange.b;
        int i2 = 0;
        for (int i3 = mutableRange.a; i3 < i; i3++) {
            char cCharAt = charArrayBuilder.charAt(i3);
            if (cCharAt == ' ') {
                if (i2 >= 100 && i2 <= 999) {
                    i = i3;
                    break;
                }
                throw new ParserException(e3.i("Status-code must be 3-digit. Status received: ", i2, '.'));
            }
            if ('0' > cCharAt || cCharAt >= ':') {
                throw new NumberFormatException("Illegal digit " + cCharAt + " in status code " + charArrayBuilder.subSequence(mutableRange.a, TokenizerKt.a(charArrayBuilder, mutableRange)).toString());
            }
            i2 = (i2 * 10) + (cCharAt - '0');
        }
        mutableRange.a = i;
        return i2;
    }

    public static final String f(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        TokenizerKt.b(charArrayBuilder, mutableRange);
        int i = mutableRange.a;
        int i2 = mutableRange.b;
        if (i >= i2) {
            h9.t(charArrayBuilder, "Failed to parse version: ");
            return null;
        }
        String str = (String) CollectionsKt.X(AsciiCharTree.a(b, charArrayBuilder, i, i2, new f1(13)));
        if (str != null) {
            mutableRange.a = str.length() + mutableRange.a;
            return str;
        }
        int iA = TokenizerKt.a(charArrayBuilder, mutableRange);
        CharSequence charSequenceSubSequence = charArrayBuilder.subSequence(mutableRange.a, iA);
        mutableRange.a = iA;
        throw new ParserException("Unsupported HTTP version: " + ((Object) charSequenceSubSequence));
    }

    public static final void g(CharSequence charSequence) {
        if (StringsKt.v(":", charSequence)) {
            throw new ParserException("Host header with ':' should contains port: " + ((Object) charSequence));
        }
        for (int i = 0; i < charSequence.length(); i++) {
            Character chValueOf = Character.valueOf(charSequence.charAt(i));
            Set set = a;
            if (set.contains(chValueOf)) {
                throw new ParserException("Host cannot contain any of the following symbols: " + set);
            }
        }
    }
}
