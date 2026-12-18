package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.text.input.TextInputSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/TextFieldDelegate;", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextFieldDelegate {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/TextFieldDelegate$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static void a(TextFieldValue textFieldValue, TextDelegate textDelegate, TextLayoutResult textLayoutResult, LayoutCoordinates layoutCoordinates, TextInputSession textInputSession, boolean z, OffsetMapping offsetMapping) {
            Rect rectB;
            android.graphics.Rect rect;
            if (z) {
                int iB = offsetMapping.b(TextRange.e(textFieldValue.b));
                if (iB < textLayoutResult.a.a.f.length()) {
                    rectB = textLayoutResult.b(iB);
                } else {
                    rectB = iB != 0 ? textLayoutResult.b(iB - 1) : new Rect(0.0f, 0.0f, 1.0f, (int) (TextFieldDelegateKt.a(textDelegate.b, textDelegate.g, textDelegate.h, TextFieldDelegateKt.a, 1) & 4294967295L));
                }
                long jL = layoutCoordinates.L(OffsetKt.a(rectB.a, rectB.b));
                Rect rectA = RectKt.a(OffsetKt.a(Offset.d(jL), Offset.e(jL)), SizeKt.a(rectB.g(), rectB.d()));
                if (Intrinsics.a((TextInputSession) textInputSession.a.b.get(), textInputSession)) {
                    TextInputServiceAndroid textInputServiceAndroid = textInputSession.b;
                    textInputServiceAndroid.k = new android.graphics.Rect(MathKt.b(rectA.a), MathKt.b(rectA.b), MathKt.b(rectA.c), MathKt.b(rectA.d));
                    if (!textInputServiceAndroid.i.isEmpty() || (rect = textInputServiceAndroid.k) == null) {
                        return;
                    }
                    textInputServiceAndroid.a.requestRectangleOnScreen(new android.graphics.Rect(rect));
                }
            }
        }
    }
}
