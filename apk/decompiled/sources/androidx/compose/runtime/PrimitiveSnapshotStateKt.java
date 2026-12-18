package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt"}, k = 4, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class PrimitiveSnapshotStateKt {
    public static final ParcelableSnapshotMutableFloatState a(float f) {
        Lazy lazy = ActualAndroid_androidKt.a;
        return new ParcelableSnapshotMutableFloatState(f);
    }
}
