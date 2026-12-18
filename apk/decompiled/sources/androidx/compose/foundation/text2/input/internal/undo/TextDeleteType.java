package androidx.compose.foundation.text2.input.internal.undo;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/undo/TextDeleteType;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextDeleteType {
    public static final TextDeleteType f;
    public static final TextDeleteType g;
    public static final TextDeleteType h;
    public static final TextDeleteType i;
    public static final /* synthetic */ TextDeleteType[] j;

    static {
        TextDeleteType textDeleteType = new TextDeleteType("Start", 0);
        f = textDeleteType;
        TextDeleteType textDeleteType2 = new TextDeleteType("End", 1);
        g = textDeleteType2;
        TextDeleteType textDeleteType3 = new TextDeleteType("Inner", 2);
        h = textDeleteType3;
        TextDeleteType textDeleteType4 = new TextDeleteType("NotByUser", 3);
        i = textDeleteType4;
        j = new TextDeleteType[]{textDeleteType, textDeleteType2, textDeleteType3, textDeleteType4};
    }

    public static TextDeleteType valueOf(String str) {
        return (TextDeleteType) Enum.valueOf(TextDeleteType.class, str);
    }

    public static TextDeleteType[] values() {
        return (TextDeleteType[]) j.clone();
    }
}
