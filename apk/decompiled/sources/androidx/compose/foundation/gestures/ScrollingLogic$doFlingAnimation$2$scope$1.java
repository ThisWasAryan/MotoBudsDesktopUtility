package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/foundation/gestures/ScrollingLogic$doFlingAnimation$2$scope$1", "Landroidx/compose/foundation/gestures/ScrollScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ScrollingLogic$doFlingAnimation$2$scope$1 implements ScrollScope {
    public final /* synthetic */ ScrollingLogic a;
    public final /* synthetic */ Function1 b;

    public ScrollingLogic$doFlingAnimation$2$scope$1(ScrollingLogic scrollingLogic, Function1 function1) {
        this.a = scrollingLogic;
        this.b = function1;
    }

    @Override // androidx.compose.foundation.gestures.ScrollScope
    public final float a(float f) {
        ScrollingLogic scrollingLogic = this.a;
        long j = ((Offset) ((ScrollingLogic$doFlingAnimation$2$outerScopeScroll$1) this.b).i(new Offset(scrollingLogic.d(f)))).a;
        return scrollingLogic.b == Orientation.g ? Offset.d(j) : Offset.e(j);
    }
}
