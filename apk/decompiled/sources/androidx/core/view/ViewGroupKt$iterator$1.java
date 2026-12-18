package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/core/view/ViewGroupKt$iterator$1", "", "Landroid/view/View;", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class ViewGroupKt$iterator$1 implements Iterator<View>, KMutableIterator {
    public int f;
    public final /* synthetic */ ViewGroup g;

    public ViewGroupKt$iterator$1(ViewGroup viewGroup) {
        this.g = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f < this.g.getChildCount();
    }

    @Override // java.util.Iterator
    public final View next() {
        int i = this.f;
        this.f = i + 1;
        View childAt = this.g.getChildAt(i);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.f - 1;
        this.f = i;
        this.g.removeViewAt(i);
    }
}
