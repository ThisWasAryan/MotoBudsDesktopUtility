package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.Stable;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/BottomAppBarStateImpl;", "Landroidx/compose/material3/BottomAppBarState;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@SourceDebugExtension
final class BottomAppBarStateImpl implements BottomAppBarState {
    public final ParcelableSnapshotMutableFloatState a;
    public final ParcelableSnapshotMutableFloatState b;
    public final ParcelableSnapshotMutableFloatState c;

    public BottomAppBarStateImpl(float f, float f2, float f3) {
        this.a = PrimitiveSnapshotStateKt.a(f);
        this.b = PrimitiveSnapshotStateKt.a(f3);
        this.c = PrimitiveSnapshotStateKt.a(f2);
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final float a() {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.a;
        if (parcelableSnapshotMutableFloatState.d() == 0.0f) {
            return 0.0f;
        }
        return this.c.d() / parcelableSnapshotMutableFloatState.d();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final float b() {
        return this.c.d();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final float c() {
        return this.b.d();
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final void d(float f) {
        this.c.l(RangesKt.b(f, this.a.d(), 0.0f));
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public final float e() {
        return this.a.d();
    }
}
