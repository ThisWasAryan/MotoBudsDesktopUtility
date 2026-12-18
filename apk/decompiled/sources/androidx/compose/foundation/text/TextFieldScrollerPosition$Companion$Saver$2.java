package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "restored", "", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextFieldScrollerPosition$Companion$Saver$2 extends Lambda implements Function1<List<? extends Object>, TextFieldScrollerPosition> {
    public static final TextFieldScrollerPosition$Companion$Saver$2 g = new TextFieldScrollerPosition$Companion$Saver$2(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(1);
        obj2.getClass();
        Orientation orientation = ((Boolean) obj2).booleanValue() ? Orientation.f : Orientation.g;
        Object obj3 = list.get(0);
        obj3.getClass();
        return new TextFieldScrollerPosition(orientation, ((Float) obj3).floatValue());
    }
}
