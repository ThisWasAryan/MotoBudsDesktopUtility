package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class CalendarModelKt {
    public static final DateInputFormat a(String str) {
        String strJ = StringsKt.J(StringsKt.M(new Regex("y{1,4}").g(new Regex("M{1,2}").g(new Regex("d{1,2}").g(new Regex("[^dMy/\\-.]").g(str, ""), "dd"), "MM"), "yyyy"), "My", "M/y"), ".");
        MatchResult matchResultA = new Regex("[/\\-.]").a(strJ);
        matchResultA.getClass();
        MatchGroup matchGroupC = matchResultA.getC().c(0);
        matchGroupC.getClass();
        int i = matchGroupC.b.f;
        return new DateInputFormat(strJ, strJ.substring(i, i + 1).charAt(0));
    }
}
