package kotlin.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.h9;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/text/Regex;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Serialized", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Regex implements Serializable {
    public final Pattern f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/text/Regex$Companion;", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/text/Regex$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Serialized implements Serializable {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/text/Regex$Serialized$Companion;", "", "", "serialVersionUID", "J", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }
    }

    public Regex(String str, int i) {
        RegexOption[] regexOptionArr = RegexOption.g;
        str.getClass();
        Pattern patternCompile = Pattern.compile(str, 66);
        patternCompile.getClass();
        this.f = patternCompile;
    }

    public static MatchResult b(Regex regex, String str) {
        regex.getClass();
        str.getClass();
        Matcher matcher = regex.f.matcher(str);
        matcher.getClass();
        if (matcher.find(0)) {
            return new MatcherMatchResult(matcher, str);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.text.a] */
    public static Sequence c(final Regex regex, final String str) {
        regex.getClass();
        str.getClass();
        if (str.length() >= 0) {
            return SequencesKt.g(new Function0() { // from class: kotlin.text.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Regex regex2 = this.f;
                    regex2.getClass();
                    CharSequence charSequence = str;
                    charSequence.getClass();
                    Matcher matcher = regex2.f.matcher(charSequence);
                    matcher.getClass();
                    if (matcher.find(0)) {
                        return new MatcherMatchResult(matcher, charSequence);
                    }
                    return null;
                }
            }, Regex$findAll$2.n);
        }
        h9.f(str.length(), e3.p("Start index out of bounds: ", 0, ", input length: "));
        return null;
    }

    public final MatchResult a(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.f.matcher(charSequence);
        matcher.getClass();
        if (matcher.find(0)) {
            return new MatcherMatchResult(matcher, charSequence);
        }
        return null;
    }

    public final MatchResult d(int i, String str) {
        str.getClass();
        Matcher matcherRegion = this.f.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            return new MatcherMatchResult(matcherRegion, str);
        }
        return null;
    }

    public final MatchResult e(String str) {
        str.getClass();
        Matcher matcher = this.f.matcher(str);
        matcher.getClass();
        if (matcher.matches()) {
            return new MatcherMatchResult(matcher, str);
        }
        return null;
    }

    public final boolean f(CharSequence charSequence) {
        charSequence.getClass();
        return this.f.matcher(charSequence).matches();
    }

    public final String g(String str, String str2) {
        str.getClass();
        String strReplaceAll = this.f.matcher(str).replaceAll(str2);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final List h(String str) {
        str.getClass();
        int iEnd = 0;
        StringsKt__StringsKt.h(0);
        Matcher matcher = this.f.matcher(str);
        if (!matcher.find()) {
            return CollectionsKt.G(str.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        do {
            arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
        } while (matcher.find());
        arrayList.add(str.subSequence(iEnd, str.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String string = this.f.toString();
        string.getClass();
        return string;
    }

    public Regex(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.f = patternCompile;
    }
}
