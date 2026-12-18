package androidx.window.embedding;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.reflection.Consumer2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"Landroidx/window/embedding/OverlayControllerActivityStackConsumer;", "Landroidx/window/reflection/Consumer2;", "", "Landroidx/window/extensions/embedding/ActivityStack;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class OverlayControllerActivityStackConsumer implements Consumer2<List<? extends androidx.window.extensions.embedding.ActivityStack>> {
    public final Function1 f;

    public OverlayControllerActivityStackConsumer(Function1 function1) {
        this.f = function1;
    }

    @Override // androidx.window.reflection.Consumer2
    public final void accept(List<? extends androidx.window.extensions.embedding.ActivityStack> list) {
        List<? extends androidx.window.extensions.embedding.ActivityStack> list2 = list;
        list2.getClass();
        ((OverlayControllerImpl$consumer$1) this.f).i(list2);
    }
}
