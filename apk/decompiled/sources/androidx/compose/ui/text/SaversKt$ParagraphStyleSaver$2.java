package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextIndent;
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
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/compose/ui/text/ParagraphStyle;", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SaversKt$ParagraphStyleSaver$2 extends Lambda implements Function1<Object, ParagraphStyle> {
    public static final SaversKt$ParagraphStyleSaver$2 g = new SaversKt$ParagraphStyleSaver$2(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        obj.getClass();
        List list = (List) obj;
        Object obj2 = list.get(0);
        TextIndent textIndent = null;
        TextAlign textAlign = obj2 != null ? (TextAlign) obj2 : null;
        textAlign.getClass();
        int i = textAlign.a;
        Object obj3 = list.get(1);
        TextDirection textDirection = obj3 != null ? (TextDirection) obj3 : null;
        textDirection.getClass();
        int i2 = textDirection.a;
        Object obj4 = list.get(2);
        TextUnitType[] textUnitTypeArr = TextUnit.b;
        SaverKt$Saver$1 saverKt$Saver$1 = SaversKt.p;
        Boolean bool = Boolean.FALSE;
        TextUnit textUnit = (Intrinsics.a(obj4, bool) || obj4 == null) ? null : (TextUnit) saverKt$Saver$1.b.i(obj4);
        textUnit.getClass();
        long j = textUnit.a;
        Object obj5 = list.get(3);
        TextIndent textIndent2 = TextIndent.c;
        SaverKt$Saver$1 saverKt$Saver$2 = SaversKt.j;
        if (!Intrinsics.a(obj5, bool) && obj5 != null) {
            textIndent = (TextIndent) saverKt$Saver$2.b.i(obj5);
        }
        return new ParagraphStyle(i, i2, j, textIndent, null, null, 0, Integer.MIN_VALUE, null);
    }
}
