package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/node/OwnerSnapshotObserver;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class OwnerSnapshotObserver {
    public final SnapshotStateObserver a;
    public final Function1 b = OwnerSnapshotObserver$onCommitAffectingLookaheadMeasure$1.g;
    public final Function1 c = OwnerSnapshotObserver$onCommitAffectingMeasure$1.g;
    public final Function1 d = OwnerSnapshotObserver$onCommitAffectingSemantics$1.g;
    public final Function1 e = OwnerSnapshotObserver$onCommitAffectingLayout$1.g;
    public final Function1 f = OwnerSnapshotObserver$onCommitAffectingLayoutModifier$1.g;
    public final Function1 g = OwnerSnapshotObserver$onCommitAffectingLayoutModifierInLookahead$1.g;
    public final Function1 h = OwnerSnapshotObserver$onCommitAffectingLookahead$1.g;

    public OwnerSnapshotObserver(Function1 function1) {
        this.a = new SnapshotStateObserver(function1);
    }

    public final void a() {
        this.a.d(OwnerSnapshotObserver$clearInvalidObservations$1.g);
    }

    public final void b(OwnerScope ownerScope, Function1 function1, Function0 function0) {
        this.a.e(ownerScope, function1, function0);
    }
}
