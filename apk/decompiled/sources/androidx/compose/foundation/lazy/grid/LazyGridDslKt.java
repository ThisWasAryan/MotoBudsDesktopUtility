package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyGridDslKt {
    public static final void a(final GridCells.Fixed fixed, final Modifier modifier, final LazyGridState lazyGridState, PaddingValues paddingValues, final Arrangement.Vertical vertical, final Arrangement.Horizontal horizontal, FlingBehavior flingBehavior, boolean z, final Function1 function1, Composer composer, final int i) {
        int i2;
        boolean z2;
        FlingBehavior flingBehaviorA;
        final PaddingValues paddingValues2;
        final PaddingValues paddingValues3;
        final FlingBehavior flingBehavior2;
        final boolean z3;
        ComposerImpl composerImplO = composer.o(1485410512);
        int i3 = i | (composerImplO.I(fixed) ? 4 : 2) | (composerImplO.I(modifier) ? 32 : 16) | (composerImplO.I(lazyGridState) ? 256 : 128) | 104885248 | (composerImplO.k(function1) ? 536870912 : 268435456);
        if ((1533916891 & i3) == 306783378 && composerImplO.r()) {
            composerImplO.v();
            paddingValues3 = paddingValues;
            flingBehavior2 = flingBehavior;
            z3 = z;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                i2 = i3 & (-29360129);
                z2 = true;
                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                paddingValues2 = paddingValuesImpl;
            } else {
                composerImplO.v();
                i2 = i3 & (-29360129);
                paddingValues2 = paddingValues;
                flingBehaviorA = flingBehavior;
                z2 = z;
            }
            composerImplO.U();
            int i4 = i2 >> 3;
            composerImplO.e(1632454918);
            composerImplO.e(1618982084);
            boolean zI = composerImplO.I(fixed) | composerImplO.I(horizontal) | composerImplO.I(paddingValues2);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new GridSlotCache(new Function2<Density, Constraints, LazyGridSlots>(fixed, horizontal) { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$rememberColumnWidthSums$1$1
                    public final /* synthetic */ Arrangement.Horizontal h;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.h = horizontal;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Density density = (Density) obj;
                        long j = ((Constraints) obj2).a;
                        if (Constraints.i(j) == Integer.MAX_VALUE) {
                            j.x("LazyVerticalGrid's width should be bound by parent.");
                            return null;
                        }
                        PaddingValues paddingValues4 = this.g;
                        LayoutDirection layoutDirection = LayoutDirection.f;
                        int i5 = Constraints.i(j) - density.b1(PaddingKt.c(paddingValues4, layoutDirection) + PaddingKt.d(paddingValues4, layoutDirection));
                        Arrangement.Horizontal horizontal2 = this.h;
                        int iB1 = i5 - ((3 - 1) * density.b1(horizontal2.getD()));
                        int i6 = iB1 / 3;
                        int i7 = iB1 % 3;
                        ArrayList arrayList = new ArrayList(3);
                        int i8 = 0;
                        while (i8 < 3) {
                            arrayList.add(Integer.valueOf((i8 < i7 ? 1 : 0) + i6));
                            i8++;
                        }
                        int[] iArrJ0 = CollectionsKt.j0(arrayList);
                        int[] iArr = new int[iArrJ0.length];
                        horizontal2.c(density, i5, iArrJ0, layoutDirection, iArr);
                        return new LazyGridSlots(iArrJ0, iArr);
                    }
                });
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            composerImplO.T(false);
            LazyGridKt.a(modifier, lazyGridState, (LazyGridSlotsProvider) objF, paddingValues2, false, true, flingBehaviorA, z2, vertical, horizontal, function1, composerImplO, (i4 & 112) | (i4 & 14) | 196608 | 918580224, (i2 >> 27) & 14);
            paddingValues3 = paddingValues2;
            flingBehavior2 = flingBehaviorA;
            z3 = z2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(modifier, lazyGridState, paddingValues3, vertical, horizontal, flingBehavior2, z3, function1, i) { // from class: androidx.compose.foundation.lazy.grid.LazyGridDslKt$LazyVerticalGrid$1
                public final /* synthetic */ Modifier h;
                public final /* synthetic */ LazyGridState i;
                public final /* synthetic */ PaddingValues j;
                public final /* synthetic */ Arrangement.Vertical k;
                public final /* synthetic */ Arrangement.Horizontal l;
                public final /* synthetic */ FlingBehavior m;
                public final /* synthetic */ boolean n;
                public final /* synthetic */ Function1 o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(1769473);
                    LazyGridDslKt.a(this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}
