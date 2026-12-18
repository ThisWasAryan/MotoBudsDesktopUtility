package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/format/Padding;", "", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class Padding {
    public static final Padding f;
    public static final Padding g;
    public static final Padding h;
    public static final /* synthetic */ Padding[] i;
    public static final /* synthetic */ EnumEntries j;

    static {
        Padding padding = new Padding("NONE", 0);
        f = padding;
        Padding padding2 = new Padding("ZERO", 1);
        g = padding2;
        Padding padding3 = new Padding("SPACE", 2);
        h = padding3;
        Padding[] paddingArr = {padding, padding2, padding3};
        i = paddingArr;
        j = EnumEntriesKt.a(paddingArr);
    }

    public static Padding valueOf(String str) {
        return (Padding) Enum.valueOf(Padding.class, str);
    }

    public static Padding[] values() {
        return (Padding[]) i.clone();
    }
}
