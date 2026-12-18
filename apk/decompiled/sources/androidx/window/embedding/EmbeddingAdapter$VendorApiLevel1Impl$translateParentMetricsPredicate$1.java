package androidx.window.embedding;

import android.content.Context;
import android.view.WindowMetrics;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "windowMetrics", "Landroid/view/WindowMetrics;", "invoke", "(Landroid/view/WindowMetrics;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class EmbeddingAdapter$VendorApiLevel1Impl$translateParentMetricsPredicate$1 extends Lambda implements Function1<WindowMetrics, Boolean> {
    public final /* synthetic */ SplitRule g;
    public final /* synthetic */ Context h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbeddingAdapter$VendorApiLevel1Impl$translateParentMetricsPredicate$1(SplitRule splitRule, Context context) {
        super(1);
        this.g = splitRule;
        this.h = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        WindowMetrics windowMetrics = (WindowMetrics) obj;
        windowMetrics.getClass();
        return Boolean.valueOf(this.g.b(this.h, windowMetrics));
    }
}
