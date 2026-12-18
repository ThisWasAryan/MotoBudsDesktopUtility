package kotlin.time;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class InstantKt {
    public static final int[] a = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    public static final int[] b = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
    public static final int[] c = {3, 6};
    public static final int[] d = {1, 2, 4, 5, 7, 8};

    public static final void a(StringBuilder sb, StringBuilder sb2, int i) {
        if (i < 10) {
            sb.append('0');
        }
        sb2.append(i);
    }

    public static final InstantParseResult.Failure b(CharSequence charSequence, String str, int i, Function1 function1) {
        char cCharAt = charSequence.charAt(i);
        if (((Boolean) function1.i(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return c("Expected " + str + ", but got '" + cCharAt + "' at position " + i, charSequence);
    }

    public static final InstantParseResult.Failure c(String str, CharSequence charSequence) {
        StringBuilder sbR = l.r(str, " when parsing an Instant from \"");
        sbR.append(e(charSequence, 64));
        sbR.append('\"');
        return new InstantParseResult.Failure(sbR.toString(), charSequence);
    }

    public static final int d(CharSequence charSequence, int i) {
        return (charSequence.charAt(i + 1) - '0') + ((charSequence.charAt(i) - '0') * 10);
    }

    public static final String e(CharSequence charSequence, int i) {
        if (charSequence.length() <= i) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i).toString() + "...";
    }
}
