package androidx.compose.ui.input.pointer;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SuspendingPointerInputFilterKt {
    public static final PointerEvent a = new PointerEvent(EmptyList.f, null);

    public static final Modifier a(Modifier modifier, Object obj, Function2 function2) {
        return modifier.K(new SuspendPointerInputElement(obj, null, null, function2, 6));
    }
}
