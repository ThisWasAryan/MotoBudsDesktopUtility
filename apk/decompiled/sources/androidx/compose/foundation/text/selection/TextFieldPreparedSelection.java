package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.SetSelectionCommand;
import androidx.compose.ui.text.input.TextFieldValue;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/selection/TextFieldPreparedSelection;", "Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldPreparedSelection extends BaseTextPreparedSelection<TextFieldPreparedSelection> {
    public final TextFieldValue h;
    public final TextLayoutResultProxy i;

    public TextFieldPreparedSelection(TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResultProxy textLayoutResultProxy, TextPreparedSelectionState textPreparedSelectionState) {
        super(textFieldValue.a, textFieldValue.b, textLayoutResultProxy != null ? textLayoutResultProxy.a : null, offsetMapping, textPreparedSelectionState);
        this.h = textFieldValue;
        this.i = textLayoutResultProxy;
    }

    public final List m(Function1 function1) {
        if (!TextRange.c(this.f)) {
            return CollectionsKt.H(new CommitTextCommand("", 0), new SetSelectionCommand(TextRange.f(this.f), TextRange.f(this.f)));
        }
        EditCommand editCommand = (EditCommand) function1.i(this);
        if (editCommand != null) {
            return CollectionsKt.G(editCommand);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final int n(TextLayoutResultProxy textLayoutResultProxy, int i) {
        Rect rectR;
        LayoutCoordinates layoutCoordinates = textLayoutResultProxy.b;
        TextLayoutResult textLayoutResult = textLayoutResultProxy.a;
        if (layoutCoordinates == null) {
            rectR = Rect.e;
        } else {
            LayoutCoordinates layoutCoordinates2 = textLayoutResultProxy.c;
            rectR = layoutCoordinates2 != null ? layoutCoordinates2.r(layoutCoordinates, true) : null;
            if (rectR == null) {
                rectR = Rect.e;
            }
        }
        long j = this.h.b;
        int i2 = TextRange.c;
        OffsetMapping offsetMapping = this.d;
        Rect rectC = textLayoutResult.c(offsetMapping.b((int) (j & 4294967295L)));
        return offsetMapping.a(textLayoutResult.b.b(OffsetKt.a(rectC.a, (Size.b(rectR.e()) * i) + rectC.b)));
    }
}
