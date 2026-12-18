package coil3.size;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/size/RealViewSizeResolver;", "Landroid/view/View;", "T", "Lcoil3/size/ViewSizeResolver;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class RealViewSizeResolver<T extends View> implements ViewSizeResolver<T> {
    public final View b;

    public RealViewSizeResolver(View view) {
        this.b = view;
    }

    @Override // coil3.size.ViewSizeResolver
    /* JADX INFO: renamed from: d, reason: from getter */
    public final View getB() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RealViewSizeResolver) && Intrinsics.a(this.b, ((RealViewSizeResolver) obj).b);
    }

    @Override // coil3.size.ViewSizeResolver
    public final boolean h() {
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "RealViewSizeResolver(view=" + this.b + ", subtractPadding=true)";
    }
}
