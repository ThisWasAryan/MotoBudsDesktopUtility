package androidx.compose.ui.viewinterop;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class AndroidViewHolder$runUpdate$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ AndroidViewHolder g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$runUpdate$1(AndroidViewHolder androidViewHolder) {
        super(0);
        this.g = androidViewHolder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AndroidViewHolder androidViewHolder = this.g;
        if (androidViewHolder.j && androidViewHolder.isAttachedToWindow()) {
            androidViewHolder.getSnapshotObserver().b(androidViewHolder, AndroidViewHolder$Companion$OnCommitAffectingUpdate$1.g, androidViewHolder.getUpdate());
        }
        return Unit.a;
    }
}
