package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/compose/ui/text/SpanStyle;", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SaversKt$SpanStyleSaver$2 extends Lambda implements Function1<Object, SpanStyle> {
    public static final SaversKt$SpanStyleSaver$2 g = new SaversKt$SpanStyleSaver$2(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        obj.getClass();
        List list = (List) obj;
        Object obj2 = list.get(0);
        int i = Color.h;
        SaverKt$Saver$1 saverKt$Saver$1 = SaversKt.o;
        Boolean bool = Boolean.FALSE;
        Color color = (Intrinsics.a(obj2, bool) || obj2 == null) ? null : (Color) saverKt$Saver$1.b.i(obj2);
        color.getClass();
        long j = color.a;
        Object obj3 = list.get(1);
        TextUnitType[] textUnitTypeArr = TextUnit.b;
        SaverKt$Saver$1 saverKt$Saver$2 = SaversKt.p;
        TextUnit textUnit = (Intrinsics.a(obj3, bool) || obj3 == null) ? null : (TextUnit) saverKt$Saver$2.b.i(obj3);
        textUnit.getClass();
        long j2 = textUnit.a;
        Object obj4 = list.get(2);
        FontWeight fontWeight = FontWeight.g;
        FontWeight fontWeight2 = (Intrinsics.a(obj4, bool) || obj4 == null) ? null : (FontWeight) SaversKt.k.b.i(obj4);
        Object obj5 = list.get(3);
        FontStyle fontStyle = obj5 != null ? (FontStyle) obj5 : null;
        Object obj6 = list.get(4);
        FontSynthesis fontSynthesis = obj6 != null ? (FontSynthesis) obj6 : null;
        Object obj7 = list.get(6);
        String str = obj7 != null ? (String) obj7 : null;
        Object obj8 = list.get(7);
        TextUnit textUnit2 = (Intrinsics.a(obj8, bool) || obj8 == null) ? null : (TextUnit) saverKt$Saver$2.b.i(obj8);
        textUnit2.getClass();
        long j3 = textUnit2.a;
        Object obj9 = list.get(8);
        BaselineShift baselineShift = (Intrinsics.a(obj9, bool) || obj9 == null) ? null : (BaselineShift) SaversKt.l.b.i(obj9);
        Object obj10 = list.get(9);
        TextGeometricTransform textGeometricTransform = (Intrinsics.a(obj10, bool) || obj10 == null) ? null : (TextGeometricTransform) SaversKt.i.b.i(obj10);
        Object obj11 = list.get(10);
        TextGeometricTransform textGeometricTransform2 = textGeometricTransform;
        LocaleList localeList = (Intrinsics.a(obj11, bool) || obj11 == null) ? null : (LocaleList) SaversKt.r.b.i(obj11);
        Object obj12 = list.get(11);
        Color color2 = (Intrinsics.a(obj12, bool) || obj12 == null) ? null : (Color) saverKt$Saver$1.b.i(obj12);
        color2.getClass();
        LocaleList localeList2 = localeList;
        FontWeight fontWeight3 = fontWeight2;
        long j4 = color2.a;
        Object obj13 = list.get(12);
        TextDecoration textDecoration = (Intrinsics.a(obj13, bool) || obj13 == null) ? null : (TextDecoration) SaversKt.h.b.i(obj13);
        Object obj14 = list.get(13);
        Shadow shadow = Shadow.d;
        return new SpanStyle(j, j2, fontWeight3, fontStyle, fontSynthesis, (FontFamily) null, str, j3, baselineShift, textGeometricTransform2, localeList2, j4, textDecoration, (Intrinsics.a(obj14, bool) || obj14 == null) ? null : (Shadow) SaversKt.n.b.i(obj14), 49184);
    }
}
