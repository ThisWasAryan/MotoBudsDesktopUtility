package androidx.window.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/core/Version;", "", "Companion", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class Version implements Comparable<Version> {
    public static final Version k;
    public final int f;
    public final int g;
    public final int h;
    public final String i;
    public final Lazy j = LazyKt.b(new Function0<BigInteger>() { // from class: androidx.window.core.Version$bigInteger$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Version version = this.g;
            return BigInteger.valueOf(version.f).shiftLeft(32).or(BigInteger.valueOf(version.g)).shiftLeft(32).or(BigInteger.valueOf(version.h));
        }
    });

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/window/core/Version$Companion;", "", "", "VERSION_PATTERN_STRING", "Ljava/lang/String;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static Version a(String str) {
            String strGroup;
            if (str == null || StringsKt.B(str)) {
                return null;
            }
            Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
            if (!matcher.matches() || (strGroup = matcher.group(1)) == null) {
                return null;
            }
            int i = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null) {
                return null;
            }
            int i2 = Integer.parseInt(strGroup2);
            String strGroup3 = matcher.group(3);
            if (strGroup3 == null) {
                return null;
            }
            int i3 = Integer.parseInt(strGroup3);
            String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
            strGroup4.getClass();
            return new Version(strGroup4, i, i2, i3);
        }
    }

    static {
        new Version("", 0, 0, 0);
        k = new Version("", 0, 1, 0);
        new Version("", 1, 0, 0);
    }

    public Version(String str, int i, int i2, int i3) {
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Version version) {
        Version version2 = version;
        version2.getClass();
        Object value = this.j.getValue();
        value.getClass();
        Object value2 = version2.j.getValue();
        value2.getClass();
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Version)) {
            return false;
        }
        Version version = (Version) obj;
        return this.f == version.f && this.g == version.g && this.h == version.h;
    }

    public final int hashCode() {
        return ((((527 + this.f) * 31) + this.g) * 31) + this.h;
    }

    public final String toString() {
        String str = this.i;
        String strConcat = !StringsKt.B(str) ? "-".concat(str) : "";
        StringBuilder sb = new StringBuilder();
        sb.append(this.f);
        sb.append('.');
        sb.append(this.g);
        sb.append('.');
        return wa.g(sb, this.h, strConcat);
    }
}
