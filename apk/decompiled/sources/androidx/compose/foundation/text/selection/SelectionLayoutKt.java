package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import defpackage.y5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SelectionLayoutKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[Direction.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final ResolvedTextDirection a(TextLayoutResult textLayoutResult, int i) {
        TextLayoutInput textLayoutInput = textLayoutResult.a;
        if (textLayoutInput.a.f.length() != 0) {
            int iG = textLayoutResult.g(i);
            if ((i != 0 && iG == textLayoutResult.g(i - 1)) || (i != textLayoutInput.a.f.length() && iG == textLayoutResult.g(i + 1))) {
                return textLayoutResult.a(i);
            }
        }
        return textLayoutResult.m(i);
    }

    public static final SelectionLayout b(TextLayoutResult textLayoutResult, int i, int i2, int i3, long j, boolean z, boolean z2) {
        Selection selection;
        if (z) {
            selection = null;
        } else {
            int i4 = TextRange.c;
            int i5 = (int) (j >> 32);
            int i6 = (int) (4294967295L & j);
            selection = new Selection(new Selection.AnchorInfo(a(textLayoutResult, i5), i5, 1L), new Selection.AnchorInfo(a(textLayoutResult, i6), i6, 1L), TextRange.g(j));
        }
        return new SingleSelectionLayout(z2, 1, 1, selection, new SelectableInfo(1L, 1, i, i2, i3, textLayoutResult));
    }

    public static final Direction c(Direction direction, Direction direction2) {
        int iOrdinal = direction2.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                int iOrdinal2 = direction.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        return Direction.g;
                    }
                    if (iOrdinal2 != 2) {
                        y5.d();
                        return null;
                    }
                }
            } else if (iOrdinal != 2) {
                y5.d();
                return null;
            }
            return Direction.h;
        }
        return Direction.f;
    }
}
