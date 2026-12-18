package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/HandleState;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class HandleState {
    public static final HandleState f;
    public static final HandleState g;
    public static final HandleState h;
    public static final /* synthetic */ HandleState[] i;

    static {
        HandleState handleState = new HandleState("None", 0);
        f = handleState;
        HandleState handleState2 = new HandleState("Selection", 1);
        g = handleState2;
        HandleState handleState3 = new HandleState("Cursor", 2);
        h = handleState3;
        i = new HandleState[]{handleState, handleState2, handleState3};
    }

    public static HandleState valueOf(String str) {
        return (HandleState) Enum.valueOf(HandleState.class, str);
    }

    public static HandleState[] values() {
        return (HandleState[]) i.clone();
    }
}
