package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/compose/ui/text/AnnotatedString;", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SaversKt$AnnotatedStringSaver$2 extends Lambda implements Function1<Object, AnnotatedString> {
    public static final SaversKt$AnnotatedStringSaver$2 g = new SaversKt$AnnotatedStringSaver$2(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        obj.getClass();
        List list = (List) obj;
        Object obj2 = list.get(1);
        SaverKt$Saver$1 saverKt$Saver$1 = SaversKt.b;
        Boolean bool = Boolean.FALSE;
        List list2 = null;
        List list3 = (Intrinsics.a(obj2, bool) || obj2 == null) ? null : (List) saverKt$Saver$1.b.i(obj2);
        Object obj3 = list.get(2);
        List list4 = (Intrinsics.a(obj3, bool) || obj3 == null) ? null : (List) saverKt$Saver$1.b.i(obj3);
        Object obj4 = list.get(0);
        String str = obj4 != null ? (String) obj4 : null;
        str.getClass();
        if (list3 == null || list3.isEmpty()) {
            list3 = null;
        }
        if (list4 == null || list4.isEmpty()) {
            list4 = null;
        }
        Object obj5 = list.get(3);
        if (!Intrinsics.a(obj5, bool) && obj5 != null) {
            list2 = (List) saverKt$Saver$1.b.i(obj5);
        }
        return new AnnotatedString(str, list3, list4, list2);
    }
}
