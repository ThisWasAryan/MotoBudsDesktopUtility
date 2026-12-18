package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonEncodingException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/JsonToJavaStreamWriter;", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class JsonToJavaStreamWriter implements InternalJsonWriter {
    public char[] a;

    public static void e(char[] cArr, int i) {
        if (i < 0) {
            j.x("count < 0");
            return;
        }
        if (i > cArr.length) {
            j.h(cArr.length, e3.p("count > string.length: ", i, " > "));
            return;
        }
        if (i > 0) {
            char c = cArr[0];
            if (c < 128 || c < 2048 || c < 55296 || c > 57343) {
                throw null;
            }
            char c2 = 1 < i ? cArr[1] : (char) 0;
            if (c <= 56319 && 56320 <= c2 && c2 >= 57344) {
                throw null;
            }
            throw null;
        }
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public final void a(char c) {
        if (c < 128 || c < 2048) {
            throw null;
        }
        if ((55296 <= c && c < 57344) || c < 0 || c <= 65535) {
            throw null;
        }
        throw new JsonEncodingException(e3.j("Unexpected code point: ", c, ". Check your strings for malformed UTF-8 sequences."), 6, null);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public final void b(String str) {
        byte b;
        str.getClass();
        d(0, str.length() + 2);
        char[] cArr = this.a;
        cArr[0] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, 1);
        int i = length + 1;
        int length2 = 1;
        while (length2 < i) {
            char c = cArr[length2];
            byte[] bArr = StringOpsKt.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length3 = str.length();
                for (int i2 = length2 - 1; i2 < length3; i2++) {
                    d(length2, 2);
                    char cCharAt = str.charAt(i2);
                    byte[] bArr2 = StringOpsKt.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i3 = length2 + 1;
                        this.a[length2] = cCharAt;
                        length2 = i3;
                    } else if (b == 1) {
                        String str2 = StringOpsKt.a[cCharAt];
                        str2.getClass();
                        d(length2, str2.length());
                        str2.getChars(0, str2.length(), this.a, length2);
                        length2 = str2.length() + length2;
                    } else {
                        char[] cArr2 = this.a;
                        cArr2[length2] = '\\';
                        cArr2[length2 + 1] = (char) b;
                        length2 += 2;
                    }
                }
                d(length2, 1);
                char[] cArr3 = this.a;
                cArr3[length2] = '\"';
                e(cArr3, length2 + 1);
                throw null;
            }
            length2++;
        }
        cArr[i] = '\"';
        e(cArr, length + 2);
        throw null;
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public final void c(String str) {
        str.getClass();
        int length = str.length();
        d(0, length);
        str.getChars(0, length, this.a, 0);
        e(this.a, length);
    }

    public final void d(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = this.a;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.a = Arrays.copyOf(cArr, i3);
        }
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public final void writeLong(long j) {
        c(String.valueOf(j));
    }
}
