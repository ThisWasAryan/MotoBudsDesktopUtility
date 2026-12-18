package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/selection/TextToolbarState;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextToolbarState {
    public static final TextToolbarState f;
    public static final TextToolbarState g;
    public static final TextToolbarState h;
    public static final /* synthetic */ TextToolbarState[] i;

    static {
        TextToolbarState textToolbarState = new TextToolbarState("None", 0);
        f = textToolbarState;
        TextToolbarState textToolbarState2 = new TextToolbarState("Cursor", 1);
        g = textToolbarState2;
        TextToolbarState textToolbarState3 = new TextToolbarState("Selection", 2);
        h = textToolbarState3;
        i = new TextToolbarState[]{textToolbarState, textToolbarState2, textToolbarState3};
    }

    public static TextToolbarState valueOf(String str) {
        return (TextToolbarState) Enum.valueOf(TextToolbarState.class, str);
    }

    public static TextToolbarState[] values() {
        return (TextToolbarState[]) i.clone();
    }
}
