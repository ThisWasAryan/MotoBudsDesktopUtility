package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/HttpHeadersMap;", "", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpHeadersMap {
    public final CharArrayBuilder a;
    public int b;
    public int c;
    public HeadersData d;

    public HttpHeadersMap(CharArrayBuilder charArrayBuilder) {
        charArrayBuilder.getClass();
        this.a = charArrayBuilder;
        this.d = (HeadersData) HttpHeadersMapKt.b.c0();
    }

    public final CharSequence a(String str) {
        if (this.b == 0) {
            return null;
        }
        AsciiCharTree asciiCharTree = CharsKt.a;
        int iAbs = Math.abs(CharsKt.a(0, str.length(), str));
        int i = this.c;
        while (true) {
            int i2 = iAbs % i;
            int i3 = i2 * 6;
            if (this.d.a(i3) == -1) {
                return null;
            }
            if (b(str, i3)) {
                return e(i3);
            }
            iAbs = i2 + 1;
            i = this.c;
        }
    }

    public final boolean b(CharSequence charSequence, int i) {
        int iA = this.d.a(i + 1);
        int iA2 = this.d.a(i + 2);
        AsciiCharTree asciiCharTree = CharsKt.a;
        CharArrayBuilder charArrayBuilder = this.a;
        charArrayBuilder.getClass();
        if (iA2 - iA != charSequence.length()) {
            return false;
        }
        for (int i2 = iA; i2 < iA2; i2++) {
            int iCharAt = charArrayBuilder.charAt(i2);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            int iCharAt2 = charSequence.charAt(i2 - iA);
            if (65 <= iCharAt2 && iCharAt2 < 91) {
                iCharAt2 += 32;
            }
            if (iCharAt != iCharAt2) {
                return false;
            }
        }
        return true;
    }

    public final void c(int i, int i2, int i3, int i4) {
        int i5;
        int i6 = this.b;
        double d = i6;
        int i7 = this.c;
        if (d >= ((double) i7) * 0.75d) {
            HeadersData headersData = this.d;
            this.b = 0;
            this.c = (i7 * 2) | 128;
            HeadersData headersData2 = (HeadersData) HttpHeadersMapKt.b.c0();
            int size = (headersData.a.size() * 2) | 1;
            for (int i8 = 0; i8 < size; i8++) {
                headersData2.a.add(HttpHeadersMapKt.a.c0());
            }
            this.d = headersData2;
            Iterator itH = SequencesKt.h(new HeadersData$headersStarts$1(headersData, null));
            while (itH.hasNext()) {
                int iIntValue = ((Number) itH.next()).intValue();
                c(headersData.a(iIntValue + 1), headersData.a(iIntValue + 2), headersData.a(iIntValue + 3), headersData.a(iIntValue + 4));
            }
            HttpHeadersMapKt.b.v1(headersData);
            if (i6 != this.b) {
                j.x("Failed requirement.");
                return;
            }
        }
        CharArrayBuilder charArrayBuilder = this.a;
        int iAbs = Math.abs(CharsKt.a(i, i2, charArrayBuilder));
        CharSequence charSequenceSubSequence = charArrayBuilder.subSequence(i, i2);
        int i9 = iAbs % this.c;
        int i10 = -1;
        while (true) {
            i5 = i9 * 6;
            if (this.d.a(i5) == -1) {
                break;
            }
            if (b(charSequenceSubSequence, i5)) {
                i10 = i9;
            }
            i9 = (i9 + 1) % this.c;
        }
        this.d.b(i5, iAbs);
        this.d.b(i5 + 1, i);
        this.d.b(i5 + 2, i2);
        this.d.b(i5 + 3, i3);
        this.d.b(i5 + 4, i4);
        this.d.b(i5 + 5, -1);
        if (i10 != -1) {
            this.d.b((i10 * 6) + 5, i9);
        }
        this.b++;
    }

    public final void d() {
        this.b = 0;
        this.c = 0;
        HttpHeadersMapKt$HeadersDataPool$1 httpHeadersMapKt$HeadersDataPool$1 = HttpHeadersMapKt.b;
        httpHeadersMapKt$HeadersDataPool$1.v1(this.d);
        this.d = (HeadersData) httpHeadersMapKt$HeadersDataPool$1.c0();
    }

    public final CharSequence e(int i) {
        return this.a.subSequence(this.d.a(i + 3), this.d.a(i + 4));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        HttpHeadersMapKt$IntArrayPool$1 httpHeadersMapKt$IntArrayPool$1 = HttpHeadersMapKt.a;
        HeadersData headersData = this.d;
        headersData.getClass();
        Iterator itH = SequencesKt.h(new HeadersData$headersStarts$1(headersData, null));
        while (itH.hasNext()) {
            int iIntValue = ((Number) itH.next()).intValue();
            sb.append((CharSequence) "");
            sb.append(this.a.subSequence(this.d.a(iIntValue + 1), this.d.a(iIntValue + 2)));
            sb.append((CharSequence) " => ");
            sb.append(e(iIntValue));
            sb.append((CharSequence) "\n");
        }
        return sb.toString();
    }
}
