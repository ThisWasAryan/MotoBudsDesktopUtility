package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.layout.PinnableContainer;
import androidx.compose.ui.layout.PinnableContainerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyLayoutPinnableItemKt {
    public static final void a(final Object obj, final int i, final LazyLayoutPinnedItemList lazyLayoutPinnedItemList, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i2) {
        ComposerImpl composerImplO = composer.o(-2079116560);
        composerImplO.e(511388516);
        boolean zI = composerImplO.I(obj) | composerImplO.I(lazyLayoutPinnedItemList);
        Object objF = composerImplO.f();
        Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
        if (zI || objF == composer$Companion$Empty$1) {
            objF = new LazyLayoutPinnableItem(obj, lazyLayoutPinnedItemList);
            composerImplO.C(objF);
        }
        composerImplO.T(false);
        final LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) objF;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = lazyLayoutPinnableItem.c;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = lazyLayoutPinnableItem.e;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = lazyLayoutPinnableItem.f;
        parcelableSnapshotMutableIntState.m(i);
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = PinnableContainerKt.a;
        PinnableContainer pinnableContainer = (PinnableContainer) composerImplO.w(dynamicProvidableCompositionLocal);
        Snapshot snapshotA = Snapshot.Companion.a();
        try {
            Snapshot snapshotJ = snapshotA.j();
            try {
                if (pinnableContainer != ((PinnableContainer) parcelableSnapshotMutableState2.getF())) {
                    parcelableSnapshotMutableState2.setValue(pinnableContainer);
                    if (lazyLayoutPinnableItem.d.f() > 0) {
                        PinnableContainer.PinnedHandle pinnedHandle = (PinnableContainer.PinnedHandle) parcelableSnapshotMutableState.getF();
                        if (pinnedHandle != null) {
                            pinnedHandle.c();
                        }
                        parcelableSnapshotMutableState.setValue(pinnableContainer != null ? pinnableContainer.a() : null);
                    }
                }
                Snapshot.p(snapshotJ);
                snapshotA.c();
                composerImplO.e(1161125085);
                boolean zI2 = composerImplO.I(lazyLayoutPinnableItem);
                Object objF2 = composerImplO.f();
                if (zI2 || objF2 == composer$Companion$Empty$1) {
                    objF2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj2) {
                            final LazyLayoutPinnableItem lazyLayoutPinnableItem2 = lazyLayoutPinnableItem;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$1$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public final void b() {
                                    LazyLayoutPinnableItem lazyLayoutPinnableItem3 = lazyLayoutPinnableItem2;
                                    int iF = lazyLayoutPinnableItem3.d.f();
                                    for (int i3 = 0; i3 < iF; i3++) {
                                        lazyLayoutPinnableItem3.c();
                                    }
                                }
                            };
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                EffectsKt.b(lazyLayoutPinnableItem, (Function1) objF2, composerImplO);
                CompositionLocalKt.a(dynamicProvidableCompositionLocal.b(lazyLayoutPinnableItem), composableLambdaImpl, composerImplO, (i2 >> 6) & 112);
                RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Number) obj3).intValue();
                            LazyLayoutPinnableItemKt.a(obj, i, lazyLayoutPinnedItemList, composableLambdaImpl, (Composer) obj2, RecomposeScopeImplKt.a(i2 | 1));
                            return Unit.a;
                        }
                    };
                }
            } catch (Throwable th) {
                Snapshot.p(snapshotJ);
                throw th;
            }
        } catch (Throwable th2) {
            snapshotA.c();
            throw th2;
        }
    }
}
