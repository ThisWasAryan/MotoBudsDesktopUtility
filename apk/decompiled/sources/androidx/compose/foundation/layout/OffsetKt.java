package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectorInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OffsetKt {
    public static final Modifier a(Modifier modifier, final Function1 function1) {
        return modifier.K(new OffsetPxElement(function1, new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.OffsetKt$offset$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                ((InspectorInfo) obj).getClass();
                throw null;
            }
        }));
    }

    public static final Modifier b(Modifier modifier, float f, float f2) {
        return modifier.K(new OffsetElement(f, f2, new OffsetKt$offset$1(1)));
    }

    public static Modifier c(Modifier modifier, float f, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        return b(modifier, f, (i & 2) == 0 ? 7.0f : 0.0f);
    }
}
