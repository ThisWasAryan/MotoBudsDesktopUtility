package androidx.compose.foundation.text2.input.internal.undo;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/undo/TextEditType;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextEditType {
    public static final TextEditType f;
    public static final TextEditType g;
    public static final TextEditType h;
    public static final /* synthetic */ TextEditType[] i;

    static {
        TextEditType textEditType = new TextEditType("Insert", 0);
        f = textEditType;
        TextEditType textEditType2 = new TextEditType("Delete", 1);
        g = textEditType2;
        TextEditType textEditType3 = new TextEditType("Replace", 2);
        h = textEditType3;
        i = new TextEditType[]{textEditType, textEditType2, textEditType3};
    }

    public static TextEditType valueOf(String str) {
        return (TextEditType) Enum.valueOf(TextEditType.class, str);
    }

    public static TextEditType[] values() {
        return (TextEditType[]) i.clone();
    }
}
