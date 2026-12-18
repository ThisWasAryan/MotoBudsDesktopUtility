package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyLayoutKt {
    public static final void a(final Function0 function0, final Modifier modifier, final LazyLayoutPrefetchState lazyLayoutPrefetchState, final Function2 function2, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImplO = composer.o(2002163445);
        if ((i & 14) == 0) {
            i2 = (composerImplO.k(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImplO.I(modifier) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerImplO.I(lazyLayoutPrefetchState) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= composerImplO.k(function2) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && composerImplO.r()) {
            composerImplO.v();
        } else {
            final MutableState mutableStateJ = SnapshotStateKt.j(function0, composerImplO);
            LazySaveableStateHolderKt.a(ComposableLambdaKt.b(composerImplO, -1488997347, new Function3<SaveableStateHolder, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj, Object obj2, Object obj3) {
                    SaveableStateHolder saveableStateHolder = (SaveableStateHolder) obj;
                    Composer composer2 = (Composer) obj2;
                    ((Number) obj3).intValue();
                    composer2.e(-492369756);
                    Object objF = composer2.f();
                    Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                    if (objF == composer$Companion$Empty$1) {
                        objF = new LazyLayoutItemContentFactory(saveableStateHolder, new LazyLayoutKt$LazyLayout$3$itemContentFactory$1$1(mutableStateJ));
                        composer2.C(objF);
                    }
                    composer2.G();
                    final LazyLayoutItemContentFactory lazyLayoutItemContentFactory = (LazyLayoutItemContentFactory) objF;
                    composer2.e(-492369756);
                    Object objF2 = composer2.f();
                    if (objF2 == composer$Companion$Empty$1) {
                        objF2 = new SubcomposeLayoutState(new LazyLayoutItemReusePolicy(lazyLayoutItemContentFactory));
                        composer2.C(objF2);
                    }
                    composer2.G();
                    SubcomposeLayoutState subcomposeLayoutState = (SubcomposeLayoutState) objF2;
                    composer2.e(-1523807258);
                    LazyLayoutPrefetchState lazyLayoutPrefetchState2 = lazyLayoutPrefetchState;
                    if (lazyLayoutPrefetchState2 != null) {
                        LazyLayoutPrefetcher_androidKt.a(lazyLayoutPrefetchState2, lazyLayoutItemContentFactory, subcomposeLayoutState, composer2, 576);
                    }
                    composer2.G();
                    composer2.e(511388516);
                    boolean zI = composer2.I(lazyLayoutItemContentFactory);
                    final Function2 function3 = function2;
                    boolean zI2 = zI | composer2.I(function3);
                    Object objF3 = composer2.f();
                    if (zI2 || objF3 == composer$Companion$Empty$1) {
                        objF3 = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj4, Object obj5) {
                                long j = ((Constraints) obj5).a;
                                return (MeasureResult) function3.invoke(new LazyLayoutMeasureScopeImpl(lazyLayoutItemContentFactory, (SubcomposeMeasureScope) obj4), new Constraints(j));
                            }
                        };
                        composer2.C(objF3);
                    }
                    composer2.G();
                    SubcomposeLayoutKt.b(subcomposeLayoutState, modifier, (Function2) objF3, composer2, 8);
                    return Unit.a;
                }
            }), composerImplO, 6);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    LazyLayoutKt.a(function0, modifier, lazyLayoutPrefetchState, function2, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
