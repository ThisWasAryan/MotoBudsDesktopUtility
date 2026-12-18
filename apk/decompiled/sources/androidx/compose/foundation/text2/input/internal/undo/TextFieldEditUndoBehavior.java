package androidx.compose.foundation.text2.input.internal.undo;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/undo/TextFieldEditUndoBehavior;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextFieldEditUndoBehavior {
    public static final TextFieldEditUndoBehavior f;
    public static final TextFieldEditUndoBehavior g;
    public static final /* synthetic */ TextFieldEditUndoBehavior[] h;

    static {
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = new TextFieldEditUndoBehavior("MergeIfPossible", 0);
        f = textFieldEditUndoBehavior;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior2 = new TextFieldEditUndoBehavior("ClearHistory", 1);
        TextFieldEditUndoBehavior textFieldEditUndoBehavior3 = new TextFieldEditUndoBehavior("NeverMerge", 2);
        g = textFieldEditUndoBehavior3;
        h = new TextFieldEditUndoBehavior[]{textFieldEditUndoBehavior, textFieldEditUndoBehavior2, textFieldEditUndoBehavior3};
    }

    public static TextFieldEditUndoBehavior valueOf(String str) {
        return (TextFieldEditUndoBehavior) Enum.valueOf(TextFieldEditUndoBehavior.class, str);
    }

    public static TextFieldEditUndoBehavior[] values() {
        return (TextFieldEditUndoBehavior[]) h.clone();
    }
}
