package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MultiWidgetSelectionDelegateKt {
    public static final Direction a(Direction direction, Direction direction2, SelectionLayoutBuilder selectionLayoutBuilder, long j, Selection.AnchorInfo anchorInfo) {
        if (anchorInfo == null) {
            return SelectionLayoutKt.c(direction, direction2);
        }
        int iCompare = selectionLayoutBuilder.f.compare(Long.valueOf(anchorInfo.c), Long.valueOf(j));
        if (iCompare < 0) {
            return Direction.f;
        }
        return iCompare > 0 ? Direction.h : Direction.g;
    }

    public static final int b(long j, TextLayoutResult textLayoutResult) {
        if (Offset.e(j) <= 0.0f) {
            return 0;
        }
        float fE = Offset.e(j);
        MultiParagraph multiParagraph = textLayoutResult.b;
        return fE >= multiParagraph.e ? textLayoutResult.a.a.f.length() : multiParagraph.b(j);
    }
}
