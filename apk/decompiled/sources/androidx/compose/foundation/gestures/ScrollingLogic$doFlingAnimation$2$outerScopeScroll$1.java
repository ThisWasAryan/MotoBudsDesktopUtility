package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "Landroidx/compose/ui/geometry/Offset;", "delta", "invoke-MK-Hz9U", "(J)J"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ScrollingLogic$doFlingAnimation$2$outerScopeScroll$1 extends Lambda implements Function1<Offset, Offset> {
    public final /* synthetic */ ScrollingLogic g;
    public final /* synthetic */ ScrollScope h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$doFlingAnimation$2$outerScopeScroll$1(ScrollingLogic scrollingLogic, ScrollScope scrollScope) {
        super(1);
        this.g = scrollingLogic;
        this.h = scrollScope;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        long jH = ((Offset) obj).a;
        ScrollingLogic scrollingLogic = this.g;
        if (scrollingLogic.d) {
            jH = Offset.h(-1.0f, jH);
        }
        long jA = scrollingLogic.a(this.h, jH, 2);
        if (scrollingLogic.d) {
            jA = Offset.h(-1.0f, jA);
        }
        return new Offset(jA);
    }
}
