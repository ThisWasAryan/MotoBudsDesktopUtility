package androidx.os;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/savedstate/SavedStateWriterKt__SavedStateWriter_androidKt"}, k = 4, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class SavedStateWriterKt {
    public static final ArrayList a(List list) {
        list.getClass();
        return list instanceof ArrayList ? (ArrayList) list : new ArrayList(list);
    }
}
