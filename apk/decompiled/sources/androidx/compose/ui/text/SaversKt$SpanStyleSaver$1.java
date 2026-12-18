package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/saveable/SaverScope;", "it", "Landroidx/compose/ui/text/SpanStyle;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SaversKt$SpanStyleSaver$1 extends Lambda implements Function2<SaverScope, SpanStyle, Object> {
    public static final SaversKt$SpanStyleSaver$1 g = new SaversKt$SpanStyleSaver$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SaverScope saverScope = (SaverScope) obj;
        SpanStyle spanStyle = (SpanStyle) obj2;
        Color color = new Color(spanStyle.a.getA());
        SaverKt$Saver$1 saverKt$Saver$1 = SaversKt.o;
        Object objA = SaversKt.a(color, saverKt$Saver$1, saverScope);
        TextUnit textUnit = new TextUnit(spanStyle.fontSize);
        SaverKt$Saver$1 saverKt$Saver$2 = SaversKt.p;
        Object objA2 = SaversKt.a(textUnit, saverKt$Saver$2, saverScope);
        FontWeight fontWeight = spanStyle.fontWeight;
        FontWeight fontWeight2 = FontWeight.g;
        Object objA3 = SaversKt.a(fontWeight, SaversKt.k, saverScope);
        FontStyle fontStyle = spanStyle.fontStyle;
        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
        String str = spanStyle.fontFeatureSettings;
        Object objA4 = SaversKt.a(new TextUnit(spanStyle.letterSpacing), saverKt$Saver$2, saverScope);
        Object objA5 = SaversKt.a(spanStyle.baselineShift, SaversKt.l, saverScope);
        Object objA6 = SaversKt.a(spanStyle.textGeometricTransform, SaversKt.i, saverScope);
        Object objA7 = SaversKt.a(spanStyle.localeList, SaversKt.r, saverScope);
        Object objA8 = SaversKt.a(new Color(spanStyle.l), saverKt$Saver$1, saverScope);
        Object objA9 = SaversKt.a(spanStyle.background, SaversKt.h, saverScope);
        Shadow shadow = spanStyle.shadow;
        Shadow shadow2 = Shadow.d;
        return CollectionsKt.j(objA, objA2, objA3, fontStyle, fontSynthesis, -1, str, objA4, objA5, objA6, objA7, objA8, objA9, SaversKt.a(shadow, SaversKt.n, saverScope));
    }
}
