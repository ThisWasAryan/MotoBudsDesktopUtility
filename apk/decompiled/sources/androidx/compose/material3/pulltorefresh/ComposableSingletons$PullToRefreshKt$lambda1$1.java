package androidx.compose.material3.pulltorefresh;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "pullRefreshState", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "invoke", "(Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ComposableSingletons$PullToRefreshKt$lambda1$1 extends Lambda implements Function3<PullToRefreshState, Composer, Integer, Unit> {
    public static final ComposableSingletons$PullToRefreshKt$lambda1$1 g = new ComposableSingletons$PullToRefreshKt$lambda1$1(3);

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        PullToRefreshState pullToRefreshState = (PullToRefreshState) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.I(pullToRefreshState) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && composer.r()) {
            composer.v();
        } else {
            PullToRefreshDefaults.a.a(pullToRefreshState, null, 0L, composer, (iIntValue & 14) | 3072);
        }
        return Unit.a;
    }
}
