package androidx.compose.animation;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/animation/EnterExitState;", "", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@ExperimentalAnimationApi
public final class EnterExitState {
    public static final EnterExitState f;
    public static final EnterExitState g;
    public static final EnterExitState h;
    public static final /* synthetic */ EnterExitState[] i;

    static {
        EnterExitState enterExitState = new EnterExitState("PreEnter", 0);
        f = enterExitState;
        EnterExitState enterExitState2 = new EnterExitState("Visible", 1);
        g = enterExitState2;
        EnterExitState enterExitState3 = new EnterExitState("PostExit", 2);
        h = enterExitState3;
        i = new EnterExitState[]{enterExitState, enterExitState2, enterExitState3};
    }

    public static EnterExitState valueOf(String str) {
        return (EnterExitState) Enum.valueOf(EnterExitState.class, str);
    }

    public static EnterExitState[] values() {
        return (EnterExitState[]) i.clone();
    }
}
