package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "Landroidx/compose/ui/text/TextRange;", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "it", "", "getBoundary-fzxv0v0", "(Landroidx/compose/foundation/text/selection/SelectableInfo;I)J"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SelectionAdjustment$Companion$Paragraph$1$1 implements BoundaryFunction {
    public static final SelectionAdjustment$Companion$Paragraph$1$1 a = new SelectionAdjustment$Companion$Paragraph$1$1();

    @Override // androidx.compose.foundation.text.selection.BoundaryFunction
    public final long a(SelectableInfo selectableInfo, int i) {
        String str = selectableInfo.f.a.a.f;
        return TextRangeKt.a(StringHelpersKt.b(str, i), StringHelpersKt.a(str, i));
    }
}
