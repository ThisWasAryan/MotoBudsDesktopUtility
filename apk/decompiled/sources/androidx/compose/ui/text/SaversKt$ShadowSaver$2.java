package androidx.compose.ui.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/compose/ui/graphics/Shadow;", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SaversKt$ShadowSaver$2 extends Lambda implements Function1<Object, Shadow> {
    public static final SaversKt$ShadowSaver$2 g = new SaversKt$ShadowSaver$2(1);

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
        int i2 = Offset.e;
        Offset offset = (Intrinsics.a(obj3, bool) || obj3 == null) ? null : (Offset) SaversKt.q.b.i(obj3);
        offset.getClass();
        long j2 = offset.a;
        Object obj4 = list.get(2);
        Float f = obj4 != null ? (Float) obj4 : null;
        f.getClass();
        return new Shadow(j, j2, f.floatValue());
    }
}
