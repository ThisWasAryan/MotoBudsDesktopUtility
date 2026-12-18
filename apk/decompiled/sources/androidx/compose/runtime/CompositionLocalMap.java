package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/CompositionLocalMap;", "", "Companion", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface CompositionLocalMap {
    public static final Companion a = Companion.a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/CompositionLocalMap$Companion;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
        public static final PersistentCompositionLocalHashMap b = PersistentCompositionLocalHashMap.k;
    }

    Object a(CompositionLocal compositionLocal);
}
