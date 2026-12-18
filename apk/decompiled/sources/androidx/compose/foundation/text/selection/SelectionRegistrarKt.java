package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class SelectionRegistrarKt {
    public static final DynamicProvidableCompositionLocal a = new DynamicProvidableCompositionLocal(SelectionRegistrarKt$LocalSelectionRegistrar$1.g);

    public static final boolean a(SelectionRegistrar selectionRegistrar, long j) {
        Map mapC = selectionRegistrar.c();
        if (mapC != null) {
            return mapC.containsKey(Long.valueOf(j));
        }
        return false;
    }
}
