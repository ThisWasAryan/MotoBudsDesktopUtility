package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public class StaticTextSelectionParams {
    public static final StaticTextSelectionParams c = new StaticTextSelectionParams(null, null);
    public final LayoutCoordinates a;
    public final TextLayoutResult b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public StaticTextSelectionParams(LayoutCoordinates layoutCoordinates, TextLayoutResult textLayoutResult) {
        this.a = layoutCoordinates;
        this.b = textLayoutResult;
    }

    public static StaticTextSelectionParams a(StaticTextSelectionParams staticTextSelectionParams, NodeCoordinator nodeCoordinator, TextLayoutResult textLayoutResult, int i) {
        LayoutCoordinates layoutCoordinates = nodeCoordinator;
        if ((i & 1) != 0) {
            layoutCoordinates = staticTextSelectionParams.a;
        }
        if ((i & 2) != 0) {
            textLayoutResult = staticTextSelectionParams.b;
        }
        return new StaticTextSelectionParams(layoutCoordinates, textLayoutResult);
    }
}
