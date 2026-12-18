package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.semantics.CollectionInfo;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public interface LazyLayoutSemanticState {
    boolean a();

    default float b() {
        return (d() * 500) + c();
    }

    int c();

    int d();

    Object e(int i, Continuation continuation);

    Object f(float f, Continuation continuation);

    CollectionInfo g();

    default float h() {
        return a() ? b() + 100.0f : b();
    }
}
