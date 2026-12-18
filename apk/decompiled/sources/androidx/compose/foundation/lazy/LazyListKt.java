package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.ClipScrollableContainerKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty0;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyListKt {
    /* JADX WARN: Code duplicated, block: B:102:0x012c  */
    /* JADX WARN: Code duplicated, block: B:106:0x013c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0158  */
    /* JADX WARN: Code duplicated, block: B:114:0x015b  */
    /* JADX WARN: Code duplicated, block: B:115:0x015d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0161  */
    /* JADX WARN: Code duplicated, block: B:119:0x0164  */
    /* JADX WARN: Code duplicated, block: B:120:0x0166  */
    /* JADX WARN: Code duplicated, block: B:122:0x016a  */
    /* JADX WARN: Code duplicated, block: B:123:0x016c  */
    /* JADX WARN: Code duplicated, block: B:126:0x018a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x0190  */
    /* JADX WARN: Code duplicated, block: B:132:0x01fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:136:0x0222  */
    /* JADX WARN: Code duplicated, block: B:140:0x0265 A[LOOP:0: B:138:0x0261->B:140:0x0265, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x0275 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x0286  */
    /* JADX WARN: Code duplicated, block: B:149:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:154:0x02fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:161:0x035e  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00de  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x0105  */
    /* JADX WARN: Code duplicated, block: B:90:0x010c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x011a  */
    /* JADX WARN: Code duplicated, block: B:95:0x011d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0125  */
    public static final void a(final Modifier modifier, final LazyListState lazyListState, final PaddingValues paddingValues, final boolean z, final boolean z2, final FlingBehavior flingBehavior, final boolean z3, Alignment.Horizontal horizontal, Arrangement.Vertical vertical, Alignment.Vertical vertical2, Arrangement.Horizontal horizontal2, final Function1 function1, Composer composer, final int i, final int i2, final int i3) {
        Object obj;
        int i4;
        Arrangement.Vertical vertical3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Alignment.Horizontal horizontal3;
        Alignment.Vertical vertical4;
        Arrangement.Horizontal horizontal4;
        final MutableState mutableStateJ;
        boolean zI;
        Object objF;
        Composer$Companion$Empty$1 composer$Companion$Empty$1;
        final KProperty0 kProperty0;
        boolean zI2;
        Object objF2;
        Object objF3;
        final Arrangement.Vertical vertical5;
        final Alignment.Horizontal horizontal5;
        Object[] objArr;
        final Arrangement.Horizontal horizontal6;
        int i11;
        boolean zI3;
        Object objF4;
        ComposerImpl composerImpl;
        Alignment.Vertical vertical6;
        Alignment.Horizontal horizontal7;
        LazyListState lazyListState2;
        KProperty0 kProperty1;
        boolean z4;
        Orientation orientation;
        ComposerImpl composerImpl2;
        boolean zI4;
        Object objF5;
        boolean z5;
        ComposerImpl composerImpl3;
        final Arrangement.Vertical vertical7;
        final Alignment.Vertical vertical8;
        RecomposeScopeImpl recomposeScopeImplV;
        final LazyListState lazyListState3 = lazyListState;
        ComposerImpl composerImplO = composer.o(620764179);
        int i12 = (i & 14) == 0 ? (composerImplO.I(modifier) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i12 |= composerImplO.I(lazyListState3) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            obj = paddingValues;
            i12 |= composerImplO.I(obj) ? 256 : 128;
        } else {
            obj = paddingValues;
        }
        if ((i & 7168) == 0) {
            i12 |= composerImplO.c(z) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i12 |= composerImplO.c(z2) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i12 |= composerImplO.I(flingBehavior) ? 131072 : 65536;
        }
        if ((i & 3670016) == 0) {
            i12 |= composerImplO.c(z3) ? 1048576 : 524288;
        }
        int i13 = i12 | 12582912;
        int i14 = i3 & 256;
        if (i14 == 0) {
            if ((234881024 & i) == 0) {
                i13 |= composerImplO.I(horizontal) ? 67108864 : 33554432;
            }
            i4 = i3 & 512;
            if (i4 != 0) {
                i13 |= 805306368;
                vertical3 = vertical;
            } else {
                vertical3 = vertical;
                if ((i & 1879048192) == 0) {
                    if (composerImplO.I(vertical3)) {
                        i5 = 536870912;
                    } else {
                        i5 = 268435456;
                    }
                    i13 |= i5;
                }
            }
            i6 = i3 & 1024;
            if (i6 != 0) {
                i7 = i2 | 6;
            } else if ((i2 & 14) == 0) {
                if (composerImplO.I(vertical2)) {
                    i8 = 4;
                } else {
                    i8 = 2;
                }
                i7 = i2 | i8;
            } else {
                i7 = i2;
            }
            i9 = i3 & 2048;
            if (i9 != 0) {
                if ((i2 & 112) == 0) {
                    if (composerImplO.I(horizontal2)) {
                        i10 = 32;
                    } else {
                        i10 = 16;
                    }
                    i7 |= i10;
                }
                if ((i2 & 896) == 0) {
                    i7 |= composerImplO.k(function1) ? 256 : 128;
                }
                int i15 = i7;
                if ((i13 & 1533916891) != 306783378 && (i15 & 731) == 146 && composerImplO.r()) {
                    composerImplO.v();
                    z5 = z;
                    vertical8 = vertical2;
                    horizontal6 = horizontal2;
                    vertical7 = vertical3;
                    composerImpl3 = composerImplO;
                    horizontal7 = horizontal;
                } else {
                    if (i14 != 0) {
                        horizontal3 = null;
                    } else {
                        horizontal3 = horizontal;
                    }
                    if (i4 != 0) {
                        vertical3 = null;
                    }
                    if (i6 != 0) {
                        vertical4 = null;
                    } else {
                        vertical4 = vertical2;
                    }
                    if (i9 != 0) {
                        horizontal4 = null;
                    } else {
                        horizontal4 = horizontal2;
                    }
                    composerImplO.e(-343736148);
                    mutableStateJ = SnapshotStateKt.j(function1, composerImplO);
                    composerImplO.e(1157296644);
                    zI = composerImplO.I(lazyListState3);
                    objF = composerImplO.f();
                    composer$Companion$Empty$1 = Composer.Companion.a;
                    if (zI || objF == composer$Companion$Empty$1) {
                        final LazyItemScopeImpl lazyItemScopeImpl = new LazyItemScopeImpl();
                        lazyItemScopeImpl.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                        lazyItemScopeImpl.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                        final State stateC = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                            }
                        });
                        objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC.getF();
                                LazyListState lazyListState4 = lazyListState3;
                                return new LazyListItemProviderImpl(lazyListState4, lazyListIntervalContent, lazyItemScopeImpl, new NearestRangeKeyIndexMap((IntRange) lazyListState4.c.e.getF(), lazyListIntervalContent));
                            }
                        }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    kProperty0 = (KProperty0) objF;
                    composerImplO.T(false);
                    composerImplO.e(596174919);
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    composerImplO.e(511388516);
                    zI2 = composerImplO.I(boolValueOf) | composerImplO.I(lazyListState3);
                    objF2 = composerImplO.f();
                    if (zI2 || objF2 == composer$Companion$Empty$1) {
                        objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final boolean a() {
                                return lazyListState3.a();
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final int c() {
                                return lazyListState3.i();
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final int d() {
                                return lazyListState3.h();
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final Object e(int i16, Continuation continuation) {
                                Object objL = LazyListState.l(lazyListState3, i16, (SuspendLambda) continuation);
                                return objL == CoroutineSingletons.f ? objL : Unit.a;
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final Object f(float f, Continuation continuation) {
                                Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                                return objA == CoroutineSingletons.f ? objA : Unit.a;
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final CollectionInfo g() {
                                return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                            }
                        };
                        composerImplO.C(objF2);
                    }
                    composerImplO.T(false);
                    LazyLayoutSemanticState lazyLayoutSemanticState = (LazyLayoutSemanticState) objF2;
                    composerImplO.T(false);
                    composerImplO.e(773894976);
                    composerImplO.e(-492369756);
                    objF3 = composerImplO.f();
                    if (objF3 == composer$Companion$Empty$1) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                        composerImplO.C(compositionScopedCoroutineScopeCanceller);
                        objF3 = compositionScopedCoroutineScopeCanceller;
                    }
                    composerImplO.T(false);
                    ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) objF3).f;
                    composerImplO.T(false);
                    lazyListState3.y = contextScope;
                    composerImplO.e(183156450);
                    Arrangement.Horizontal horizontal8 = horizontal4;
                    vertical5 = vertical3;
                    Object obj2 = obj;
                    horizontal5 = horizontal3;
                    objArr = new Object[]{lazyListState3, obj2, Boolean.valueOf(z), Boolean.valueOf(z2), horizontal5, vertical4, horizontal8, vertical5};
                    horizontal6 = horizontal8;
                    composerImplO.e(-568225417);
                    zI3 = false;
                    for (i11 = 0; i11 < 8; i11++) {
                        zI3 |= composerImplO.I(objArr[i11]);
                    }
                    objF4 = composerImplO.f();
                    if (!zI3 || objF4 == composer$Companion$Empty$1) {
                        composerImpl = composerImplO;
                        final Alignment.Vertical vertical9 = vertical4;
                        objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                float d;
                                long jA;
                                int i16;
                                int i17;
                                int i18;
                                int i19;
                                int i20;
                                int i21;
                                int i22;
                                LazyListMeasuredItem lazyListMeasuredItem;
                                LazyListMeasuredItem lazyListMeasuredItem2;
                                boolean z6;
                                boolean z7;
                                ArrayList arrayList;
                                List arrayList2;
                                LazyLayoutMeasureScope lazyLayoutMeasureScope;
                                Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function3;
                                ArrayList arrayList3;
                                LazyListMeasureResult lazyListMeasureResult;
                                LazyListItemInfo lazyListItemInfo;
                                LazyListItemInfo lazyListItemInfo2;
                                float f;
                                LazyListMeasuredItem lazyListMeasuredItem3;
                                Object obj5;
                                int i23;
                                Object obj6;
                                int a;
                                int iMin;
                                LazyListMeasuredItem lazyListMeasuredItem4;
                                Object obj7;
                                int i24;
                                final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj3;
                                final long j = ((Constraints) obj4).a;
                                LazyListState lazyListState4 = lazyListState;
                                boolean z8 = lazyListState4.a || lazyLayoutMeasureScope2.D0();
                                Orientation orientation2 = Orientation.g;
                                Orientation orientation3 = Orientation.f;
                                boolean z9 = z2;
                                CheckScrollableContainerConstraintsKt.a(j, z9 ? orientation3 : orientation2);
                                PaddingValues paddingValues2 = paddingValues;
                                int iB1 = z9 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                                int iB2 = z9 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                                int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                                int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                                final int i25 = iB3 + iB4;
                                final int i26 = iB1 + iB2;
                                int i27 = z9 ? i25 : i26;
                                boolean z10 = z;
                                if (z9 && !z10) {
                                    iB2 = iB3;
                                } else if (z9 && z10) {
                                    iB2 = iB4;
                                } else if (!z9 && !z10) {
                                    iB2 = iB1;
                                }
                                int i28 = i27 - iB2;
                                long jH = ConstraintsKt.h(-i26, -i25, j);
                                lazyListState4.h = lazyLayoutMeasureScope2;
                                LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                                LazyItemScopeImpl c = lazyListItemProvider.getC();
                                int i29 = Constraints.i(jH);
                                int iH = Constraints.h(jH);
                                c.a.m(i29);
                                c.b.m(iH);
                                Arrangement.Horizontal horizontal9 = horizontal6;
                                Arrangement.Vertical vertical10 = vertical5;
                                if (z9) {
                                    if (vertical10 == null) {
                                        j.x("null verticalArrangement when isVertical == true");
                                        return null;
                                    }
                                    d = vertical10.getD();
                                } else {
                                    if (horizontal9 == null) {
                                        j.x("null horizontalAlignment when isVertical == false");
                                        return null;
                                    }
                                    d = horizontal9.getD();
                                }
                                int iB5 = lazyLayoutMeasureScope2.b1(d);
                                int iB = lazyListItemProvider.b();
                                int iH2 = z9 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                                if (!z10 || iH2 > 0) {
                                    jA = IntOffsetKt.a(iB1, iB3);
                                } else {
                                    if (!z9) {
                                        iB1 += iH2;
                                    }
                                    if (z9) {
                                        iB3 += iH2;
                                    }
                                    jA = IntOffsetKt.a(iB1, iB3);
                                }
                                int i30 = iB2;
                                int i31 = iH2;
                                ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical9, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                                    public final /* synthetic */ boolean d;
                                    public final /* synthetic */ LazyLayoutMeasureScope e;
                                    public final /* synthetic */ int f;
                                    public final /* synthetic */ int g;
                                    public final /* synthetic */ Alignment.Horizontal h;
                                    public final /* synthetic */ Alignment.Vertical i;
                                    public final /* synthetic */ boolean j;
                                    public final /* synthetic */ int k;
                                    public final /* synthetic */ int l;
                                    public final /* synthetic */ long m;
                                    public final /* synthetic */ LazyListState n;

                                    {
                                        this.d = z;
                                        this.e = lazyLayoutMeasureScope2;
                                        this.f = iB;
                                        this.g = iB5;
                                        this.h = horizontal;
                                        this.i = vertical;
                                        this.j = z;
                                        this.k = i30;
                                        this.l = i28;
                                        this.m = jA;
                                        this.n = lazyListState;
                                    }

                                    @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                                    public final LazyListMeasuredItem a(int i32, Object obj8, Object obj9, List list) {
                                        return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj8, obj9, this.n.q);
                                    }
                                };
                                lazyListState4.s = r1.c;
                                Snapshot snapshotA = Snapshot.Companion.a();
                                try {
                                    Snapshot snapshotJ = snapshotA.j();
                                    try {
                                        int iH3 = lazyListState4.h();
                                        LazyListScrollPosition lazyListScrollPosition = lazyListState4.c;
                                        int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                        if (iH3 != iA) {
                                            lazyListScrollPosition.a.m(iA);
                                            lazyListScrollPosition.e.c(iH3);
                                        }
                                        int i32 = lazyListState4.i();
                                        Snapshot.p(snapshotJ);
                                        snapshotA.c();
                                        List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState4.t, lazyListState4.r);
                                        float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z8) ? lazyListState4.g : ((Number) lazyListState4.z.g.getF()).floatValue();
                                        lazyListItemProvider.h();
                                        LazyListItemAnimator lazyListItemAnimator = lazyListState4.q;
                                        boolean zD0 = lazyLayoutMeasureScope2.D0();
                                        LazyListMeasureResult lazyListMeasureResult2 = lazyListState4.b;
                                        ContextScope contextScope2 = lazyListState4.y;
                                        if (contextScope2 == null) {
                                            j.x("coroutineScope should be not null");
                                            return null;
                                        }
                                        final MutableState mutableState = lazyListState4.w;
                                        LazyListState lazyListState5 = lazyListState4;
                                        Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function4 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object g(Object obj8, Object obj9, Object obj10) {
                                                int iIntValue = ((Number) obj8).intValue();
                                                int iIntValue2 = ((Number) obj9).intValue();
                                                int i33 = iIntValue + i26;
                                                long j2 = j;
                                                int iF = ConstraintsKt.f(j2, i33);
                                                int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                                Map map = EmptyMap.f;
                                                return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj10);
                                            }
                                        };
                                        if (i30 < 0) {
                                            j.x("invalid beforeContentPadding");
                                            return null;
                                        }
                                        if (i28 < 0) {
                                            j.x("invalid afterContentPadding");
                                            return null;
                                        }
                                        boolean z11 = z2;
                                        EmptyList emptyList = EmptyList.f;
                                        if (iB <= 0) {
                                            int iK = Constraints.k(jH);
                                            int iJ = Constraints.j(jH);
                                            lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z11, zD0, z8, contextScope2);
                                            lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function4.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z11 ? orientation3 : orientation2, i28, iB5);
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            lazyListState5 = lazyListState5;
                                        } else {
                                            int i33 = i32;
                                            boolean z12 = z8;
                                            boolean z13 = z11;
                                            int i34 = i30;
                                            if (iA >= iB) {
                                                iA = iB - 1;
                                                i33 = 0;
                                            }
                                            int iB6 = MathKt.b(fFloatValue);
                                            int i35 = i33 - iB6;
                                            if (iA == 0 && i35 < 0) {
                                                iB6 += i35;
                                                i35 = 0;
                                            }
                                            ArrayDeque arrayDeque = new ArrayDeque();
                                            int i36 = iA;
                                            int i37 = -i34;
                                            int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                            int i39 = i35 + i38;
                                            int i40 = i36;
                                            int iMax = 0;
                                            while (i39 < 0 && i40 > 0) {
                                                int i41 = iB6;
                                                int i42 = i40 - 1;
                                                int i43 = i37;
                                                LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                                arrayDeque.add(0, lazyListMeasuredItemB);
                                                iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                                i39 += lazyListMeasuredItemB.q;
                                                i40 = i42;
                                                iB6 = i41;
                                                z13 = z13;
                                                i37 = i43;
                                            }
                                            int i44 = iB6;
                                            int i45 = i37;
                                            boolean z14 = z13;
                                            if (i39 < i38) {
                                                i16 = i44 + i39;
                                                i39 = i38;
                                            } else {
                                                i16 = i44;
                                            }
                                            int i46 = i39 - i38;
                                            int i47 = i31 + i28;
                                            int i48 = i47 < 0 ? 0 : i47;
                                            int i49 = iMax;
                                            int i50 = i46;
                                            int i51 = -i46;
                                            int i52 = i40;
                                            int i53 = 0;
                                            boolean z15 = false;
                                            while (i53 < arrayDeque.h) {
                                                if (i51 >= i48) {
                                                    arrayDeque.c(i53);
                                                    z15 = true;
                                                } else {
                                                    i52++;
                                                    i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                                    i53++;
                                                }
                                            }
                                            int iMax2 = i49;
                                            int i54 = i52;
                                            boolean z16 = z15;
                                            while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                                int i55 = i48;
                                                LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                                boolean z17 = zD0;
                                                int i56 = lazyListMeasuredItemB2.q;
                                                i51 += i56;
                                                if (i51 <= i38) {
                                                    i24 = i38;
                                                    if (i54 != iB - 1) {
                                                        i50 -= i56;
                                                        i40 = i54 + 1;
                                                        z16 = true;
                                                    }
                                                    i54++;
                                                    i48 = i55;
                                                    zD0 = z17;
                                                    i38 = i24;
                                                } else {
                                                    i24 = i38;
                                                }
                                                int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                                arrayDeque.addLast(lazyListMeasuredItemB2);
                                                iMax2 = iMax3;
                                                i54++;
                                                i48 = i55;
                                                zD0 = z17;
                                                i38 = i24;
                                            }
                                            final boolean z18 = zD0;
                                            if (i51 < i31) {
                                                int i57 = i31 - i51;
                                                int i58 = i51 + i57;
                                                int i59 = i50 - i57;
                                                while (i59 < i34 && i40 > 0) {
                                                    int i60 = i40 - 1;
                                                    int i61 = i57;
                                                    LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                                    arrayDeque.add(0, lazyListMeasuredItemB3);
                                                    iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                                    i59 += lazyListMeasuredItemB3.q;
                                                    i40 = i60;
                                                    i57 = i61;
                                                    i34 = i34;
                                                }
                                                i17 = i34;
                                                i19 = i16 + i57;
                                                if (i59 < 0) {
                                                    i19 += i59;
                                                    i18 = i58 + i59;
                                                    i20 = i40;
                                                    i21 = 0;
                                                } else {
                                                    i21 = i59;
                                                    i18 = i58;
                                                    i20 = i40;
                                                }
                                            } else {
                                                i17 = i34;
                                                i18 = i51;
                                                i19 = i16;
                                                i20 = i40;
                                                i21 = i50;
                                            }
                                            int i62 = iMax2;
                                            float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i19) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i19)) ? fFloatValue : i19;
                                            float f3 = fFloatValue - f2;
                                            float f4 = (!z18 || i19 <= i16 || f3 > 0.0f) ? 0.0f : (i19 - i16) + f3;
                                            if (i21 < 0) {
                                                j.x("negative currentFirstItemScrollOffset");
                                                return null;
                                            }
                                            int i63 = -i21;
                                            LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                            if (i17 > 0 || iB5 < 0) {
                                                int i64 = arrayDeque.h;
                                                int i65 = 0;
                                                while (true) {
                                                    if (i65 >= i64) {
                                                        i22 = i21;
                                                        lazyListMeasuredItem = lazyListMeasuredItem5;
                                                        break;
                                                    }
                                                    lazyListMeasuredItem = lazyListMeasuredItem5;
                                                    int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                                    if (i21 == 0 || i66 > i21) {
                                                        i22 = i21;
                                                        break;
                                                    }
                                                    i22 = i21;
                                                    if (i65 == arrayDeque.getH() - 1) {
                                                        break;
                                                    }
                                                    i21 = i22 - i66;
                                                    i65++;
                                                    lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                                }
                                                lazyListMeasuredItem2 = lazyListMeasuredItem;
                                            } else {
                                                i22 = i21;
                                                lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                            }
                                            int iMax4 = Math.max(0, i20);
                                            int i67 = i20 - 1;
                                            List arrayList4 = null;
                                            if (iMax4 <= i67) {
                                                while (true) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(r1.b(i67));
                                                    if (i67 == iMax4) {
                                                        break;
                                                    }
                                                    i67--;
                                                }
                                            }
                                            int size = listA.size() - 1;
                                            if (size >= 0) {
                                                while (true) {
                                                    int i68 = size - 1;
                                                    int iIntValue = ((Number) listA.get(size)).intValue();
                                                    if (iIntValue < iMax4) {
                                                        if (arrayList4 == null) {
                                                            arrayList4 = new ArrayList();
                                                        }
                                                        arrayList4.add(r1.b(iIntValue));
                                                    }
                                                    if (i68 < 0) {
                                                        break;
                                                    }
                                                    size = i68;
                                                }
                                            }
                                            if (arrayList4 == null) {
                                                arrayList4 = emptyList;
                                            }
                                            int iMax5 = i62;
                                            int i69 = 0;
                                            for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                                iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                                i69++;
                                            }
                                            int i70 = iB - 1;
                                            int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                            int i71 = iMax5;
                                            int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                            if (i72 <= iMin2) {
                                                ArrayList arrayList5 = null;
                                                while (true) {
                                                    if (arrayList5 == null) {
                                                        arrayList5 = new ArrayList();
                                                    }
                                                    z6 = z14;
                                                    arrayList = arrayList5;
                                                    z7 = z12;
                                                    arrayList.add(r1.b(i72));
                                                    if (i72 == iMin2) {
                                                        break;
                                                    }
                                                    i72++;
                                                    z12 = z7;
                                                    arrayList5 = arrayList;
                                                    z14 = z6;
                                                }
                                            } else {
                                                z6 = z14;
                                                z7 = z12;
                                                arrayList = null;
                                            }
                                            if (!z18 || lazyListMeasureResult2 == null) {
                                                f2 = f2;
                                                arrayList2 = arrayList;
                                            } else {
                                                List list = lazyListMeasureResult2.g;
                                                if (list.isEmpty()) {
                                                    f2 = f2;
                                                    arrayList2 = arrayList;
                                                } else {
                                                    int size3 = list.size() - 1;
                                                    ArrayList arrayList6 = arrayList;
                                                    while (true) {
                                                        if (-1 >= size3) {
                                                            lazyListItemInfo = null;
                                                            break;
                                                        }
                                                        if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                            lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                            break;
                                                        }
                                                        size3--;
                                                    }
                                                    LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                                    if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                        int i73 = a;
                                                        arrayList2 = arrayList6;
                                                        while (true) {
                                                            lazyListItemInfo2 = lazyListItemInfo3;
                                                            if (arrayList2 != null) {
                                                                int size4 = arrayList2.size();
                                                                int i74 = 0;
                                                                while (true) {
                                                                    if (i74 >= size4) {
                                                                        obj7 = null;
                                                                        break;
                                                                    }
                                                                    obj7 = arrayList2.get(i74);
                                                                    int i75 = size4;
                                                                    if (((LazyListMeasuredItem) obj7).a == i73) {
                                                                        break;
                                                                    }
                                                                    i74++;
                                                                    size4 = i75;
                                                                }
                                                                lazyListMeasuredItem4 = (LazyListMeasuredItem) obj7;
                                                            } else {
                                                                lazyListMeasuredItem4 = null;
                                                            }
                                                            if (lazyListMeasuredItem4 == null) {
                                                                if (arrayList2 == null) {
                                                                    arrayList2 = new ArrayList();
                                                                }
                                                                arrayList2.add(r1.b(i73));
                                                            }
                                                            if (i73 == iMin) {
                                                                break;
                                                            }
                                                            i73++;
                                                            lazyListItemInfo3 = lazyListItemInfo2;
                                                            f2 = f2;
                                                        }
                                                    } else {
                                                        lazyListItemInfo2 = lazyListItemInfo3;
                                                        f2 = f2;
                                                        arrayList2 = arrayList6;
                                                    }
                                                    float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                                    if (o > 0.0f) {
                                                        int a2 = lazyListItemInfo2.getA() + 1;
                                                        int i76 = 0;
                                                        while (a2 < iB && i76 < o) {
                                                            if (a2 <= iMin2) {
                                                                int h = arrayDeque.getH();
                                                                int i77 = 0;
                                                                while (true) {
                                                                    if (i77 >= h) {
                                                                        f = o;
                                                                        obj6 = null;
                                                                        break;
                                                                    }
                                                                    obj6 = arrayDeque.get(i77);
                                                                    f = o;
                                                                    if (((LazyListMeasuredItem) obj6).a == a2) {
                                                                        break;
                                                                    }
                                                                    i77++;
                                                                    o = f;
                                                                }
                                                                lazyListMeasuredItem3 = (LazyListMeasuredItem) obj6;
                                                            } else {
                                                                f = o;
                                                                if (arrayList2 != null) {
                                                                    int size5 = arrayList2.size();
                                                                    int i78 = 0;
                                                                    while (true) {
                                                                        if (i78 >= size5) {
                                                                            obj5 = null;
                                                                            break;
                                                                        }
                                                                        obj5 = arrayList2.get(i78);
                                                                        int i79 = size5;
                                                                        if (((LazyListMeasuredItem) obj5).a == a2) {
                                                                            break;
                                                                        }
                                                                        i78++;
                                                                        size5 = i79;
                                                                    }
                                                                    lazyListMeasuredItem3 = (LazyListMeasuredItem) obj5;
                                                                } else {
                                                                    lazyListMeasuredItem3 = null;
                                                                }
                                                            }
                                                            if (lazyListMeasuredItem3 != null) {
                                                                a2++;
                                                                i23 = lazyListMeasuredItem3.q;
                                                            } else {
                                                                if (arrayList2 == null) {
                                                                    arrayList2 = new ArrayList();
                                                                }
                                                                arrayList2.add(r1.b(a2));
                                                                a2++;
                                                                i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                            }
                                                            i76 += i23;
                                                            o = f;
                                                        }
                                                    }
                                                }
                                            }
                                            if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                                iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                            }
                                            int size6 = listA.size();
                                            for (int i80 = 0; i80 < size6; i80++) {
                                                int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                                if (iIntValue2 > iMin2) {
                                                    if (arrayList2 == null) {
                                                        arrayList2 = new ArrayList();
                                                    }
                                                    arrayList2.add(r1.b(iIntValue2));
                                                }
                                            }
                                            if (arrayList2 == null) {
                                                arrayList2 = emptyList;
                                            }
                                            int size7 = arrayList2.size();
                                            int iMax6 = i71;
                                            for (int i81 = 0; i81 < size7; i81++) {
                                                iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                            }
                                            boolean z19 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                            int iF = ConstraintsKt.f(jH, z6 ? iMax6 : i18);
                                            if (z6) {
                                                iMax6 = i18;
                                            }
                                            int iE = ConstraintsKt.e(jH, iMax6);
                                            List list2 = arrayList4;
                                            int i82 = z6 ? iE : iF;
                                            boolean z20 = i18 < Math.min(i82, i31);
                                            if (z20 && i63 != 0) {
                                                j.m("non-zero itemsScrollOffset");
                                                return null;
                                            }
                                            LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                            final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                            if (!z20) {
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function3 = function4;
                                                lazyListState5 = lazyListState5;
                                                lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                                int size8 = list2.size();
                                                int i83 = i63;
                                                for (int i84 = 0; i84 < size8; i84++) {
                                                    LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                                    i83 -= lazyListMeasuredItem7.q;
                                                    lazyListMeasuredItem7.e(i83, iF, iE);
                                                    arrayList7.add(lazyListMeasuredItem7);
                                                }
                                                int h2 = arrayDeque.getH();
                                                int i85 = i63;
                                                for (int i86 = 0; i86 < h2; i86++) {
                                                    LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                                    lazyListMeasuredItem8.e(i85, iF, iE);
                                                    arrayList7.add(lazyListMeasuredItem8);
                                                    i85 += lazyListMeasuredItem8.q;
                                                }
                                                int size9 = arrayList2.size();
                                                for (int i87 = 0; i87 < size9; i87++) {
                                                    LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                                    lazyListMeasuredItem9.e(i85, iF, iE);
                                                    arrayList7.add(lazyListMeasuredItem9);
                                                    i85 += lazyListMeasuredItem9.q;
                                                }
                                            } else {
                                                if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                                    j.x("no extra items");
                                                    return lazyListMeasuredItem6;
                                                }
                                                int h3 = arrayDeque.getH();
                                                int[] iArr = new int[h3];
                                                for (int i88 = 0; i88 < h3; i88++) {
                                                    iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z10 ? i88 : (h3 - i88) - 1)).p;
                                                }
                                                int[] iArr2 = new int[h3];
                                                for (int i89 = 0; i89 < h3; i89++) {
                                                    iArr2[i89] = 0;
                                                }
                                                if (z6) {
                                                    if (vertical10 == null) {
                                                        j.x("null verticalArrangement when isVertical == true");
                                                        return lazyListMeasuredItem6;
                                                    }
                                                    vertical10.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                                    lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                    function3 = function4;
                                                } else {
                                                    if (horizontal9 == null) {
                                                        j.x("null horizontalArrangement when isVertical == false");
                                                        return lazyListMeasuredItem6;
                                                    }
                                                    lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                    function3 = function4;
                                                    horizontal9.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                                }
                                                IntProgression intProgressionY = ArraysKt.y(iArr2);
                                                if (z10) {
                                                    intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                                }
                                                int i90 = intProgressionY.f;
                                                int i91 = intProgressionY.g;
                                                int i92 = intProgressionY.h;
                                                if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                                    while (true) {
                                                        int i93 = iArr2[i90];
                                                        LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z10 ? i90 : (h3 - i90) - 1);
                                                        if (z10) {
                                                            i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                        }
                                                        lazyListMeasuredItem10.e(i93, iF, iE);
                                                        arrayList7.add(lazyListMeasuredItem10);
                                                        if (i90 == i91) {
                                                            break;
                                                        }
                                                        i90 += i92;
                                                        i82 = i82;
                                                        i92 = i92;
                                                    }
                                                }
                                            }
                                            float f5 = f2;
                                            int i94 = (int) f5;
                                            int i95 = i18;
                                            int i96 = i54;
                                            final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                            boolean z21 = z6;
                                            lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z18, z7, contextScope2);
                                            boolean z22 = i96 < iB || i95 > i31;
                                            MeasureResult measureResult = (MeasureResult) function3.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object i(Object obj8) {
                                                    LazyListMeasuredItem lazyListMeasuredItem12;
                                                    boolean z23;
                                                    Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj8;
                                                    ArrayList arrayList8 = arrayList7;
                                                    int size10 = arrayList8.size();
                                                    int i97 = 0;
                                                    while (true) {
                                                        lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                        z23 = z18;
                                                        if (i97 >= size10) {
                                                            break;
                                                        }
                                                        LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                        if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                            lazyListMeasuredItem13.d(placementScope, z23);
                                                        }
                                                        i97++;
                                                    }
                                                    if (lazyListMeasuredItem12 != null) {
                                                        lazyListMeasuredItem12.d(placementScope, z23);
                                                    }
                                                    mutableState.getF();
                                                    return Unit.a;
                                                }
                                            });
                                            if (z19) {
                                                arrayList3 = arrayList7;
                                            } else {
                                                ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                                int size10 = arrayList7.size();
                                                for (int i97 = 0; i97 < size10; i97++) {
                                                    Object obj8 = arrayList7.get(i97);
                                                    LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj8;
                                                    if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                        arrayList8.add(obj8);
                                                    }
                                                }
                                                arrayList3 = arrayList8;
                                            }
                                            lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z16, arrayList3, i45, i47, iB, z21 ? orientation3 : orientation2, i28, iB5);
                                        }
                                        LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                        lazyListState5.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                        return lazyListMeasureResult3;
                                    } catch (Throwable th) {
                                        Snapshot.p(snapshotJ);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    snapshotA.c();
                                    throw th2;
                                }
                            }
                        };
                        vertical6 = vertical9;
                        horizontal7 = horizontal5;
                        lazyListState2 = lazyListState;
                        kProperty1 = kProperty0;
                        composerImpl.C(objF4);
                        z4 = false;
                    } else {
                        lazyListState2 = lazyListState;
                        z4 = false;
                        vertical6 = vertical4;
                        composerImpl = composerImplO;
                        kProperty1 = kProperty0;
                        horizontal7 = horizontal5;
                    }
                    composerImpl.T(z4);
                    Function2 function2 = (Function2) objF4;
                    composerImpl.T(z4);
                    OverscrollEffect overscrollEffectB = ScrollableDefaults.b(composerImpl);
                    if (z2) {
                        orientation = Orientation.f;
                    } else {
                        orientation = Orientation.g;
                    }
                    Orientation orientation2 = orientation;
                    composerImpl2 = composerImpl;
                    Modifier modifierA = LazyLayoutSemanticsKt.a(modifier.K(lazyListState2.o).K(lazyListState2.p), kProperty1, lazyLayoutSemanticState, orientation2, z3, z, composerImpl2);
                    KProperty0 kProperty2 = kProperty1;
                    Modifier modifierA2 = ClipScrollableContainerKt.a(modifierA, orientation2);
                    composerImpl2.e(-1877443446);
                    composerImpl2.e(511388516);
                    zI4 = composerImpl2.I(lazyListState2) | composerImpl2.I(0);
                    objF5 = composerImpl2.f();
                    if (zI4 || objF5 == composer$Companion$Empty$1) {
                        objF5 = new LazyListBeyondBoundsState(lazyListState2);
                        composerImpl2.C(objF5);
                    }
                    composerImpl2.T(false);
                    composerImpl2.T(false);
                    LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = lazyListState2.r;
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.k;
                    z5 = z;
                    LazyListState lazyListState4 = lazyListState2;
                    Modifier modifierB = ScrollableKt.b(LazyLayoutBeyondBoundsModifierLocalKt.a(modifierA2, (LazyListBeyondBoundsState) objF5, lazyLayoutBeyondBoundsInfo, z, (LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal), orientation2, z3, composerImpl2).K(overscrollEffectB.getS()), lazyListState4, orientation2, overscrollEffectB, z3, ScrollableDefaults.c((LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal), orientation2, z5), flingBehavior, lazyListState2.f);
                    lazyListState3 = lazyListState4;
                    composerImpl3 = composerImpl2;
                    LazyLayoutKt.a(kProperty2, modifierB, lazyListState3.x, function2, composerImpl3, 0);
                    vertical7 = vertical5;
                    vertical8 = vertical6;
                }
                recomposeScopeImplV = composerImpl3.V();
                if (recomposeScopeImplV != null) {
                    final Alignment.Horizontal horizontal9 = horizontal7;
                    final boolean z6 = z5;
                    final Arrangement.Horizontal horizontal10 = horizontal6;
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            ((Number) obj4).intValue();
                            int iA = RecomposeScopeImplKt.a(i | 1);
                            int iA2 = RecomposeScopeImplKt.a(i2);
                            int i16 = i3;
                            LazyListKt.a(modifier, lazyListState3, paddingValues, z6, z2, flingBehavior, z3, horizontal9, vertical7, vertical8, horizontal10, function1, (Composer) obj3, iA, iA2, i16);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 48;
            if ((i2 & 896) == 0) {
                i7 |= composerImplO.k(function1) ? 256 : 128;
            }
            int i16 = i7;
            if ((i13 & 1533916891) != 306783378) {
                if (i14 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i4 != 0) {
                    vertical3 = null;
                }
                if (i6 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i9 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                composerImplO.e(-343736148);
                mutableStateJ = SnapshotStateKt.j(function1, composerImplO);
                composerImplO.e(1157296644);
                zI = composerImplO.I(lazyListState3);
                objF = composerImplO.f();
                composer$Companion$Empty$1 = Composer.Companion.a;
                if (zI) {
                    final LazyItemScopeImpl lazyItemScopeImpl2 = new LazyItemScopeImpl();
                    lazyItemScopeImpl2.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    lazyItemScopeImpl2.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    final State stateC2 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                        }
                    });
                    objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC2.getF();
                            LazyListState lazyListState5 = lazyListState3;
                            return new LazyListItemProviderImpl(lazyListState5, lazyListIntervalContent, lazyItemScopeImpl2, new NearestRangeKeyIndexMap((IntRange) lazyListState5.c.e.getF(), lazyListIntervalContent));
                        }
                    }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                    composerImplO.C(objF);
                } else {
                    final LazyItemScopeImpl lazyItemScopeImpl3 = new LazyItemScopeImpl();
                    lazyItemScopeImpl3.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    lazyItemScopeImpl3.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    final State stateC3 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                        }
                    });
                    objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC3.getF();
                            LazyListState lazyListState5 = lazyListState3;
                            return new LazyListItemProviderImpl(lazyListState5, lazyListIntervalContent, lazyItemScopeImpl3, new NearestRangeKeyIndexMap((IntRange) lazyListState5.c.e.getF(), lazyListIntervalContent));
                        }
                    }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                kProperty0 = (KProperty0) objF;
                composerImplO.T(false);
                composerImplO.e(596174919);
                Boolean boolValueOf2 = Boolean.valueOf(z2);
                composerImplO.e(511388516);
                zI2 = composerImplO.I(boolValueOf2) | composerImplO.I(lazyListState3);
                objF2 = composerImplO.f();
                if (zI2) {
                    objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final boolean a() {
                            return lazyListState3.a();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int c() {
                            return lazyListState3.i();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int d() {
                            return lazyListState3.h();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object e(int i17, Continuation continuation) {
                            Object objL = LazyListState.l(lazyListState3, i17, (SuspendLambda) continuation);
                            return objL == CoroutineSingletons.f ? objL : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object f(float f, Continuation continuation) {
                            Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                            return objA == CoroutineSingletons.f ? objA : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final CollectionInfo g() {
                            return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                        }
                    };
                    composerImplO.C(objF2);
                } else {
                    objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final boolean a() {
                            return lazyListState3.a();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int c() {
                            return lazyListState3.i();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int d() {
                            return lazyListState3.h();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object e(int i17, Continuation continuation) {
                            Object objL = LazyListState.l(lazyListState3, i17, (SuspendLambda) continuation);
                            return objL == CoroutineSingletons.f ? objL : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object f(float f, Continuation continuation) {
                            Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                            return objA == CoroutineSingletons.f ? objA : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final CollectionInfo g() {
                            return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                LazyLayoutSemanticState lazyLayoutSemanticState2 = (LazyLayoutSemanticState) objF2;
                composerImplO.T(false);
                composerImplO.e(773894976);
                composerImplO.e(-492369756);
                objF3 = composerImplO.f();
                if (objF3 == composer$Companion$Empty$1) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                    composerImplO.C(compositionScopedCoroutineScopeCanceller2);
                    objF3 = compositionScopedCoroutineScopeCanceller2;
                }
                composerImplO.T(false);
                ContextScope contextScope2 = ((CompositionScopedCoroutineScopeCanceller) objF3).f;
                composerImplO.T(false);
                lazyListState3.y = contextScope2;
                composerImplO.e(183156450);
                Arrangement.Horizontal horizontal11 = horizontal4;
                vertical5 = vertical3;
                Object obj3 = obj;
                horizontal5 = horizontal3;
                objArr = new Object[]{lazyListState3, obj3, Boolean.valueOf(z), Boolean.valueOf(z2), horizontal5, vertical4, horizontal11, vertical5};
                horizontal6 = horizontal11;
                composerImplO.e(-568225417);
                zI3 = false;
                while (i11 < 8) {
                    zI3 |= composerImplO.I(objArr[i11]);
                }
                objF4 = composerImplO.f();
                if (zI3) {
                    composerImpl = composerImplO;
                    final Alignment.Vertical vertical10 = vertical4;
                    objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            float d;
                            long jA;
                            int i17;
                            int i18;
                            int i19;
                            int i110;
                            int i20;
                            int i21;
                            int i22;
                            LazyListMeasuredItem lazyListMeasuredItem;
                            LazyListMeasuredItem lazyListMeasuredItem2;
                            boolean z7;
                            boolean z8;
                            ArrayList arrayList;
                            List arrayList2;
                            LazyLayoutMeasureScope lazyLayoutMeasureScope;
                            Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function3;
                            ArrayList arrayList3;
                            LazyListMeasureResult lazyListMeasureResult;
                            LazyListItemInfo lazyListItemInfo;
                            LazyListItemInfo lazyListItemInfo2;
                            float f;
                            LazyListMeasuredItem lazyListMeasuredItem3;
                            Object obj6;
                            int i23;
                            Object obj7;
                            int a;
                            int iMin;
                            LazyListMeasuredItem lazyListMeasuredItem4;
                            Object obj8;
                            int i24;
                            final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj4;
                            final long j = ((Constraints) obj5).a;
                            LazyListState lazyListState5 = lazyListState;
                            boolean z9 = lazyListState5.a || lazyLayoutMeasureScope2.D0();
                            Orientation orientation3 = Orientation.g;
                            Orientation orientation4 = Orientation.f;
                            boolean z10 = z2;
                            CheckScrollableContainerConstraintsKt.a(j, z10 ? orientation4 : orientation3);
                            PaddingValues paddingValues2 = paddingValues;
                            int iB1 = z10 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB2 = z10 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                            int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                            final int i25 = iB3 + iB4;
                            final int i26 = iB1 + iB2;
                            int i27 = z10 ? i25 : i26;
                            boolean z11 = z;
                            if (z10 && !z11) {
                                iB2 = iB3;
                            } else if (z10 && z11) {
                                iB2 = iB4;
                            } else if (!z10 && !z11) {
                                iB2 = iB1;
                            }
                            int i28 = i27 - iB2;
                            long jH = ConstraintsKt.h(-i26, -i25, j);
                            lazyListState5.h = lazyLayoutMeasureScope2;
                            LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                            LazyItemScopeImpl c = lazyListItemProvider.getC();
                            int i29 = Constraints.i(jH);
                            int iH = Constraints.h(jH);
                            c.a.m(i29);
                            c.b.m(iH);
                            Arrangement.Horizontal horizontal12 = horizontal6;
                            Arrangement.Vertical vertical11 = vertical5;
                            if (z10) {
                                if (vertical11 == null) {
                                    j.x("null verticalArrangement when isVertical == true");
                                    return null;
                                }
                                d = vertical11.getD();
                            } else {
                                if (horizontal12 == null) {
                                    j.x("null horizontalAlignment when isVertical == false");
                                    return null;
                                }
                                d = horizontal12.getD();
                            }
                            int iB5 = lazyLayoutMeasureScope2.b1(d);
                            int iB = lazyListItemProvider.b();
                            int iH2 = z10 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                            if (!z11 || iH2 > 0) {
                                jA = IntOffsetKt.a(iB1, iB3);
                            } else {
                                if (!z10) {
                                    iB1 += iH2;
                                }
                                if (z10) {
                                    iB3 += iH2;
                                }
                                jA = IntOffsetKt.a(iB1, iB3);
                            }
                            int i30 = iB2;
                            int i31 = iH2;
                            ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical10, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                                public final /* synthetic */ boolean d;
                                public final /* synthetic */ LazyLayoutMeasureScope e;
                                public final /* synthetic */ int f;
                                public final /* synthetic */ int g;
                                public final /* synthetic */ Alignment.Horizontal h;
                                public final /* synthetic */ Alignment.Vertical i;
                                public final /* synthetic */ boolean j;
                                public final /* synthetic */ int k;
                                public final /* synthetic */ int l;
                                public final /* synthetic */ long m;
                                public final /* synthetic */ LazyListState n;

                                {
                                    this.d = z;
                                    this.e = lazyLayoutMeasureScope2;
                                    this.f = iB;
                                    this.g = iB5;
                                    this.h = horizontal;
                                    this.i = vertical;
                                    this.j = z;
                                    this.k = i30;
                                    this.l = i28;
                                    this.m = jA;
                                    this.n = lazyListState;
                                }

                                @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                                public final LazyListMeasuredItem a(int i32, Object obj9, Object obj10, List list) {
                                    return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj9, obj10, this.n.q);
                                }
                            };
                            lazyListState5.s = r1.c;
                            Snapshot snapshotA = Snapshot.Companion.a();
                            try {
                                Snapshot snapshotJ = snapshotA.j();
                                try {
                                    int iH3 = lazyListState5.h();
                                    LazyListScrollPosition lazyListScrollPosition = lazyListState5.c;
                                    int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                    if (iH3 != iA) {
                                        lazyListScrollPosition.a.m(iA);
                                        lazyListScrollPosition.e.c(iH3);
                                    }
                                    int i32 = lazyListState5.i();
                                    Snapshot.p(snapshotJ);
                                    snapshotA.c();
                                    List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState5.t, lazyListState5.r);
                                    float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z9) ? lazyListState5.g : ((Number) lazyListState5.z.g.getF()).floatValue();
                                    lazyListItemProvider.h();
                                    LazyListItemAnimator lazyListItemAnimator = lazyListState5.q;
                                    boolean zD0 = lazyLayoutMeasureScope2.D0();
                                    LazyListMeasureResult lazyListMeasureResult2 = lazyListState5.b;
                                    ContextScope contextScope3 = lazyListState5.y;
                                    if (contextScope3 == null) {
                                        j.x("coroutineScope should be not null");
                                        return null;
                                    }
                                    final MutableState mutableState = lazyListState5.w;
                                    LazyListState lazyListState6 = lazyListState5;
                                    Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function4 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj9, Object obj10, Object obj11) {
                                            int iIntValue = ((Number) obj9).intValue();
                                            int iIntValue2 = ((Number) obj10).intValue();
                                            int i33 = iIntValue + i26;
                                            long j2 = j;
                                            int iF = ConstraintsKt.f(j2, i33);
                                            int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                            Map map = EmptyMap.f;
                                            return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj11);
                                        }
                                    };
                                    if (i30 < 0) {
                                        j.x("invalid beforeContentPadding");
                                        return null;
                                    }
                                    if (i28 < 0) {
                                        j.x("invalid afterContentPadding");
                                        return null;
                                    }
                                    boolean z12 = z2;
                                    EmptyList emptyList = EmptyList.f;
                                    if (iB <= 0) {
                                        int iK = Constraints.k(jH);
                                        int iJ = Constraints.j(jH);
                                        lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z12, zD0, z9, contextScope3);
                                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function4.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z12 ? orientation4 : orientation3, i28, iB5);
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        lazyListState6 = lazyListState6;
                                    } else {
                                        int i33 = i32;
                                        boolean z13 = z9;
                                        boolean z14 = z12;
                                        int i34 = i30;
                                        if (iA >= iB) {
                                            iA = iB - 1;
                                            i33 = 0;
                                        }
                                        int iB6 = MathKt.b(fFloatValue);
                                        int i35 = i33 - iB6;
                                        if (iA == 0 && i35 < 0) {
                                            iB6 += i35;
                                            i35 = 0;
                                        }
                                        ArrayDeque arrayDeque = new ArrayDeque();
                                        int i36 = iA;
                                        int i37 = -i34;
                                        int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                        int i39 = i35 + i38;
                                        int i40 = i36;
                                        int iMax = 0;
                                        while (i39 < 0 && i40 > 0) {
                                            int i41 = iB6;
                                            int i42 = i40 - 1;
                                            int i43 = i37;
                                            LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                            arrayDeque.add(0, lazyListMeasuredItemB);
                                            iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                            i39 += lazyListMeasuredItemB.q;
                                            i40 = i42;
                                            iB6 = i41;
                                            z14 = z14;
                                            i37 = i43;
                                        }
                                        int i44 = iB6;
                                        int i45 = i37;
                                        boolean z15 = z14;
                                        if (i39 < i38) {
                                            i17 = i44 + i39;
                                            i39 = i38;
                                        } else {
                                            i17 = i44;
                                        }
                                        int i46 = i39 - i38;
                                        int i47 = i31 + i28;
                                        int i48 = i47 < 0 ? 0 : i47;
                                        int i49 = iMax;
                                        int i50 = i46;
                                        int i51 = -i46;
                                        int i52 = i40;
                                        int i53 = 0;
                                        boolean z16 = false;
                                        while (i53 < arrayDeque.h) {
                                            if (i51 >= i48) {
                                                arrayDeque.c(i53);
                                                z16 = true;
                                            } else {
                                                i52++;
                                                i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                                i53++;
                                            }
                                        }
                                        int iMax2 = i49;
                                        int i54 = i52;
                                        boolean z17 = z16;
                                        while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                            int i55 = i48;
                                            LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                            boolean z18 = zD0;
                                            int i56 = lazyListMeasuredItemB2.q;
                                            i51 += i56;
                                            if (i51 <= i38) {
                                                i24 = i38;
                                                if (i54 != iB - 1) {
                                                    i50 -= i56;
                                                    i40 = i54 + 1;
                                                    z17 = true;
                                                }
                                                i54++;
                                                i48 = i55;
                                                zD0 = z18;
                                                i38 = i24;
                                            } else {
                                                i24 = i38;
                                            }
                                            int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                            arrayDeque.addLast(lazyListMeasuredItemB2);
                                            iMax2 = iMax3;
                                            i54++;
                                            i48 = i55;
                                            zD0 = z18;
                                            i38 = i24;
                                        }
                                        final boolean z19 = zD0;
                                        if (i51 < i31) {
                                            int i57 = i31 - i51;
                                            int i58 = i51 + i57;
                                            int i59 = i50 - i57;
                                            while (i59 < i34 && i40 > 0) {
                                                int i60 = i40 - 1;
                                                int i61 = i57;
                                                LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                                arrayDeque.add(0, lazyListMeasuredItemB3);
                                                iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                                i59 += lazyListMeasuredItemB3.q;
                                                i40 = i60;
                                                i57 = i61;
                                                i34 = i34;
                                            }
                                            i18 = i34;
                                            i110 = i17 + i57;
                                            if (i59 < 0) {
                                                i110 += i59;
                                                i19 = i58 + i59;
                                                i20 = i40;
                                                i21 = 0;
                                            } else {
                                                i21 = i59;
                                                i19 = i58;
                                                i20 = i40;
                                            }
                                        } else {
                                            i18 = i34;
                                            i19 = i51;
                                            i110 = i17;
                                            i20 = i40;
                                            i21 = i50;
                                        }
                                        int i62 = iMax2;
                                        float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i110) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i110)) ? fFloatValue : i110;
                                        float f3 = fFloatValue - f2;
                                        float f4 = (!z19 || i110 <= i17 || f3 > 0.0f) ? 0.0f : (i110 - i17) + f3;
                                        if (i21 < 0) {
                                            j.x("negative currentFirstItemScrollOffset");
                                            return null;
                                        }
                                        int i63 = -i21;
                                        LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                        if (i18 > 0 || iB5 < 0) {
                                            int i64 = arrayDeque.h;
                                            int i65 = 0;
                                            while (true) {
                                                if (i65 >= i64) {
                                                    i22 = i21;
                                                    lazyListMeasuredItem = lazyListMeasuredItem5;
                                                    break;
                                                }
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                                if (i21 == 0 || i66 > i21) {
                                                    i22 = i21;
                                                    break;
                                                }
                                                i22 = i21;
                                                if (i65 == arrayDeque.getH() - 1) {
                                                    break;
                                                }
                                                i21 = i22 - i66;
                                                i65++;
                                                lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                            }
                                            lazyListMeasuredItem2 = lazyListMeasuredItem;
                                        } else {
                                            i22 = i21;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                        }
                                        int iMax4 = Math.max(0, i20);
                                        int i67 = i20 - 1;
                                        List arrayList4 = null;
                                        if (iMax4 <= i67) {
                                            while (true) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(i67));
                                                if (i67 == iMax4) {
                                                    break;
                                                }
                                                i67--;
                                            }
                                        }
                                        int size = listA.size() - 1;
                                        if (size >= 0) {
                                            while (true) {
                                                int i68 = size - 1;
                                                int iIntValue = ((Number) listA.get(size)).intValue();
                                                if (iIntValue < iMax4) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(r1.b(iIntValue));
                                                }
                                                if (i68 < 0) {
                                                    break;
                                                }
                                                size = i68;
                                            }
                                        }
                                        if (arrayList4 == null) {
                                            arrayList4 = emptyList;
                                        }
                                        int iMax5 = i62;
                                        int i69 = 0;
                                        for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                            iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                            i69++;
                                        }
                                        int i70 = iB - 1;
                                        int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                        int i71 = iMax5;
                                        int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                        if (i72 <= iMin2) {
                                            ArrayList arrayList5 = null;
                                            while (true) {
                                                if (arrayList5 == null) {
                                                    arrayList5 = new ArrayList();
                                                }
                                                z7 = z15;
                                                arrayList = arrayList5;
                                                z8 = z13;
                                                arrayList.add(r1.b(i72));
                                                if (i72 == iMin2) {
                                                    break;
                                                }
                                                i72++;
                                                z13 = z8;
                                                arrayList5 = arrayList;
                                                z15 = z7;
                                            }
                                        } else {
                                            z7 = z15;
                                            z8 = z13;
                                            arrayList = null;
                                        }
                                        if (!z19 || lazyListMeasureResult2 == null) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            List list = lazyListMeasureResult2.g;
                                            if (list.isEmpty()) {
                                                f2 = f2;
                                                arrayList2 = arrayList;
                                            } else {
                                                int size3 = list.size() - 1;
                                                ArrayList arrayList6 = arrayList;
                                                while (true) {
                                                    if (-1 >= size3) {
                                                        lazyListItemInfo = null;
                                                        break;
                                                    }
                                                    if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                        lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                        break;
                                                    }
                                                    size3--;
                                                }
                                                LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                                if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                    int i73 = a;
                                                    arrayList2 = arrayList6;
                                                    while (true) {
                                                        lazyListItemInfo2 = lazyListItemInfo3;
                                                        if (arrayList2 != null) {
                                                            int size4 = arrayList2.size();
                                                            int i74 = 0;
                                                            while (true) {
                                                                if (i74 >= size4) {
                                                                    obj8 = null;
                                                                    break;
                                                                }
                                                                obj8 = arrayList2.get(i74);
                                                                int i75 = size4;
                                                                if (((LazyListMeasuredItem) obj8).a == i73) {
                                                                    break;
                                                                }
                                                                i74++;
                                                                size4 = i75;
                                                            }
                                                            lazyListMeasuredItem4 = (LazyListMeasuredItem) obj8;
                                                        } else {
                                                            lazyListMeasuredItem4 = null;
                                                        }
                                                        if (lazyListMeasuredItem4 == null) {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(i73));
                                                        }
                                                        if (i73 == iMin) {
                                                            break;
                                                        }
                                                        i73++;
                                                        lazyListItemInfo3 = lazyListItemInfo2;
                                                        f2 = f2;
                                                    }
                                                } else {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    f2 = f2;
                                                    arrayList2 = arrayList6;
                                                }
                                                float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                                if (o > 0.0f) {
                                                    int a2 = lazyListItemInfo2.getA() + 1;
                                                    int i76 = 0;
                                                    while (a2 < iB && i76 < o) {
                                                        if (a2 <= iMin2) {
                                                            int h = arrayDeque.getH();
                                                            int i77 = 0;
                                                            while (true) {
                                                                if (i77 >= h) {
                                                                    f = o;
                                                                    obj7 = null;
                                                                    break;
                                                                }
                                                                obj7 = arrayDeque.get(i77);
                                                                f = o;
                                                                if (((LazyListMeasuredItem) obj7).a == a2) {
                                                                    break;
                                                                }
                                                                i77++;
                                                                o = f;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj7;
                                                        } else {
                                                            f = o;
                                                            if (arrayList2 != null) {
                                                                int size5 = arrayList2.size();
                                                                int i78 = 0;
                                                                while (true) {
                                                                    if (i78 >= size5) {
                                                                        obj6 = null;
                                                                        break;
                                                                    }
                                                                    obj6 = arrayList2.get(i78);
                                                                    int i79 = size5;
                                                                    if (((LazyListMeasuredItem) obj6).a == a2) {
                                                                        break;
                                                                    }
                                                                    i78++;
                                                                    size5 = i79;
                                                                }
                                                                lazyListMeasuredItem3 = (LazyListMeasuredItem) obj6;
                                                            } else {
                                                                lazyListMeasuredItem3 = null;
                                                            }
                                                        }
                                                        if (lazyListMeasuredItem3 != null) {
                                                            a2++;
                                                            i23 = lazyListMeasuredItem3.q;
                                                        } else {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(a2));
                                                            a2++;
                                                            i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                        }
                                                        i76 += i23;
                                                        o = f;
                                                    }
                                                }
                                            }
                                        }
                                        if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                            iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                        }
                                        int size6 = listA.size();
                                        for (int i80 = 0; i80 < size6; i80++) {
                                            int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                            if (iIntValue2 > iMin2) {
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                arrayList2.add(r1.b(iIntValue2));
                                            }
                                        }
                                        if (arrayList2 == null) {
                                            arrayList2 = emptyList;
                                        }
                                        int size7 = arrayList2.size();
                                        int iMax6 = i71;
                                        for (int i81 = 0; i81 < size7; i81++) {
                                            iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                        }
                                        boolean z110 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                        int iF = ConstraintsKt.f(jH, z7 ? iMax6 : i19);
                                        if (z7) {
                                            iMax6 = i19;
                                        }
                                        int iE = ConstraintsKt.e(jH, iMax6);
                                        List list2 = arrayList4;
                                        int i82 = z7 ? iE : iF;
                                        boolean z20 = i19 < Math.min(i82, i31);
                                        if (z20 && i63 != 0) {
                                            j.m("non-zero itemsScrollOffset");
                                            return null;
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                        final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                        if (!z20) {
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function3 = function4;
                                            lazyListState6 = lazyListState6;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                            int size8 = list2.size();
                                            int i83 = i63;
                                            for (int i84 = 0; i84 < size8; i84++) {
                                                LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                                i83 -= lazyListMeasuredItem7.q;
                                                lazyListMeasuredItem7.e(i83, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem7);
                                            }
                                            int h2 = arrayDeque.getH();
                                            int i85 = i63;
                                            for (int i86 = 0; i86 < h2; i86++) {
                                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                                lazyListMeasuredItem8.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem8);
                                                i85 += lazyListMeasuredItem8.q;
                                            }
                                            int size9 = arrayList2.size();
                                            for (int i87 = 0; i87 < size9; i87++) {
                                                LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                                lazyListMeasuredItem9.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem9);
                                                i85 += lazyListMeasuredItem9.q;
                                            }
                                        } else {
                                            if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                                j.x("no extra items");
                                                return lazyListMeasuredItem6;
                                            }
                                            int h3 = arrayDeque.getH();
                                            int[] iArr = new int[h3];
                                            for (int i88 = 0; i88 < h3; i88++) {
                                                iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z11 ? i88 : (h3 - i88) - 1)).p;
                                            }
                                            int[] iArr2 = new int[h3];
                                            for (int i89 = 0; i89 < h3; i89++) {
                                                iArr2[i89] = 0;
                                            }
                                            if (z7) {
                                                if (vertical11 == null) {
                                                    j.x("null verticalArrangement when isVertical == true");
                                                    return lazyListMeasuredItem6;
                                                }
                                                vertical11.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function3 = function4;
                                            } else {
                                                if (horizontal12 == null) {
                                                    j.x("null horizontalArrangement when isVertical == false");
                                                    return lazyListMeasuredItem6;
                                                }
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function3 = function4;
                                                horizontal12.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                            }
                                            IntProgression intProgressionY = ArraysKt.y(iArr2);
                                            if (z11) {
                                                intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                            }
                                            int i90 = intProgressionY.f;
                                            int i91 = intProgressionY.g;
                                            int i92 = intProgressionY.h;
                                            if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                                while (true) {
                                                    int i93 = iArr2[i90];
                                                    LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z11 ? i90 : (h3 - i90) - 1);
                                                    if (z11) {
                                                        i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                    }
                                                    lazyListMeasuredItem10.e(i93, iF, iE);
                                                    arrayList7.add(lazyListMeasuredItem10);
                                                    if (i90 == i91) {
                                                        break;
                                                    }
                                                    i90 += i92;
                                                    i82 = i82;
                                                    i92 = i92;
                                                }
                                            }
                                        }
                                        float f5 = f2;
                                        int i94 = (int) f5;
                                        int i95 = i19;
                                        int i96 = i54;
                                        final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                        boolean z21 = z7;
                                        lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z19, z8, contextScope3);
                                        boolean z22 = i96 < iB || i95 > i31;
                                        MeasureResult measureResult = (MeasureResult) function3.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj9) {
                                                LazyListMeasuredItem lazyListMeasuredItem12;
                                                boolean z23;
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj9;
                                                ArrayList arrayList8 = arrayList7;
                                                int size10 = arrayList8.size();
                                                int i97 = 0;
                                                while (true) {
                                                    lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                    z23 = z19;
                                                    if (i97 >= size10) {
                                                        break;
                                                    }
                                                    LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                    if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                        lazyListMeasuredItem13.d(placementScope, z23);
                                                    }
                                                    i97++;
                                                }
                                                if (lazyListMeasuredItem12 != null) {
                                                    lazyListMeasuredItem12.d(placementScope, z23);
                                                }
                                                mutableState.getF();
                                                return Unit.a;
                                            }
                                        });
                                        if (z110) {
                                            arrayList3 = arrayList7;
                                        } else {
                                            ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                            int size10 = arrayList7.size();
                                            for (int i97 = 0; i97 < size10; i97++) {
                                                Object obj9 = arrayList7.get(i97);
                                                LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj9;
                                                if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                    arrayList8.add(obj9);
                                                }
                                            }
                                            arrayList3 = arrayList8;
                                        }
                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z17, arrayList3, i45, i47, iB, z21 ? orientation4 : orientation3, i28, iB5);
                                    }
                                    LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                    lazyListState6.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                    return lazyListMeasureResult3;
                                } catch (Throwable th) {
                                    Snapshot.p(snapshotJ);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                snapshotA.c();
                                throw th2;
                            }
                        }
                    };
                    vertical6 = vertical10;
                    horizontal7 = horizontal5;
                    lazyListState2 = lazyListState;
                    kProperty1 = kProperty0;
                    composerImpl.C(objF4);
                    z4 = false;
                } else {
                    composerImpl = composerImplO;
                    final Alignment.Vertical vertical11 = vertical4;
                    objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            float d;
                            long jA;
                            int i17;
                            int i18;
                            int i19;
                            int i110;
                            int i20;
                            int i21;
                            int i22;
                            LazyListMeasuredItem lazyListMeasuredItem;
                            LazyListMeasuredItem lazyListMeasuredItem2;
                            boolean z7;
                            boolean z8;
                            ArrayList arrayList;
                            List arrayList2;
                            LazyLayoutMeasureScope lazyLayoutMeasureScope;
                            Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function3;
                            ArrayList arrayList3;
                            LazyListMeasureResult lazyListMeasureResult;
                            LazyListItemInfo lazyListItemInfo;
                            LazyListItemInfo lazyListItemInfo2;
                            float f;
                            LazyListMeasuredItem lazyListMeasuredItem3;
                            Object obj6;
                            int i23;
                            Object obj7;
                            int a;
                            int iMin;
                            LazyListMeasuredItem lazyListMeasuredItem4;
                            Object obj8;
                            int i24;
                            final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj4;
                            final long j = ((Constraints) obj5).a;
                            LazyListState lazyListState5 = lazyListState;
                            boolean z9 = lazyListState5.a || lazyLayoutMeasureScope2.D0();
                            Orientation orientation3 = Orientation.g;
                            Orientation orientation4 = Orientation.f;
                            boolean z10 = z2;
                            CheckScrollableContainerConstraintsKt.a(j, z10 ? orientation4 : orientation3);
                            PaddingValues paddingValues2 = paddingValues;
                            int iB1 = z10 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB2 = z10 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                            int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                            final int i25 = iB3 + iB4;
                            final int i26 = iB1 + iB2;
                            int i27 = z10 ? i25 : i26;
                            boolean z11 = z;
                            if (z10 && !z11) {
                                iB2 = iB3;
                            } else if (z10 && z11) {
                                iB2 = iB4;
                            } else if (!z10 && !z11) {
                                iB2 = iB1;
                            }
                            int i28 = i27 - iB2;
                            long jH = ConstraintsKt.h(-i26, -i25, j);
                            lazyListState5.h = lazyLayoutMeasureScope2;
                            LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                            LazyItemScopeImpl c = lazyListItemProvider.getC();
                            int i29 = Constraints.i(jH);
                            int iH = Constraints.h(jH);
                            c.a.m(i29);
                            c.b.m(iH);
                            Arrangement.Horizontal horizontal12 = horizontal6;
                            Arrangement.Vertical vertical12 = vertical5;
                            if (z10) {
                                if (vertical12 == null) {
                                    j.x("null verticalArrangement when isVertical == true");
                                    return null;
                                }
                                d = vertical12.getD();
                            } else {
                                if (horizontal12 == null) {
                                    j.x("null horizontalAlignment when isVertical == false");
                                    return null;
                                }
                                d = horizontal12.getD();
                            }
                            int iB5 = lazyLayoutMeasureScope2.b1(d);
                            int iB = lazyListItemProvider.b();
                            int iH2 = z10 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                            if (!z11 || iH2 > 0) {
                                jA = IntOffsetKt.a(iB1, iB3);
                            } else {
                                if (!z10) {
                                    iB1 += iH2;
                                }
                                if (z10) {
                                    iB3 += iH2;
                                }
                                jA = IntOffsetKt.a(iB1, iB3);
                            }
                            int i30 = iB2;
                            int i31 = iH2;
                            ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical11, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                                public final /* synthetic */ boolean d;
                                public final /* synthetic */ LazyLayoutMeasureScope e;
                                public final /* synthetic */ int f;
                                public final /* synthetic */ int g;
                                public final /* synthetic */ Alignment.Horizontal h;
                                public final /* synthetic */ Alignment.Vertical i;
                                public final /* synthetic */ boolean j;
                                public final /* synthetic */ int k;
                                public final /* synthetic */ int l;
                                public final /* synthetic */ long m;
                                public final /* synthetic */ LazyListState n;

                                {
                                    this.d = z;
                                    this.e = lazyLayoutMeasureScope2;
                                    this.f = iB;
                                    this.g = iB5;
                                    this.h = horizontal;
                                    this.i = vertical;
                                    this.j = z;
                                    this.k = i30;
                                    this.l = i28;
                                    this.m = jA;
                                    this.n = lazyListState;
                                }

                                @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                                public final LazyListMeasuredItem a(int i32, Object obj9, Object obj10, List list) {
                                    return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj9, obj10, this.n.q);
                                }
                            };
                            lazyListState5.s = r1.c;
                            Snapshot snapshotA = Snapshot.Companion.a();
                            try {
                                Snapshot snapshotJ = snapshotA.j();
                                try {
                                    int iH3 = lazyListState5.h();
                                    LazyListScrollPosition lazyListScrollPosition = lazyListState5.c;
                                    int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                    if (iH3 != iA) {
                                        lazyListScrollPosition.a.m(iA);
                                        lazyListScrollPosition.e.c(iH3);
                                    }
                                    int i32 = lazyListState5.i();
                                    Snapshot.p(snapshotJ);
                                    snapshotA.c();
                                    List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState5.t, lazyListState5.r);
                                    float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z9) ? lazyListState5.g : ((Number) lazyListState5.z.g.getF()).floatValue();
                                    lazyListItemProvider.h();
                                    LazyListItemAnimator lazyListItemAnimator = lazyListState5.q;
                                    boolean zD0 = lazyLayoutMeasureScope2.D0();
                                    LazyListMeasureResult lazyListMeasureResult2 = lazyListState5.b;
                                    ContextScope contextScope3 = lazyListState5.y;
                                    if (contextScope3 == null) {
                                        j.x("coroutineScope should be not null");
                                        return null;
                                    }
                                    final MutableState mutableState = lazyListState5.w;
                                    LazyListState lazyListState6 = lazyListState5;
                                    Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function4 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj9, Object obj10, Object obj11) {
                                            int iIntValue = ((Number) obj9).intValue();
                                            int iIntValue2 = ((Number) obj10).intValue();
                                            int i33 = iIntValue + i26;
                                            long j2 = j;
                                            int iF = ConstraintsKt.f(j2, i33);
                                            int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                            Map map = EmptyMap.f;
                                            return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj11);
                                        }
                                    };
                                    if (i30 < 0) {
                                        j.x("invalid beforeContentPadding");
                                        return null;
                                    }
                                    if (i28 < 0) {
                                        j.x("invalid afterContentPadding");
                                        return null;
                                    }
                                    boolean z12 = z2;
                                    EmptyList emptyList = EmptyList.f;
                                    if (iB <= 0) {
                                        int iK = Constraints.k(jH);
                                        int iJ = Constraints.j(jH);
                                        lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z12, zD0, z9, contextScope3);
                                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function4.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z12 ? orientation4 : orientation3, i28, iB5);
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        lazyListState6 = lazyListState6;
                                    } else {
                                        int i33 = i32;
                                        boolean z13 = z9;
                                        boolean z14 = z12;
                                        int i34 = i30;
                                        if (iA >= iB) {
                                            iA = iB - 1;
                                            i33 = 0;
                                        }
                                        int iB6 = MathKt.b(fFloatValue);
                                        int i35 = i33 - iB6;
                                        if (iA == 0 && i35 < 0) {
                                            iB6 += i35;
                                            i35 = 0;
                                        }
                                        ArrayDeque arrayDeque = new ArrayDeque();
                                        int i36 = iA;
                                        int i37 = -i34;
                                        int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                        int i39 = i35 + i38;
                                        int i40 = i36;
                                        int iMax = 0;
                                        while (i39 < 0 && i40 > 0) {
                                            int i41 = iB6;
                                            int i42 = i40 - 1;
                                            int i43 = i37;
                                            LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                            arrayDeque.add(0, lazyListMeasuredItemB);
                                            iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                            i39 += lazyListMeasuredItemB.q;
                                            i40 = i42;
                                            iB6 = i41;
                                            z14 = z14;
                                            i37 = i43;
                                        }
                                        int i44 = iB6;
                                        int i45 = i37;
                                        boolean z15 = z14;
                                        if (i39 < i38) {
                                            i17 = i44 + i39;
                                            i39 = i38;
                                        } else {
                                            i17 = i44;
                                        }
                                        int i46 = i39 - i38;
                                        int i47 = i31 + i28;
                                        int i48 = i47 < 0 ? 0 : i47;
                                        int i49 = iMax;
                                        int i50 = i46;
                                        int i51 = -i46;
                                        int i52 = i40;
                                        int i53 = 0;
                                        boolean z16 = false;
                                        while (i53 < arrayDeque.h) {
                                            if (i51 >= i48) {
                                                arrayDeque.c(i53);
                                                z16 = true;
                                            } else {
                                                i52++;
                                                i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                                i53++;
                                            }
                                        }
                                        int iMax2 = i49;
                                        int i54 = i52;
                                        boolean z17 = z16;
                                        while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                            int i55 = i48;
                                            LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                            boolean z18 = zD0;
                                            int i56 = lazyListMeasuredItemB2.q;
                                            i51 += i56;
                                            if (i51 <= i38) {
                                                i24 = i38;
                                                if (i54 != iB - 1) {
                                                    i50 -= i56;
                                                    i40 = i54 + 1;
                                                    z17 = true;
                                                }
                                                i54++;
                                                i48 = i55;
                                                zD0 = z18;
                                                i38 = i24;
                                            } else {
                                                i24 = i38;
                                            }
                                            int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                            arrayDeque.addLast(lazyListMeasuredItemB2);
                                            iMax2 = iMax3;
                                            i54++;
                                            i48 = i55;
                                            zD0 = z18;
                                            i38 = i24;
                                        }
                                        final boolean z19 = zD0;
                                        if (i51 < i31) {
                                            int i57 = i31 - i51;
                                            int i58 = i51 + i57;
                                            int i59 = i50 - i57;
                                            while (i59 < i34 && i40 > 0) {
                                                int i60 = i40 - 1;
                                                int i61 = i57;
                                                LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                                arrayDeque.add(0, lazyListMeasuredItemB3);
                                                iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                                i59 += lazyListMeasuredItemB3.q;
                                                i40 = i60;
                                                i57 = i61;
                                                i34 = i34;
                                            }
                                            i18 = i34;
                                            i110 = i17 + i57;
                                            if (i59 < 0) {
                                                i110 += i59;
                                                i19 = i58 + i59;
                                                i20 = i40;
                                                i21 = 0;
                                            } else {
                                                i21 = i59;
                                                i19 = i58;
                                                i20 = i40;
                                            }
                                        } else {
                                            i18 = i34;
                                            i19 = i51;
                                            i110 = i17;
                                            i20 = i40;
                                            i21 = i50;
                                        }
                                        int i62 = iMax2;
                                        float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i110) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i110)) ? fFloatValue : i110;
                                        float f3 = fFloatValue - f2;
                                        float f4 = (!z19 || i110 <= i17 || f3 > 0.0f) ? 0.0f : (i110 - i17) + f3;
                                        if (i21 < 0) {
                                            j.x("negative currentFirstItemScrollOffset");
                                            return null;
                                        }
                                        int i63 = -i21;
                                        LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                        if (i18 > 0 || iB5 < 0) {
                                            int i64 = arrayDeque.h;
                                            int i65 = 0;
                                            while (true) {
                                                if (i65 >= i64) {
                                                    i22 = i21;
                                                    lazyListMeasuredItem = lazyListMeasuredItem5;
                                                    break;
                                                }
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                                if (i21 == 0 || i66 > i21) {
                                                    i22 = i21;
                                                    break;
                                                }
                                                i22 = i21;
                                                if (i65 == arrayDeque.getH() - 1) {
                                                    break;
                                                }
                                                i21 = i22 - i66;
                                                i65++;
                                                lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                            }
                                            lazyListMeasuredItem2 = lazyListMeasuredItem;
                                        } else {
                                            i22 = i21;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                        }
                                        int iMax4 = Math.max(0, i20);
                                        int i67 = i20 - 1;
                                        List arrayList4 = null;
                                        if (iMax4 <= i67) {
                                            while (true) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(i67));
                                                if (i67 == iMax4) {
                                                    break;
                                                }
                                                i67--;
                                            }
                                        }
                                        int size = listA.size() - 1;
                                        if (size >= 0) {
                                            while (true) {
                                                int i68 = size - 1;
                                                int iIntValue = ((Number) listA.get(size)).intValue();
                                                if (iIntValue < iMax4) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(r1.b(iIntValue));
                                                }
                                                if (i68 < 0) {
                                                    break;
                                                }
                                                size = i68;
                                            }
                                        }
                                        if (arrayList4 == null) {
                                            arrayList4 = emptyList;
                                        }
                                        int iMax5 = i62;
                                        int i69 = 0;
                                        for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                            iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                            i69++;
                                        }
                                        int i70 = iB - 1;
                                        int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                        int i71 = iMax5;
                                        int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                        if (i72 <= iMin2) {
                                            ArrayList arrayList5 = null;
                                            while (true) {
                                                if (arrayList5 == null) {
                                                    arrayList5 = new ArrayList();
                                                }
                                                z7 = z15;
                                                arrayList = arrayList5;
                                                z8 = z13;
                                                arrayList.add(r1.b(i72));
                                                if (i72 == iMin2) {
                                                    break;
                                                }
                                                i72++;
                                                z13 = z8;
                                                arrayList5 = arrayList;
                                                z15 = z7;
                                            }
                                        } else {
                                            z7 = z15;
                                            z8 = z13;
                                            arrayList = null;
                                        }
                                        if (!z19 || lazyListMeasureResult2 == null) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            List list = lazyListMeasureResult2.g;
                                            if (list.isEmpty()) {
                                                f2 = f2;
                                                arrayList2 = arrayList;
                                            } else {
                                                int size3 = list.size() - 1;
                                                ArrayList arrayList6 = arrayList;
                                                while (true) {
                                                    if (-1 >= size3) {
                                                        lazyListItemInfo = null;
                                                        break;
                                                    }
                                                    if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                        lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                        break;
                                                    }
                                                    size3--;
                                                }
                                                LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                                if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                    int i73 = a;
                                                    arrayList2 = arrayList6;
                                                    while (true) {
                                                        lazyListItemInfo2 = lazyListItemInfo3;
                                                        if (arrayList2 != null) {
                                                            int size4 = arrayList2.size();
                                                            int i74 = 0;
                                                            while (true) {
                                                                if (i74 >= size4) {
                                                                    obj8 = null;
                                                                    break;
                                                                }
                                                                obj8 = arrayList2.get(i74);
                                                                int i75 = size4;
                                                                if (((LazyListMeasuredItem) obj8).a == i73) {
                                                                    break;
                                                                }
                                                                i74++;
                                                                size4 = i75;
                                                            }
                                                            lazyListMeasuredItem4 = (LazyListMeasuredItem) obj8;
                                                        } else {
                                                            lazyListMeasuredItem4 = null;
                                                        }
                                                        if (lazyListMeasuredItem4 == null) {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(i73));
                                                        }
                                                        if (i73 == iMin) {
                                                            break;
                                                        }
                                                        i73++;
                                                        lazyListItemInfo3 = lazyListItemInfo2;
                                                        f2 = f2;
                                                    }
                                                } else {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    f2 = f2;
                                                    arrayList2 = arrayList6;
                                                }
                                                float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                                if (o > 0.0f) {
                                                    int a2 = lazyListItemInfo2.getA() + 1;
                                                    int i76 = 0;
                                                    while (a2 < iB && i76 < o) {
                                                        if (a2 <= iMin2) {
                                                            int h = arrayDeque.getH();
                                                            int i77 = 0;
                                                            while (true) {
                                                                if (i77 >= h) {
                                                                    f = o;
                                                                    obj7 = null;
                                                                    break;
                                                                }
                                                                obj7 = arrayDeque.get(i77);
                                                                f = o;
                                                                if (((LazyListMeasuredItem) obj7).a == a2) {
                                                                    break;
                                                                }
                                                                i77++;
                                                                o = f;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj7;
                                                        } else {
                                                            f = o;
                                                            if (arrayList2 != null) {
                                                                int size5 = arrayList2.size();
                                                                int i78 = 0;
                                                                while (true) {
                                                                    if (i78 >= size5) {
                                                                        obj6 = null;
                                                                        break;
                                                                    }
                                                                    obj6 = arrayList2.get(i78);
                                                                    int i79 = size5;
                                                                    if (((LazyListMeasuredItem) obj6).a == a2) {
                                                                        break;
                                                                    }
                                                                    i78++;
                                                                    size5 = i79;
                                                                }
                                                                lazyListMeasuredItem3 = (LazyListMeasuredItem) obj6;
                                                            } else {
                                                                lazyListMeasuredItem3 = null;
                                                            }
                                                        }
                                                        if (lazyListMeasuredItem3 != null) {
                                                            a2++;
                                                            i23 = lazyListMeasuredItem3.q;
                                                        } else {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(a2));
                                                            a2++;
                                                            i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                        }
                                                        i76 += i23;
                                                        o = f;
                                                    }
                                                }
                                            }
                                        }
                                        if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                            iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                        }
                                        int size6 = listA.size();
                                        for (int i80 = 0; i80 < size6; i80++) {
                                            int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                            if (iIntValue2 > iMin2) {
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                arrayList2.add(r1.b(iIntValue2));
                                            }
                                        }
                                        if (arrayList2 == null) {
                                            arrayList2 = emptyList;
                                        }
                                        int size7 = arrayList2.size();
                                        int iMax6 = i71;
                                        for (int i81 = 0; i81 < size7; i81++) {
                                            iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                        }
                                        boolean z110 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                        int iF = ConstraintsKt.f(jH, z7 ? iMax6 : i19);
                                        if (z7) {
                                            iMax6 = i19;
                                        }
                                        int iE = ConstraintsKt.e(jH, iMax6);
                                        List list2 = arrayList4;
                                        int i82 = z7 ? iE : iF;
                                        boolean z20 = i19 < Math.min(i82, i31);
                                        if (z20 && i63 != 0) {
                                            j.m("non-zero itemsScrollOffset");
                                            return null;
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                        final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                        if (!z20) {
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function3 = function4;
                                            lazyListState6 = lazyListState6;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                            int size8 = list2.size();
                                            int i83 = i63;
                                            for (int i84 = 0; i84 < size8; i84++) {
                                                LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                                i83 -= lazyListMeasuredItem7.q;
                                                lazyListMeasuredItem7.e(i83, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem7);
                                            }
                                            int h2 = arrayDeque.getH();
                                            int i85 = i63;
                                            for (int i86 = 0; i86 < h2; i86++) {
                                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                                lazyListMeasuredItem8.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem8);
                                                i85 += lazyListMeasuredItem8.q;
                                            }
                                            int size9 = arrayList2.size();
                                            for (int i87 = 0; i87 < size9; i87++) {
                                                LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                                lazyListMeasuredItem9.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem9);
                                                i85 += lazyListMeasuredItem9.q;
                                            }
                                        } else {
                                            if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                                j.x("no extra items");
                                                return lazyListMeasuredItem6;
                                            }
                                            int h3 = arrayDeque.getH();
                                            int[] iArr = new int[h3];
                                            for (int i88 = 0; i88 < h3; i88++) {
                                                iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z11 ? i88 : (h3 - i88) - 1)).p;
                                            }
                                            int[] iArr2 = new int[h3];
                                            for (int i89 = 0; i89 < h3; i89++) {
                                                iArr2[i89] = 0;
                                            }
                                            if (z7) {
                                                if (vertical12 == null) {
                                                    j.x("null verticalArrangement when isVertical == true");
                                                    return lazyListMeasuredItem6;
                                                }
                                                vertical12.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function3 = function4;
                                            } else {
                                                if (horizontal12 == null) {
                                                    j.x("null horizontalArrangement when isVertical == false");
                                                    return lazyListMeasuredItem6;
                                                }
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function3 = function4;
                                                horizontal12.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                            }
                                            IntProgression intProgressionY = ArraysKt.y(iArr2);
                                            if (z11) {
                                                intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                            }
                                            int i90 = intProgressionY.f;
                                            int i91 = intProgressionY.g;
                                            int i92 = intProgressionY.h;
                                            if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                                while (true) {
                                                    int i93 = iArr2[i90];
                                                    LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z11 ? i90 : (h3 - i90) - 1);
                                                    if (z11) {
                                                        i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                    }
                                                    lazyListMeasuredItem10.e(i93, iF, iE);
                                                    arrayList7.add(lazyListMeasuredItem10);
                                                    if (i90 == i91) {
                                                        break;
                                                    }
                                                    i90 += i92;
                                                    i82 = i82;
                                                    i92 = i92;
                                                }
                                            }
                                        }
                                        float f5 = f2;
                                        int i94 = (int) f5;
                                        int i95 = i19;
                                        int i96 = i54;
                                        final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                        boolean z21 = z7;
                                        lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z19, z8, contextScope3);
                                        boolean z22 = i96 < iB || i95 > i31;
                                        MeasureResult measureResult = (MeasureResult) function3.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj9) {
                                                LazyListMeasuredItem lazyListMeasuredItem12;
                                                boolean z23;
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj9;
                                                ArrayList arrayList8 = arrayList7;
                                                int size10 = arrayList8.size();
                                                int i97 = 0;
                                                while (true) {
                                                    lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                    z23 = z19;
                                                    if (i97 >= size10) {
                                                        break;
                                                    }
                                                    LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                    if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                        lazyListMeasuredItem13.d(placementScope, z23);
                                                    }
                                                    i97++;
                                                }
                                                if (lazyListMeasuredItem12 != null) {
                                                    lazyListMeasuredItem12.d(placementScope, z23);
                                                }
                                                mutableState.getF();
                                                return Unit.a;
                                            }
                                        });
                                        if (z110) {
                                            arrayList3 = arrayList7;
                                        } else {
                                            ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                            int size10 = arrayList7.size();
                                            for (int i97 = 0; i97 < size10; i97++) {
                                                Object obj9 = arrayList7.get(i97);
                                                LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj9;
                                                if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                    arrayList8.add(obj9);
                                                }
                                            }
                                            arrayList3 = arrayList8;
                                        }
                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z17, arrayList3, i45, i47, iB, z21 ? orientation4 : orientation3, i28, iB5);
                                    }
                                    LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                    lazyListState6.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                    return lazyListMeasureResult3;
                                } catch (Throwable th) {
                                    Snapshot.p(snapshotJ);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                snapshotA.c();
                                throw th2;
                            }
                        }
                    };
                    vertical6 = vertical11;
                    horizontal7 = horizontal5;
                    lazyListState2 = lazyListState;
                    kProperty1 = kProperty0;
                    composerImpl.C(objF4);
                    z4 = false;
                }
                composerImpl.T(z4);
                Function2 function3 = (Function2) objF4;
                composerImpl.T(z4);
                OverscrollEffect overscrollEffectB2 = ScrollableDefaults.b(composerImpl);
                if (z2) {
                    orientation = Orientation.f;
                } else {
                    orientation = Orientation.g;
                }
                Orientation orientation3 = orientation;
                composerImpl2 = composerImpl;
                Modifier modifierA3 = LazyLayoutSemanticsKt.a(modifier.K(lazyListState2.o).K(lazyListState2.p), kProperty1, lazyLayoutSemanticState2, orientation3, z3, z, composerImpl2);
                KProperty0 kProperty3 = kProperty1;
                Modifier modifierA4 = ClipScrollableContainerKt.a(modifierA3, orientation3);
                composerImpl2.e(-1877443446);
                composerImpl2.e(511388516);
                zI4 = composerImpl2.I(lazyListState2) | composerImpl2.I(0);
                objF5 = composerImpl2.f();
                if (zI4) {
                    objF5 = new LazyListBeyondBoundsState(lazyListState2);
                    composerImpl2.C(objF5);
                } else {
                    objF5 = new LazyListBeyondBoundsState(lazyListState2);
                    composerImpl2.C(objF5);
                }
                composerImpl2.T(false);
                composerImpl2.T(false);
                LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo2 = lazyListState2.r;
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.k;
                z5 = z;
                LazyListState lazyListState5 = lazyListState2;
                Modifier modifierB2 = ScrollableKt.b(LazyLayoutBeyondBoundsModifierLocalKt.a(modifierA4, (LazyListBeyondBoundsState) objF5, lazyLayoutBeyondBoundsInfo2, z, (LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal2), orientation3, z3, composerImpl2).K(overscrollEffectB2.getS()), lazyListState5, orientation3, overscrollEffectB2, z3, ScrollableDefaults.c((LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal2), orientation3, z5), flingBehavior, lazyListState2.f);
                lazyListState3 = lazyListState5;
                composerImpl3 = composerImpl2;
                LazyLayoutKt.a(kProperty3, modifierB2, lazyListState3.x, function3, composerImpl3, 0);
                vertical7 = vertical5;
                vertical8 = vertical6;
            } else {
                if (i14 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i4 != 0) {
                    vertical3 = null;
                }
                if (i6 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i9 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                composerImplO.e(-343736148);
                mutableStateJ = SnapshotStateKt.j(function1, composerImplO);
                composerImplO.e(1157296644);
                zI = composerImplO.I(lazyListState3);
                objF = composerImplO.f();
                composer$Companion$Empty$1 = Composer.Companion.a;
                if (zI) {
                    final LazyItemScopeImpl lazyItemScopeImpl4 = new LazyItemScopeImpl();
                    lazyItemScopeImpl4.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    lazyItemScopeImpl4.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    final State stateC4 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                        }
                    });
                    objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC4.getF();
                            LazyListState lazyListState6 = lazyListState3;
                            return new LazyListItemProviderImpl(lazyListState6, lazyListIntervalContent, lazyItemScopeImpl4, new NearestRangeKeyIndexMap((IntRange) lazyListState6.c.e.getF(), lazyListIntervalContent));
                        }
                    }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                    composerImplO.C(objF);
                } else {
                    final LazyItemScopeImpl lazyItemScopeImpl5 = new LazyItemScopeImpl();
                    lazyItemScopeImpl5.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    lazyItemScopeImpl5.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    final State stateC5 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                        }
                    });
                    objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC5.getF();
                            LazyListState lazyListState6 = lazyListState3;
                            return new LazyListItemProviderImpl(lazyListState6, lazyListIntervalContent, lazyItemScopeImpl5, new NearestRangeKeyIndexMap((IntRange) lazyListState6.c.e.getF(), lazyListIntervalContent));
                        }
                    }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                kProperty0 = (KProperty0) objF;
                composerImplO.T(false);
                composerImplO.e(596174919);
                Boolean boolValueOf3 = Boolean.valueOf(z2);
                composerImplO.e(511388516);
                zI2 = composerImplO.I(boolValueOf3) | composerImplO.I(lazyListState3);
                objF2 = composerImplO.f();
                if (zI2) {
                    objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final boolean a() {
                            return lazyListState3.a();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int c() {
                            return lazyListState3.i();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int d() {
                            return lazyListState3.h();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object e(int i17, Continuation continuation) {
                            Object objL = LazyListState.l(lazyListState3, i17, (SuspendLambda) continuation);
                            return objL == CoroutineSingletons.f ? objL : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object f(float f, Continuation continuation) {
                            Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                            return objA == CoroutineSingletons.f ? objA : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final CollectionInfo g() {
                            return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                        }
                    };
                    composerImplO.C(objF2);
                } else {
                    objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final boolean a() {
                            return lazyListState3.a();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int c() {
                            return lazyListState3.i();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int d() {
                            return lazyListState3.h();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object e(int i17, Continuation continuation) {
                            Object objL = LazyListState.l(lazyListState3, i17, (SuspendLambda) continuation);
                            return objL == CoroutineSingletons.f ? objL : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object f(float f, Continuation continuation) {
                            Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                            return objA == CoroutineSingletons.f ? objA : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final CollectionInfo g() {
                            return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                LazyLayoutSemanticState lazyLayoutSemanticState3 = (LazyLayoutSemanticState) objF2;
                composerImplO.T(false);
                composerImplO.e(773894976);
                composerImplO.e(-492369756);
                objF3 = composerImplO.f();
                if (objF3 == composer$Companion$Empty$1) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                    composerImplO.C(compositionScopedCoroutineScopeCanceller3);
                    objF3 = compositionScopedCoroutineScopeCanceller3;
                }
                composerImplO.T(false);
                ContextScope contextScope3 = ((CompositionScopedCoroutineScopeCanceller) objF3).f;
                composerImplO.T(false);
                lazyListState3.y = contextScope3;
                composerImplO.e(183156450);
                Arrangement.Horizontal horizontal12 = horizontal4;
                vertical5 = vertical3;
                Object obj4 = obj;
                horizontal5 = horizontal3;
                objArr = new Object[]{lazyListState3, obj4, Boolean.valueOf(z), Boolean.valueOf(z2), horizontal5, vertical4, horizontal12, vertical5};
                horizontal6 = horizontal12;
                composerImplO.e(-568225417);
                zI3 = false;
                while (i11 < 8) {
                    zI3 |= composerImplO.I(objArr[i11]);
                }
                objF4 = composerImplO.f();
                if (zI3) {
                    composerImpl = composerImplO;
                    final Alignment.Vertical vertical12 = vertical4;
                    objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj5, Object obj6) {
                            float d;
                            long jA;
                            int i17;
                            int i18;
                            int i19;
                            int i110;
                            int i20;
                            int i21;
                            int i22;
                            LazyListMeasuredItem lazyListMeasuredItem;
                            LazyListMeasuredItem lazyListMeasuredItem2;
                            boolean z7;
                            boolean z8;
                            ArrayList arrayList;
                            List arrayList2;
                            LazyLayoutMeasureScope lazyLayoutMeasureScope;
                            Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function4;
                            ArrayList arrayList3;
                            LazyListMeasureResult lazyListMeasureResult;
                            LazyListItemInfo lazyListItemInfo;
                            LazyListItemInfo lazyListItemInfo2;
                            float f;
                            LazyListMeasuredItem lazyListMeasuredItem3;
                            Object obj7;
                            int i23;
                            Object obj8;
                            int a;
                            int iMin;
                            LazyListMeasuredItem lazyListMeasuredItem4;
                            Object obj9;
                            int i24;
                            final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj5;
                            final long j = ((Constraints) obj6).a;
                            LazyListState lazyListState6 = lazyListState;
                            boolean z9 = lazyListState6.a || lazyLayoutMeasureScope2.D0();
                            Orientation orientation4 = Orientation.g;
                            Orientation orientation5 = Orientation.f;
                            boolean z10 = z2;
                            CheckScrollableContainerConstraintsKt.a(j, z10 ? orientation5 : orientation4);
                            PaddingValues paddingValues2 = paddingValues;
                            int iB1 = z10 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB2 = z10 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                            int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                            final int i25 = iB3 + iB4;
                            final int i26 = iB1 + iB2;
                            int i27 = z10 ? i25 : i26;
                            boolean z11 = z;
                            if (z10 && !z11) {
                                iB2 = iB3;
                            } else if (z10 && z11) {
                                iB2 = iB4;
                            } else if (!z10 && !z11) {
                                iB2 = iB1;
                            }
                            int i28 = i27 - iB2;
                            long jH = ConstraintsKt.h(-i26, -i25, j);
                            lazyListState6.h = lazyLayoutMeasureScope2;
                            LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                            LazyItemScopeImpl c = lazyListItemProvider.getC();
                            int i29 = Constraints.i(jH);
                            int iH = Constraints.h(jH);
                            c.a.m(i29);
                            c.b.m(iH);
                            Arrangement.Horizontal horizontal13 = horizontal6;
                            Arrangement.Vertical vertical13 = vertical5;
                            if (z10) {
                                if (vertical13 == null) {
                                    j.x("null verticalArrangement when isVertical == true");
                                    return null;
                                }
                                d = vertical13.getD();
                            } else {
                                if (horizontal13 == null) {
                                    j.x("null horizontalAlignment when isVertical == false");
                                    return null;
                                }
                                d = horizontal13.getD();
                            }
                            int iB5 = lazyLayoutMeasureScope2.b1(d);
                            int iB = lazyListItemProvider.b();
                            int iH2 = z10 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                            if (!z11 || iH2 > 0) {
                                jA = IntOffsetKt.a(iB1, iB3);
                            } else {
                                if (!z10) {
                                    iB1 += iH2;
                                }
                                if (z10) {
                                    iB3 += iH2;
                                }
                                jA = IntOffsetKt.a(iB1, iB3);
                            }
                            int i30 = iB2;
                            int i31 = iH2;
                            ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical12, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                                public final /* synthetic */ boolean d;
                                public final /* synthetic */ LazyLayoutMeasureScope e;
                                public final /* synthetic */ int f;
                                public final /* synthetic */ int g;
                                public final /* synthetic */ Alignment.Horizontal h;
                                public final /* synthetic */ Alignment.Vertical i;
                                public final /* synthetic */ boolean j;
                                public final /* synthetic */ int k;
                                public final /* synthetic */ int l;
                                public final /* synthetic */ long m;
                                public final /* synthetic */ LazyListState n;

                                {
                                    this.d = z;
                                    this.e = lazyLayoutMeasureScope2;
                                    this.f = iB;
                                    this.g = iB5;
                                    this.h = horizontal;
                                    this.i = vertical;
                                    this.j = z;
                                    this.k = i30;
                                    this.l = i28;
                                    this.m = jA;
                                    this.n = lazyListState;
                                }

                                @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                                public final LazyListMeasuredItem a(int i32, Object obj10, Object obj11, List list) {
                                    return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj10, obj11, this.n.q);
                                }
                            };
                            lazyListState6.s = r1.c;
                            Snapshot snapshotA = Snapshot.Companion.a();
                            try {
                                Snapshot snapshotJ = snapshotA.j();
                                try {
                                    int iH3 = lazyListState6.h();
                                    LazyListScrollPosition lazyListScrollPosition = lazyListState6.c;
                                    int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                    if (iH3 != iA) {
                                        lazyListScrollPosition.a.m(iA);
                                        lazyListScrollPosition.e.c(iH3);
                                    }
                                    int i32 = lazyListState6.i();
                                    Snapshot.p(snapshotJ);
                                    snapshotA.c();
                                    List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState6.t, lazyListState6.r);
                                    float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z9) ? lazyListState6.g : ((Number) lazyListState6.z.g.getF()).floatValue();
                                    lazyListItemProvider.h();
                                    LazyListItemAnimator lazyListItemAnimator = lazyListState6.q;
                                    boolean zD0 = lazyLayoutMeasureScope2.D0();
                                    LazyListMeasureResult lazyListMeasureResult2 = lazyListState6.b;
                                    ContextScope contextScope4 = lazyListState6.y;
                                    if (contextScope4 == null) {
                                        j.x("coroutineScope should be not null");
                                        return null;
                                    }
                                    final MutableState mutableState = lazyListState6.w;
                                    LazyListState lazyListState7 = lazyListState6;
                                    Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function5 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj10, Object obj11, Object obj12) {
                                            int iIntValue = ((Number) obj10).intValue();
                                            int iIntValue2 = ((Number) obj11).intValue();
                                            int i33 = iIntValue + i26;
                                            long j2 = j;
                                            int iF = ConstraintsKt.f(j2, i33);
                                            int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                            Map map = EmptyMap.f;
                                            return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj12);
                                        }
                                    };
                                    if (i30 < 0) {
                                        j.x("invalid beforeContentPadding");
                                        return null;
                                    }
                                    if (i28 < 0) {
                                        j.x("invalid afterContentPadding");
                                        return null;
                                    }
                                    boolean z12 = z2;
                                    EmptyList emptyList = EmptyList.f;
                                    if (iB <= 0) {
                                        int iK = Constraints.k(jH);
                                        int iJ = Constraints.j(jH);
                                        lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z12, zD0, z9, contextScope4);
                                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function5.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z12 ? orientation5 : orientation4, i28, iB5);
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        lazyListState7 = lazyListState7;
                                    } else {
                                        int i33 = i32;
                                        boolean z13 = z9;
                                        boolean z14 = z12;
                                        int i34 = i30;
                                        if (iA >= iB) {
                                            iA = iB - 1;
                                            i33 = 0;
                                        }
                                        int iB6 = MathKt.b(fFloatValue);
                                        int i35 = i33 - iB6;
                                        if (iA == 0 && i35 < 0) {
                                            iB6 += i35;
                                            i35 = 0;
                                        }
                                        ArrayDeque arrayDeque = new ArrayDeque();
                                        int i36 = iA;
                                        int i37 = -i34;
                                        int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                        int i39 = i35 + i38;
                                        int i40 = i36;
                                        int iMax = 0;
                                        while (i39 < 0 && i40 > 0) {
                                            int i41 = iB6;
                                            int i42 = i40 - 1;
                                            int i43 = i37;
                                            LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                            arrayDeque.add(0, lazyListMeasuredItemB);
                                            iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                            i39 += lazyListMeasuredItemB.q;
                                            i40 = i42;
                                            iB6 = i41;
                                            z14 = z14;
                                            i37 = i43;
                                        }
                                        int i44 = iB6;
                                        int i45 = i37;
                                        boolean z15 = z14;
                                        if (i39 < i38) {
                                            i17 = i44 + i39;
                                            i39 = i38;
                                        } else {
                                            i17 = i44;
                                        }
                                        int i46 = i39 - i38;
                                        int i47 = i31 + i28;
                                        int i48 = i47 < 0 ? 0 : i47;
                                        int i49 = iMax;
                                        int i50 = i46;
                                        int i51 = -i46;
                                        int i52 = i40;
                                        int i53 = 0;
                                        boolean z16 = false;
                                        while (i53 < arrayDeque.h) {
                                            if (i51 >= i48) {
                                                arrayDeque.c(i53);
                                                z16 = true;
                                            } else {
                                                i52++;
                                                i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                                i53++;
                                            }
                                        }
                                        int iMax2 = i49;
                                        int i54 = i52;
                                        boolean z17 = z16;
                                        while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                            int i55 = i48;
                                            LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                            boolean z18 = zD0;
                                            int i56 = lazyListMeasuredItemB2.q;
                                            i51 += i56;
                                            if (i51 <= i38) {
                                                i24 = i38;
                                                if (i54 != iB - 1) {
                                                    i50 -= i56;
                                                    i40 = i54 + 1;
                                                    z17 = true;
                                                }
                                                i54++;
                                                i48 = i55;
                                                zD0 = z18;
                                                i38 = i24;
                                            } else {
                                                i24 = i38;
                                            }
                                            int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                            arrayDeque.addLast(lazyListMeasuredItemB2);
                                            iMax2 = iMax3;
                                            i54++;
                                            i48 = i55;
                                            zD0 = z18;
                                            i38 = i24;
                                        }
                                        final boolean z19 = zD0;
                                        if (i51 < i31) {
                                            int i57 = i31 - i51;
                                            int i58 = i51 + i57;
                                            int i59 = i50 - i57;
                                            while (i59 < i34 && i40 > 0) {
                                                int i60 = i40 - 1;
                                                int i61 = i57;
                                                LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                                arrayDeque.add(0, lazyListMeasuredItemB3);
                                                iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                                i59 += lazyListMeasuredItemB3.q;
                                                i40 = i60;
                                                i57 = i61;
                                                i34 = i34;
                                            }
                                            i18 = i34;
                                            i110 = i17 + i57;
                                            if (i59 < 0) {
                                                i110 += i59;
                                                i19 = i58 + i59;
                                                i20 = i40;
                                                i21 = 0;
                                            } else {
                                                i21 = i59;
                                                i19 = i58;
                                                i20 = i40;
                                            }
                                        } else {
                                            i18 = i34;
                                            i19 = i51;
                                            i110 = i17;
                                            i20 = i40;
                                            i21 = i50;
                                        }
                                        int i62 = iMax2;
                                        float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i110) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i110)) ? fFloatValue : i110;
                                        float f3 = fFloatValue - f2;
                                        float f4 = (!z19 || i110 <= i17 || f3 > 0.0f) ? 0.0f : (i110 - i17) + f3;
                                        if (i21 < 0) {
                                            j.x("negative currentFirstItemScrollOffset");
                                            return null;
                                        }
                                        int i63 = -i21;
                                        LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                        if (i18 > 0 || iB5 < 0) {
                                            int i64 = arrayDeque.h;
                                            int i65 = 0;
                                            while (true) {
                                                if (i65 >= i64) {
                                                    i22 = i21;
                                                    lazyListMeasuredItem = lazyListMeasuredItem5;
                                                    break;
                                                }
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                                if (i21 == 0 || i66 > i21) {
                                                    i22 = i21;
                                                    break;
                                                }
                                                i22 = i21;
                                                if (i65 == arrayDeque.getH() - 1) {
                                                    break;
                                                }
                                                i21 = i22 - i66;
                                                i65++;
                                                lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                            }
                                            lazyListMeasuredItem2 = lazyListMeasuredItem;
                                        } else {
                                            i22 = i21;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                        }
                                        int iMax4 = Math.max(0, i20);
                                        int i67 = i20 - 1;
                                        List arrayList4 = null;
                                        if (iMax4 <= i67) {
                                            while (true) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(i67));
                                                if (i67 == iMax4) {
                                                    break;
                                                }
                                                i67--;
                                            }
                                        }
                                        int size = listA.size() - 1;
                                        if (size >= 0) {
                                            while (true) {
                                                int i68 = size - 1;
                                                int iIntValue = ((Number) listA.get(size)).intValue();
                                                if (iIntValue < iMax4) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(r1.b(iIntValue));
                                                }
                                                if (i68 < 0) {
                                                    break;
                                                }
                                                size = i68;
                                            }
                                        }
                                        if (arrayList4 == null) {
                                            arrayList4 = emptyList;
                                        }
                                        int iMax5 = i62;
                                        int i69 = 0;
                                        for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                            iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                            i69++;
                                        }
                                        int i70 = iB - 1;
                                        int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                        int i71 = iMax5;
                                        int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                        if (i72 <= iMin2) {
                                            ArrayList arrayList5 = null;
                                            while (true) {
                                                if (arrayList5 == null) {
                                                    arrayList5 = new ArrayList();
                                                }
                                                z7 = z15;
                                                arrayList = arrayList5;
                                                z8 = z13;
                                                arrayList.add(r1.b(i72));
                                                if (i72 == iMin2) {
                                                    break;
                                                }
                                                i72++;
                                                z13 = z8;
                                                arrayList5 = arrayList;
                                                z15 = z7;
                                            }
                                        } else {
                                            z7 = z15;
                                            z8 = z13;
                                            arrayList = null;
                                        }
                                        if (!z19 || lazyListMeasureResult2 == null) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            List list = lazyListMeasureResult2.g;
                                            if (list.isEmpty()) {
                                                f2 = f2;
                                                arrayList2 = arrayList;
                                            } else {
                                                int size3 = list.size() - 1;
                                                ArrayList arrayList6 = arrayList;
                                                while (true) {
                                                    if (-1 >= size3) {
                                                        lazyListItemInfo = null;
                                                        break;
                                                    }
                                                    if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                        lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                        break;
                                                    }
                                                    size3--;
                                                }
                                                LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                                if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                    int i73 = a;
                                                    arrayList2 = arrayList6;
                                                    while (true) {
                                                        lazyListItemInfo2 = lazyListItemInfo3;
                                                        if (arrayList2 != null) {
                                                            int size4 = arrayList2.size();
                                                            int i74 = 0;
                                                            while (true) {
                                                                if (i74 >= size4) {
                                                                    obj9 = null;
                                                                    break;
                                                                }
                                                                obj9 = arrayList2.get(i74);
                                                                int i75 = size4;
                                                                if (((LazyListMeasuredItem) obj9).a == i73) {
                                                                    break;
                                                                }
                                                                i74++;
                                                                size4 = i75;
                                                            }
                                                            lazyListMeasuredItem4 = (LazyListMeasuredItem) obj9;
                                                        } else {
                                                            lazyListMeasuredItem4 = null;
                                                        }
                                                        if (lazyListMeasuredItem4 == null) {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(i73));
                                                        }
                                                        if (i73 == iMin) {
                                                            break;
                                                        }
                                                        i73++;
                                                        lazyListItemInfo3 = lazyListItemInfo2;
                                                        f2 = f2;
                                                    }
                                                } else {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    f2 = f2;
                                                    arrayList2 = arrayList6;
                                                }
                                                float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                                if (o > 0.0f) {
                                                    int a2 = lazyListItemInfo2.getA() + 1;
                                                    int i76 = 0;
                                                    while (a2 < iB && i76 < o) {
                                                        if (a2 <= iMin2) {
                                                            int h = arrayDeque.getH();
                                                            int i77 = 0;
                                                            while (true) {
                                                                if (i77 >= h) {
                                                                    f = o;
                                                                    obj8 = null;
                                                                    break;
                                                                }
                                                                obj8 = arrayDeque.get(i77);
                                                                f = o;
                                                                if (((LazyListMeasuredItem) obj8).a == a2) {
                                                                    break;
                                                                }
                                                                i77++;
                                                                o = f;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj8;
                                                        } else {
                                                            f = o;
                                                            if (arrayList2 != null) {
                                                                int size5 = arrayList2.size();
                                                                int i78 = 0;
                                                                while (true) {
                                                                    if (i78 >= size5) {
                                                                        obj7 = null;
                                                                        break;
                                                                    }
                                                                    obj7 = arrayList2.get(i78);
                                                                    int i79 = size5;
                                                                    if (((LazyListMeasuredItem) obj7).a == a2) {
                                                                        break;
                                                                    }
                                                                    i78++;
                                                                    size5 = i79;
                                                                }
                                                                lazyListMeasuredItem3 = (LazyListMeasuredItem) obj7;
                                                            } else {
                                                                lazyListMeasuredItem3 = null;
                                                            }
                                                        }
                                                        if (lazyListMeasuredItem3 != null) {
                                                            a2++;
                                                            i23 = lazyListMeasuredItem3.q;
                                                        } else {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(a2));
                                                            a2++;
                                                            i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                        }
                                                        i76 += i23;
                                                        o = f;
                                                    }
                                                }
                                            }
                                        }
                                        if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                            iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                        }
                                        int size6 = listA.size();
                                        for (int i80 = 0; i80 < size6; i80++) {
                                            int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                            if (iIntValue2 > iMin2) {
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                arrayList2.add(r1.b(iIntValue2));
                                            }
                                        }
                                        if (arrayList2 == null) {
                                            arrayList2 = emptyList;
                                        }
                                        int size7 = arrayList2.size();
                                        int iMax6 = i71;
                                        for (int i81 = 0; i81 < size7; i81++) {
                                            iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                        }
                                        boolean z110 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                        int iF = ConstraintsKt.f(jH, z7 ? iMax6 : i19);
                                        if (z7) {
                                            iMax6 = i19;
                                        }
                                        int iE = ConstraintsKt.e(jH, iMax6);
                                        List list2 = arrayList4;
                                        int i82 = z7 ? iE : iF;
                                        boolean z20 = i19 < Math.min(i82, i31);
                                        if (z20 && i63 != 0) {
                                            j.m("non-zero itemsScrollOffset");
                                            return null;
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                        final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                        if (!z20) {
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function4 = function5;
                                            lazyListState7 = lazyListState7;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                            int size8 = list2.size();
                                            int i83 = i63;
                                            for (int i84 = 0; i84 < size8; i84++) {
                                                LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                                i83 -= lazyListMeasuredItem7.q;
                                                lazyListMeasuredItem7.e(i83, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem7);
                                            }
                                            int h2 = arrayDeque.getH();
                                            int i85 = i63;
                                            for (int i86 = 0; i86 < h2; i86++) {
                                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                                lazyListMeasuredItem8.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem8);
                                                i85 += lazyListMeasuredItem8.q;
                                            }
                                            int size9 = arrayList2.size();
                                            for (int i87 = 0; i87 < size9; i87++) {
                                                LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                                lazyListMeasuredItem9.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem9);
                                                i85 += lazyListMeasuredItem9.q;
                                            }
                                        } else {
                                            if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                                j.x("no extra items");
                                                return lazyListMeasuredItem6;
                                            }
                                            int h3 = arrayDeque.getH();
                                            int[] iArr = new int[h3];
                                            for (int i88 = 0; i88 < h3; i88++) {
                                                iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z11 ? i88 : (h3 - i88) - 1)).p;
                                            }
                                            int[] iArr2 = new int[h3];
                                            for (int i89 = 0; i89 < h3; i89++) {
                                                iArr2[i89] = 0;
                                            }
                                            if (z7) {
                                                if (vertical13 == null) {
                                                    j.x("null verticalArrangement when isVertical == true");
                                                    return lazyListMeasuredItem6;
                                                }
                                                vertical13.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function4 = function5;
                                            } else {
                                                if (horizontal13 == null) {
                                                    j.x("null horizontalArrangement when isVertical == false");
                                                    return lazyListMeasuredItem6;
                                                }
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function4 = function5;
                                                horizontal13.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                            }
                                            IntProgression intProgressionY = ArraysKt.y(iArr2);
                                            if (z11) {
                                                intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                            }
                                            int i90 = intProgressionY.f;
                                            int i91 = intProgressionY.g;
                                            int i92 = intProgressionY.h;
                                            if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                                while (true) {
                                                    int i93 = iArr2[i90];
                                                    LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z11 ? i90 : (h3 - i90) - 1);
                                                    if (z11) {
                                                        i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                    }
                                                    lazyListMeasuredItem10.e(i93, iF, iE);
                                                    arrayList7.add(lazyListMeasuredItem10);
                                                    if (i90 == i91) {
                                                        break;
                                                    }
                                                    i90 += i92;
                                                    i82 = i82;
                                                    i92 = i92;
                                                }
                                            }
                                        }
                                        float f5 = f2;
                                        int i94 = (int) f5;
                                        int i95 = i19;
                                        int i96 = i54;
                                        final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                        boolean z21 = z7;
                                        lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z19, z8, contextScope4);
                                        boolean z22 = i96 < iB || i95 > i31;
                                        MeasureResult measureResult = (MeasureResult) function4.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj10) {
                                                LazyListMeasuredItem lazyListMeasuredItem12;
                                                boolean z23;
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj10;
                                                ArrayList arrayList8 = arrayList7;
                                                int size10 = arrayList8.size();
                                                int i97 = 0;
                                                while (true) {
                                                    lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                    z23 = z19;
                                                    if (i97 >= size10) {
                                                        break;
                                                    }
                                                    LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                    if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                        lazyListMeasuredItem13.d(placementScope, z23);
                                                    }
                                                    i97++;
                                                }
                                                if (lazyListMeasuredItem12 != null) {
                                                    lazyListMeasuredItem12.d(placementScope, z23);
                                                }
                                                mutableState.getF();
                                                return Unit.a;
                                            }
                                        });
                                        if (z110) {
                                            arrayList3 = arrayList7;
                                        } else {
                                            ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                            int size10 = arrayList7.size();
                                            for (int i97 = 0; i97 < size10; i97++) {
                                                Object obj10 = arrayList7.get(i97);
                                                LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj10;
                                                if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                    arrayList8.add(obj10);
                                                }
                                            }
                                            arrayList3 = arrayList8;
                                        }
                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z17, arrayList3, i45, i47, iB, z21 ? orientation5 : orientation4, i28, iB5);
                                    }
                                    LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                    lazyListState7.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                    return lazyListMeasureResult3;
                                } catch (Throwable th) {
                                    Snapshot.p(snapshotJ);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                snapshotA.c();
                                throw th2;
                            }
                        }
                    };
                    vertical6 = vertical12;
                    horizontal7 = horizontal5;
                    lazyListState2 = lazyListState;
                    kProperty1 = kProperty0;
                    composerImpl.C(objF4);
                    z4 = false;
                } else {
                    composerImpl = composerImplO;
                    final Alignment.Vertical vertical13 = vertical4;
                    objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj5, Object obj6) {
                            float d;
                            long jA;
                            int i17;
                            int i18;
                            int i19;
                            int i110;
                            int i20;
                            int i21;
                            int i22;
                            LazyListMeasuredItem lazyListMeasuredItem;
                            LazyListMeasuredItem lazyListMeasuredItem2;
                            boolean z7;
                            boolean z8;
                            ArrayList arrayList;
                            List arrayList2;
                            LazyLayoutMeasureScope lazyLayoutMeasureScope;
                            Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function4;
                            ArrayList arrayList3;
                            LazyListMeasureResult lazyListMeasureResult;
                            LazyListItemInfo lazyListItemInfo;
                            LazyListItemInfo lazyListItemInfo2;
                            float f;
                            LazyListMeasuredItem lazyListMeasuredItem3;
                            Object obj7;
                            int i23;
                            Object obj8;
                            int a;
                            int iMin;
                            LazyListMeasuredItem lazyListMeasuredItem4;
                            Object obj9;
                            int i24;
                            final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj5;
                            final long j = ((Constraints) obj6).a;
                            LazyListState lazyListState6 = lazyListState;
                            boolean z9 = lazyListState6.a || lazyLayoutMeasureScope2.D0();
                            Orientation orientation4 = Orientation.g;
                            Orientation orientation5 = Orientation.f;
                            boolean z10 = z2;
                            CheckScrollableContainerConstraintsKt.a(j, z10 ? orientation5 : orientation4);
                            PaddingValues paddingValues2 = paddingValues;
                            int iB1 = z10 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB2 = z10 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                            int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                            final int i25 = iB3 + iB4;
                            final int i26 = iB1 + iB2;
                            int i27 = z10 ? i25 : i26;
                            boolean z11 = z;
                            if (z10 && !z11) {
                                iB2 = iB3;
                            } else if (z10 && z11) {
                                iB2 = iB4;
                            } else if (!z10 && !z11) {
                                iB2 = iB1;
                            }
                            int i28 = i27 - iB2;
                            long jH = ConstraintsKt.h(-i26, -i25, j);
                            lazyListState6.h = lazyLayoutMeasureScope2;
                            LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                            LazyItemScopeImpl c = lazyListItemProvider.getC();
                            int i29 = Constraints.i(jH);
                            int iH = Constraints.h(jH);
                            c.a.m(i29);
                            c.b.m(iH);
                            Arrangement.Horizontal horizontal13 = horizontal6;
                            Arrangement.Vertical vertical14 = vertical5;
                            if (z10) {
                                if (vertical14 == null) {
                                    j.x("null verticalArrangement when isVertical == true");
                                    return null;
                                }
                                d = vertical14.getD();
                            } else {
                                if (horizontal13 == null) {
                                    j.x("null horizontalAlignment when isVertical == false");
                                    return null;
                                }
                                d = horizontal13.getD();
                            }
                            int iB5 = lazyLayoutMeasureScope2.b1(d);
                            int iB = lazyListItemProvider.b();
                            int iH2 = z10 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                            if (!z11 || iH2 > 0) {
                                jA = IntOffsetKt.a(iB1, iB3);
                            } else {
                                if (!z10) {
                                    iB1 += iH2;
                                }
                                if (z10) {
                                    iB3 += iH2;
                                }
                                jA = IntOffsetKt.a(iB1, iB3);
                            }
                            int i30 = iB2;
                            int i31 = iH2;
                            ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical13, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                                public final /* synthetic */ boolean d;
                                public final /* synthetic */ LazyLayoutMeasureScope e;
                                public final /* synthetic */ int f;
                                public final /* synthetic */ int g;
                                public final /* synthetic */ Alignment.Horizontal h;
                                public final /* synthetic */ Alignment.Vertical i;
                                public final /* synthetic */ boolean j;
                                public final /* synthetic */ int k;
                                public final /* synthetic */ int l;
                                public final /* synthetic */ long m;
                                public final /* synthetic */ LazyListState n;

                                {
                                    this.d = z;
                                    this.e = lazyLayoutMeasureScope2;
                                    this.f = iB;
                                    this.g = iB5;
                                    this.h = horizontal;
                                    this.i = vertical;
                                    this.j = z;
                                    this.k = i30;
                                    this.l = i28;
                                    this.m = jA;
                                    this.n = lazyListState;
                                }

                                @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                                public final LazyListMeasuredItem a(int i32, Object obj10, Object obj11, List list) {
                                    return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj10, obj11, this.n.q);
                                }
                            };
                            lazyListState6.s = r1.c;
                            Snapshot snapshotA = Snapshot.Companion.a();
                            try {
                                Snapshot snapshotJ = snapshotA.j();
                                try {
                                    int iH3 = lazyListState6.h();
                                    LazyListScrollPosition lazyListScrollPosition = lazyListState6.c;
                                    int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                    if (iH3 != iA) {
                                        lazyListScrollPosition.a.m(iA);
                                        lazyListScrollPosition.e.c(iH3);
                                    }
                                    int i32 = lazyListState6.i();
                                    Snapshot.p(snapshotJ);
                                    snapshotA.c();
                                    List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState6.t, lazyListState6.r);
                                    float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z9) ? lazyListState6.g : ((Number) lazyListState6.z.g.getF()).floatValue();
                                    lazyListItemProvider.h();
                                    LazyListItemAnimator lazyListItemAnimator = lazyListState6.q;
                                    boolean zD0 = lazyLayoutMeasureScope2.D0();
                                    LazyListMeasureResult lazyListMeasureResult2 = lazyListState6.b;
                                    ContextScope contextScope4 = lazyListState6.y;
                                    if (contextScope4 == null) {
                                        j.x("coroutineScope should be not null");
                                        return null;
                                    }
                                    final MutableState mutableState = lazyListState6.w;
                                    LazyListState lazyListState7 = lazyListState6;
                                    Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function5 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj10, Object obj11, Object obj12) {
                                            int iIntValue = ((Number) obj10).intValue();
                                            int iIntValue2 = ((Number) obj11).intValue();
                                            int i33 = iIntValue + i26;
                                            long j2 = j;
                                            int iF = ConstraintsKt.f(j2, i33);
                                            int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                            Map map = EmptyMap.f;
                                            return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj12);
                                        }
                                    };
                                    if (i30 < 0) {
                                        j.x("invalid beforeContentPadding");
                                        return null;
                                    }
                                    if (i28 < 0) {
                                        j.x("invalid afterContentPadding");
                                        return null;
                                    }
                                    boolean z12 = z2;
                                    EmptyList emptyList = EmptyList.f;
                                    if (iB <= 0) {
                                        int iK = Constraints.k(jH);
                                        int iJ = Constraints.j(jH);
                                        lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z12, zD0, z9, contextScope4);
                                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function5.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z12 ? orientation5 : orientation4, i28, iB5);
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        lazyListState7 = lazyListState7;
                                    } else {
                                        int i33 = i32;
                                        boolean z13 = z9;
                                        boolean z14 = z12;
                                        int i34 = i30;
                                        if (iA >= iB) {
                                            iA = iB - 1;
                                            i33 = 0;
                                        }
                                        int iB6 = MathKt.b(fFloatValue);
                                        int i35 = i33 - iB6;
                                        if (iA == 0 && i35 < 0) {
                                            iB6 += i35;
                                            i35 = 0;
                                        }
                                        ArrayDeque arrayDeque = new ArrayDeque();
                                        int i36 = iA;
                                        int i37 = -i34;
                                        int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                        int i39 = i35 + i38;
                                        int i40 = i36;
                                        int iMax = 0;
                                        while (i39 < 0 && i40 > 0) {
                                            int i41 = iB6;
                                            int i42 = i40 - 1;
                                            int i43 = i37;
                                            LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                            arrayDeque.add(0, lazyListMeasuredItemB);
                                            iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                            i39 += lazyListMeasuredItemB.q;
                                            i40 = i42;
                                            iB6 = i41;
                                            z14 = z14;
                                            i37 = i43;
                                        }
                                        int i44 = iB6;
                                        int i45 = i37;
                                        boolean z15 = z14;
                                        if (i39 < i38) {
                                            i17 = i44 + i39;
                                            i39 = i38;
                                        } else {
                                            i17 = i44;
                                        }
                                        int i46 = i39 - i38;
                                        int i47 = i31 + i28;
                                        int i48 = i47 < 0 ? 0 : i47;
                                        int i49 = iMax;
                                        int i50 = i46;
                                        int i51 = -i46;
                                        int i52 = i40;
                                        int i53 = 0;
                                        boolean z16 = false;
                                        while (i53 < arrayDeque.h) {
                                            if (i51 >= i48) {
                                                arrayDeque.c(i53);
                                                z16 = true;
                                            } else {
                                                i52++;
                                                i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                                i53++;
                                            }
                                        }
                                        int iMax2 = i49;
                                        int i54 = i52;
                                        boolean z17 = z16;
                                        while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                            int i55 = i48;
                                            LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                            boolean z18 = zD0;
                                            int i56 = lazyListMeasuredItemB2.q;
                                            i51 += i56;
                                            if (i51 <= i38) {
                                                i24 = i38;
                                                if (i54 != iB - 1) {
                                                    i50 -= i56;
                                                    i40 = i54 + 1;
                                                    z17 = true;
                                                }
                                                i54++;
                                                i48 = i55;
                                                zD0 = z18;
                                                i38 = i24;
                                            } else {
                                                i24 = i38;
                                            }
                                            int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                            arrayDeque.addLast(lazyListMeasuredItemB2);
                                            iMax2 = iMax3;
                                            i54++;
                                            i48 = i55;
                                            zD0 = z18;
                                            i38 = i24;
                                        }
                                        final boolean z19 = zD0;
                                        if (i51 < i31) {
                                            int i57 = i31 - i51;
                                            int i58 = i51 + i57;
                                            int i59 = i50 - i57;
                                            while (i59 < i34 && i40 > 0) {
                                                int i60 = i40 - 1;
                                                int i61 = i57;
                                                LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                                arrayDeque.add(0, lazyListMeasuredItemB3);
                                                iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                                i59 += lazyListMeasuredItemB3.q;
                                                i40 = i60;
                                                i57 = i61;
                                                i34 = i34;
                                            }
                                            i18 = i34;
                                            i110 = i17 + i57;
                                            if (i59 < 0) {
                                                i110 += i59;
                                                i19 = i58 + i59;
                                                i20 = i40;
                                                i21 = 0;
                                            } else {
                                                i21 = i59;
                                                i19 = i58;
                                                i20 = i40;
                                            }
                                        } else {
                                            i18 = i34;
                                            i19 = i51;
                                            i110 = i17;
                                            i20 = i40;
                                            i21 = i50;
                                        }
                                        int i62 = iMax2;
                                        float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i110) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i110)) ? fFloatValue : i110;
                                        float f3 = fFloatValue - f2;
                                        float f4 = (!z19 || i110 <= i17 || f3 > 0.0f) ? 0.0f : (i110 - i17) + f3;
                                        if (i21 < 0) {
                                            j.x("negative currentFirstItemScrollOffset");
                                            return null;
                                        }
                                        int i63 = -i21;
                                        LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                        if (i18 > 0 || iB5 < 0) {
                                            int i64 = arrayDeque.h;
                                            int i65 = 0;
                                            while (true) {
                                                if (i65 >= i64) {
                                                    i22 = i21;
                                                    lazyListMeasuredItem = lazyListMeasuredItem5;
                                                    break;
                                                }
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                                if (i21 == 0 || i66 > i21) {
                                                    i22 = i21;
                                                    break;
                                                }
                                                i22 = i21;
                                                if (i65 == arrayDeque.getH() - 1) {
                                                    break;
                                                }
                                                i21 = i22 - i66;
                                                i65++;
                                                lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                            }
                                            lazyListMeasuredItem2 = lazyListMeasuredItem;
                                        } else {
                                            i22 = i21;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                        }
                                        int iMax4 = Math.max(0, i20);
                                        int i67 = i20 - 1;
                                        List arrayList4 = null;
                                        if (iMax4 <= i67) {
                                            while (true) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(i67));
                                                if (i67 == iMax4) {
                                                    break;
                                                }
                                                i67--;
                                            }
                                        }
                                        int size = listA.size() - 1;
                                        if (size >= 0) {
                                            while (true) {
                                                int i68 = size - 1;
                                                int iIntValue = ((Number) listA.get(size)).intValue();
                                                if (iIntValue < iMax4) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(r1.b(iIntValue));
                                                }
                                                if (i68 < 0) {
                                                    break;
                                                }
                                                size = i68;
                                            }
                                        }
                                        if (arrayList4 == null) {
                                            arrayList4 = emptyList;
                                        }
                                        int iMax5 = i62;
                                        int i69 = 0;
                                        for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                            iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                            i69++;
                                        }
                                        int i70 = iB - 1;
                                        int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                        int i71 = iMax5;
                                        int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                        if (i72 <= iMin2) {
                                            ArrayList arrayList5 = null;
                                            while (true) {
                                                if (arrayList5 == null) {
                                                    arrayList5 = new ArrayList();
                                                }
                                                z7 = z15;
                                                arrayList = arrayList5;
                                                z8 = z13;
                                                arrayList.add(r1.b(i72));
                                                if (i72 == iMin2) {
                                                    break;
                                                }
                                                i72++;
                                                z13 = z8;
                                                arrayList5 = arrayList;
                                                z15 = z7;
                                            }
                                        } else {
                                            z7 = z15;
                                            z8 = z13;
                                            arrayList = null;
                                        }
                                        if (!z19 || lazyListMeasureResult2 == null) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            List list = lazyListMeasureResult2.g;
                                            if (list.isEmpty()) {
                                                f2 = f2;
                                                arrayList2 = arrayList;
                                            } else {
                                                int size3 = list.size() - 1;
                                                ArrayList arrayList6 = arrayList;
                                                while (true) {
                                                    if (-1 >= size3) {
                                                        lazyListItemInfo = null;
                                                        break;
                                                    }
                                                    if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                        lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                        break;
                                                    }
                                                    size3--;
                                                }
                                                LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                                if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                    int i73 = a;
                                                    arrayList2 = arrayList6;
                                                    while (true) {
                                                        lazyListItemInfo2 = lazyListItemInfo3;
                                                        if (arrayList2 != null) {
                                                            int size4 = arrayList2.size();
                                                            int i74 = 0;
                                                            while (true) {
                                                                if (i74 >= size4) {
                                                                    obj9 = null;
                                                                    break;
                                                                }
                                                                obj9 = arrayList2.get(i74);
                                                                int i75 = size4;
                                                                if (((LazyListMeasuredItem) obj9).a == i73) {
                                                                    break;
                                                                }
                                                                i74++;
                                                                size4 = i75;
                                                            }
                                                            lazyListMeasuredItem4 = (LazyListMeasuredItem) obj9;
                                                        } else {
                                                            lazyListMeasuredItem4 = null;
                                                        }
                                                        if (lazyListMeasuredItem4 == null) {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(i73));
                                                        }
                                                        if (i73 == iMin) {
                                                            break;
                                                        }
                                                        i73++;
                                                        lazyListItemInfo3 = lazyListItemInfo2;
                                                        f2 = f2;
                                                    }
                                                } else {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    f2 = f2;
                                                    arrayList2 = arrayList6;
                                                }
                                                float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                                if (o > 0.0f) {
                                                    int a2 = lazyListItemInfo2.getA() + 1;
                                                    int i76 = 0;
                                                    while (a2 < iB && i76 < o) {
                                                        if (a2 <= iMin2) {
                                                            int h = arrayDeque.getH();
                                                            int i77 = 0;
                                                            while (true) {
                                                                if (i77 >= h) {
                                                                    f = o;
                                                                    obj8 = null;
                                                                    break;
                                                                }
                                                                obj8 = arrayDeque.get(i77);
                                                                f = o;
                                                                if (((LazyListMeasuredItem) obj8).a == a2) {
                                                                    break;
                                                                }
                                                                i77++;
                                                                o = f;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj8;
                                                        } else {
                                                            f = o;
                                                            if (arrayList2 != null) {
                                                                int size5 = arrayList2.size();
                                                                int i78 = 0;
                                                                while (true) {
                                                                    if (i78 >= size5) {
                                                                        obj7 = null;
                                                                        break;
                                                                    }
                                                                    obj7 = arrayList2.get(i78);
                                                                    int i79 = size5;
                                                                    if (((LazyListMeasuredItem) obj7).a == a2) {
                                                                        break;
                                                                    }
                                                                    i78++;
                                                                    size5 = i79;
                                                                }
                                                                lazyListMeasuredItem3 = (LazyListMeasuredItem) obj7;
                                                            } else {
                                                                lazyListMeasuredItem3 = null;
                                                            }
                                                        }
                                                        if (lazyListMeasuredItem3 != null) {
                                                            a2++;
                                                            i23 = lazyListMeasuredItem3.q;
                                                        } else {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(a2));
                                                            a2++;
                                                            i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                        }
                                                        i76 += i23;
                                                        o = f;
                                                    }
                                                }
                                            }
                                        }
                                        if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                            iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                        }
                                        int size6 = listA.size();
                                        for (int i80 = 0; i80 < size6; i80++) {
                                            int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                            if (iIntValue2 > iMin2) {
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                arrayList2.add(r1.b(iIntValue2));
                                            }
                                        }
                                        if (arrayList2 == null) {
                                            arrayList2 = emptyList;
                                        }
                                        int size7 = arrayList2.size();
                                        int iMax6 = i71;
                                        for (int i81 = 0; i81 < size7; i81++) {
                                            iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                        }
                                        boolean z110 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                        int iF = ConstraintsKt.f(jH, z7 ? iMax6 : i19);
                                        if (z7) {
                                            iMax6 = i19;
                                        }
                                        int iE = ConstraintsKt.e(jH, iMax6);
                                        List list2 = arrayList4;
                                        int i82 = z7 ? iE : iF;
                                        boolean z20 = i19 < Math.min(i82, i31);
                                        if (z20 && i63 != 0) {
                                            j.m("non-zero itemsScrollOffset");
                                            return null;
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                        final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                        if (!z20) {
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function4 = function5;
                                            lazyListState7 = lazyListState7;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                            int size8 = list2.size();
                                            int i83 = i63;
                                            for (int i84 = 0; i84 < size8; i84++) {
                                                LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                                i83 -= lazyListMeasuredItem7.q;
                                                lazyListMeasuredItem7.e(i83, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem7);
                                            }
                                            int h2 = arrayDeque.getH();
                                            int i85 = i63;
                                            for (int i86 = 0; i86 < h2; i86++) {
                                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                                lazyListMeasuredItem8.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem8);
                                                i85 += lazyListMeasuredItem8.q;
                                            }
                                            int size9 = arrayList2.size();
                                            for (int i87 = 0; i87 < size9; i87++) {
                                                LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                                lazyListMeasuredItem9.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem9);
                                                i85 += lazyListMeasuredItem9.q;
                                            }
                                        } else {
                                            if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                                j.x("no extra items");
                                                return lazyListMeasuredItem6;
                                            }
                                            int h3 = arrayDeque.getH();
                                            int[] iArr = new int[h3];
                                            for (int i88 = 0; i88 < h3; i88++) {
                                                iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z11 ? i88 : (h3 - i88) - 1)).p;
                                            }
                                            int[] iArr2 = new int[h3];
                                            for (int i89 = 0; i89 < h3; i89++) {
                                                iArr2[i89] = 0;
                                            }
                                            if (z7) {
                                                if (vertical14 == null) {
                                                    j.x("null verticalArrangement when isVertical == true");
                                                    return lazyListMeasuredItem6;
                                                }
                                                vertical14.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function4 = function5;
                                            } else {
                                                if (horizontal13 == null) {
                                                    j.x("null horizontalArrangement when isVertical == false");
                                                    return lazyListMeasuredItem6;
                                                }
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function4 = function5;
                                                horizontal13.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                            }
                                            IntProgression intProgressionY = ArraysKt.y(iArr2);
                                            if (z11) {
                                                intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                            }
                                            int i90 = intProgressionY.f;
                                            int i91 = intProgressionY.g;
                                            int i92 = intProgressionY.h;
                                            if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                                while (true) {
                                                    int i93 = iArr2[i90];
                                                    LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z11 ? i90 : (h3 - i90) - 1);
                                                    if (z11) {
                                                        i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                    }
                                                    lazyListMeasuredItem10.e(i93, iF, iE);
                                                    arrayList7.add(lazyListMeasuredItem10);
                                                    if (i90 == i91) {
                                                        break;
                                                    }
                                                    i90 += i92;
                                                    i82 = i82;
                                                    i92 = i92;
                                                }
                                            }
                                        }
                                        float f5 = f2;
                                        int i94 = (int) f5;
                                        int i95 = i19;
                                        int i96 = i54;
                                        final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                        boolean z21 = z7;
                                        lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z19, z8, contextScope4);
                                        boolean z22 = i96 < iB || i95 > i31;
                                        MeasureResult measureResult = (MeasureResult) function4.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj10) {
                                                LazyListMeasuredItem lazyListMeasuredItem12;
                                                boolean z23;
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj10;
                                                ArrayList arrayList8 = arrayList7;
                                                int size10 = arrayList8.size();
                                                int i97 = 0;
                                                while (true) {
                                                    lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                    z23 = z19;
                                                    if (i97 >= size10) {
                                                        break;
                                                    }
                                                    LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                    if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                        lazyListMeasuredItem13.d(placementScope, z23);
                                                    }
                                                    i97++;
                                                }
                                                if (lazyListMeasuredItem12 != null) {
                                                    lazyListMeasuredItem12.d(placementScope, z23);
                                                }
                                                mutableState.getF();
                                                return Unit.a;
                                            }
                                        });
                                        if (z110) {
                                            arrayList3 = arrayList7;
                                        } else {
                                            ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                            int size10 = arrayList7.size();
                                            for (int i97 = 0; i97 < size10; i97++) {
                                                Object obj10 = arrayList7.get(i97);
                                                LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj10;
                                                if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                    arrayList8.add(obj10);
                                                }
                                            }
                                            arrayList3 = arrayList8;
                                        }
                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z17, arrayList3, i45, i47, iB, z21 ? orientation5 : orientation4, i28, iB5);
                                    }
                                    LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                    lazyListState7.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                    return lazyListMeasureResult3;
                                } catch (Throwable th) {
                                    Snapshot.p(snapshotJ);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                snapshotA.c();
                                throw th2;
                            }
                        }
                    };
                    vertical6 = vertical13;
                    horizontal7 = horizontal5;
                    lazyListState2 = lazyListState;
                    kProperty1 = kProperty0;
                    composerImpl.C(objF4);
                    z4 = false;
                }
                composerImpl.T(z4);
                Function2 function4 = (Function2) objF4;
                composerImpl.T(z4);
                OverscrollEffect overscrollEffectB3 = ScrollableDefaults.b(composerImpl);
                if (z2) {
                    orientation = Orientation.f;
                } else {
                    orientation = Orientation.g;
                }
                Orientation orientation4 = orientation;
                composerImpl2 = composerImpl;
                Modifier modifierA5 = LazyLayoutSemanticsKt.a(modifier.K(lazyListState2.o).K(lazyListState2.p), kProperty1, lazyLayoutSemanticState3, orientation4, z3, z, composerImpl2);
                KProperty0 kProperty4 = kProperty1;
                Modifier modifierA6 = ClipScrollableContainerKt.a(modifierA5, orientation4);
                composerImpl2.e(-1877443446);
                composerImpl2.e(511388516);
                zI4 = composerImpl2.I(lazyListState2) | composerImpl2.I(0);
                objF5 = composerImpl2.f();
                if (zI4) {
                    objF5 = new LazyListBeyondBoundsState(lazyListState2);
                    composerImpl2.C(objF5);
                } else {
                    objF5 = new LazyListBeyondBoundsState(lazyListState2);
                    composerImpl2.C(objF5);
                }
                composerImpl2.T(false);
                composerImpl2.T(false);
                LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo3 = lazyListState2.r;
                StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.k;
                z5 = z;
                LazyListState lazyListState6 = lazyListState2;
                Modifier modifierB3 = ScrollableKt.b(LazyLayoutBeyondBoundsModifierLocalKt.a(modifierA6, (LazyListBeyondBoundsState) objF5, lazyLayoutBeyondBoundsInfo3, z, (LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal3), orientation4, z3, composerImpl2).K(overscrollEffectB3.getS()), lazyListState6, orientation4, overscrollEffectB3, z3, ScrollableDefaults.c((LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal3), orientation4, z5), flingBehavior, lazyListState2.f);
                lazyListState3 = lazyListState6;
                composerImpl3 = composerImpl2;
                LazyLayoutKt.a(kProperty4, modifierB3, lazyListState3.x, function4, composerImpl3, 0);
                vertical7 = vertical5;
                vertical8 = vertical6;
            }
            recomposeScopeImplV = composerImpl3.V();
            if (recomposeScopeImplV != null) {
                final Alignment.Horizontal horizontal13 = horizontal7;
                final boolean z7 = z5;
                final Arrangement.Horizontal horizontal14 = horizontal6;
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj5, Object obj6) {
                        ((Number) obj6).intValue();
                        int iA = RecomposeScopeImplKt.a(i | 1);
                        int iA2 = RecomposeScopeImplKt.a(i2);
                        int i17 = i3;
                        LazyListKt.a(modifier, lazyListState3, paddingValues, z7, z2, flingBehavior, z3, horizontal13, vertical7, vertical8, horizontal14, function1, (Composer) obj5, iA, iA2, i17);
                        return Unit.a;
                    }
                };
            }
        }
        i13 = i12 | 113246208;
        i4 = i3 & 512;
        if (i4 != 0) {
            i13 |= 805306368;
            vertical3 = vertical;
        } else {
            vertical3 = vertical;
            if ((i & 1879048192) == 0) {
                if (composerImplO.I(vertical3)) {
                    i5 = 536870912;
                } else {
                    i5 = 268435456;
                }
                i13 |= i5;
            }
        }
        i6 = i3 & 1024;
        if (i6 != 0) {
            i7 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            if (composerImplO.I(vertical2)) {
                i8 = 4;
            } else {
                i8 = 2;
            }
            i7 = i2 | i8;
        } else {
            i7 = i2;
        }
        i9 = i3 & 2048;
        if (i9 != 0) {
            if ((i2 & 112) == 0) {
                if (composerImplO.I(horizontal2)) {
                    i10 = 32;
                } else {
                    i10 = 16;
                }
                i7 |= i10;
            }
            if ((i2 & 896) == 0) {
                i7 |= composerImplO.k(function1) ? 256 : 128;
            }
            int i17 = i7;
            if ((i13 & 1533916891) != 306783378) {
                if (i14 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i4 != 0) {
                    vertical3 = null;
                }
                if (i6 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i9 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                composerImplO.e(-343736148);
                mutableStateJ = SnapshotStateKt.j(function1, composerImplO);
                composerImplO.e(1157296644);
                zI = composerImplO.I(lazyListState3);
                objF = composerImplO.f();
                composer$Companion$Empty$1 = Composer.Companion.a;
                if (zI) {
                    final LazyItemScopeImpl lazyItemScopeImpl6 = new LazyItemScopeImpl();
                    lazyItemScopeImpl6.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    lazyItemScopeImpl6.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    final State stateC6 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                        }
                    });
                    objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC6.getF();
                            LazyListState lazyListState7 = lazyListState3;
                            return new LazyListItemProviderImpl(lazyListState7, lazyListIntervalContent, lazyItemScopeImpl6, new NearestRangeKeyIndexMap((IntRange) lazyListState7.c.e.getF(), lazyListIntervalContent));
                        }
                    }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                    composerImplO.C(objF);
                } else {
                    final LazyItemScopeImpl lazyItemScopeImpl7 = new LazyItemScopeImpl();
                    lazyItemScopeImpl7.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    lazyItemScopeImpl7.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    final State stateC7 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                        }
                    });
                    objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC7.getF();
                            LazyListState lazyListState7 = lazyListState3;
                            return new LazyListItemProviderImpl(lazyListState7, lazyListIntervalContent, lazyItemScopeImpl7, new NearestRangeKeyIndexMap((IntRange) lazyListState7.c.e.getF(), lazyListIntervalContent));
                        }
                    }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                kProperty0 = (KProperty0) objF;
                composerImplO.T(false);
                composerImplO.e(596174919);
                Boolean boolValueOf4 = Boolean.valueOf(z2);
                composerImplO.e(511388516);
                zI2 = composerImplO.I(boolValueOf4) | composerImplO.I(lazyListState3);
                objF2 = composerImplO.f();
                if (zI2) {
                    objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final boolean a() {
                            return lazyListState3.a();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int c() {
                            return lazyListState3.i();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int d() {
                            return lazyListState3.h();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object e(int i18, Continuation continuation) {
                            Object objL = LazyListState.l(lazyListState3, i18, (SuspendLambda) continuation);
                            return objL == CoroutineSingletons.f ? objL : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object f(float f, Continuation continuation) {
                            Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                            return objA == CoroutineSingletons.f ? objA : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final CollectionInfo g() {
                            return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                        }
                    };
                    composerImplO.C(objF2);
                } else {
                    objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final boolean a() {
                            return lazyListState3.a();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int c() {
                            return lazyListState3.i();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int d() {
                            return lazyListState3.h();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object e(int i18, Continuation continuation) {
                            Object objL = LazyListState.l(lazyListState3, i18, (SuspendLambda) continuation);
                            return objL == CoroutineSingletons.f ? objL : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object f(float f, Continuation continuation) {
                            Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                            return objA == CoroutineSingletons.f ? objA : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final CollectionInfo g() {
                            return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                LazyLayoutSemanticState lazyLayoutSemanticState4 = (LazyLayoutSemanticState) objF2;
                composerImplO.T(false);
                composerImplO.e(773894976);
                composerImplO.e(-492369756);
                objF3 = composerImplO.f();
                if (objF3 == composer$Companion$Empty$1) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                    composerImplO.C(compositionScopedCoroutineScopeCanceller4);
                    objF3 = compositionScopedCoroutineScopeCanceller4;
                }
                composerImplO.T(false);
                ContextScope contextScope4 = ((CompositionScopedCoroutineScopeCanceller) objF3).f;
                composerImplO.T(false);
                lazyListState3.y = contextScope4;
                composerImplO.e(183156450);
                Arrangement.Horizontal horizontal15 = horizontal4;
                vertical5 = vertical3;
                Object obj5 = obj;
                horizontal5 = horizontal3;
                objArr = new Object[]{lazyListState3, obj5, Boolean.valueOf(z), Boolean.valueOf(z2), horizontal5, vertical4, horizontal15, vertical5};
                horizontal6 = horizontal15;
                composerImplO.e(-568225417);
                zI3 = false;
                while (i11 < 8) {
                    zI3 |= composerImplO.I(objArr[i11]);
                }
                objF4 = composerImplO.f();
                if (zI3) {
                    composerImpl = composerImplO;
                    final Alignment.Vertical vertical14 = vertical4;
                    objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            float d;
                            long jA;
                            int i18;
                            int i19;
                            int i110;
                            int i111;
                            int i20;
                            int i21;
                            int i22;
                            LazyListMeasuredItem lazyListMeasuredItem;
                            LazyListMeasuredItem lazyListMeasuredItem2;
                            boolean z8;
                            boolean z9;
                            ArrayList arrayList;
                            List arrayList2;
                            LazyLayoutMeasureScope lazyLayoutMeasureScope;
                            Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function5;
                            ArrayList arrayList3;
                            LazyListMeasureResult lazyListMeasureResult;
                            LazyListItemInfo lazyListItemInfo;
                            LazyListItemInfo lazyListItemInfo2;
                            float f;
                            LazyListMeasuredItem lazyListMeasuredItem3;
                            Object obj8;
                            int i23;
                            Object obj9;
                            int a;
                            int iMin;
                            LazyListMeasuredItem lazyListMeasuredItem4;
                            Object obj10;
                            int i24;
                            final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj6;
                            final long j = ((Constraints) obj7).a;
                            LazyListState lazyListState7 = lazyListState;
                            boolean z10 = lazyListState7.a || lazyLayoutMeasureScope2.D0();
                            Orientation orientation5 = Orientation.g;
                            Orientation orientation6 = Orientation.f;
                            boolean z11 = z2;
                            CheckScrollableContainerConstraintsKt.a(j, z11 ? orientation6 : orientation5);
                            PaddingValues paddingValues2 = paddingValues;
                            int iB1 = z11 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB2 = z11 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                            int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                            final int i25 = iB3 + iB4;
                            final int i26 = iB1 + iB2;
                            int i27 = z11 ? i25 : i26;
                            boolean z12 = z;
                            if (z11 && !z12) {
                                iB2 = iB3;
                            } else if (z11 && z12) {
                                iB2 = iB4;
                            } else if (!z11 && !z12) {
                                iB2 = iB1;
                            }
                            int i28 = i27 - iB2;
                            long jH = ConstraintsKt.h(-i26, -i25, j);
                            lazyListState7.h = lazyLayoutMeasureScope2;
                            LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                            LazyItemScopeImpl c = lazyListItemProvider.getC();
                            int i29 = Constraints.i(jH);
                            int iH = Constraints.h(jH);
                            c.a.m(i29);
                            c.b.m(iH);
                            Arrangement.Horizontal horizontal16 = horizontal6;
                            Arrangement.Vertical vertical15 = vertical5;
                            if (z11) {
                                if (vertical15 == null) {
                                    j.x("null verticalArrangement when isVertical == true");
                                    return null;
                                }
                                d = vertical15.getD();
                            } else {
                                if (horizontal16 == null) {
                                    j.x("null horizontalAlignment when isVertical == false");
                                    return null;
                                }
                                d = horizontal16.getD();
                            }
                            int iB5 = lazyLayoutMeasureScope2.b1(d);
                            int iB = lazyListItemProvider.b();
                            int iH2 = z11 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                            if (!z12 || iH2 > 0) {
                                jA = IntOffsetKt.a(iB1, iB3);
                            } else {
                                if (!z11) {
                                    iB1 += iH2;
                                }
                                if (z11) {
                                    iB3 += iH2;
                                }
                                jA = IntOffsetKt.a(iB1, iB3);
                            }
                            int i30 = iB2;
                            int i31 = iH2;
                            ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical14, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                                public final /* synthetic */ boolean d;
                                public final /* synthetic */ LazyLayoutMeasureScope e;
                                public final /* synthetic */ int f;
                                public final /* synthetic */ int g;
                                public final /* synthetic */ Alignment.Horizontal h;
                                public final /* synthetic */ Alignment.Vertical i;
                                public final /* synthetic */ boolean j;
                                public final /* synthetic */ int k;
                                public final /* synthetic */ int l;
                                public final /* synthetic */ long m;
                                public final /* synthetic */ LazyListState n;

                                {
                                    this.d = z;
                                    this.e = lazyLayoutMeasureScope2;
                                    this.f = iB;
                                    this.g = iB5;
                                    this.h = horizontal;
                                    this.i = vertical;
                                    this.j = z;
                                    this.k = i30;
                                    this.l = i28;
                                    this.m = jA;
                                    this.n = lazyListState;
                                }

                                @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                                public final LazyListMeasuredItem a(int i32, Object obj11, Object obj12, List list) {
                                    return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj11, obj12, this.n.q);
                                }
                            };
                            lazyListState7.s = r1.c;
                            Snapshot snapshotA = Snapshot.Companion.a();
                            try {
                                Snapshot snapshotJ = snapshotA.j();
                                try {
                                    int iH3 = lazyListState7.h();
                                    LazyListScrollPosition lazyListScrollPosition = lazyListState7.c;
                                    int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                    if (iH3 != iA) {
                                        lazyListScrollPosition.a.m(iA);
                                        lazyListScrollPosition.e.c(iH3);
                                    }
                                    int i32 = lazyListState7.i();
                                    Snapshot.p(snapshotJ);
                                    snapshotA.c();
                                    List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState7.t, lazyListState7.r);
                                    float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z10) ? lazyListState7.g : ((Number) lazyListState7.z.g.getF()).floatValue();
                                    lazyListItemProvider.h();
                                    LazyListItemAnimator lazyListItemAnimator = lazyListState7.q;
                                    boolean zD0 = lazyLayoutMeasureScope2.D0();
                                    LazyListMeasureResult lazyListMeasureResult2 = lazyListState7.b;
                                    ContextScope contextScope5 = lazyListState7.y;
                                    if (contextScope5 == null) {
                                        j.x("coroutineScope should be not null");
                                        return null;
                                    }
                                    final MutableState mutableState = lazyListState7.w;
                                    LazyListState lazyListState8 = lazyListState7;
                                    Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function6 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj11, Object obj12, Object obj13) {
                                            int iIntValue = ((Number) obj11).intValue();
                                            int iIntValue2 = ((Number) obj12).intValue();
                                            int i33 = iIntValue + i26;
                                            long j2 = j;
                                            int iF = ConstraintsKt.f(j2, i33);
                                            int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                            Map map = EmptyMap.f;
                                            return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj13);
                                        }
                                    };
                                    if (i30 < 0) {
                                        j.x("invalid beforeContentPadding");
                                        return null;
                                    }
                                    if (i28 < 0) {
                                        j.x("invalid afterContentPadding");
                                        return null;
                                    }
                                    boolean z13 = z2;
                                    EmptyList emptyList = EmptyList.f;
                                    if (iB <= 0) {
                                        int iK = Constraints.k(jH);
                                        int iJ = Constraints.j(jH);
                                        lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z13, zD0, z10, contextScope5);
                                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function6.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z13 ? orientation6 : orientation5, i28, iB5);
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        lazyListState8 = lazyListState8;
                                    } else {
                                        int i33 = i32;
                                        boolean z14 = z10;
                                        boolean z15 = z13;
                                        int i34 = i30;
                                        if (iA >= iB) {
                                            iA = iB - 1;
                                            i33 = 0;
                                        }
                                        int iB6 = MathKt.b(fFloatValue);
                                        int i35 = i33 - iB6;
                                        if (iA == 0 && i35 < 0) {
                                            iB6 += i35;
                                            i35 = 0;
                                        }
                                        ArrayDeque arrayDeque = new ArrayDeque();
                                        int i36 = iA;
                                        int i37 = -i34;
                                        int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                        int i39 = i35 + i38;
                                        int i40 = i36;
                                        int iMax = 0;
                                        while (i39 < 0 && i40 > 0) {
                                            int i41 = iB6;
                                            int i42 = i40 - 1;
                                            int i43 = i37;
                                            LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                            arrayDeque.add(0, lazyListMeasuredItemB);
                                            iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                            i39 += lazyListMeasuredItemB.q;
                                            i40 = i42;
                                            iB6 = i41;
                                            z15 = z15;
                                            i37 = i43;
                                        }
                                        int i44 = iB6;
                                        int i45 = i37;
                                        boolean z16 = z15;
                                        if (i39 < i38) {
                                            i18 = i44 + i39;
                                            i39 = i38;
                                        } else {
                                            i18 = i44;
                                        }
                                        int i46 = i39 - i38;
                                        int i47 = i31 + i28;
                                        int i48 = i47 < 0 ? 0 : i47;
                                        int i49 = iMax;
                                        int i50 = i46;
                                        int i51 = -i46;
                                        int i52 = i40;
                                        int i53 = 0;
                                        boolean z17 = false;
                                        while (i53 < arrayDeque.h) {
                                            if (i51 >= i48) {
                                                arrayDeque.c(i53);
                                                z17 = true;
                                            } else {
                                                i52++;
                                                i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                                i53++;
                                            }
                                        }
                                        int iMax2 = i49;
                                        int i54 = i52;
                                        boolean z18 = z17;
                                        while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                            int i55 = i48;
                                            LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                            boolean z19 = zD0;
                                            int i56 = lazyListMeasuredItemB2.q;
                                            i51 += i56;
                                            if (i51 <= i38) {
                                                i24 = i38;
                                                if (i54 != iB - 1) {
                                                    i50 -= i56;
                                                    i40 = i54 + 1;
                                                    z18 = true;
                                                }
                                                i54++;
                                                i48 = i55;
                                                zD0 = z19;
                                                i38 = i24;
                                            } else {
                                                i24 = i38;
                                            }
                                            int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                            arrayDeque.addLast(lazyListMeasuredItemB2);
                                            iMax2 = iMax3;
                                            i54++;
                                            i48 = i55;
                                            zD0 = z19;
                                            i38 = i24;
                                        }
                                        final boolean z110 = zD0;
                                        if (i51 < i31) {
                                            int i57 = i31 - i51;
                                            int i58 = i51 + i57;
                                            int i59 = i50 - i57;
                                            while (i59 < i34 && i40 > 0) {
                                                int i60 = i40 - 1;
                                                int i61 = i57;
                                                LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                                arrayDeque.add(0, lazyListMeasuredItemB3);
                                                iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                                i59 += lazyListMeasuredItemB3.q;
                                                i40 = i60;
                                                i57 = i61;
                                                i34 = i34;
                                            }
                                            i19 = i34;
                                            i111 = i18 + i57;
                                            if (i59 < 0) {
                                                i111 += i59;
                                                i110 = i58 + i59;
                                                i20 = i40;
                                                i21 = 0;
                                            } else {
                                                i21 = i59;
                                                i110 = i58;
                                                i20 = i40;
                                            }
                                        } else {
                                            i19 = i34;
                                            i110 = i51;
                                            i111 = i18;
                                            i20 = i40;
                                            i21 = i50;
                                        }
                                        int i62 = iMax2;
                                        float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i111) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i111)) ? fFloatValue : i111;
                                        float f3 = fFloatValue - f2;
                                        float f4 = (!z110 || i111 <= i18 || f3 > 0.0f) ? 0.0f : (i111 - i18) + f3;
                                        if (i21 < 0) {
                                            j.x("negative currentFirstItemScrollOffset");
                                            return null;
                                        }
                                        int i63 = -i21;
                                        LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                        if (i19 > 0 || iB5 < 0) {
                                            int i64 = arrayDeque.h;
                                            int i65 = 0;
                                            while (true) {
                                                if (i65 >= i64) {
                                                    i22 = i21;
                                                    lazyListMeasuredItem = lazyListMeasuredItem5;
                                                    break;
                                                }
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                                if (i21 == 0 || i66 > i21) {
                                                    i22 = i21;
                                                    break;
                                                }
                                                i22 = i21;
                                                if (i65 == arrayDeque.getH() - 1) {
                                                    break;
                                                }
                                                i21 = i22 - i66;
                                                i65++;
                                                lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                            }
                                            lazyListMeasuredItem2 = lazyListMeasuredItem;
                                        } else {
                                            i22 = i21;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                        }
                                        int iMax4 = Math.max(0, i20);
                                        int i67 = i20 - 1;
                                        List arrayList4 = null;
                                        if (iMax4 <= i67) {
                                            while (true) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(i67));
                                                if (i67 == iMax4) {
                                                    break;
                                                }
                                                i67--;
                                            }
                                        }
                                        int size = listA.size() - 1;
                                        if (size >= 0) {
                                            while (true) {
                                                int i68 = size - 1;
                                                int iIntValue = ((Number) listA.get(size)).intValue();
                                                if (iIntValue < iMax4) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(r1.b(iIntValue));
                                                }
                                                if (i68 < 0) {
                                                    break;
                                                }
                                                size = i68;
                                            }
                                        }
                                        if (arrayList4 == null) {
                                            arrayList4 = emptyList;
                                        }
                                        int iMax5 = i62;
                                        int i69 = 0;
                                        for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                            iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                            i69++;
                                        }
                                        int i70 = iB - 1;
                                        int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                        int i71 = iMax5;
                                        int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                        if (i72 <= iMin2) {
                                            ArrayList arrayList5 = null;
                                            while (true) {
                                                if (arrayList5 == null) {
                                                    arrayList5 = new ArrayList();
                                                }
                                                z8 = z16;
                                                arrayList = arrayList5;
                                                z9 = z14;
                                                arrayList.add(r1.b(i72));
                                                if (i72 == iMin2) {
                                                    break;
                                                }
                                                i72++;
                                                z14 = z9;
                                                arrayList5 = arrayList;
                                                z16 = z8;
                                            }
                                        } else {
                                            z8 = z16;
                                            z9 = z14;
                                            arrayList = null;
                                        }
                                        if (!z110 || lazyListMeasureResult2 == null) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            List list = lazyListMeasureResult2.g;
                                            if (list.isEmpty()) {
                                                f2 = f2;
                                                arrayList2 = arrayList;
                                            } else {
                                                int size3 = list.size() - 1;
                                                ArrayList arrayList6 = arrayList;
                                                while (true) {
                                                    if (-1 >= size3) {
                                                        lazyListItemInfo = null;
                                                        break;
                                                    }
                                                    if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                        lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                        break;
                                                    }
                                                    size3--;
                                                }
                                                LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                                if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                    int i73 = a;
                                                    arrayList2 = arrayList6;
                                                    while (true) {
                                                        lazyListItemInfo2 = lazyListItemInfo3;
                                                        if (arrayList2 != null) {
                                                            int size4 = arrayList2.size();
                                                            int i74 = 0;
                                                            while (true) {
                                                                if (i74 >= size4) {
                                                                    obj10 = null;
                                                                    break;
                                                                }
                                                                obj10 = arrayList2.get(i74);
                                                                int i75 = size4;
                                                                if (((LazyListMeasuredItem) obj10).a == i73) {
                                                                    break;
                                                                }
                                                                i74++;
                                                                size4 = i75;
                                                            }
                                                            lazyListMeasuredItem4 = (LazyListMeasuredItem) obj10;
                                                        } else {
                                                            lazyListMeasuredItem4 = null;
                                                        }
                                                        if (lazyListMeasuredItem4 == null) {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(i73));
                                                        }
                                                        if (i73 == iMin) {
                                                            break;
                                                        }
                                                        i73++;
                                                        lazyListItemInfo3 = lazyListItemInfo2;
                                                        f2 = f2;
                                                    }
                                                } else {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    f2 = f2;
                                                    arrayList2 = arrayList6;
                                                }
                                                float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                                if (o > 0.0f) {
                                                    int a2 = lazyListItemInfo2.getA() + 1;
                                                    int i76 = 0;
                                                    while (a2 < iB && i76 < o) {
                                                        if (a2 <= iMin2) {
                                                            int h = arrayDeque.getH();
                                                            int i77 = 0;
                                                            while (true) {
                                                                if (i77 >= h) {
                                                                    f = o;
                                                                    obj9 = null;
                                                                    break;
                                                                }
                                                                obj9 = arrayDeque.get(i77);
                                                                f = o;
                                                                if (((LazyListMeasuredItem) obj9).a == a2) {
                                                                    break;
                                                                }
                                                                i77++;
                                                                o = f;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj9;
                                                        } else {
                                                            f = o;
                                                            if (arrayList2 != null) {
                                                                int size5 = arrayList2.size();
                                                                int i78 = 0;
                                                                while (true) {
                                                                    if (i78 >= size5) {
                                                                        obj8 = null;
                                                                        break;
                                                                    }
                                                                    obj8 = arrayList2.get(i78);
                                                                    int i79 = size5;
                                                                    if (((LazyListMeasuredItem) obj8).a == a2) {
                                                                        break;
                                                                    }
                                                                    i78++;
                                                                    size5 = i79;
                                                                }
                                                                lazyListMeasuredItem3 = (LazyListMeasuredItem) obj8;
                                                            } else {
                                                                lazyListMeasuredItem3 = null;
                                                            }
                                                        }
                                                        if (lazyListMeasuredItem3 != null) {
                                                            a2++;
                                                            i23 = lazyListMeasuredItem3.q;
                                                        } else {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(a2));
                                                            a2++;
                                                            i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                        }
                                                        i76 += i23;
                                                        o = f;
                                                    }
                                                }
                                            }
                                        }
                                        if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                            iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                        }
                                        int size6 = listA.size();
                                        for (int i80 = 0; i80 < size6; i80++) {
                                            int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                            if (iIntValue2 > iMin2) {
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                arrayList2.add(r1.b(iIntValue2));
                                            }
                                        }
                                        if (arrayList2 == null) {
                                            arrayList2 = emptyList;
                                        }
                                        int size7 = arrayList2.size();
                                        int iMax6 = i71;
                                        for (int i81 = 0; i81 < size7; i81++) {
                                            iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                        }
                                        boolean z111 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                        int iF = ConstraintsKt.f(jH, z8 ? iMax6 : i110);
                                        if (z8) {
                                            iMax6 = i110;
                                        }
                                        int iE = ConstraintsKt.e(jH, iMax6);
                                        List list2 = arrayList4;
                                        int i82 = z8 ? iE : iF;
                                        boolean z20 = i110 < Math.min(i82, i31);
                                        if (z20 && i63 != 0) {
                                            j.m("non-zero itemsScrollOffset");
                                            return null;
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                        final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                        if (!z20) {
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function5 = function6;
                                            lazyListState8 = lazyListState8;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                            int size8 = list2.size();
                                            int i83 = i63;
                                            for (int i84 = 0; i84 < size8; i84++) {
                                                LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                                i83 -= lazyListMeasuredItem7.q;
                                                lazyListMeasuredItem7.e(i83, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem7);
                                            }
                                            int h2 = arrayDeque.getH();
                                            int i85 = i63;
                                            for (int i86 = 0; i86 < h2; i86++) {
                                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                                lazyListMeasuredItem8.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem8);
                                                i85 += lazyListMeasuredItem8.q;
                                            }
                                            int size9 = arrayList2.size();
                                            for (int i87 = 0; i87 < size9; i87++) {
                                                LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                                lazyListMeasuredItem9.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem9);
                                                i85 += lazyListMeasuredItem9.q;
                                            }
                                        } else {
                                            if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                                j.x("no extra items");
                                                return lazyListMeasuredItem6;
                                            }
                                            int h3 = arrayDeque.getH();
                                            int[] iArr = new int[h3];
                                            for (int i88 = 0; i88 < h3; i88++) {
                                                iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z12 ? i88 : (h3 - i88) - 1)).p;
                                            }
                                            int[] iArr2 = new int[h3];
                                            for (int i89 = 0; i89 < h3; i89++) {
                                                iArr2[i89] = 0;
                                            }
                                            if (z8) {
                                                if (vertical15 == null) {
                                                    j.x("null verticalArrangement when isVertical == true");
                                                    return lazyListMeasuredItem6;
                                                }
                                                vertical15.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function5 = function6;
                                            } else {
                                                if (horizontal16 == null) {
                                                    j.x("null horizontalArrangement when isVertical == false");
                                                    return lazyListMeasuredItem6;
                                                }
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function5 = function6;
                                                horizontal16.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                            }
                                            IntProgression intProgressionY = ArraysKt.y(iArr2);
                                            if (z12) {
                                                intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                            }
                                            int i90 = intProgressionY.f;
                                            int i91 = intProgressionY.g;
                                            int i92 = intProgressionY.h;
                                            if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                                while (true) {
                                                    int i93 = iArr2[i90];
                                                    LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z12 ? i90 : (h3 - i90) - 1);
                                                    if (z12) {
                                                        i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                    }
                                                    lazyListMeasuredItem10.e(i93, iF, iE);
                                                    arrayList7.add(lazyListMeasuredItem10);
                                                    if (i90 == i91) {
                                                        break;
                                                    }
                                                    i90 += i92;
                                                    i82 = i82;
                                                    i92 = i92;
                                                }
                                            }
                                        }
                                        float f5 = f2;
                                        int i94 = (int) f5;
                                        int i95 = i110;
                                        int i96 = i54;
                                        final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                        boolean z21 = z8;
                                        lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z110, z9, contextScope5);
                                        boolean z22 = i96 < iB || i95 > i31;
                                        MeasureResult measureResult = (MeasureResult) function5.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj11) {
                                                LazyListMeasuredItem lazyListMeasuredItem12;
                                                boolean z23;
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj11;
                                                ArrayList arrayList8 = arrayList7;
                                                int size10 = arrayList8.size();
                                                int i97 = 0;
                                                while (true) {
                                                    lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                    z23 = z110;
                                                    if (i97 >= size10) {
                                                        break;
                                                    }
                                                    LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                    if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                        lazyListMeasuredItem13.d(placementScope, z23);
                                                    }
                                                    i97++;
                                                }
                                                if (lazyListMeasuredItem12 != null) {
                                                    lazyListMeasuredItem12.d(placementScope, z23);
                                                }
                                                mutableState.getF();
                                                return Unit.a;
                                            }
                                        });
                                        if (z111) {
                                            arrayList3 = arrayList7;
                                        } else {
                                            ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                            int size10 = arrayList7.size();
                                            for (int i97 = 0; i97 < size10; i97++) {
                                                Object obj11 = arrayList7.get(i97);
                                                LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj11;
                                                if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                    arrayList8.add(obj11);
                                                }
                                            }
                                            arrayList3 = arrayList8;
                                        }
                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z18, arrayList3, i45, i47, iB, z21 ? orientation6 : orientation5, i28, iB5);
                                    }
                                    LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                    lazyListState8.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                    return lazyListMeasureResult3;
                                } catch (Throwable th) {
                                    Snapshot.p(snapshotJ);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                snapshotA.c();
                                throw th2;
                            }
                        }
                    };
                    vertical6 = vertical14;
                    horizontal7 = horizontal5;
                    lazyListState2 = lazyListState;
                    kProperty1 = kProperty0;
                    composerImpl.C(objF4);
                    z4 = false;
                } else {
                    composerImpl = composerImplO;
                    final Alignment.Vertical vertical15 = vertical4;
                    objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            float d;
                            long jA;
                            int i18;
                            int i19;
                            int i110;
                            int i111;
                            int i20;
                            int i21;
                            int i22;
                            LazyListMeasuredItem lazyListMeasuredItem;
                            LazyListMeasuredItem lazyListMeasuredItem2;
                            boolean z8;
                            boolean z9;
                            ArrayList arrayList;
                            List arrayList2;
                            LazyLayoutMeasureScope lazyLayoutMeasureScope;
                            Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function5;
                            ArrayList arrayList3;
                            LazyListMeasureResult lazyListMeasureResult;
                            LazyListItemInfo lazyListItemInfo;
                            LazyListItemInfo lazyListItemInfo2;
                            float f;
                            LazyListMeasuredItem lazyListMeasuredItem3;
                            Object obj8;
                            int i23;
                            Object obj9;
                            int a;
                            int iMin;
                            LazyListMeasuredItem lazyListMeasuredItem4;
                            Object obj10;
                            int i24;
                            final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj6;
                            final long j = ((Constraints) obj7).a;
                            LazyListState lazyListState7 = lazyListState;
                            boolean z10 = lazyListState7.a || lazyLayoutMeasureScope2.D0();
                            Orientation orientation5 = Orientation.g;
                            Orientation orientation6 = Orientation.f;
                            boolean z11 = z2;
                            CheckScrollableContainerConstraintsKt.a(j, z11 ? orientation6 : orientation5);
                            PaddingValues paddingValues2 = paddingValues;
                            int iB1 = z11 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB2 = z11 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                            int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                            final int i25 = iB3 + iB4;
                            final int i26 = iB1 + iB2;
                            int i27 = z11 ? i25 : i26;
                            boolean z12 = z;
                            if (z11 && !z12) {
                                iB2 = iB3;
                            } else if (z11 && z12) {
                                iB2 = iB4;
                            } else if (!z11 && !z12) {
                                iB2 = iB1;
                            }
                            int i28 = i27 - iB2;
                            long jH = ConstraintsKt.h(-i26, -i25, j);
                            lazyListState7.h = lazyLayoutMeasureScope2;
                            LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                            LazyItemScopeImpl c = lazyListItemProvider.getC();
                            int i29 = Constraints.i(jH);
                            int iH = Constraints.h(jH);
                            c.a.m(i29);
                            c.b.m(iH);
                            Arrangement.Horizontal horizontal16 = horizontal6;
                            Arrangement.Vertical vertical16 = vertical5;
                            if (z11) {
                                if (vertical16 == null) {
                                    j.x("null verticalArrangement when isVertical == true");
                                    return null;
                                }
                                d = vertical16.getD();
                            } else {
                                if (horizontal16 == null) {
                                    j.x("null horizontalAlignment when isVertical == false");
                                    return null;
                                }
                                d = horizontal16.getD();
                            }
                            int iB5 = lazyLayoutMeasureScope2.b1(d);
                            int iB = lazyListItemProvider.b();
                            int iH2 = z11 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                            if (!z12 || iH2 > 0) {
                                jA = IntOffsetKt.a(iB1, iB3);
                            } else {
                                if (!z11) {
                                    iB1 += iH2;
                                }
                                if (z11) {
                                    iB3 += iH2;
                                }
                                jA = IntOffsetKt.a(iB1, iB3);
                            }
                            int i30 = iB2;
                            int i31 = iH2;
                            ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical15, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                                public final /* synthetic */ boolean d;
                                public final /* synthetic */ LazyLayoutMeasureScope e;
                                public final /* synthetic */ int f;
                                public final /* synthetic */ int g;
                                public final /* synthetic */ Alignment.Horizontal h;
                                public final /* synthetic */ Alignment.Vertical i;
                                public final /* synthetic */ boolean j;
                                public final /* synthetic */ int k;
                                public final /* synthetic */ int l;
                                public final /* synthetic */ long m;
                                public final /* synthetic */ LazyListState n;

                                {
                                    this.d = z;
                                    this.e = lazyLayoutMeasureScope2;
                                    this.f = iB;
                                    this.g = iB5;
                                    this.h = horizontal;
                                    this.i = vertical;
                                    this.j = z;
                                    this.k = i30;
                                    this.l = i28;
                                    this.m = jA;
                                    this.n = lazyListState;
                                }

                                @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                                public final LazyListMeasuredItem a(int i32, Object obj11, Object obj12, List list) {
                                    return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj11, obj12, this.n.q);
                                }
                            };
                            lazyListState7.s = r1.c;
                            Snapshot snapshotA = Snapshot.Companion.a();
                            try {
                                Snapshot snapshotJ = snapshotA.j();
                                try {
                                    int iH3 = lazyListState7.h();
                                    LazyListScrollPosition lazyListScrollPosition = lazyListState7.c;
                                    int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                    if (iH3 != iA) {
                                        lazyListScrollPosition.a.m(iA);
                                        lazyListScrollPosition.e.c(iH3);
                                    }
                                    int i32 = lazyListState7.i();
                                    Snapshot.p(snapshotJ);
                                    snapshotA.c();
                                    List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState7.t, lazyListState7.r);
                                    float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z10) ? lazyListState7.g : ((Number) lazyListState7.z.g.getF()).floatValue();
                                    lazyListItemProvider.h();
                                    LazyListItemAnimator lazyListItemAnimator = lazyListState7.q;
                                    boolean zD0 = lazyLayoutMeasureScope2.D0();
                                    LazyListMeasureResult lazyListMeasureResult2 = lazyListState7.b;
                                    ContextScope contextScope5 = lazyListState7.y;
                                    if (contextScope5 == null) {
                                        j.x("coroutineScope should be not null");
                                        return null;
                                    }
                                    final MutableState mutableState = lazyListState7.w;
                                    LazyListState lazyListState8 = lazyListState7;
                                    Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function6 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj11, Object obj12, Object obj13) {
                                            int iIntValue = ((Number) obj11).intValue();
                                            int iIntValue2 = ((Number) obj12).intValue();
                                            int i33 = iIntValue + i26;
                                            long j2 = j;
                                            int iF = ConstraintsKt.f(j2, i33);
                                            int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                            Map map = EmptyMap.f;
                                            return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj13);
                                        }
                                    };
                                    if (i30 < 0) {
                                        j.x("invalid beforeContentPadding");
                                        return null;
                                    }
                                    if (i28 < 0) {
                                        j.x("invalid afterContentPadding");
                                        return null;
                                    }
                                    boolean z13 = z2;
                                    EmptyList emptyList = EmptyList.f;
                                    if (iB <= 0) {
                                        int iK = Constraints.k(jH);
                                        int iJ = Constraints.j(jH);
                                        lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z13, zD0, z10, contextScope5);
                                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function6.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z13 ? orientation6 : orientation5, i28, iB5);
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        lazyListState8 = lazyListState8;
                                    } else {
                                        int i33 = i32;
                                        boolean z14 = z10;
                                        boolean z15 = z13;
                                        int i34 = i30;
                                        if (iA >= iB) {
                                            iA = iB - 1;
                                            i33 = 0;
                                        }
                                        int iB6 = MathKt.b(fFloatValue);
                                        int i35 = i33 - iB6;
                                        if (iA == 0 && i35 < 0) {
                                            iB6 += i35;
                                            i35 = 0;
                                        }
                                        ArrayDeque arrayDeque = new ArrayDeque();
                                        int i36 = iA;
                                        int i37 = -i34;
                                        int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                        int i39 = i35 + i38;
                                        int i40 = i36;
                                        int iMax = 0;
                                        while (i39 < 0 && i40 > 0) {
                                            int i41 = iB6;
                                            int i42 = i40 - 1;
                                            int i43 = i37;
                                            LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                            arrayDeque.add(0, lazyListMeasuredItemB);
                                            iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                            i39 += lazyListMeasuredItemB.q;
                                            i40 = i42;
                                            iB6 = i41;
                                            z15 = z15;
                                            i37 = i43;
                                        }
                                        int i44 = iB6;
                                        int i45 = i37;
                                        boolean z16 = z15;
                                        if (i39 < i38) {
                                            i18 = i44 + i39;
                                            i39 = i38;
                                        } else {
                                            i18 = i44;
                                        }
                                        int i46 = i39 - i38;
                                        int i47 = i31 + i28;
                                        int i48 = i47 < 0 ? 0 : i47;
                                        int i49 = iMax;
                                        int i50 = i46;
                                        int i51 = -i46;
                                        int i52 = i40;
                                        int i53 = 0;
                                        boolean z17 = false;
                                        while (i53 < arrayDeque.h) {
                                            if (i51 >= i48) {
                                                arrayDeque.c(i53);
                                                z17 = true;
                                            } else {
                                                i52++;
                                                i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                                i53++;
                                            }
                                        }
                                        int iMax2 = i49;
                                        int i54 = i52;
                                        boolean z18 = z17;
                                        while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                            int i55 = i48;
                                            LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                            boolean z19 = zD0;
                                            int i56 = lazyListMeasuredItemB2.q;
                                            i51 += i56;
                                            if (i51 <= i38) {
                                                i24 = i38;
                                                if (i54 != iB - 1) {
                                                    i50 -= i56;
                                                    i40 = i54 + 1;
                                                    z18 = true;
                                                }
                                                i54++;
                                                i48 = i55;
                                                zD0 = z19;
                                                i38 = i24;
                                            } else {
                                                i24 = i38;
                                            }
                                            int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                            arrayDeque.addLast(lazyListMeasuredItemB2);
                                            iMax2 = iMax3;
                                            i54++;
                                            i48 = i55;
                                            zD0 = z19;
                                            i38 = i24;
                                        }
                                        final boolean z110 = zD0;
                                        if (i51 < i31) {
                                            int i57 = i31 - i51;
                                            int i58 = i51 + i57;
                                            int i59 = i50 - i57;
                                            while (i59 < i34 && i40 > 0) {
                                                int i60 = i40 - 1;
                                                int i61 = i57;
                                                LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                                arrayDeque.add(0, lazyListMeasuredItemB3);
                                                iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                                i59 += lazyListMeasuredItemB3.q;
                                                i40 = i60;
                                                i57 = i61;
                                                i34 = i34;
                                            }
                                            i19 = i34;
                                            i111 = i18 + i57;
                                            if (i59 < 0) {
                                                i111 += i59;
                                                i110 = i58 + i59;
                                                i20 = i40;
                                                i21 = 0;
                                            } else {
                                                i21 = i59;
                                                i110 = i58;
                                                i20 = i40;
                                            }
                                        } else {
                                            i19 = i34;
                                            i110 = i51;
                                            i111 = i18;
                                            i20 = i40;
                                            i21 = i50;
                                        }
                                        int i62 = iMax2;
                                        float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i111) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i111)) ? fFloatValue : i111;
                                        float f3 = fFloatValue - f2;
                                        float f4 = (!z110 || i111 <= i18 || f3 > 0.0f) ? 0.0f : (i111 - i18) + f3;
                                        if (i21 < 0) {
                                            j.x("negative currentFirstItemScrollOffset");
                                            return null;
                                        }
                                        int i63 = -i21;
                                        LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                        if (i19 > 0 || iB5 < 0) {
                                            int i64 = arrayDeque.h;
                                            int i65 = 0;
                                            while (true) {
                                                if (i65 >= i64) {
                                                    i22 = i21;
                                                    lazyListMeasuredItem = lazyListMeasuredItem5;
                                                    break;
                                                }
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                                if (i21 == 0 || i66 > i21) {
                                                    i22 = i21;
                                                    break;
                                                }
                                                i22 = i21;
                                                if (i65 == arrayDeque.getH() - 1) {
                                                    break;
                                                }
                                                i21 = i22 - i66;
                                                i65++;
                                                lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                            }
                                            lazyListMeasuredItem2 = lazyListMeasuredItem;
                                        } else {
                                            i22 = i21;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                        }
                                        int iMax4 = Math.max(0, i20);
                                        int i67 = i20 - 1;
                                        List arrayList4 = null;
                                        if (iMax4 <= i67) {
                                            while (true) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(i67));
                                                if (i67 == iMax4) {
                                                    break;
                                                }
                                                i67--;
                                            }
                                        }
                                        int size = listA.size() - 1;
                                        if (size >= 0) {
                                            while (true) {
                                                int i68 = size - 1;
                                                int iIntValue = ((Number) listA.get(size)).intValue();
                                                if (iIntValue < iMax4) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(r1.b(iIntValue));
                                                }
                                                if (i68 < 0) {
                                                    break;
                                                }
                                                size = i68;
                                            }
                                        }
                                        if (arrayList4 == null) {
                                            arrayList4 = emptyList;
                                        }
                                        int iMax5 = i62;
                                        int i69 = 0;
                                        for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                            iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                            i69++;
                                        }
                                        int i70 = iB - 1;
                                        int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                        int i71 = iMax5;
                                        int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                        if (i72 <= iMin2) {
                                            ArrayList arrayList5 = null;
                                            while (true) {
                                                if (arrayList5 == null) {
                                                    arrayList5 = new ArrayList();
                                                }
                                                z8 = z16;
                                                arrayList = arrayList5;
                                                z9 = z14;
                                                arrayList.add(r1.b(i72));
                                                if (i72 == iMin2) {
                                                    break;
                                                }
                                                i72++;
                                                z14 = z9;
                                                arrayList5 = arrayList;
                                                z16 = z8;
                                            }
                                        } else {
                                            z8 = z16;
                                            z9 = z14;
                                            arrayList = null;
                                        }
                                        if (!z110 || lazyListMeasureResult2 == null) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            List list = lazyListMeasureResult2.g;
                                            if (list.isEmpty()) {
                                                f2 = f2;
                                                arrayList2 = arrayList;
                                            } else {
                                                int size3 = list.size() - 1;
                                                ArrayList arrayList6 = arrayList;
                                                while (true) {
                                                    if (-1 >= size3) {
                                                        lazyListItemInfo = null;
                                                        break;
                                                    }
                                                    if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                        lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                        break;
                                                    }
                                                    size3--;
                                                }
                                                LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                                if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                    int i73 = a;
                                                    arrayList2 = arrayList6;
                                                    while (true) {
                                                        lazyListItemInfo2 = lazyListItemInfo3;
                                                        if (arrayList2 != null) {
                                                            int size4 = arrayList2.size();
                                                            int i74 = 0;
                                                            while (true) {
                                                                if (i74 >= size4) {
                                                                    obj10 = null;
                                                                    break;
                                                                }
                                                                obj10 = arrayList2.get(i74);
                                                                int i75 = size4;
                                                                if (((LazyListMeasuredItem) obj10).a == i73) {
                                                                    break;
                                                                }
                                                                i74++;
                                                                size4 = i75;
                                                            }
                                                            lazyListMeasuredItem4 = (LazyListMeasuredItem) obj10;
                                                        } else {
                                                            lazyListMeasuredItem4 = null;
                                                        }
                                                        if (lazyListMeasuredItem4 == null) {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(i73));
                                                        }
                                                        if (i73 == iMin) {
                                                            break;
                                                        }
                                                        i73++;
                                                        lazyListItemInfo3 = lazyListItemInfo2;
                                                        f2 = f2;
                                                    }
                                                } else {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    f2 = f2;
                                                    arrayList2 = arrayList6;
                                                }
                                                float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                                if (o > 0.0f) {
                                                    int a2 = lazyListItemInfo2.getA() + 1;
                                                    int i76 = 0;
                                                    while (a2 < iB && i76 < o) {
                                                        if (a2 <= iMin2) {
                                                            int h = arrayDeque.getH();
                                                            int i77 = 0;
                                                            while (true) {
                                                                if (i77 >= h) {
                                                                    f = o;
                                                                    obj9 = null;
                                                                    break;
                                                                }
                                                                obj9 = arrayDeque.get(i77);
                                                                f = o;
                                                                if (((LazyListMeasuredItem) obj9).a == a2) {
                                                                    break;
                                                                }
                                                                i77++;
                                                                o = f;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj9;
                                                        } else {
                                                            f = o;
                                                            if (arrayList2 != null) {
                                                                int size5 = arrayList2.size();
                                                                int i78 = 0;
                                                                while (true) {
                                                                    if (i78 >= size5) {
                                                                        obj8 = null;
                                                                        break;
                                                                    }
                                                                    obj8 = arrayList2.get(i78);
                                                                    int i79 = size5;
                                                                    if (((LazyListMeasuredItem) obj8).a == a2) {
                                                                        break;
                                                                    }
                                                                    i78++;
                                                                    size5 = i79;
                                                                }
                                                                lazyListMeasuredItem3 = (LazyListMeasuredItem) obj8;
                                                            } else {
                                                                lazyListMeasuredItem3 = null;
                                                            }
                                                        }
                                                        if (lazyListMeasuredItem3 != null) {
                                                            a2++;
                                                            i23 = lazyListMeasuredItem3.q;
                                                        } else {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(a2));
                                                            a2++;
                                                            i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                        }
                                                        i76 += i23;
                                                        o = f;
                                                    }
                                                }
                                            }
                                        }
                                        if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                            iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                        }
                                        int size6 = listA.size();
                                        for (int i80 = 0; i80 < size6; i80++) {
                                            int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                            if (iIntValue2 > iMin2) {
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                arrayList2.add(r1.b(iIntValue2));
                                            }
                                        }
                                        if (arrayList2 == null) {
                                            arrayList2 = emptyList;
                                        }
                                        int size7 = arrayList2.size();
                                        int iMax6 = i71;
                                        for (int i81 = 0; i81 < size7; i81++) {
                                            iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                        }
                                        boolean z111 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                        int iF = ConstraintsKt.f(jH, z8 ? iMax6 : i110);
                                        if (z8) {
                                            iMax6 = i110;
                                        }
                                        int iE = ConstraintsKt.e(jH, iMax6);
                                        List list2 = arrayList4;
                                        int i82 = z8 ? iE : iF;
                                        boolean z20 = i110 < Math.min(i82, i31);
                                        if (z20 && i63 != 0) {
                                            j.m("non-zero itemsScrollOffset");
                                            return null;
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                        final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                        if (!z20) {
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function5 = function6;
                                            lazyListState8 = lazyListState8;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                            int size8 = list2.size();
                                            int i83 = i63;
                                            for (int i84 = 0; i84 < size8; i84++) {
                                                LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                                i83 -= lazyListMeasuredItem7.q;
                                                lazyListMeasuredItem7.e(i83, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem7);
                                            }
                                            int h2 = arrayDeque.getH();
                                            int i85 = i63;
                                            for (int i86 = 0; i86 < h2; i86++) {
                                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                                lazyListMeasuredItem8.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem8);
                                                i85 += lazyListMeasuredItem8.q;
                                            }
                                            int size9 = arrayList2.size();
                                            for (int i87 = 0; i87 < size9; i87++) {
                                                LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                                lazyListMeasuredItem9.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem9);
                                                i85 += lazyListMeasuredItem9.q;
                                            }
                                        } else {
                                            if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                                j.x("no extra items");
                                                return lazyListMeasuredItem6;
                                            }
                                            int h3 = arrayDeque.getH();
                                            int[] iArr = new int[h3];
                                            for (int i88 = 0; i88 < h3; i88++) {
                                                iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z12 ? i88 : (h3 - i88) - 1)).p;
                                            }
                                            int[] iArr2 = new int[h3];
                                            for (int i89 = 0; i89 < h3; i89++) {
                                                iArr2[i89] = 0;
                                            }
                                            if (z8) {
                                                if (vertical16 == null) {
                                                    j.x("null verticalArrangement when isVertical == true");
                                                    return lazyListMeasuredItem6;
                                                }
                                                vertical16.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function5 = function6;
                                            } else {
                                                if (horizontal16 == null) {
                                                    j.x("null horizontalArrangement when isVertical == false");
                                                    return lazyListMeasuredItem6;
                                                }
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function5 = function6;
                                                horizontal16.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                            }
                                            IntProgression intProgressionY = ArraysKt.y(iArr2);
                                            if (z12) {
                                                intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                            }
                                            int i90 = intProgressionY.f;
                                            int i91 = intProgressionY.g;
                                            int i92 = intProgressionY.h;
                                            if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                                while (true) {
                                                    int i93 = iArr2[i90];
                                                    LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z12 ? i90 : (h3 - i90) - 1);
                                                    if (z12) {
                                                        i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                    }
                                                    lazyListMeasuredItem10.e(i93, iF, iE);
                                                    arrayList7.add(lazyListMeasuredItem10);
                                                    if (i90 == i91) {
                                                        break;
                                                    }
                                                    i90 += i92;
                                                    i82 = i82;
                                                    i92 = i92;
                                                }
                                            }
                                        }
                                        float f5 = f2;
                                        int i94 = (int) f5;
                                        int i95 = i110;
                                        int i96 = i54;
                                        final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                        boolean z21 = z8;
                                        lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z110, z9, contextScope5);
                                        boolean z22 = i96 < iB || i95 > i31;
                                        MeasureResult measureResult = (MeasureResult) function5.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj11) {
                                                LazyListMeasuredItem lazyListMeasuredItem12;
                                                boolean z23;
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj11;
                                                ArrayList arrayList8 = arrayList7;
                                                int size10 = arrayList8.size();
                                                int i97 = 0;
                                                while (true) {
                                                    lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                    z23 = z110;
                                                    if (i97 >= size10) {
                                                        break;
                                                    }
                                                    LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                    if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                        lazyListMeasuredItem13.d(placementScope, z23);
                                                    }
                                                    i97++;
                                                }
                                                if (lazyListMeasuredItem12 != null) {
                                                    lazyListMeasuredItem12.d(placementScope, z23);
                                                }
                                                mutableState.getF();
                                                return Unit.a;
                                            }
                                        });
                                        if (z111) {
                                            arrayList3 = arrayList7;
                                        } else {
                                            ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                            int size10 = arrayList7.size();
                                            for (int i97 = 0; i97 < size10; i97++) {
                                                Object obj11 = arrayList7.get(i97);
                                                LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj11;
                                                if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                    arrayList8.add(obj11);
                                                }
                                            }
                                            arrayList3 = arrayList8;
                                        }
                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z18, arrayList3, i45, i47, iB, z21 ? orientation6 : orientation5, i28, iB5);
                                    }
                                    LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                    lazyListState8.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                    return lazyListMeasureResult3;
                                } catch (Throwable th) {
                                    Snapshot.p(snapshotJ);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                snapshotA.c();
                                throw th2;
                            }
                        }
                    };
                    vertical6 = vertical15;
                    horizontal7 = horizontal5;
                    lazyListState2 = lazyListState;
                    kProperty1 = kProperty0;
                    composerImpl.C(objF4);
                    z4 = false;
                }
                composerImpl.T(z4);
                Function2 function5 = (Function2) objF4;
                composerImpl.T(z4);
                OverscrollEffect overscrollEffectB4 = ScrollableDefaults.b(composerImpl);
                if (z2) {
                    orientation = Orientation.f;
                } else {
                    orientation = Orientation.g;
                }
                Orientation orientation5 = orientation;
                composerImpl2 = composerImpl;
                Modifier modifierA7 = LazyLayoutSemanticsKt.a(modifier.K(lazyListState2.o).K(lazyListState2.p), kProperty1, lazyLayoutSemanticState4, orientation5, z3, z, composerImpl2);
                KProperty0 kProperty5 = kProperty1;
                Modifier modifierA8 = ClipScrollableContainerKt.a(modifierA7, orientation5);
                composerImpl2.e(-1877443446);
                composerImpl2.e(511388516);
                zI4 = composerImpl2.I(lazyListState2) | composerImpl2.I(0);
                objF5 = composerImpl2.f();
                if (zI4) {
                    objF5 = new LazyListBeyondBoundsState(lazyListState2);
                    composerImpl2.C(objF5);
                } else {
                    objF5 = new LazyListBeyondBoundsState(lazyListState2);
                    composerImpl2.C(objF5);
                }
                composerImpl2.T(false);
                composerImpl2.T(false);
                LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo4 = lazyListState2.r;
                StaticProvidableCompositionLocal staticProvidableCompositionLocal4 = CompositionLocalsKt.k;
                z5 = z;
                LazyListState lazyListState7 = lazyListState2;
                Modifier modifierB4 = ScrollableKt.b(LazyLayoutBeyondBoundsModifierLocalKt.a(modifierA8, (LazyListBeyondBoundsState) objF5, lazyLayoutBeyondBoundsInfo4, z, (LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal4), orientation5, z3, composerImpl2).K(overscrollEffectB4.getS()), lazyListState7, orientation5, overscrollEffectB4, z3, ScrollableDefaults.c((LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal4), orientation5, z5), flingBehavior, lazyListState2.f);
                lazyListState3 = lazyListState7;
                composerImpl3 = composerImpl2;
                LazyLayoutKt.a(kProperty5, modifierB4, lazyListState3.x, function5, composerImpl3, 0);
                vertical7 = vertical5;
                vertical8 = vertical6;
            } else {
                if (i14 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i4 != 0) {
                    vertical3 = null;
                }
                if (i6 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i9 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                composerImplO.e(-343736148);
                mutableStateJ = SnapshotStateKt.j(function1, composerImplO);
                composerImplO.e(1157296644);
                zI = composerImplO.I(lazyListState3);
                objF = composerImplO.f();
                composer$Companion$Empty$1 = Composer.Companion.a;
                if (zI) {
                    final LazyItemScopeImpl lazyItemScopeImpl8 = new LazyItemScopeImpl();
                    lazyItemScopeImpl8.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    lazyItemScopeImpl8.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    final State stateC8 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                        }
                    });
                    objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC8.getF();
                            LazyListState lazyListState8 = lazyListState3;
                            return new LazyListItemProviderImpl(lazyListState8, lazyListIntervalContent, lazyItemScopeImpl8, new NearestRangeKeyIndexMap((IntRange) lazyListState8.c.e.getF(), lazyListIntervalContent));
                        }
                    }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                    composerImplO.C(objF);
                } else {
                    final LazyItemScopeImpl lazyItemScopeImpl9 = new LazyItemScopeImpl();
                    lazyItemScopeImpl9.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    lazyItemScopeImpl9.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                    final State stateC9 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                        }
                    });
                    objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC9.getF();
                            LazyListState lazyListState8 = lazyListState3;
                            return new LazyListItemProviderImpl(lazyListState8, lazyListIntervalContent, lazyItemScopeImpl9, new NearestRangeKeyIndexMap((IntRange) lazyListState8.c.e.getF(), lazyListIntervalContent));
                        }
                    }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                kProperty0 = (KProperty0) objF;
                composerImplO.T(false);
                composerImplO.e(596174919);
                Boolean boolValueOf5 = Boolean.valueOf(z2);
                composerImplO.e(511388516);
                zI2 = composerImplO.I(boolValueOf5) | composerImplO.I(lazyListState3);
                objF2 = composerImplO.f();
                if (zI2) {
                    objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final boolean a() {
                            return lazyListState3.a();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int c() {
                            return lazyListState3.i();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int d() {
                            return lazyListState3.h();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object e(int i18, Continuation continuation) {
                            Object objL = LazyListState.l(lazyListState3, i18, (SuspendLambda) continuation);
                            return objL == CoroutineSingletons.f ? objL : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object f(float f, Continuation continuation) {
                            Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                            return objA == CoroutineSingletons.f ? objA : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final CollectionInfo g() {
                            return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                        }
                    };
                    composerImplO.C(objF2);
                } else {
                    objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final boolean a() {
                            return lazyListState3.a();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int c() {
                            return lazyListState3.i();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int d() {
                            return lazyListState3.h();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object e(int i18, Continuation continuation) {
                            Object objL = LazyListState.l(lazyListState3, i18, (SuspendLambda) continuation);
                            return objL == CoroutineSingletons.f ? objL : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object f(float f, Continuation continuation) {
                            Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                            return objA == CoroutineSingletons.f ? objA : Unit.a;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final CollectionInfo g() {
                            return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                LazyLayoutSemanticState lazyLayoutSemanticState5 = (LazyLayoutSemanticState) objF2;
                composerImplO.T(false);
                composerImplO.e(773894976);
                composerImplO.e(-492369756);
                objF3 = composerImplO.f();
                if (objF3 == composer$Companion$Empty$1) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                    composerImplO.C(compositionScopedCoroutineScopeCanceller5);
                    objF3 = compositionScopedCoroutineScopeCanceller5;
                }
                composerImplO.T(false);
                ContextScope contextScope5 = ((CompositionScopedCoroutineScopeCanceller) objF3).f;
                composerImplO.T(false);
                lazyListState3.y = contextScope5;
                composerImplO.e(183156450);
                Arrangement.Horizontal horizontal16 = horizontal4;
                vertical5 = vertical3;
                Object obj6 = obj;
                horizontal5 = horizontal3;
                objArr = new Object[]{lazyListState3, obj6, Boolean.valueOf(z), Boolean.valueOf(z2), horizontal5, vertical4, horizontal16, vertical5};
                horizontal6 = horizontal16;
                composerImplO.e(-568225417);
                zI3 = false;
                while (i11 < 8) {
                    zI3 |= composerImplO.I(objArr[i11]);
                }
                objF4 = composerImplO.f();
                if (zI3) {
                    composerImpl = composerImplO;
                    final Alignment.Vertical vertical16 = vertical4;
                    objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj7, Object obj8) {
                            float d;
                            long jA;
                            int i18;
                            int i19;
                            int i110;
                            int i111;
                            int i20;
                            int i21;
                            int i22;
                            LazyListMeasuredItem lazyListMeasuredItem;
                            LazyListMeasuredItem lazyListMeasuredItem2;
                            boolean z8;
                            boolean z9;
                            ArrayList arrayList;
                            List arrayList2;
                            LazyLayoutMeasureScope lazyLayoutMeasureScope;
                            Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function6;
                            ArrayList arrayList3;
                            LazyListMeasureResult lazyListMeasureResult;
                            LazyListItemInfo lazyListItemInfo;
                            LazyListItemInfo lazyListItemInfo2;
                            float f;
                            LazyListMeasuredItem lazyListMeasuredItem3;
                            Object obj9;
                            int i23;
                            Object obj10;
                            int a;
                            int iMin;
                            LazyListMeasuredItem lazyListMeasuredItem4;
                            Object obj11;
                            int i24;
                            final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj7;
                            final long j = ((Constraints) obj8).a;
                            LazyListState lazyListState8 = lazyListState;
                            boolean z10 = lazyListState8.a || lazyLayoutMeasureScope2.D0();
                            Orientation orientation6 = Orientation.g;
                            Orientation orientation7 = Orientation.f;
                            boolean z11 = z2;
                            CheckScrollableContainerConstraintsKt.a(j, z11 ? orientation7 : orientation6);
                            PaddingValues paddingValues2 = paddingValues;
                            int iB1 = z11 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB2 = z11 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                            int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                            final int i25 = iB3 + iB4;
                            final int i26 = iB1 + iB2;
                            int i27 = z11 ? i25 : i26;
                            boolean z12 = z;
                            if (z11 && !z12) {
                                iB2 = iB3;
                            } else if (z11 && z12) {
                                iB2 = iB4;
                            } else if (!z11 && !z12) {
                                iB2 = iB1;
                            }
                            int i28 = i27 - iB2;
                            long jH = ConstraintsKt.h(-i26, -i25, j);
                            lazyListState8.h = lazyLayoutMeasureScope2;
                            LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                            LazyItemScopeImpl c = lazyListItemProvider.getC();
                            int i29 = Constraints.i(jH);
                            int iH = Constraints.h(jH);
                            c.a.m(i29);
                            c.b.m(iH);
                            Arrangement.Horizontal horizontal17 = horizontal6;
                            Arrangement.Vertical vertical17 = vertical5;
                            if (z11) {
                                if (vertical17 == null) {
                                    j.x("null verticalArrangement when isVertical == true");
                                    return null;
                                }
                                d = vertical17.getD();
                            } else {
                                if (horizontal17 == null) {
                                    j.x("null horizontalAlignment when isVertical == false");
                                    return null;
                                }
                                d = horizontal17.getD();
                            }
                            int iB5 = lazyLayoutMeasureScope2.b1(d);
                            int iB = lazyListItemProvider.b();
                            int iH2 = z11 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                            if (!z12 || iH2 > 0) {
                                jA = IntOffsetKt.a(iB1, iB3);
                            } else {
                                if (!z11) {
                                    iB1 += iH2;
                                }
                                if (z11) {
                                    iB3 += iH2;
                                }
                                jA = IntOffsetKt.a(iB1, iB3);
                            }
                            int i30 = iB2;
                            int i31 = iH2;
                            ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical16, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                                public final /* synthetic */ boolean d;
                                public final /* synthetic */ LazyLayoutMeasureScope e;
                                public final /* synthetic */ int f;
                                public final /* synthetic */ int g;
                                public final /* synthetic */ Alignment.Horizontal h;
                                public final /* synthetic */ Alignment.Vertical i;
                                public final /* synthetic */ boolean j;
                                public final /* synthetic */ int k;
                                public final /* synthetic */ int l;
                                public final /* synthetic */ long m;
                                public final /* synthetic */ LazyListState n;

                                {
                                    this.d = z;
                                    this.e = lazyLayoutMeasureScope2;
                                    this.f = iB;
                                    this.g = iB5;
                                    this.h = horizontal;
                                    this.i = vertical;
                                    this.j = z;
                                    this.k = i30;
                                    this.l = i28;
                                    this.m = jA;
                                    this.n = lazyListState;
                                }

                                @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                                public final LazyListMeasuredItem a(int i32, Object obj12, Object obj13, List list) {
                                    return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj12, obj13, this.n.q);
                                }
                            };
                            lazyListState8.s = r1.c;
                            Snapshot snapshotA = Snapshot.Companion.a();
                            try {
                                Snapshot snapshotJ = snapshotA.j();
                                try {
                                    int iH3 = lazyListState8.h();
                                    LazyListScrollPosition lazyListScrollPosition = lazyListState8.c;
                                    int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                    if (iH3 != iA) {
                                        lazyListScrollPosition.a.m(iA);
                                        lazyListScrollPosition.e.c(iH3);
                                    }
                                    int i32 = lazyListState8.i();
                                    Snapshot.p(snapshotJ);
                                    snapshotA.c();
                                    List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState8.t, lazyListState8.r);
                                    float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z10) ? lazyListState8.g : ((Number) lazyListState8.z.g.getF()).floatValue();
                                    lazyListItemProvider.h();
                                    LazyListItemAnimator lazyListItemAnimator = lazyListState8.q;
                                    boolean zD0 = lazyLayoutMeasureScope2.D0();
                                    LazyListMeasureResult lazyListMeasureResult2 = lazyListState8.b;
                                    ContextScope contextScope6 = lazyListState8.y;
                                    if (contextScope6 == null) {
                                        j.x("coroutineScope should be not null");
                                        return null;
                                    }
                                    final MutableState mutableState = lazyListState8.w;
                                    LazyListState lazyListState9 = lazyListState8;
                                    Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function7 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj12, Object obj13, Object obj14) {
                                            int iIntValue = ((Number) obj12).intValue();
                                            int iIntValue2 = ((Number) obj13).intValue();
                                            int i33 = iIntValue + i26;
                                            long j2 = j;
                                            int iF = ConstraintsKt.f(j2, i33);
                                            int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                            Map map = EmptyMap.f;
                                            return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj14);
                                        }
                                    };
                                    if (i30 < 0) {
                                        j.x("invalid beforeContentPadding");
                                        return null;
                                    }
                                    if (i28 < 0) {
                                        j.x("invalid afterContentPadding");
                                        return null;
                                    }
                                    boolean z13 = z2;
                                    EmptyList emptyList = EmptyList.f;
                                    if (iB <= 0) {
                                        int iK = Constraints.k(jH);
                                        int iJ = Constraints.j(jH);
                                        lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z13, zD0, z10, contextScope6);
                                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function7.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z13 ? orientation7 : orientation6, i28, iB5);
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        lazyListState9 = lazyListState9;
                                    } else {
                                        int i33 = i32;
                                        boolean z14 = z10;
                                        boolean z15 = z13;
                                        int i34 = i30;
                                        if (iA >= iB) {
                                            iA = iB - 1;
                                            i33 = 0;
                                        }
                                        int iB6 = MathKt.b(fFloatValue);
                                        int i35 = i33 - iB6;
                                        if (iA == 0 && i35 < 0) {
                                            iB6 += i35;
                                            i35 = 0;
                                        }
                                        ArrayDeque arrayDeque = new ArrayDeque();
                                        int i36 = iA;
                                        int i37 = -i34;
                                        int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                        int i39 = i35 + i38;
                                        int i40 = i36;
                                        int iMax = 0;
                                        while (i39 < 0 && i40 > 0) {
                                            int i41 = iB6;
                                            int i42 = i40 - 1;
                                            int i43 = i37;
                                            LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                            arrayDeque.add(0, lazyListMeasuredItemB);
                                            iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                            i39 += lazyListMeasuredItemB.q;
                                            i40 = i42;
                                            iB6 = i41;
                                            z15 = z15;
                                            i37 = i43;
                                        }
                                        int i44 = iB6;
                                        int i45 = i37;
                                        boolean z16 = z15;
                                        if (i39 < i38) {
                                            i18 = i44 + i39;
                                            i39 = i38;
                                        } else {
                                            i18 = i44;
                                        }
                                        int i46 = i39 - i38;
                                        int i47 = i31 + i28;
                                        int i48 = i47 < 0 ? 0 : i47;
                                        int i49 = iMax;
                                        int i50 = i46;
                                        int i51 = -i46;
                                        int i52 = i40;
                                        int i53 = 0;
                                        boolean z17 = false;
                                        while (i53 < arrayDeque.h) {
                                            if (i51 >= i48) {
                                                arrayDeque.c(i53);
                                                z17 = true;
                                            } else {
                                                i52++;
                                                i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                                i53++;
                                            }
                                        }
                                        int iMax2 = i49;
                                        int i54 = i52;
                                        boolean z18 = z17;
                                        while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                            int i55 = i48;
                                            LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                            boolean z19 = zD0;
                                            int i56 = lazyListMeasuredItemB2.q;
                                            i51 += i56;
                                            if (i51 <= i38) {
                                                i24 = i38;
                                                if (i54 != iB - 1) {
                                                    i50 -= i56;
                                                    i40 = i54 + 1;
                                                    z18 = true;
                                                }
                                                i54++;
                                                i48 = i55;
                                                zD0 = z19;
                                                i38 = i24;
                                            } else {
                                                i24 = i38;
                                            }
                                            int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                            arrayDeque.addLast(lazyListMeasuredItemB2);
                                            iMax2 = iMax3;
                                            i54++;
                                            i48 = i55;
                                            zD0 = z19;
                                            i38 = i24;
                                        }
                                        final boolean z110 = zD0;
                                        if (i51 < i31) {
                                            int i57 = i31 - i51;
                                            int i58 = i51 + i57;
                                            int i59 = i50 - i57;
                                            while (i59 < i34 && i40 > 0) {
                                                int i60 = i40 - 1;
                                                int i61 = i57;
                                                LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                                arrayDeque.add(0, lazyListMeasuredItemB3);
                                                iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                                i59 += lazyListMeasuredItemB3.q;
                                                i40 = i60;
                                                i57 = i61;
                                                i34 = i34;
                                            }
                                            i19 = i34;
                                            i111 = i18 + i57;
                                            if (i59 < 0) {
                                                i111 += i59;
                                                i110 = i58 + i59;
                                                i20 = i40;
                                                i21 = 0;
                                            } else {
                                                i21 = i59;
                                                i110 = i58;
                                                i20 = i40;
                                            }
                                        } else {
                                            i19 = i34;
                                            i110 = i51;
                                            i111 = i18;
                                            i20 = i40;
                                            i21 = i50;
                                        }
                                        int i62 = iMax2;
                                        float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i111) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i111)) ? fFloatValue : i111;
                                        float f3 = fFloatValue - f2;
                                        float f4 = (!z110 || i111 <= i18 || f3 > 0.0f) ? 0.0f : (i111 - i18) + f3;
                                        if (i21 < 0) {
                                            j.x("negative currentFirstItemScrollOffset");
                                            return null;
                                        }
                                        int i63 = -i21;
                                        LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                        if (i19 > 0 || iB5 < 0) {
                                            int i64 = arrayDeque.h;
                                            int i65 = 0;
                                            while (true) {
                                                if (i65 >= i64) {
                                                    i22 = i21;
                                                    lazyListMeasuredItem = lazyListMeasuredItem5;
                                                    break;
                                                }
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                                if (i21 == 0 || i66 > i21) {
                                                    i22 = i21;
                                                    break;
                                                }
                                                i22 = i21;
                                                if (i65 == arrayDeque.getH() - 1) {
                                                    break;
                                                }
                                                i21 = i22 - i66;
                                                i65++;
                                                lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                            }
                                            lazyListMeasuredItem2 = lazyListMeasuredItem;
                                        } else {
                                            i22 = i21;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                        }
                                        int iMax4 = Math.max(0, i20);
                                        int i67 = i20 - 1;
                                        List arrayList4 = null;
                                        if (iMax4 <= i67) {
                                            while (true) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(i67));
                                                if (i67 == iMax4) {
                                                    break;
                                                }
                                                i67--;
                                            }
                                        }
                                        int size = listA.size() - 1;
                                        if (size >= 0) {
                                            while (true) {
                                                int i68 = size - 1;
                                                int iIntValue = ((Number) listA.get(size)).intValue();
                                                if (iIntValue < iMax4) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(r1.b(iIntValue));
                                                }
                                                if (i68 < 0) {
                                                    break;
                                                }
                                                size = i68;
                                            }
                                        }
                                        if (arrayList4 == null) {
                                            arrayList4 = emptyList;
                                        }
                                        int iMax5 = i62;
                                        int i69 = 0;
                                        for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                            iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                            i69++;
                                        }
                                        int i70 = iB - 1;
                                        int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                        int i71 = iMax5;
                                        int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                        if (i72 <= iMin2) {
                                            ArrayList arrayList5 = null;
                                            while (true) {
                                                if (arrayList5 == null) {
                                                    arrayList5 = new ArrayList();
                                                }
                                                z8 = z16;
                                                arrayList = arrayList5;
                                                z9 = z14;
                                                arrayList.add(r1.b(i72));
                                                if (i72 == iMin2) {
                                                    break;
                                                }
                                                i72++;
                                                z14 = z9;
                                                arrayList5 = arrayList;
                                                z16 = z8;
                                            }
                                        } else {
                                            z8 = z16;
                                            z9 = z14;
                                            arrayList = null;
                                        }
                                        if (!z110 || lazyListMeasureResult2 == null) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            List list = lazyListMeasureResult2.g;
                                            if (list.isEmpty()) {
                                                f2 = f2;
                                                arrayList2 = arrayList;
                                            } else {
                                                int size3 = list.size() - 1;
                                                ArrayList arrayList6 = arrayList;
                                                while (true) {
                                                    if (-1 >= size3) {
                                                        lazyListItemInfo = null;
                                                        break;
                                                    }
                                                    if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                        lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                        break;
                                                    }
                                                    size3--;
                                                }
                                                LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                                if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                    int i73 = a;
                                                    arrayList2 = arrayList6;
                                                    while (true) {
                                                        lazyListItemInfo2 = lazyListItemInfo3;
                                                        if (arrayList2 != null) {
                                                            int size4 = arrayList2.size();
                                                            int i74 = 0;
                                                            while (true) {
                                                                if (i74 >= size4) {
                                                                    obj11 = null;
                                                                    break;
                                                                }
                                                                obj11 = arrayList2.get(i74);
                                                                int i75 = size4;
                                                                if (((LazyListMeasuredItem) obj11).a == i73) {
                                                                    break;
                                                                }
                                                                i74++;
                                                                size4 = i75;
                                                            }
                                                            lazyListMeasuredItem4 = (LazyListMeasuredItem) obj11;
                                                        } else {
                                                            lazyListMeasuredItem4 = null;
                                                        }
                                                        if (lazyListMeasuredItem4 == null) {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(i73));
                                                        }
                                                        if (i73 == iMin) {
                                                            break;
                                                        }
                                                        i73++;
                                                        lazyListItemInfo3 = lazyListItemInfo2;
                                                        f2 = f2;
                                                    }
                                                } else {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    f2 = f2;
                                                    arrayList2 = arrayList6;
                                                }
                                                float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                                if (o > 0.0f) {
                                                    int a2 = lazyListItemInfo2.getA() + 1;
                                                    int i76 = 0;
                                                    while (a2 < iB && i76 < o) {
                                                        if (a2 <= iMin2) {
                                                            int h = arrayDeque.getH();
                                                            int i77 = 0;
                                                            while (true) {
                                                                if (i77 >= h) {
                                                                    f = o;
                                                                    obj10 = null;
                                                                    break;
                                                                }
                                                                obj10 = arrayDeque.get(i77);
                                                                f = o;
                                                                if (((LazyListMeasuredItem) obj10).a == a2) {
                                                                    break;
                                                                }
                                                                i77++;
                                                                o = f;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj10;
                                                        } else {
                                                            f = o;
                                                            if (arrayList2 != null) {
                                                                int size5 = arrayList2.size();
                                                                int i78 = 0;
                                                                while (true) {
                                                                    if (i78 >= size5) {
                                                                        obj9 = null;
                                                                        break;
                                                                    }
                                                                    obj9 = arrayList2.get(i78);
                                                                    int i79 = size5;
                                                                    if (((LazyListMeasuredItem) obj9).a == a2) {
                                                                        break;
                                                                    }
                                                                    i78++;
                                                                    size5 = i79;
                                                                }
                                                                lazyListMeasuredItem3 = (LazyListMeasuredItem) obj9;
                                                            } else {
                                                                lazyListMeasuredItem3 = null;
                                                            }
                                                        }
                                                        if (lazyListMeasuredItem3 != null) {
                                                            a2++;
                                                            i23 = lazyListMeasuredItem3.q;
                                                        } else {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(a2));
                                                            a2++;
                                                            i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                        }
                                                        i76 += i23;
                                                        o = f;
                                                    }
                                                }
                                            }
                                        }
                                        if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                            iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                        }
                                        int size6 = listA.size();
                                        for (int i80 = 0; i80 < size6; i80++) {
                                            int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                            if (iIntValue2 > iMin2) {
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                arrayList2.add(r1.b(iIntValue2));
                                            }
                                        }
                                        if (arrayList2 == null) {
                                            arrayList2 = emptyList;
                                        }
                                        int size7 = arrayList2.size();
                                        int iMax6 = i71;
                                        for (int i81 = 0; i81 < size7; i81++) {
                                            iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                        }
                                        boolean z111 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                        int iF = ConstraintsKt.f(jH, z8 ? iMax6 : i110);
                                        if (z8) {
                                            iMax6 = i110;
                                        }
                                        int iE = ConstraintsKt.e(jH, iMax6);
                                        List list2 = arrayList4;
                                        int i82 = z8 ? iE : iF;
                                        boolean z20 = i110 < Math.min(i82, i31);
                                        if (z20 && i63 != 0) {
                                            j.m("non-zero itemsScrollOffset");
                                            return null;
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                        final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                        if (!z20) {
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function6 = function7;
                                            lazyListState9 = lazyListState9;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                            int size8 = list2.size();
                                            int i83 = i63;
                                            for (int i84 = 0; i84 < size8; i84++) {
                                                LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                                i83 -= lazyListMeasuredItem7.q;
                                                lazyListMeasuredItem7.e(i83, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem7);
                                            }
                                            int h2 = arrayDeque.getH();
                                            int i85 = i63;
                                            for (int i86 = 0; i86 < h2; i86++) {
                                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                                lazyListMeasuredItem8.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem8);
                                                i85 += lazyListMeasuredItem8.q;
                                            }
                                            int size9 = arrayList2.size();
                                            for (int i87 = 0; i87 < size9; i87++) {
                                                LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                                lazyListMeasuredItem9.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem9);
                                                i85 += lazyListMeasuredItem9.q;
                                            }
                                        } else {
                                            if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                                j.x("no extra items");
                                                return lazyListMeasuredItem6;
                                            }
                                            int h3 = arrayDeque.getH();
                                            int[] iArr = new int[h3];
                                            for (int i88 = 0; i88 < h3; i88++) {
                                                iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z12 ? i88 : (h3 - i88) - 1)).p;
                                            }
                                            int[] iArr2 = new int[h3];
                                            for (int i89 = 0; i89 < h3; i89++) {
                                                iArr2[i89] = 0;
                                            }
                                            if (z8) {
                                                if (vertical17 == null) {
                                                    j.x("null verticalArrangement when isVertical == true");
                                                    return lazyListMeasuredItem6;
                                                }
                                                vertical17.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function6 = function7;
                                            } else {
                                                if (horizontal17 == null) {
                                                    j.x("null horizontalArrangement when isVertical == false");
                                                    return lazyListMeasuredItem6;
                                                }
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function6 = function7;
                                                horizontal17.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                            }
                                            IntProgression intProgressionY = ArraysKt.y(iArr2);
                                            if (z12) {
                                                intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                            }
                                            int i90 = intProgressionY.f;
                                            int i91 = intProgressionY.g;
                                            int i92 = intProgressionY.h;
                                            if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                                while (true) {
                                                    int i93 = iArr2[i90];
                                                    LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z12 ? i90 : (h3 - i90) - 1);
                                                    if (z12) {
                                                        i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                    }
                                                    lazyListMeasuredItem10.e(i93, iF, iE);
                                                    arrayList7.add(lazyListMeasuredItem10);
                                                    if (i90 == i91) {
                                                        break;
                                                    }
                                                    i90 += i92;
                                                    i82 = i82;
                                                    i92 = i92;
                                                }
                                            }
                                        }
                                        float f5 = f2;
                                        int i94 = (int) f5;
                                        int i95 = i110;
                                        int i96 = i54;
                                        final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                        boolean z21 = z8;
                                        lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z110, z9, contextScope6);
                                        boolean z22 = i96 < iB || i95 > i31;
                                        MeasureResult measureResult = (MeasureResult) function6.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj12) {
                                                LazyListMeasuredItem lazyListMeasuredItem12;
                                                boolean z23;
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj12;
                                                ArrayList arrayList8 = arrayList7;
                                                int size10 = arrayList8.size();
                                                int i97 = 0;
                                                while (true) {
                                                    lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                    z23 = z110;
                                                    if (i97 >= size10) {
                                                        break;
                                                    }
                                                    LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                    if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                        lazyListMeasuredItem13.d(placementScope, z23);
                                                    }
                                                    i97++;
                                                }
                                                if (lazyListMeasuredItem12 != null) {
                                                    lazyListMeasuredItem12.d(placementScope, z23);
                                                }
                                                mutableState.getF();
                                                return Unit.a;
                                            }
                                        });
                                        if (z111) {
                                            arrayList3 = arrayList7;
                                        } else {
                                            ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                            int size10 = arrayList7.size();
                                            for (int i97 = 0; i97 < size10; i97++) {
                                                Object obj12 = arrayList7.get(i97);
                                                LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj12;
                                                if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                    arrayList8.add(obj12);
                                                }
                                            }
                                            arrayList3 = arrayList8;
                                        }
                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z18, arrayList3, i45, i47, iB, z21 ? orientation7 : orientation6, i28, iB5);
                                    }
                                    LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                    lazyListState9.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                    return lazyListMeasureResult3;
                                } catch (Throwable th) {
                                    Snapshot.p(snapshotJ);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                snapshotA.c();
                                throw th2;
                            }
                        }
                    };
                    vertical6 = vertical16;
                    horizontal7 = horizontal5;
                    lazyListState2 = lazyListState;
                    kProperty1 = kProperty0;
                    composerImpl.C(objF4);
                    z4 = false;
                } else {
                    composerImpl = composerImplO;
                    final Alignment.Vertical vertical17 = vertical4;
                    objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj7, Object obj8) {
                            float d;
                            long jA;
                            int i18;
                            int i19;
                            int i110;
                            int i111;
                            int i20;
                            int i21;
                            int i22;
                            LazyListMeasuredItem lazyListMeasuredItem;
                            LazyListMeasuredItem lazyListMeasuredItem2;
                            boolean z8;
                            boolean z9;
                            ArrayList arrayList;
                            List arrayList2;
                            LazyLayoutMeasureScope lazyLayoutMeasureScope;
                            Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function6;
                            ArrayList arrayList3;
                            LazyListMeasureResult lazyListMeasureResult;
                            LazyListItemInfo lazyListItemInfo;
                            LazyListItemInfo lazyListItemInfo2;
                            float f;
                            LazyListMeasuredItem lazyListMeasuredItem3;
                            Object obj9;
                            int i23;
                            Object obj10;
                            int a;
                            int iMin;
                            LazyListMeasuredItem lazyListMeasuredItem4;
                            Object obj11;
                            int i24;
                            final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj7;
                            final long j = ((Constraints) obj8).a;
                            LazyListState lazyListState8 = lazyListState;
                            boolean z10 = lazyListState8.a || lazyLayoutMeasureScope2.D0();
                            Orientation orientation6 = Orientation.g;
                            Orientation orientation7 = Orientation.f;
                            boolean z11 = z2;
                            CheckScrollableContainerConstraintsKt.a(j, z11 ? orientation7 : orientation6);
                            PaddingValues paddingValues2 = paddingValues;
                            int iB1 = z11 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB2 = z11 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                            int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                            int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                            final int i25 = iB3 + iB4;
                            final int i26 = iB1 + iB2;
                            int i27 = z11 ? i25 : i26;
                            boolean z12 = z;
                            if (z11 && !z12) {
                                iB2 = iB3;
                            } else if (z11 && z12) {
                                iB2 = iB4;
                            } else if (!z11 && !z12) {
                                iB2 = iB1;
                            }
                            int i28 = i27 - iB2;
                            long jH = ConstraintsKt.h(-i26, -i25, j);
                            lazyListState8.h = lazyLayoutMeasureScope2;
                            LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                            LazyItemScopeImpl c = lazyListItemProvider.getC();
                            int i29 = Constraints.i(jH);
                            int iH = Constraints.h(jH);
                            c.a.m(i29);
                            c.b.m(iH);
                            Arrangement.Horizontal horizontal17 = horizontal6;
                            Arrangement.Vertical vertical18 = vertical5;
                            if (z11) {
                                if (vertical18 == null) {
                                    j.x("null verticalArrangement when isVertical == true");
                                    return null;
                                }
                                d = vertical18.getD();
                            } else {
                                if (horizontal17 == null) {
                                    j.x("null horizontalAlignment when isVertical == false");
                                    return null;
                                }
                                d = horizontal17.getD();
                            }
                            int iB5 = lazyLayoutMeasureScope2.b1(d);
                            int iB = lazyListItemProvider.b();
                            int iH2 = z11 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                            if (!z12 || iH2 > 0) {
                                jA = IntOffsetKt.a(iB1, iB3);
                            } else {
                                if (!z11) {
                                    iB1 += iH2;
                                }
                                if (z11) {
                                    iB3 += iH2;
                                }
                                jA = IntOffsetKt.a(iB1, iB3);
                            }
                            int i30 = iB2;
                            int i31 = iH2;
                            ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical17, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                                public final /* synthetic */ boolean d;
                                public final /* synthetic */ LazyLayoutMeasureScope e;
                                public final /* synthetic */ int f;
                                public final /* synthetic */ int g;
                                public final /* synthetic */ Alignment.Horizontal h;
                                public final /* synthetic */ Alignment.Vertical i;
                                public final /* synthetic */ boolean j;
                                public final /* synthetic */ int k;
                                public final /* synthetic */ int l;
                                public final /* synthetic */ long m;
                                public final /* synthetic */ LazyListState n;

                                {
                                    this.d = z;
                                    this.e = lazyLayoutMeasureScope2;
                                    this.f = iB;
                                    this.g = iB5;
                                    this.h = horizontal;
                                    this.i = vertical;
                                    this.j = z;
                                    this.k = i30;
                                    this.l = i28;
                                    this.m = jA;
                                    this.n = lazyListState;
                                }

                                @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                                public final LazyListMeasuredItem a(int i32, Object obj12, Object obj13, List list) {
                                    return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj12, obj13, this.n.q);
                                }
                            };
                            lazyListState8.s = r1.c;
                            Snapshot snapshotA = Snapshot.Companion.a();
                            try {
                                Snapshot snapshotJ = snapshotA.j();
                                try {
                                    int iH3 = lazyListState8.h();
                                    LazyListScrollPosition lazyListScrollPosition = lazyListState8.c;
                                    int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                    if (iH3 != iA) {
                                        lazyListScrollPosition.a.m(iA);
                                        lazyListScrollPosition.e.c(iH3);
                                    }
                                    int i32 = lazyListState8.i();
                                    Snapshot.p(snapshotJ);
                                    snapshotA.c();
                                    List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState8.t, lazyListState8.r);
                                    float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z10) ? lazyListState8.g : ((Number) lazyListState8.z.g.getF()).floatValue();
                                    lazyListItemProvider.h();
                                    LazyListItemAnimator lazyListItemAnimator = lazyListState8.q;
                                    boolean zD0 = lazyLayoutMeasureScope2.D0();
                                    LazyListMeasureResult lazyListMeasureResult2 = lazyListState8.b;
                                    ContextScope contextScope6 = lazyListState8.y;
                                    if (contextScope6 == null) {
                                        j.x("coroutineScope should be not null");
                                        return null;
                                    }
                                    final MutableState mutableState = lazyListState8.w;
                                    LazyListState lazyListState9 = lazyListState8;
                                    Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function7 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object g(Object obj12, Object obj13, Object obj14) {
                                            int iIntValue = ((Number) obj12).intValue();
                                            int iIntValue2 = ((Number) obj13).intValue();
                                            int i33 = iIntValue + i26;
                                            long j2 = j;
                                            int iF = ConstraintsKt.f(j2, i33);
                                            int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                            Map map = EmptyMap.f;
                                            return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj14);
                                        }
                                    };
                                    if (i30 < 0) {
                                        j.x("invalid beforeContentPadding");
                                        return null;
                                    }
                                    if (i28 < 0) {
                                        j.x("invalid afterContentPadding");
                                        return null;
                                    }
                                    boolean z13 = z2;
                                    EmptyList emptyList = EmptyList.f;
                                    if (iB <= 0) {
                                        int iK = Constraints.k(jH);
                                        int iJ = Constraints.j(jH);
                                        lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z13, zD0, z10, contextScope6);
                                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function7.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z13 ? orientation7 : orientation6, i28, iB5);
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        lazyListState9 = lazyListState9;
                                    } else {
                                        int i33 = i32;
                                        boolean z14 = z10;
                                        boolean z15 = z13;
                                        int i34 = i30;
                                        if (iA >= iB) {
                                            iA = iB - 1;
                                            i33 = 0;
                                        }
                                        int iB6 = MathKt.b(fFloatValue);
                                        int i35 = i33 - iB6;
                                        if (iA == 0 && i35 < 0) {
                                            iB6 += i35;
                                            i35 = 0;
                                        }
                                        ArrayDeque arrayDeque = new ArrayDeque();
                                        int i36 = iA;
                                        int i37 = -i34;
                                        int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                        int i39 = i35 + i38;
                                        int i40 = i36;
                                        int iMax = 0;
                                        while (i39 < 0 && i40 > 0) {
                                            int i41 = iB6;
                                            int i42 = i40 - 1;
                                            int i43 = i37;
                                            LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                            arrayDeque.add(0, lazyListMeasuredItemB);
                                            iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                            i39 += lazyListMeasuredItemB.q;
                                            i40 = i42;
                                            iB6 = i41;
                                            z15 = z15;
                                            i37 = i43;
                                        }
                                        int i44 = iB6;
                                        int i45 = i37;
                                        boolean z16 = z15;
                                        if (i39 < i38) {
                                            i18 = i44 + i39;
                                            i39 = i38;
                                        } else {
                                            i18 = i44;
                                        }
                                        int i46 = i39 - i38;
                                        int i47 = i31 + i28;
                                        int i48 = i47 < 0 ? 0 : i47;
                                        int i49 = iMax;
                                        int i50 = i46;
                                        int i51 = -i46;
                                        int i52 = i40;
                                        int i53 = 0;
                                        boolean z17 = false;
                                        while (i53 < arrayDeque.h) {
                                            if (i51 >= i48) {
                                                arrayDeque.c(i53);
                                                z17 = true;
                                            } else {
                                                i52++;
                                                i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                                i53++;
                                            }
                                        }
                                        int iMax2 = i49;
                                        int i54 = i52;
                                        boolean z18 = z17;
                                        while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                            int i55 = i48;
                                            LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                            boolean z19 = zD0;
                                            int i56 = lazyListMeasuredItemB2.q;
                                            i51 += i56;
                                            if (i51 <= i38) {
                                                i24 = i38;
                                                if (i54 != iB - 1) {
                                                    i50 -= i56;
                                                    i40 = i54 + 1;
                                                    z18 = true;
                                                }
                                                i54++;
                                                i48 = i55;
                                                zD0 = z19;
                                                i38 = i24;
                                            } else {
                                                i24 = i38;
                                            }
                                            int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                            arrayDeque.addLast(lazyListMeasuredItemB2);
                                            iMax2 = iMax3;
                                            i54++;
                                            i48 = i55;
                                            zD0 = z19;
                                            i38 = i24;
                                        }
                                        final boolean z110 = zD0;
                                        if (i51 < i31) {
                                            int i57 = i31 - i51;
                                            int i58 = i51 + i57;
                                            int i59 = i50 - i57;
                                            while (i59 < i34 && i40 > 0) {
                                                int i60 = i40 - 1;
                                                int i61 = i57;
                                                LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                                arrayDeque.add(0, lazyListMeasuredItemB3);
                                                iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                                i59 += lazyListMeasuredItemB3.q;
                                                i40 = i60;
                                                i57 = i61;
                                                i34 = i34;
                                            }
                                            i19 = i34;
                                            i111 = i18 + i57;
                                            if (i59 < 0) {
                                                i111 += i59;
                                                i110 = i58 + i59;
                                                i20 = i40;
                                                i21 = 0;
                                            } else {
                                                i21 = i59;
                                                i110 = i58;
                                                i20 = i40;
                                            }
                                        } else {
                                            i19 = i34;
                                            i110 = i51;
                                            i111 = i18;
                                            i20 = i40;
                                            i21 = i50;
                                        }
                                        int i62 = iMax2;
                                        float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i111) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i111)) ? fFloatValue : i111;
                                        float f3 = fFloatValue - f2;
                                        float f4 = (!z110 || i111 <= i18 || f3 > 0.0f) ? 0.0f : (i111 - i18) + f3;
                                        if (i21 < 0) {
                                            j.x("negative currentFirstItemScrollOffset");
                                            return null;
                                        }
                                        int i63 = -i21;
                                        LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                        if (i19 > 0 || iB5 < 0) {
                                            int i64 = arrayDeque.h;
                                            int i65 = 0;
                                            while (true) {
                                                if (i65 >= i64) {
                                                    i22 = i21;
                                                    lazyListMeasuredItem = lazyListMeasuredItem5;
                                                    break;
                                                }
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                                if (i21 == 0 || i66 > i21) {
                                                    i22 = i21;
                                                    break;
                                                }
                                                i22 = i21;
                                                if (i65 == arrayDeque.getH() - 1) {
                                                    break;
                                                }
                                                i21 = i22 - i66;
                                                i65++;
                                                lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                            }
                                            lazyListMeasuredItem2 = lazyListMeasuredItem;
                                        } else {
                                            i22 = i21;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                        }
                                        int iMax4 = Math.max(0, i20);
                                        int i67 = i20 - 1;
                                        List arrayList4 = null;
                                        if (iMax4 <= i67) {
                                            while (true) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(i67));
                                                if (i67 == iMax4) {
                                                    break;
                                                }
                                                i67--;
                                            }
                                        }
                                        int size = listA.size() - 1;
                                        if (size >= 0) {
                                            while (true) {
                                                int i68 = size - 1;
                                                int iIntValue = ((Number) listA.get(size)).intValue();
                                                if (iIntValue < iMax4) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(r1.b(iIntValue));
                                                }
                                                if (i68 < 0) {
                                                    break;
                                                }
                                                size = i68;
                                            }
                                        }
                                        if (arrayList4 == null) {
                                            arrayList4 = emptyList;
                                        }
                                        int iMax5 = i62;
                                        int i69 = 0;
                                        for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                            iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                            i69++;
                                        }
                                        int i70 = iB - 1;
                                        int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                        int i71 = iMax5;
                                        int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                        if (i72 <= iMin2) {
                                            ArrayList arrayList5 = null;
                                            while (true) {
                                                if (arrayList5 == null) {
                                                    arrayList5 = new ArrayList();
                                                }
                                                z8 = z16;
                                                arrayList = arrayList5;
                                                z9 = z14;
                                                arrayList.add(r1.b(i72));
                                                if (i72 == iMin2) {
                                                    break;
                                                }
                                                i72++;
                                                z14 = z9;
                                                arrayList5 = arrayList;
                                                z16 = z8;
                                            }
                                        } else {
                                            z8 = z16;
                                            z9 = z14;
                                            arrayList = null;
                                        }
                                        if (!z110 || lazyListMeasureResult2 == null) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            List list = lazyListMeasureResult2.g;
                                            if (list.isEmpty()) {
                                                f2 = f2;
                                                arrayList2 = arrayList;
                                            } else {
                                                int size3 = list.size() - 1;
                                                ArrayList arrayList6 = arrayList;
                                                while (true) {
                                                    if (-1 >= size3) {
                                                        lazyListItemInfo = null;
                                                        break;
                                                    }
                                                    if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                        lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                        break;
                                                    }
                                                    size3--;
                                                }
                                                LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                                if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                    int i73 = a;
                                                    arrayList2 = arrayList6;
                                                    while (true) {
                                                        lazyListItemInfo2 = lazyListItemInfo3;
                                                        if (arrayList2 != null) {
                                                            int size4 = arrayList2.size();
                                                            int i74 = 0;
                                                            while (true) {
                                                                if (i74 >= size4) {
                                                                    obj11 = null;
                                                                    break;
                                                                }
                                                                obj11 = arrayList2.get(i74);
                                                                int i75 = size4;
                                                                if (((LazyListMeasuredItem) obj11).a == i73) {
                                                                    break;
                                                                }
                                                                i74++;
                                                                size4 = i75;
                                                            }
                                                            lazyListMeasuredItem4 = (LazyListMeasuredItem) obj11;
                                                        } else {
                                                            lazyListMeasuredItem4 = null;
                                                        }
                                                        if (lazyListMeasuredItem4 == null) {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(i73));
                                                        }
                                                        if (i73 == iMin) {
                                                            break;
                                                        }
                                                        i73++;
                                                        lazyListItemInfo3 = lazyListItemInfo2;
                                                        f2 = f2;
                                                    }
                                                } else {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    f2 = f2;
                                                    arrayList2 = arrayList6;
                                                }
                                                float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                                if (o > 0.0f) {
                                                    int a2 = lazyListItemInfo2.getA() + 1;
                                                    int i76 = 0;
                                                    while (a2 < iB && i76 < o) {
                                                        if (a2 <= iMin2) {
                                                            int h = arrayDeque.getH();
                                                            int i77 = 0;
                                                            while (true) {
                                                                if (i77 >= h) {
                                                                    f = o;
                                                                    obj10 = null;
                                                                    break;
                                                                }
                                                                obj10 = arrayDeque.get(i77);
                                                                f = o;
                                                                if (((LazyListMeasuredItem) obj10).a == a2) {
                                                                    break;
                                                                }
                                                                i77++;
                                                                o = f;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj10;
                                                        } else {
                                                            f = o;
                                                            if (arrayList2 != null) {
                                                                int size5 = arrayList2.size();
                                                                int i78 = 0;
                                                                while (true) {
                                                                    if (i78 >= size5) {
                                                                        obj9 = null;
                                                                        break;
                                                                    }
                                                                    obj9 = arrayList2.get(i78);
                                                                    int i79 = size5;
                                                                    if (((LazyListMeasuredItem) obj9).a == a2) {
                                                                        break;
                                                                    }
                                                                    i78++;
                                                                    size5 = i79;
                                                                }
                                                                lazyListMeasuredItem3 = (LazyListMeasuredItem) obj9;
                                                            } else {
                                                                lazyListMeasuredItem3 = null;
                                                            }
                                                        }
                                                        if (lazyListMeasuredItem3 != null) {
                                                            a2++;
                                                            i23 = lazyListMeasuredItem3.q;
                                                        } else {
                                                            if (arrayList2 == null) {
                                                                arrayList2 = new ArrayList();
                                                            }
                                                            arrayList2.add(r1.b(a2));
                                                            a2++;
                                                            i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                        }
                                                        i76 += i23;
                                                        o = f;
                                                    }
                                                }
                                            }
                                        }
                                        if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                            iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                        }
                                        int size6 = listA.size();
                                        for (int i80 = 0; i80 < size6; i80++) {
                                            int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                            if (iIntValue2 > iMin2) {
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                arrayList2.add(r1.b(iIntValue2));
                                            }
                                        }
                                        if (arrayList2 == null) {
                                            arrayList2 = emptyList;
                                        }
                                        int size7 = arrayList2.size();
                                        int iMax6 = i71;
                                        for (int i81 = 0; i81 < size7; i81++) {
                                            iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                        }
                                        boolean z111 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                        int iF = ConstraintsKt.f(jH, z8 ? iMax6 : i110);
                                        if (z8) {
                                            iMax6 = i110;
                                        }
                                        int iE = ConstraintsKt.e(jH, iMax6);
                                        List list2 = arrayList4;
                                        int i82 = z8 ? iE : iF;
                                        boolean z20 = i110 < Math.min(i82, i31);
                                        if (z20 && i63 != 0) {
                                            j.m("non-zero itemsScrollOffset");
                                            return null;
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                        final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                        if (!z20) {
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function6 = function7;
                                            lazyListState9 = lazyListState9;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                            int size8 = list2.size();
                                            int i83 = i63;
                                            for (int i84 = 0; i84 < size8; i84++) {
                                                LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                                i83 -= lazyListMeasuredItem7.q;
                                                lazyListMeasuredItem7.e(i83, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem7);
                                            }
                                            int h2 = arrayDeque.getH();
                                            int i85 = i63;
                                            for (int i86 = 0; i86 < h2; i86++) {
                                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                                lazyListMeasuredItem8.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem8);
                                                i85 += lazyListMeasuredItem8.q;
                                            }
                                            int size9 = arrayList2.size();
                                            for (int i87 = 0; i87 < size9; i87++) {
                                                LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                                lazyListMeasuredItem9.e(i85, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem9);
                                                i85 += lazyListMeasuredItem9.q;
                                            }
                                        } else {
                                            if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                                j.x("no extra items");
                                                return lazyListMeasuredItem6;
                                            }
                                            int h3 = arrayDeque.getH();
                                            int[] iArr = new int[h3];
                                            for (int i88 = 0; i88 < h3; i88++) {
                                                iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z12 ? i88 : (h3 - i88) - 1)).p;
                                            }
                                            int[] iArr2 = new int[h3];
                                            for (int i89 = 0; i89 < h3; i89++) {
                                                iArr2[i89] = 0;
                                            }
                                            if (z8) {
                                                if (vertical18 == null) {
                                                    j.x("null verticalArrangement when isVertical == true");
                                                    return lazyListMeasuredItem6;
                                                }
                                                vertical18.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function6 = function7;
                                            } else {
                                                if (horizontal17 == null) {
                                                    j.x("null horizontalArrangement when isVertical == false");
                                                    return lazyListMeasuredItem6;
                                                }
                                                lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                                function6 = function7;
                                                horizontal17.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                            }
                                            IntProgression intProgressionY = ArraysKt.y(iArr2);
                                            if (z12) {
                                                intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                            }
                                            int i90 = intProgressionY.f;
                                            int i91 = intProgressionY.g;
                                            int i92 = intProgressionY.h;
                                            if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                                while (true) {
                                                    int i93 = iArr2[i90];
                                                    LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z12 ? i90 : (h3 - i90) - 1);
                                                    if (z12) {
                                                        i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                    }
                                                    lazyListMeasuredItem10.e(i93, iF, iE);
                                                    arrayList7.add(lazyListMeasuredItem10);
                                                    if (i90 == i91) {
                                                        break;
                                                    }
                                                    i90 += i92;
                                                    i82 = i82;
                                                    i92 = i92;
                                                }
                                            }
                                        }
                                        float f5 = f2;
                                        int i94 = (int) f5;
                                        int i95 = i110;
                                        int i96 = i54;
                                        final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                        boolean z21 = z8;
                                        lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z110, z9, contextScope6);
                                        boolean z22 = i96 < iB || i95 > i31;
                                        MeasureResult measureResult = (MeasureResult) function6.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj12) {
                                                LazyListMeasuredItem lazyListMeasuredItem12;
                                                boolean z23;
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj12;
                                                ArrayList arrayList8 = arrayList7;
                                                int size10 = arrayList8.size();
                                                int i97 = 0;
                                                while (true) {
                                                    lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                    z23 = z110;
                                                    if (i97 >= size10) {
                                                        break;
                                                    }
                                                    LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                    if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                        lazyListMeasuredItem13.d(placementScope, z23);
                                                    }
                                                    i97++;
                                                }
                                                if (lazyListMeasuredItem12 != null) {
                                                    lazyListMeasuredItem12.d(placementScope, z23);
                                                }
                                                mutableState.getF();
                                                return Unit.a;
                                            }
                                        });
                                        if (z111) {
                                            arrayList3 = arrayList7;
                                        } else {
                                            ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                            int size10 = arrayList7.size();
                                            for (int i97 = 0; i97 < size10; i97++) {
                                                Object obj12 = arrayList7.get(i97);
                                                LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj12;
                                                if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                    arrayList8.add(obj12);
                                                }
                                            }
                                            arrayList3 = arrayList8;
                                        }
                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z18, arrayList3, i45, i47, iB, z21 ? orientation7 : orientation6, i28, iB5);
                                    }
                                    LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                    lazyListState9.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                    return lazyListMeasureResult3;
                                } catch (Throwable th) {
                                    Snapshot.p(snapshotJ);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                snapshotA.c();
                                throw th2;
                            }
                        }
                    };
                    vertical6 = vertical17;
                    horizontal7 = horizontal5;
                    lazyListState2 = lazyListState;
                    kProperty1 = kProperty0;
                    composerImpl.C(objF4);
                    z4 = false;
                }
                composerImpl.T(z4);
                Function2 function6 = (Function2) objF4;
                composerImpl.T(z4);
                OverscrollEffect overscrollEffectB5 = ScrollableDefaults.b(composerImpl);
                if (z2) {
                    orientation = Orientation.f;
                } else {
                    orientation = Orientation.g;
                }
                Orientation orientation6 = orientation;
                composerImpl2 = composerImpl;
                Modifier modifierA9 = LazyLayoutSemanticsKt.a(modifier.K(lazyListState2.o).K(lazyListState2.p), kProperty1, lazyLayoutSemanticState5, orientation6, z3, z, composerImpl2);
                KProperty0 kProperty6 = kProperty1;
                Modifier modifierA10 = ClipScrollableContainerKt.a(modifierA9, orientation6);
                composerImpl2.e(-1877443446);
                composerImpl2.e(511388516);
                zI4 = composerImpl2.I(lazyListState2) | composerImpl2.I(0);
                objF5 = composerImpl2.f();
                if (zI4) {
                    objF5 = new LazyListBeyondBoundsState(lazyListState2);
                    composerImpl2.C(objF5);
                } else {
                    objF5 = new LazyListBeyondBoundsState(lazyListState2);
                    composerImpl2.C(objF5);
                }
                composerImpl2.T(false);
                composerImpl2.T(false);
                LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo5 = lazyListState2.r;
                StaticProvidableCompositionLocal staticProvidableCompositionLocal5 = CompositionLocalsKt.k;
                z5 = z;
                LazyListState lazyListState8 = lazyListState2;
                Modifier modifierB5 = ScrollableKt.b(LazyLayoutBeyondBoundsModifierLocalKt.a(modifierA10, (LazyListBeyondBoundsState) objF5, lazyLayoutBeyondBoundsInfo5, z, (LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal5), orientation6, z3, composerImpl2).K(overscrollEffectB5.getS()), lazyListState8, orientation6, overscrollEffectB5, z3, ScrollableDefaults.c((LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal5), orientation6, z5), flingBehavior, lazyListState2.f);
                lazyListState3 = lazyListState8;
                composerImpl3 = composerImpl2;
                LazyLayoutKt.a(kProperty6, modifierB5, lazyListState3.x, function6, composerImpl3, 0);
                vertical7 = vertical5;
                vertical8 = vertical6;
            }
            recomposeScopeImplV = composerImpl3.V();
            if (recomposeScopeImplV != null) {
                final Alignment.Horizontal horizontal17 = horizontal7;
                final boolean z8 = z5;
                final Arrangement.Horizontal horizontal18 = horizontal6;
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj7, Object obj8) {
                        ((Number) obj8).intValue();
                        int iA = RecomposeScopeImplKt.a(i | 1);
                        int iA2 = RecomposeScopeImplKt.a(i2);
                        int i18 = i3;
                        LazyListKt.a(modifier, lazyListState3, paddingValues, z8, z2, flingBehavior, z3, horizontal17, vertical7, vertical8, horizontal18, function1, (Composer) obj7, iA, iA2, i18);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 48;
        if ((i2 & 896) == 0) {
            i7 |= composerImplO.k(function1) ? 256 : 128;
        }
        int i18 = i7;
        if ((i13 & 1533916891) != 306783378) {
            if (i14 != 0) {
                horizontal3 = null;
            } else {
                horizontal3 = horizontal;
            }
            if (i4 != 0) {
                vertical3 = null;
            }
            if (i6 != 0) {
                vertical4 = null;
            } else {
                vertical4 = vertical2;
            }
            if (i9 != 0) {
                horizontal4 = null;
            } else {
                horizontal4 = horizontal2;
            }
            composerImplO.e(-343736148);
            mutableStateJ = SnapshotStateKt.j(function1, composerImplO);
            composerImplO.e(1157296644);
            zI = composerImplO.I(lazyListState3);
            objF = composerImplO.f();
            composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI) {
                final LazyItemScopeImpl lazyItemScopeImpl10 = new LazyItemScopeImpl();
                lazyItemScopeImpl10.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                lazyItemScopeImpl10.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                final State stateC10 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                    }
                });
                objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC10.getF();
                        LazyListState lazyListState9 = lazyListState3;
                        return new LazyListItemProviderImpl(lazyListState9, lazyListIntervalContent, lazyItemScopeImpl10, new NearestRangeKeyIndexMap((IntRange) lazyListState9.c.e.getF(), lazyListIntervalContent));
                    }
                }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                composerImplO.C(objF);
            } else {
                final LazyItemScopeImpl lazyItemScopeImpl11 = new LazyItemScopeImpl();
                lazyItemScopeImpl11.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                lazyItemScopeImpl11.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                final State stateC11 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                    }
                });
                objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC11.getF();
                        LazyListState lazyListState9 = lazyListState3;
                        return new LazyListItemProviderImpl(lazyListState9, lazyListIntervalContent, lazyItemScopeImpl11, new NearestRangeKeyIndexMap((IntRange) lazyListState9.c.e.getF(), lazyListIntervalContent));
                    }
                }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            kProperty0 = (KProperty0) objF;
            composerImplO.T(false);
            composerImplO.e(596174919);
            Boolean boolValueOf6 = Boolean.valueOf(z2);
            composerImplO.e(511388516);
            zI2 = composerImplO.I(boolValueOf6) | composerImplO.I(lazyListState3);
            objF2 = composerImplO.f();
            if (zI2) {
                objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final boolean a() {
                        return lazyListState3.a();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int c() {
                        return lazyListState3.i();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int d() {
                        return lazyListState3.h();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object e(int i19, Continuation continuation) {
                        Object objL = LazyListState.l(lazyListState3, i19, (SuspendLambda) continuation);
                        return objL == CoroutineSingletons.f ? objL : Unit.a;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object f(float f, Continuation continuation) {
                        Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                        return objA == CoroutineSingletons.f ? objA : Unit.a;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final CollectionInfo g() {
                        return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                    }
                };
                composerImplO.C(objF2);
            } else {
                objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final boolean a() {
                        return lazyListState3.a();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int c() {
                        return lazyListState3.i();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int d() {
                        return lazyListState3.h();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object e(int i19, Continuation continuation) {
                        Object objL = LazyListState.l(lazyListState3, i19, (SuspendLambda) continuation);
                        return objL == CoroutineSingletons.f ? objL : Unit.a;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object f(float f, Continuation continuation) {
                        Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                        return objA == CoroutineSingletons.f ? objA : Unit.a;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final CollectionInfo g() {
                        return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            LazyLayoutSemanticState lazyLayoutSemanticState6 = (LazyLayoutSemanticState) objF2;
            composerImplO.T(false);
            composerImplO.e(773894976);
            composerImplO.e(-492369756);
            objF3 = composerImplO.f();
            if (objF3 == composer$Companion$Empty$1) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                composerImplO.C(compositionScopedCoroutineScopeCanceller6);
                objF3 = compositionScopedCoroutineScopeCanceller6;
            }
            composerImplO.T(false);
            ContextScope contextScope6 = ((CompositionScopedCoroutineScopeCanceller) objF3).f;
            composerImplO.T(false);
            lazyListState3.y = contextScope6;
            composerImplO.e(183156450);
            Arrangement.Horizontal horizontal19 = horizontal4;
            vertical5 = vertical3;
            Object obj7 = obj;
            horizontal5 = horizontal3;
            objArr = new Object[]{lazyListState3, obj7, Boolean.valueOf(z), Boolean.valueOf(z2), horizontal5, vertical4, horizontal19, vertical5};
            horizontal6 = horizontal19;
            composerImplO.e(-568225417);
            zI3 = false;
            while (i11 < 8) {
                zI3 |= composerImplO.I(objArr[i11]);
            }
            objF4 = composerImplO.f();
            if (zI3) {
                composerImpl = composerImplO;
                final Alignment.Vertical vertical18 = vertical4;
                objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj8, Object obj9) {
                        float d;
                        long jA;
                        int i19;
                        int i110;
                        int i111;
                        int i112;
                        int i20;
                        int i21;
                        int i22;
                        LazyListMeasuredItem lazyListMeasuredItem;
                        LazyListMeasuredItem lazyListMeasuredItem2;
                        boolean z9;
                        boolean z10;
                        ArrayList arrayList;
                        List arrayList2;
                        LazyLayoutMeasureScope lazyLayoutMeasureScope;
                        Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function7;
                        ArrayList arrayList3;
                        LazyListMeasureResult lazyListMeasureResult;
                        LazyListItemInfo lazyListItemInfo;
                        LazyListItemInfo lazyListItemInfo2;
                        float f;
                        LazyListMeasuredItem lazyListMeasuredItem3;
                        Object obj10;
                        int i23;
                        Object obj11;
                        int a;
                        int iMin;
                        LazyListMeasuredItem lazyListMeasuredItem4;
                        Object obj12;
                        int i24;
                        final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj8;
                        final long j = ((Constraints) obj9).a;
                        LazyListState lazyListState9 = lazyListState;
                        boolean z11 = lazyListState9.a || lazyLayoutMeasureScope2.D0();
                        Orientation orientation7 = Orientation.g;
                        Orientation orientation8 = Orientation.f;
                        boolean z12 = z2;
                        CheckScrollableContainerConstraintsKt.a(j, z12 ? orientation8 : orientation7);
                        PaddingValues paddingValues2 = paddingValues;
                        int iB1 = z12 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                        int iB2 = z12 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                        int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                        int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                        final int i25 = iB3 + iB4;
                        final int i26 = iB1 + iB2;
                        int i27 = z12 ? i25 : i26;
                        boolean z13 = z;
                        if (z12 && !z13) {
                            iB2 = iB3;
                        } else if (z12 && z13) {
                            iB2 = iB4;
                        } else if (!z12 && !z13) {
                            iB2 = iB1;
                        }
                        int i28 = i27 - iB2;
                        long jH = ConstraintsKt.h(-i26, -i25, j);
                        lazyListState9.h = lazyLayoutMeasureScope2;
                        LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                        LazyItemScopeImpl c = lazyListItemProvider.getC();
                        int i29 = Constraints.i(jH);
                        int iH = Constraints.h(jH);
                        c.a.m(i29);
                        c.b.m(iH);
                        Arrangement.Horizontal horizontal110 = horizontal6;
                        Arrangement.Vertical vertical19 = vertical5;
                        if (z12) {
                            if (vertical19 == null) {
                                j.x("null verticalArrangement when isVertical == true");
                                return null;
                            }
                            d = vertical19.getD();
                        } else {
                            if (horizontal110 == null) {
                                j.x("null horizontalAlignment when isVertical == false");
                                return null;
                            }
                            d = horizontal110.getD();
                        }
                        int iB5 = lazyLayoutMeasureScope2.b1(d);
                        int iB = lazyListItemProvider.b();
                        int iH2 = z12 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                        if (!z13 || iH2 > 0) {
                            jA = IntOffsetKt.a(iB1, iB3);
                        } else {
                            if (!z12) {
                                iB1 += iH2;
                            }
                            if (z12) {
                                iB3 += iH2;
                            }
                            jA = IntOffsetKt.a(iB1, iB3);
                        }
                        int i30 = iB2;
                        int i31 = iH2;
                        ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical18, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                            public final /* synthetic */ boolean d;
                            public final /* synthetic */ LazyLayoutMeasureScope e;
                            public final /* synthetic */ int f;
                            public final /* synthetic */ int g;
                            public final /* synthetic */ Alignment.Horizontal h;
                            public final /* synthetic */ Alignment.Vertical i;
                            public final /* synthetic */ boolean j;
                            public final /* synthetic */ int k;
                            public final /* synthetic */ int l;
                            public final /* synthetic */ long m;
                            public final /* synthetic */ LazyListState n;

                            {
                                this.d = z;
                                this.e = lazyLayoutMeasureScope2;
                                this.f = iB;
                                this.g = iB5;
                                this.h = horizontal;
                                this.i = vertical;
                                this.j = z;
                                this.k = i30;
                                this.l = i28;
                                this.m = jA;
                                this.n = lazyListState;
                            }

                            @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                            public final LazyListMeasuredItem a(int i32, Object obj13, Object obj14, List list) {
                                return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj13, obj14, this.n.q);
                            }
                        };
                        lazyListState9.s = r1.c;
                        Snapshot snapshotA = Snapshot.Companion.a();
                        try {
                            Snapshot snapshotJ = snapshotA.j();
                            try {
                                int iH3 = lazyListState9.h();
                                LazyListScrollPosition lazyListScrollPosition = lazyListState9.c;
                                int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                if (iH3 != iA) {
                                    lazyListScrollPosition.a.m(iA);
                                    lazyListScrollPosition.e.c(iH3);
                                }
                                int i32 = lazyListState9.i();
                                Snapshot.p(snapshotJ);
                                snapshotA.c();
                                List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState9.t, lazyListState9.r);
                                float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z11) ? lazyListState9.g : ((Number) lazyListState9.z.g.getF()).floatValue();
                                lazyListItemProvider.h();
                                LazyListItemAnimator lazyListItemAnimator = lazyListState9.q;
                                boolean zD0 = lazyLayoutMeasureScope2.D0();
                                LazyListMeasureResult lazyListMeasureResult2 = lazyListState9.b;
                                ContextScope contextScope7 = lazyListState9.y;
                                if (contextScope7 == null) {
                                    j.x("coroutineScope should be not null");
                                    return null;
                                }
                                final MutableState mutableState = lazyListState9.w;
                                LazyListState lazyListState10 = lazyListState9;
                                Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function8 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj13, Object obj14, Object obj15) {
                                        int iIntValue = ((Number) obj13).intValue();
                                        int iIntValue2 = ((Number) obj14).intValue();
                                        int i33 = iIntValue + i26;
                                        long j2 = j;
                                        int iF = ConstraintsKt.f(j2, i33);
                                        int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                        Map map = EmptyMap.f;
                                        return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj15);
                                    }
                                };
                                if (i30 < 0) {
                                    j.x("invalid beforeContentPadding");
                                    return null;
                                }
                                if (i28 < 0) {
                                    j.x("invalid afterContentPadding");
                                    return null;
                                }
                                boolean z14 = z2;
                                EmptyList emptyList = EmptyList.f;
                                if (iB <= 0) {
                                    int iK = Constraints.k(jH);
                                    int iJ = Constraints.j(jH);
                                    lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z14, zD0, z11, contextScope7);
                                    lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function8.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z14 ? orientation8 : orientation7, i28, iB5);
                                    lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                    lazyListState10 = lazyListState10;
                                } else {
                                    int i33 = i32;
                                    boolean z15 = z11;
                                    boolean z16 = z14;
                                    int i34 = i30;
                                    if (iA >= iB) {
                                        iA = iB - 1;
                                        i33 = 0;
                                    }
                                    int iB6 = MathKt.b(fFloatValue);
                                    int i35 = i33 - iB6;
                                    if (iA == 0 && i35 < 0) {
                                        iB6 += i35;
                                        i35 = 0;
                                    }
                                    ArrayDeque arrayDeque = new ArrayDeque();
                                    int i36 = iA;
                                    int i37 = -i34;
                                    int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                    int i39 = i35 + i38;
                                    int i40 = i36;
                                    int iMax = 0;
                                    while (i39 < 0 && i40 > 0) {
                                        int i41 = iB6;
                                        int i42 = i40 - 1;
                                        int i43 = i37;
                                        LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                        arrayDeque.add(0, lazyListMeasuredItemB);
                                        iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                        i39 += lazyListMeasuredItemB.q;
                                        i40 = i42;
                                        iB6 = i41;
                                        z16 = z16;
                                        i37 = i43;
                                    }
                                    int i44 = iB6;
                                    int i45 = i37;
                                    boolean z17 = z16;
                                    if (i39 < i38) {
                                        i19 = i44 + i39;
                                        i39 = i38;
                                    } else {
                                        i19 = i44;
                                    }
                                    int i46 = i39 - i38;
                                    int i47 = i31 + i28;
                                    int i48 = i47 < 0 ? 0 : i47;
                                    int i49 = iMax;
                                    int i50 = i46;
                                    int i51 = -i46;
                                    int i52 = i40;
                                    int i53 = 0;
                                    boolean z18 = false;
                                    while (i53 < arrayDeque.h) {
                                        if (i51 >= i48) {
                                            arrayDeque.c(i53);
                                            z18 = true;
                                        } else {
                                            i52++;
                                            i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                            i53++;
                                        }
                                    }
                                    int iMax2 = i49;
                                    int i54 = i52;
                                    boolean z19 = z18;
                                    while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                        int i55 = i48;
                                        LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                        boolean z110 = zD0;
                                        int i56 = lazyListMeasuredItemB2.q;
                                        i51 += i56;
                                        if (i51 <= i38) {
                                            i24 = i38;
                                            if (i54 != iB - 1) {
                                                i50 -= i56;
                                                i40 = i54 + 1;
                                                z19 = true;
                                            }
                                            i54++;
                                            i48 = i55;
                                            zD0 = z110;
                                            i38 = i24;
                                        } else {
                                            i24 = i38;
                                        }
                                        int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                        arrayDeque.addLast(lazyListMeasuredItemB2);
                                        iMax2 = iMax3;
                                        i54++;
                                        i48 = i55;
                                        zD0 = z110;
                                        i38 = i24;
                                    }
                                    final boolean z111 = zD0;
                                    if (i51 < i31) {
                                        int i57 = i31 - i51;
                                        int i58 = i51 + i57;
                                        int i59 = i50 - i57;
                                        while (i59 < i34 && i40 > 0) {
                                            int i60 = i40 - 1;
                                            int i61 = i57;
                                            LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                            arrayDeque.add(0, lazyListMeasuredItemB3);
                                            iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                            i59 += lazyListMeasuredItemB3.q;
                                            i40 = i60;
                                            i57 = i61;
                                            i34 = i34;
                                        }
                                        i110 = i34;
                                        i112 = i19 + i57;
                                        if (i59 < 0) {
                                            i112 += i59;
                                            i111 = i58 + i59;
                                            i20 = i40;
                                            i21 = 0;
                                        } else {
                                            i21 = i59;
                                            i111 = i58;
                                            i20 = i40;
                                        }
                                    } else {
                                        i110 = i34;
                                        i111 = i51;
                                        i112 = i19;
                                        i20 = i40;
                                        i21 = i50;
                                    }
                                    int i62 = iMax2;
                                    float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i112) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i112)) ? fFloatValue : i112;
                                    float f3 = fFloatValue - f2;
                                    float f4 = (!z111 || i112 <= i19 || f3 > 0.0f) ? 0.0f : (i112 - i19) + f3;
                                    if (i21 < 0) {
                                        j.x("negative currentFirstItemScrollOffset");
                                        return null;
                                    }
                                    int i63 = -i21;
                                    LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                    if (i110 > 0 || iB5 < 0) {
                                        int i64 = arrayDeque.h;
                                        int i65 = 0;
                                        while (true) {
                                            if (i65 >= i64) {
                                                i22 = i21;
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                break;
                                            }
                                            lazyListMeasuredItem = lazyListMeasuredItem5;
                                            int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                            if (i21 == 0 || i66 > i21) {
                                                i22 = i21;
                                                break;
                                            }
                                            i22 = i21;
                                            if (i65 == arrayDeque.getH() - 1) {
                                                break;
                                            }
                                            i21 = i22 - i66;
                                            i65++;
                                            lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                        }
                                        lazyListMeasuredItem2 = lazyListMeasuredItem;
                                    } else {
                                        i22 = i21;
                                        lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                    }
                                    int iMax4 = Math.max(0, i20);
                                    int i67 = i20 - 1;
                                    List arrayList4 = null;
                                    if (iMax4 <= i67) {
                                        while (true) {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(r1.b(i67));
                                            if (i67 == iMax4) {
                                                break;
                                            }
                                            i67--;
                                        }
                                    }
                                    int size = listA.size() - 1;
                                    if (size >= 0) {
                                        while (true) {
                                            int i68 = size - 1;
                                            int iIntValue = ((Number) listA.get(size)).intValue();
                                            if (iIntValue < iMax4) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(iIntValue));
                                            }
                                            if (i68 < 0) {
                                                break;
                                            }
                                            size = i68;
                                        }
                                    }
                                    if (arrayList4 == null) {
                                        arrayList4 = emptyList;
                                    }
                                    int iMax5 = i62;
                                    int i69 = 0;
                                    for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                        iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                        i69++;
                                    }
                                    int i70 = iB - 1;
                                    int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                    int i71 = iMax5;
                                    int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                    if (i72 <= iMin2) {
                                        ArrayList arrayList5 = null;
                                        while (true) {
                                            if (arrayList5 == null) {
                                                arrayList5 = new ArrayList();
                                            }
                                            z9 = z17;
                                            arrayList = arrayList5;
                                            z10 = z15;
                                            arrayList.add(r1.b(i72));
                                            if (i72 == iMin2) {
                                                break;
                                            }
                                            i72++;
                                            z15 = z10;
                                            arrayList5 = arrayList;
                                            z17 = z9;
                                        }
                                    } else {
                                        z9 = z17;
                                        z10 = z15;
                                        arrayList = null;
                                    }
                                    if (!z111 || lazyListMeasureResult2 == null) {
                                        f2 = f2;
                                        arrayList2 = arrayList;
                                    } else {
                                        List list = lazyListMeasureResult2.g;
                                        if (list.isEmpty()) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            int size3 = list.size() - 1;
                                            ArrayList arrayList6 = arrayList;
                                            while (true) {
                                                if (-1 >= size3) {
                                                    lazyListItemInfo = null;
                                                    break;
                                                }
                                                if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                    lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                    break;
                                                }
                                                size3--;
                                            }
                                            LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                            if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                int i73 = a;
                                                arrayList2 = arrayList6;
                                                while (true) {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    if (arrayList2 != null) {
                                                        int size4 = arrayList2.size();
                                                        int i74 = 0;
                                                        while (true) {
                                                            if (i74 >= size4) {
                                                                obj12 = null;
                                                                break;
                                                            }
                                                            obj12 = arrayList2.get(i74);
                                                            int i75 = size4;
                                                            if (((LazyListMeasuredItem) obj12).a == i73) {
                                                                break;
                                                            }
                                                            i74++;
                                                            size4 = i75;
                                                        }
                                                        lazyListMeasuredItem4 = (LazyListMeasuredItem) obj12;
                                                    } else {
                                                        lazyListMeasuredItem4 = null;
                                                    }
                                                    if (lazyListMeasuredItem4 == null) {
                                                        if (arrayList2 == null) {
                                                            arrayList2 = new ArrayList();
                                                        }
                                                        arrayList2.add(r1.b(i73));
                                                    }
                                                    if (i73 == iMin) {
                                                        break;
                                                    }
                                                    i73++;
                                                    lazyListItemInfo3 = lazyListItemInfo2;
                                                    f2 = f2;
                                                }
                                            } else {
                                                lazyListItemInfo2 = lazyListItemInfo3;
                                                f2 = f2;
                                                arrayList2 = arrayList6;
                                            }
                                            float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                            if (o > 0.0f) {
                                                int a2 = lazyListItemInfo2.getA() + 1;
                                                int i76 = 0;
                                                while (a2 < iB && i76 < o) {
                                                    if (a2 <= iMin2) {
                                                        int h = arrayDeque.getH();
                                                        int i77 = 0;
                                                        while (true) {
                                                            if (i77 >= h) {
                                                                f = o;
                                                                obj11 = null;
                                                                break;
                                                            }
                                                            obj11 = arrayDeque.get(i77);
                                                            f = o;
                                                            if (((LazyListMeasuredItem) obj11).a == a2) {
                                                                break;
                                                            }
                                                            i77++;
                                                            o = f;
                                                        }
                                                        lazyListMeasuredItem3 = (LazyListMeasuredItem) obj11;
                                                    } else {
                                                        f = o;
                                                        if (arrayList2 != null) {
                                                            int size5 = arrayList2.size();
                                                            int i78 = 0;
                                                            while (true) {
                                                                if (i78 >= size5) {
                                                                    obj10 = null;
                                                                    break;
                                                                }
                                                                obj10 = arrayList2.get(i78);
                                                                int i79 = size5;
                                                                if (((LazyListMeasuredItem) obj10).a == a2) {
                                                                    break;
                                                                }
                                                                i78++;
                                                                size5 = i79;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj10;
                                                        } else {
                                                            lazyListMeasuredItem3 = null;
                                                        }
                                                    }
                                                    if (lazyListMeasuredItem3 != null) {
                                                        a2++;
                                                        i23 = lazyListMeasuredItem3.q;
                                                    } else {
                                                        if (arrayList2 == null) {
                                                            arrayList2 = new ArrayList();
                                                        }
                                                        arrayList2.add(r1.b(a2));
                                                        a2++;
                                                        i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                    }
                                                    i76 += i23;
                                                    o = f;
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                        iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                    }
                                    int size6 = listA.size();
                                    for (int i80 = 0; i80 < size6; i80++) {
                                        int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                        if (iIntValue2 > iMin2) {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(r1.b(iIntValue2));
                                        }
                                    }
                                    if (arrayList2 == null) {
                                        arrayList2 = emptyList;
                                    }
                                    int size7 = arrayList2.size();
                                    int iMax6 = i71;
                                    for (int i81 = 0; i81 < size7; i81++) {
                                        iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                    }
                                    boolean z112 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                    int iF = ConstraintsKt.f(jH, z9 ? iMax6 : i111);
                                    if (z9) {
                                        iMax6 = i111;
                                    }
                                    int iE = ConstraintsKt.e(jH, iMax6);
                                    List list2 = arrayList4;
                                    int i82 = z9 ? iE : iF;
                                    boolean z20 = i111 < Math.min(i82, i31);
                                    if (z20 && i63 != 0) {
                                        j.m("non-zero itemsScrollOffset");
                                        return null;
                                    }
                                    LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                    final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                    if (!z20) {
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        function7 = function8;
                                        lazyListState10 = lazyListState10;
                                        lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                        int size8 = list2.size();
                                        int i83 = i63;
                                        for (int i84 = 0; i84 < size8; i84++) {
                                            LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                            i83 -= lazyListMeasuredItem7.q;
                                            lazyListMeasuredItem7.e(i83, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem7);
                                        }
                                        int h2 = arrayDeque.getH();
                                        int i85 = i63;
                                        for (int i86 = 0; i86 < h2; i86++) {
                                            LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                            lazyListMeasuredItem8.e(i85, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem8);
                                            i85 += lazyListMeasuredItem8.q;
                                        }
                                        int size9 = arrayList2.size();
                                        for (int i87 = 0; i87 < size9; i87++) {
                                            LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                            lazyListMeasuredItem9.e(i85, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem9);
                                            i85 += lazyListMeasuredItem9.q;
                                        }
                                    } else {
                                        if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                            j.x("no extra items");
                                            return lazyListMeasuredItem6;
                                        }
                                        int h3 = arrayDeque.getH();
                                        int[] iArr = new int[h3];
                                        for (int i88 = 0; i88 < h3; i88++) {
                                            iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z13 ? i88 : (h3 - i88) - 1)).p;
                                        }
                                        int[] iArr2 = new int[h3];
                                        for (int i89 = 0; i89 < h3; i89++) {
                                            iArr2[i89] = 0;
                                        }
                                        if (z9) {
                                            if (vertical19 == null) {
                                                j.x("null verticalArrangement when isVertical == true");
                                                return lazyListMeasuredItem6;
                                            }
                                            vertical19.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function7 = function8;
                                        } else {
                                            if (horizontal110 == null) {
                                                j.x("null horizontalArrangement when isVertical == false");
                                                return lazyListMeasuredItem6;
                                            }
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function7 = function8;
                                            horizontal110.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                        }
                                        IntProgression intProgressionY = ArraysKt.y(iArr2);
                                        if (z13) {
                                            intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                        }
                                        int i90 = intProgressionY.f;
                                        int i91 = intProgressionY.g;
                                        int i92 = intProgressionY.h;
                                        if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                            while (true) {
                                                int i93 = iArr2[i90];
                                                LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z13 ? i90 : (h3 - i90) - 1);
                                                if (z13) {
                                                    i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                }
                                                lazyListMeasuredItem10.e(i93, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem10);
                                                if (i90 == i91) {
                                                    break;
                                                }
                                                i90 += i92;
                                                i82 = i82;
                                                i92 = i92;
                                            }
                                        }
                                    }
                                    float f5 = f2;
                                    int i94 = (int) f5;
                                    int i95 = i111;
                                    int i96 = i54;
                                    final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                    boolean z21 = z9;
                                    lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z111, z10, contextScope7);
                                    boolean z22 = i96 < iB || i95 > i31;
                                    MeasureResult measureResult = (MeasureResult) function7.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj13) {
                                            LazyListMeasuredItem lazyListMeasuredItem12;
                                            boolean z23;
                                            Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj13;
                                            ArrayList arrayList8 = arrayList7;
                                            int size10 = arrayList8.size();
                                            int i97 = 0;
                                            while (true) {
                                                lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                z23 = z111;
                                                if (i97 >= size10) {
                                                    break;
                                                }
                                                LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                    lazyListMeasuredItem13.d(placementScope, z23);
                                                }
                                                i97++;
                                            }
                                            if (lazyListMeasuredItem12 != null) {
                                                lazyListMeasuredItem12.d(placementScope, z23);
                                            }
                                            mutableState.getF();
                                            return Unit.a;
                                        }
                                    });
                                    if (z112) {
                                        arrayList3 = arrayList7;
                                    } else {
                                        ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                        int size10 = arrayList7.size();
                                        for (int i97 = 0; i97 < size10; i97++) {
                                            Object obj13 = arrayList7.get(i97);
                                            LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj13;
                                            if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                arrayList8.add(obj13);
                                            }
                                        }
                                        arrayList3 = arrayList8;
                                    }
                                    lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z19, arrayList3, i45, i47, iB, z21 ? orientation8 : orientation7, i28, iB5);
                                }
                                LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                lazyListState10.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                return lazyListMeasureResult3;
                            } catch (Throwable th) {
                                Snapshot.p(snapshotJ);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            snapshotA.c();
                            throw th2;
                        }
                    }
                };
                vertical6 = vertical18;
                horizontal7 = horizontal5;
                lazyListState2 = lazyListState;
                kProperty1 = kProperty0;
                composerImpl.C(objF4);
                z4 = false;
            } else {
                composerImpl = composerImplO;
                final Alignment.Vertical vertical19 = vertical4;
                objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj8, Object obj9) {
                        float d;
                        long jA;
                        int i19;
                        int i110;
                        int i111;
                        int i112;
                        int i20;
                        int i21;
                        int i22;
                        LazyListMeasuredItem lazyListMeasuredItem;
                        LazyListMeasuredItem lazyListMeasuredItem2;
                        boolean z9;
                        boolean z10;
                        ArrayList arrayList;
                        List arrayList2;
                        LazyLayoutMeasureScope lazyLayoutMeasureScope;
                        Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function7;
                        ArrayList arrayList3;
                        LazyListMeasureResult lazyListMeasureResult;
                        LazyListItemInfo lazyListItemInfo;
                        LazyListItemInfo lazyListItemInfo2;
                        float f;
                        LazyListMeasuredItem lazyListMeasuredItem3;
                        Object obj10;
                        int i23;
                        Object obj11;
                        int a;
                        int iMin;
                        LazyListMeasuredItem lazyListMeasuredItem4;
                        Object obj12;
                        int i24;
                        final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj8;
                        final long j = ((Constraints) obj9).a;
                        LazyListState lazyListState9 = lazyListState;
                        boolean z11 = lazyListState9.a || lazyLayoutMeasureScope2.D0();
                        Orientation orientation7 = Orientation.g;
                        Orientation orientation8 = Orientation.f;
                        boolean z12 = z2;
                        CheckScrollableContainerConstraintsKt.a(j, z12 ? orientation8 : orientation7);
                        PaddingValues paddingValues2 = paddingValues;
                        int iB1 = z12 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                        int iB2 = z12 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                        int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                        int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                        final int i25 = iB3 + iB4;
                        final int i26 = iB1 + iB2;
                        int i27 = z12 ? i25 : i26;
                        boolean z13 = z;
                        if (z12 && !z13) {
                            iB2 = iB3;
                        } else if (z12 && z13) {
                            iB2 = iB4;
                        } else if (!z12 && !z13) {
                            iB2 = iB1;
                        }
                        int i28 = i27 - iB2;
                        long jH = ConstraintsKt.h(-i26, -i25, j);
                        lazyListState9.h = lazyLayoutMeasureScope2;
                        LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                        LazyItemScopeImpl c = lazyListItemProvider.getC();
                        int i29 = Constraints.i(jH);
                        int iH = Constraints.h(jH);
                        c.a.m(i29);
                        c.b.m(iH);
                        Arrangement.Horizontal horizontal110 = horizontal6;
                        Arrangement.Vertical vertical110 = vertical5;
                        if (z12) {
                            if (vertical110 == null) {
                                j.x("null verticalArrangement when isVertical == true");
                                return null;
                            }
                            d = vertical110.getD();
                        } else {
                            if (horizontal110 == null) {
                                j.x("null horizontalAlignment when isVertical == false");
                                return null;
                            }
                            d = horizontal110.getD();
                        }
                        int iB5 = lazyLayoutMeasureScope2.b1(d);
                        int iB = lazyListItemProvider.b();
                        int iH2 = z12 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                        if (!z13 || iH2 > 0) {
                            jA = IntOffsetKt.a(iB1, iB3);
                        } else {
                            if (!z12) {
                                iB1 += iH2;
                            }
                            if (z12) {
                                iB3 += iH2;
                            }
                            jA = IntOffsetKt.a(iB1, iB3);
                        }
                        int i30 = iB2;
                        int i31 = iH2;
                        ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical19, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                            public final /* synthetic */ boolean d;
                            public final /* synthetic */ LazyLayoutMeasureScope e;
                            public final /* synthetic */ int f;
                            public final /* synthetic */ int g;
                            public final /* synthetic */ Alignment.Horizontal h;
                            public final /* synthetic */ Alignment.Vertical i;
                            public final /* synthetic */ boolean j;
                            public final /* synthetic */ int k;
                            public final /* synthetic */ int l;
                            public final /* synthetic */ long m;
                            public final /* synthetic */ LazyListState n;

                            {
                                this.d = z;
                                this.e = lazyLayoutMeasureScope2;
                                this.f = iB;
                                this.g = iB5;
                                this.h = horizontal;
                                this.i = vertical;
                                this.j = z;
                                this.k = i30;
                                this.l = i28;
                                this.m = jA;
                                this.n = lazyListState;
                            }

                            @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                            public final LazyListMeasuredItem a(int i32, Object obj13, Object obj14, List list) {
                                return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj13, obj14, this.n.q);
                            }
                        };
                        lazyListState9.s = r1.c;
                        Snapshot snapshotA = Snapshot.Companion.a();
                        try {
                            Snapshot snapshotJ = snapshotA.j();
                            try {
                                int iH3 = lazyListState9.h();
                                LazyListScrollPosition lazyListScrollPosition = lazyListState9.c;
                                int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                if (iH3 != iA) {
                                    lazyListScrollPosition.a.m(iA);
                                    lazyListScrollPosition.e.c(iH3);
                                }
                                int i32 = lazyListState9.i();
                                Snapshot.p(snapshotJ);
                                snapshotA.c();
                                List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState9.t, lazyListState9.r);
                                float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z11) ? lazyListState9.g : ((Number) lazyListState9.z.g.getF()).floatValue();
                                lazyListItemProvider.h();
                                LazyListItemAnimator lazyListItemAnimator = lazyListState9.q;
                                boolean zD0 = lazyLayoutMeasureScope2.D0();
                                LazyListMeasureResult lazyListMeasureResult2 = lazyListState9.b;
                                ContextScope contextScope7 = lazyListState9.y;
                                if (contextScope7 == null) {
                                    j.x("coroutineScope should be not null");
                                    return null;
                                }
                                final MutableState mutableState = lazyListState9.w;
                                LazyListState lazyListState10 = lazyListState9;
                                Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function8 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj13, Object obj14, Object obj15) {
                                        int iIntValue = ((Number) obj13).intValue();
                                        int iIntValue2 = ((Number) obj14).intValue();
                                        int i33 = iIntValue + i26;
                                        long j2 = j;
                                        int iF = ConstraintsKt.f(j2, i33);
                                        int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                        Map map = EmptyMap.f;
                                        return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj15);
                                    }
                                };
                                if (i30 < 0) {
                                    j.x("invalid beforeContentPadding");
                                    return null;
                                }
                                if (i28 < 0) {
                                    j.x("invalid afterContentPadding");
                                    return null;
                                }
                                boolean z14 = z2;
                                EmptyList emptyList = EmptyList.f;
                                if (iB <= 0) {
                                    int iK = Constraints.k(jH);
                                    int iJ = Constraints.j(jH);
                                    lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z14, zD0, z11, contextScope7);
                                    lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function8.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z14 ? orientation8 : orientation7, i28, iB5);
                                    lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                    lazyListState10 = lazyListState10;
                                } else {
                                    int i33 = i32;
                                    boolean z15 = z11;
                                    boolean z16 = z14;
                                    int i34 = i30;
                                    if (iA >= iB) {
                                        iA = iB - 1;
                                        i33 = 0;
                                    }
                                    int iB6 = MathKt.b(fFloatValue);
                                    int i35 = i33 - iB6;
                                    if (iA == 0 && i35 < 0) {
                                        iB6 += i35;
                                        i35 = 0;
                                    }
                                    ArrayDeque arrayDeque = new ArrayDeque();
                                    int i36 = iA;
                                    int i37 = -i34;
                                    int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                    int i39 = i35 + i38;
                                    int i40 = i36;
                                    int iMax = 0;
                                    while (i39 < 0 && i40 > 0) {
                                        int i41 = iB6;
                                        int i42 = i40 - 1;
                                        int i43 = i37;
                                        LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                        arrayDeque.add(0, lazyListMeasuredItemB);
                                        iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                        i39 += lazyListMeasuredItemB.q;
                                        i40 = i42;
                                        iB6 = i41;
                                        z16 = z16;
                                        i37 = i43;
                                    }
                                    int i44 = iB6;
                                    int i45 = i37;
                                    boolean z17 = z16;
                                    if (i39 < i38) {
                                        i19 = i44 + i39;
                                        i39 = i38;
                                    } else {
                                        i19 = i44;
                                    }
                                    int i46 = i39 - i38;
                                    int i47 = i31 + i28;
                                    int i48 = i47 < 0 ? 0 : i47;
                                    int i49 = iMax;
                                    int i50 = i46;
                                    int i51 = -i46;
                                    int i52 = i40;
                                    int i53 = 0;
                                    boolean z18 = false;
                                    while (i53 < arrayDeque.h) {
                                        if (i51 >= i48) {
                                            arrayDeque.c(i53);
                                            z18 = true;
                                        } else {
                                            i52++;
                                            i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                            i53++;
                                        }
                                    }
                                    int iMax2 = i49;
                                    int i54 = i52;
                                    boolean z19 = z18;
                                    while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                        int i55 = i48;
                                        LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                        boolean z110 = zD0;
                                        int i56 = lazyListMeasuredItemB2.q;
                                        i51 += i56;
                                        if (i51 <= i38) {
                                            i24 = i38;
                                            if (i54 != iB - 1) {
                                                i50 -= i56;
                                                i40 = i54 + 1;
                                                z19 = true;
                                            }
                                            i54++;
                                            i48 = i55;
                                            zD0 = z110;
                                            i38 = i24;
                                        } else {
                                            i24 = i38;
                                        }
                                        int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                        arrayDeque.addLast(lazyListMeasuredItemB2);
                                        iMax2 = iMax3;
                                        i54++;
                                        i48 = i55;
                                        zD0 = z110;
                                        i38 = i24;
                                    }
                                    final boolean z111 = zD0;
                                    if (i51 < i31) {
                                        int i57 = i31 - i51;
                                        int i58 = i51 + i57;
                                        int i59 = i50 - i57;
                                        while (i59 < i34 && i40 > 0) {
                                            int i60 = i40 - 1;
                                            int i61 = i57;
                                            LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                            arrayDeque.add(0, lazyListMeasuredItemB3);
                                            iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                            i59 += lazyListMeasuredItemB3.q;
                                            i40 = i60;
                                            i57 = i61;
                                            i34 = i34;
                                        }
                                        i110 = i34;
                                        i112 = i19 + i57;
                                        if (i59 < 0) {
                                            i112 += i59;
                                            i111 = i58 + i59;
                                            i20 = i40;
                                            i21 = 0;
                                        } else {
                                            i21 = i59;
                                            i111 = i58;
                                            i20 = i40;
                                        }
                                    } else {
                                        i110 = i34;
                                        i111 = i51;
                                        i112 = i19;
                                        i20 = i40;
                                        i21 = i50;
                                    }
                                    int i62 = iMax2;
                                    float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i112) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i112)) ? fFloatValue : i112;
                                    float f3 = fFloatValue - f2;
                                    float f4 = (!z111 || i112 <= i19 || f3 > 0.0f) ? 0.0f : (i112 - i19) + f3;
                                    if (i21 < 0) {
                                        j.x("negative currentFirstItemScrollOffset");
                                        return null;
                                    }
                                    int i63 = -i21;
                                    LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                    if (i110 > 0 || iB5 < 0) {
                                        int i64 = arrayDeque.h;
                                        int i65 = 0;
                                        while (true) {
                                            if (i65 >= i64) {
                                                i22 = i21;
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                break;
                                            }
                                            lazyListMeasuredItem = lazyListMeasuredItem5;
                                            int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                            if (i21 == 0 || i66 > i21) {
                                                i22 = i21;
                                                break;
                                            }
                                            i22 = i21;
                                            if (i65 == arrayDeque.getH() - 1) {
                                                break;
                                            }
                                            i21 = i22 - i66;
                                            i65++;
                                            lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                        }
                                        lazyListMeasuredItem2 = lazyListMeasuredItem;
                                    } else {
                                        i22 = i21;
                                        lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                    }
                                    int iMax4 = Math.max(0, i20);
                                    int i67 = i20 - 1;
                                    List arrayList4 = null;
                                    if (iMax4 <= i67) {
                                        while (true) {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(r1.b(i67));
                                            if (i67 == iMax4) {
                                                break;
                                            }
                                            i67--;
                                        }
                                    }
                                    int size = listA.size() - 1;
                                    if (size >= 0) {
                                        while (true) {
                                            int i68 = size - 1;
                                            int iIntValue = ((Number) listA.get(size)).intValue();
                                            if (iIntValue < iMax4) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(iIntValue));
                                            }
                                            if (i68 < 0) {
                                                break;
                                            }
                                            size = i68;
                                        }
                                    }
                                    if (arrayList4 == null) {
                                        arrayList4 = emptyList;
                                    }
                                    int iMax5 = i62;
                                    int i69 = 0;
                                    for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                        iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                        i69++;
                                    }
                                    int i70 = iB - 1;
                                    int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                    int i71 = iMax5;
                                    int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                    if (i72 <= iMin2) {
                                        ArrayList arrayList5 = null;
                                        while (true) {
                                            if (arrayList5 == null) {
                                                arrayList5 = new ArrayList();
                                            }
                                            z9 = z17;
                                            arrayList = arrayList5;
                                            z10 = z15;
                                            arrayList.add(r1.b(i72));
                                            if (i72 == iMin2) {
                                                break;
                                            }
                                            i72++;
                                            z15 = z10;
                                            arrayList5 = arrayList;
                                            z17 = z9;
                                        }
                                    } else {
                                        z9 = z17;
                                        z10 = z15;
                                        arrayList = null;
                                    }
                                    if (!z111 || lazyListMeasureResult2 == null) {
                                        f2 = f2;
                                        arrayList2 = arrayList;
                                    } else {
                                        List list = lazyListMeasureResult2.g;
                                        if (list.isEmpty()) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            int size3 = list.size() - 1;
                                            ArrayList arrayList6 = arrayList;
                                            while (true) {
                                                if (-1 >= size3) {
                                                    lazyListItemInfo = null;
                                                    break;
                                                }
                                                if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                    lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                    break;
                                                }
                                                size3--;
                                            }
                                            LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                            if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                int i73 = a;
                                                arrayList2 = arrayList6;
                                                while (true) {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    if (arrayList2 != null) {
                                                        int size4 = arrayList2.size();
                                                        int i74 = 0;
                                                        while (true) {
                                                            if (i74 >= size4) {
                                                                obj12 = null;
                                                                break;
                                                            }
                                                            obj12 = arrayList2.get(i74);
                                                            int i75 = size4;
                                                            if (((LazyListMeasuredItem) obj12).a == i73) {
                                                                break;
                                                            }
                                                            i74++;
                                                            size4 = i75;
                                                        }
                                                        lazyListMeasuredItem4 = (LazyListMeasuredItem) obj12;
                                                    } else {
                                                        lazyListMeasuredItem4 = null;
                                                    }
                                                    if (lazyListMeasuredItem4 == null) {
                                                        if (arrayList2 == null) {
                                                            arrayList2 = new ArrayList();
                                                        }
                                                        arrayList2.add(r1.b(i73));
                                                    }
                                                    if (i73 == iMin) {
                                                        break;
                                                    }
                                                    i73++;
                                                    lazyListItemInfo3 = lazyListItemInfo2;
                                                    f2 = f2;
                                                }
                                            } else {
                                                lazyListItemInfo2 = lazyListItemInfo3;
                                                f2 = f2;
                                                arrayList2 = arrayList6;
                                            }
                                            float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                            if (o > 0.0f) {
                                                int a2 = lazyListItemInfo2.getA() + 1;
                                                int i76 = 0;
                                                while (a2 < iB && i76 < o) {
                                                    if (a2 <= iMin2) {
                                                        int h = arrayDeque.getH();
                                                        int i77 = 0;
                                                        while (true) {
                                                            if (i77 >= h) {
                                                                f = o;
                                                                obj11 = null;
                                                                break;
                                                            }
                                                            obj11 = arrayDeque.get(i77);
                                                            f = o;
                                                            if (((LazyListMeasuredItem) obj11).a == a2) {
                                                                break;
                                                            }
                                                            i77++;
                                                            o = f;
                                                        }
                                                        lazyListMeasuredItem3 = (LazyListMeasuredItem) obj11;
                                                    } else {
                                                        f = o;
                                                        if (arrayList2 != null) {
                                                            int size5 = arrayList2.size();
                                                            int i78 = 0;
                                                            while (true) {
                                                                if (i78 >= size5) {
                                                                    obj10 = null;
                                                                    break;
                                                                }
                                                                obj10 = arrayList2.get(i78);
                                                                int i79 = size5;
                                                                if (((LazyListMeasuredItem) obj10).a == a2) {
                                                                    break;
                                                                }
                                                                i78++;
                                                                size5 = i79;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj10;
                                                        } else {
                                                            lazyListMeasuredItem3 = null;
                                                        }
                                                    }
                                                    if (lazyListMeasuredItem3 != null) {
                                                        a2++;
                                                        i23 = lazyListMeasuredItem3.q;
                                                    } else {
                                                        if (arrayList2 == null) {
                                                            arrayList2 = new ArrayList();
                                                        }
                                                        arrayList2.add(r1.b(a2));
                                                        a2++;
                                                        i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                    }
                                                    i76 += i23;
                                                    o = f;
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                        iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                    }
                                    int size6 = listA.size();
                                    for (int i80 = 0; i80 < size6; i80++) {
                                        int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                        if (iIntValue2 > iMin2) {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(r1.b(iIntValue2));
                                        }
                                    }
                                    if (arrayList2 == null) {
                                        arrayList2 = emptyList;
                                    }
                                    int size7 = arrayList2.size();
                                    int iMax6 = i71;
                                    for (int i81 = 0; i81 < size7; i81++) {
                                        iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                    }
                                    boolean z112 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                    int iF = ConstraintsKt.f(jH, z9 ? iMax6 : i111);
                                    if (z9) {
                                        iMax6 = i111;
                                    }
                                    int iE = ConstraintsKt.e(jH, iMax6);
                                    List list2 = arrayList4;
                                    int i82 = z9 ? iE : iF;
                                    boolean z20 = i111 < Math.min(i82, i31);
                                    if (z20 && i63 != 0) {
                                        j.m("non-zero itemsScrollOffset");
                                        return null;
                                    }
                                    LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                    final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                    if (!z20) {
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        function7 = function8;
                                        lazyListState10 = lazyListState10;
                                        lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                        int size8 = list2.size();
                                        int i83 = i63;
                                        for (int i84 = 0; i84 < size8; i84++) {
                                            LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                            i83 -= lazyListMeasuredItem7.q;
                                            lazyListMeasuredItem7.e(i83, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem7);
                                        }
                                        int h2 = arrayDeque.getH();
                                        int i85 = i63;
                                        for (int i86 = 0; i86 < h2; i86++) {
                                            LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                            lazyListMeasuredItem8.e(i85, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem8);
                                            i85 += lazyListMeasuredItem8.q;
                                        }
                                        int size9 = arrayList2.size();
                                        for (int i87 = 0; i87 < size9; i87++) {
                                            LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                            lazyListMeasuredItem9.e(i85, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem9);
                                            i85 += lazyListMeasuredItem9.q;
                                        }
                                    } else {
                                        if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                            j.x("no extra items");
                                            return lazyListMeasuredItem6;
                                        }
                                        int h3 = arrayDeque.getH();
                                        int[] iArr = new int[h3];
                                        for (int i88 = 0; i88 < h3; i88++) {
                                            iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z13 ? i88 : (h3 - i88) - 1)).p;
                                        }
                                        int[] iArr2 = new int[h3];
                                        for (int i89 = 0; i89 < h3; i89++) {
                                            iArr2[i89] = 0;
                                        }
                                        if (z9) {
                                            if (vertical110 == null) {
                                                j.x("null verticalArrangement when isVertical == true");
                                                return lazyListMeasuredItem6;
                                            }
                                            vertical110.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function7 = function8;
                                        } else {
                                            if (horizontal110 == null) {
                                                j.x("null horizontalArrangement when isVertical == false");
                                                return lazyListMeasuredItem6;
                                            }
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function7 = function8;
                                            horizontal110.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                        }
                                        IntProgression intProgressionY = ArraysKt.y(iArr2);
                                        if (z13) {
                                            intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                        }
                                        int i90 = intProgressionY.f;
                                        int i91 = intProgressionY.g;
                                        int i92 = intProgressionY.h;
                                        if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                            while (true) {
                                                int i93 = iArr2[i90];
                                                LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z13 ? i90 : (h3 - i90) - 1);
                                                if (z13) {
                                                    i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                }
                                                lazyListMeasuredItem10.e(i93, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem10);
                                                if (i90 == i91) {
                                                    break;
                                                }
                                                i90 += i92;
                                                i82 = i82;
                                                i92 = i92;
                                            }
                                        }
                                    }
                                    float f5 = f2;
                                    int i94 = (int) f5;
                                    int i95 = i111;
                                    int i96 = i54;
                                    final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                    boolean z21 = z9;
                                    lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z111, z10, contextScope7);
                                    boolean z22 = i96 < iB || i95 > i31;
                                    MeasureResult measureResult = (MeasureResult) function7.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj13) {
                                            LazyListMeasuredItem lazyListMeasuredItem12;
                                            boolean z23;
                                            Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj13;
                                            ArrayList arrayList8 = arrayList7;
                                            int size10 = arrayList8.size();
                                            int i97 = 0;
                                            while (true) {
                                                lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                z23 = z111;
                                                if (i97 >= size10) {
                                                    break;
                                                }
                                                LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                    lazyListMeasuredItem13.d(placementScope, z23);
                                                }
                                                i97++;
                                            }
                                            if (lazyListMeasuredItem12 != null) {
                                                lazyListMeasuredItem12.d(placementScope, z23);
                                            }
                                            mutableState.getF();
                                            return Unit.a;
                                        }
                                    });
                                    if (z112) {
                                        arrayList3 = arrayList7;
                                    } else {
                                        ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                        int size10 = arrayList7.size();
                                        for (int i97 = 0; i97 < size10; i97++) {
                                            Object obj13 = arrayList7.get(i97);
                                            LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj13;
                                            if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                arrayList8.add(obj13);
                                            }
                                        }
                                        arrayList3 = arrayList8;
                                    }
                                    lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z19, arrayList3, i45, i47, iB, z21 ? orientation8 : orientation7, i28, iB5);
                                }
                                LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                lazyListState10.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                return lazyListMeasureResult3;
                            } catch (Throwable th) {
                                Snapshot.p(snapshotJ);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            snapshotA.c();
                            throw th2;
                        }
                    }
                };
                vertical6 = vertical19;
                horizontal7 = horizontal5;
                lazyListState2 = lazyListState;
                kProperty1 = kProperty0;
                composerImpl.C(objF4);
                z4 = false;
            }
            composerImpl.T(z4);
            Function2 function7 = (Function2) objF4;
            composerImpl.T(z4);
            OverscrollEffect overscrollEffectB6 = ScrollableDefaults.b(composerImpl);
            if (z2) {
                orientation = Orientation.f;
            } else {
                orientation = Orientation.g;
            }
            Orientation orientation7 = orientation;
            composerImpl2 = composerImpl;
            Modifier modifierA11 = LazyLayoutSemanticsKt.a(modifier.K(lazyListState2.o).K(lazyListState2.p), kProperty1, lazyLayoutSemanticState6, orientation7, z3, z, composerImpl2);
            KProperty0 kProperty7 = kProperty1;
            Modifier modifierA12 = ClipScrollableContainerKt.a(modifierA11, orientation7);
            composerImpl2.e(-1877443446);
            composerImpl2.e(511388516);
            zI4 = composerImpl2.I(lazyListState2) | composerImpl2.I(0);
            objF5 = composerImpl2.f();
            if (zI4) {
                objF5 = new LazyListBeyondBoundsState(lazyListState2);
                composerImpl2.C(objF5);
            } else {
                objF5 = new LazyListBeyondBoundsState(lazyListState2);
                composerImpl2.C(objF5);
            }
            composerImpl2.T(false);
            composerImpl2.T(false);
            LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo6 = lazyListState2.r;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal6 = CompositionLocalsKt.k;
            z5 = z;
            LazyListState lazyListState9 = lazyListState2;
            Modifier modifierB6 = ScrollableKt.b(LazyLayoutBeyondBoundsModifierLocalKt.a(modifierA12, (LazyListBeyondBoundsState) objF5, lazyLayoutBeyondBoundsInfo6, z, (LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal6), orientation7, z3, composerImpl2).K(overscrollEffectB6.getS()), lazyListState9, orientation7, overscrollEffectB6, z3, ScrollableDefaults.c((LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal6), orientation7, z5), flingBehavior, lazyListState2.f);
            lazyListState3 = lazyListState9;
            composerImpl3 = composerImpl2;
            LazyLayoutKt.a(kProperty7, modifierB6, lazyListState3.x, function7, composerImpl3, 0);
            vertical7 = vertical5;
            vertical8 = vertical6;
        } else {
            if (i14 != 0) {
                horizontal3 = null;
            } else {
                horizontal3 = horizontal;
            }
            if (i4 != 0) {
                vertical3 = null;
            }
            if (i6 != 0) {
                vertical4 = null;
            } else {
                vertical4 = vertical2;
            }
            if (i9 != 0) {
                horizontal4 = null;
            } else {
                horizontal4 = horizontal2;
            }
            composerImplO.e(-343736148);
            mutableStateJ = SnapshotStateKt.j(function1, composerImplO);
            composerImplO.e(1157296644);
            zI = composerImplO.I(lazyListState3);
            objF = composerImplO.f();
            composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI) {
                final LazyItemScopeImpl lazyItemScopeImpl12 = new LazyItemScopeImpl();
                lazyItemScopeImpl12.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                lazyItemScopeImpl12.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                final State stateC12 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                    }
                });
                objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC12.getF();
                        LazyListState lazyListState10 = lazyListState3;
                        return new LazyListItemProviderImpl(lazyListState10, lazyListIntervalContent, lazyItemScopeImpl12, new NearestRangeKeyIndexMap((IntRange) lazyListState10.c.e.getF(), lazyListIntervalContent));
                    }
                }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                composerImplO.C(objF);
            } else {
                final LazyItemScopeImpl lazyItemScopeImpl13 = new LazyItemScopeImpl();
                lazyItemScopeImpl13.a = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                lazyItemScopeImpl13.b = SnapshotIntStateKt.a(Integer.MAX_VALUE);
                final State stateC13 = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListIntervalContent>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return new LazyListIntervalContent((Function1) mutableStateJ.getF());
                    }
                });
                objF = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyListItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) stateC13.getF();
                        LazyListState lazyListState10 = lazyListState3;
                        return new LazyListItemProviderImpl(lazyListState10, lazyListIntervalContent, lazyItemScopeImpl13, new NearestRangeKeyIndexMap((IntRange) lazyListState10.c.e.getF(), lazyListIntervalContent));
                    }
                }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            kProperty0 = (KProperty0) objF;
            composerImplO.T(false);
            composerImplO.e(596174919);
            Boolean boolValueOf7 = Boolean.valueOf(z2);
            composerImplO.e(511388516);
            zI2 = composerImplO.I(boolValueOf7) | composerImplO.I(lazyListState3);
            objF2 = composerImplO.f();
            if (zI2) {
                objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final boolean a() {
                        return lazyListState3.a();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int c() {
                        return lazyListState3.i();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int d() {
                        return lazyListState3.h();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object e(int i19, Continuation continuation) {
                        Object objL = LazyListState.l(lazyListState3, i19, (SuspendLambda) continuation);
                        return objL == CoroutineSingletons.f ? objL : Unit.a;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object f(float f, Continuation continuation) {
                        Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                        return objA == CoroutineSingletons.f ? objA : Unit.a;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final CollectionInfo g() {
                        return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                    }
                };
                composerImplO.C(objF2);
            } else {
                objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final boolean a() {
                        return lazyListState3.a();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int c() {
                        return lazyListState3.i();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int d() {
                        return lazyListState3.h();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object e(int i19, Continuation continuation) {
                        Object objL = LazyListState.l(lazyListState3, i19, (SuspendLambda) continuation);
                        return objL == CoroutineSingletons.f ? objL : Unit.a;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object f(float f, Continuation continuation) {
                        Object objA = ScrollExtensionsKt.a(lazyListState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                        return objA == CoroutineSingletons.f ? objA : Unit.a;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final CollectionInfo g() {
                        return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            LazyLayoutSemanticState lazyLayoutSemanticState7 = (LazyLayoutSemanticState) objF2;
            composerImplO.T(false);
            composerImplO.e(773894976);
            composerImplO.e(-492369756);
            objF3 = composerImplO.f();
            if (objF3 == composer$Companion$Empty$1) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                composerImplO.C(compositionScopedCoroutineScopeCanceller7);
                objF3 = compositionScopedCoroutineScopeCanceller7;
            }
            composerImplO.T(false);
            ContextScope contextScope7 = ((CompositionScopedCoroutineScopeCanceller) objF3).f;
            composerImplO.T(false);
            lazyListState3.y = contextScope7;
            composerImplO.e(183156450);
            Arrangement.Horizontal horizontal110 = horizontal4;
            vertical5 = vertical3;
            Object obj8 = obj;
            horizontal5 = horizontal3;
            objArr = new Object[]{lazyListState3, obj8, Boolean.valueOf(z), Boolean.valueOf(z2), horizontal5, vertical4, horizontal110, vertical5};
            horizontal6 = horizontal110;
            composerImplO.e(-568225417);
            zI3 = false;
            while (i11 < 8) {
                zI3 |= composerImplO.I(objArr[i11]);
            }
            objF4 = composerImplO.f();
            if (zI3) {
                composerImpl = composerImplO;
                final Alignment.Vertical vertical110 = vertical4;
                objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj9, Object obj10) {
                        float d;
                        long jA;
                        int i19;
                        int i110;
                        int i111;
                        int i112;
                        int i20;
                        int i21;
                        int i22;
                        LazyListMeasuredItem lazyListMeasuredItem;
                        LazyListMeasuredItem lazyListMeasuredItem2;
                        boolean z9;
                        boolean z10;
                        ArrayList arrayList;
                        List arrayList2;
                        LazyLayoutMeasureScope lazyLayoutMeasureScope;
                        Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function8;
                        ArrayList arrayList3;
                        LazyListMeasureResult lazyListMeasureResult;
                        LazyListItemInfo lazyListItemInfo;
                        LazyListItemInfo lazyListItemInfo2;
                        float f;
                        LazyListMeasuredItem lazyListMeasuredItem3;
                        Object obj11;
                        int i23;
                        Object obj12;
                        int a;
                        int iMin;
                        LazyListMeasuredItem lazyListMeasuredItem4;
                        Object obj13;
                        int i24;
                        final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj9;
                        final long j = ((Constraints) obj10).a;
                        LazyListState lazyListState10 = lazyListState;
                        boolean z11 = lazyListState10.a || lazyLayoutMeasureScope2.D0();
                        Orientation orientation8 = Orientation.g;
                        Orientation orientation9 = Orientation.f;
                        boolean z12 = z2;
                        CheckScrollableContainerConstraintsKt.a(j, z12 ? orientation9 : orientation8);
                        PaddingValues paddingValues2 = paddingValues;
                        int iB1 = z12 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                        int iB2 = z12 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                        int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                        int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                        final int i25 = iB3 + iB4;
                        final int i26 = iB1 + iB2;
                        int i27 = z12 ? i25 : i26;
                        boolean z13 = z;
                        if (z12 && !z13) {
                            iB2 = iB3;
                        } else if (z12 && z13) {
                            iB2 = iB4;
                        } else if (!z12 && !z13) {
                            iB2 = iB1;
                        }
                        int i28 = i27 - iB2;
                        long jH = ConstraintsKt.h(-i26, -i25, j);
                        lazyListState10.h = lazyLayoutMeasureScope2;
                        LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                        LazyItemScopeImpl c = lazyListItemProvider.getC();
                        int i29 = Constraints.i(jH);
                        int iH = Constraints.h(jH);
                        c.a.m(i29);
                        c.b.m(iH);
                        Arrangement.Horizontal horizontal111 = horizontal6;
                        Arrangement.Vertical vertical111 = vertical5;
                        if (z12) {
                            if (vertical111 == null) {
                                j.x("null verticalArrangement when isVertical == true");
                                return null;
                            }
                            d = vertical111.getD();
                        } else {
                            if (horizontal111 == null) {
                                j.x("null horizontalAlignment when isVertical == false");
                                return null;
                            }
                            d = horizontal111.getD();
                        }
                        int iB5 = lazyLayoutMeasureScope2.b1(d);
                        int iB = lazyListItemProvider.b();
                        int iH2 = z12 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                        if (!z13 || iH2 > 0) {
                            jA = IntOffsetKt.a(iB1, iB3);
                        } else {
                            if (!z12) {
                                iB1 += iH2;
                            }
                            if (z12) {
                                iB3 += iH2;
                            }
                            jA = IntOffsetKt.a(iB1, iB3);
                        }
                        int i30 = iB2;
                        int i31 = iH2;
                        ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical110, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                            public final /* synthetic */ boolean d;
                            public final /* synthetic */ LazyLayoutMeasureScope e;
                            public final /* synthetic */ int f;
                            public final /* synthetic */ int g;
                            public final /* synthetic */ Alignment.Horizontal h;
                            public final /* synthetic */ Alignment.Vertical i;
                            public final /* synthetic */ boolean j;
                            public final /* synthetic */ int k;
                            public final /* synthetic */ int l;
                            public final /* synthetic */ long m;
                            public final /* synthetic */ LazyListState n;

                            {
                                this.d = z;
                                this.e = lazyLayoutMeasureScope2;
                                this.f = iB;
                                this.g = iB5;
                                this.h = horizontal;
                                this.i = vertical;
                                this.j = z;
                                this.k = i30;
                                this.l = i28;
                                this.m = jA;
                                this.n = lazyListState;
                            }

                            @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                            public final LazyListMeasuredItem a(int i32, Object obj14, Object obj15, List list) {
                                return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj14, obj15, this.n.q);
                            }
                        };
                        lazyListState10.s = r1.c;
                        Snapshot snapshotA = Snapshot.Companion.a();
                        try {
                            Snapshot snapshotJ = snapshotA.j();
                            try {
                                int iH3 = lazyListState10.h();
                                LazyListScrollPosition lazyListScrollPosition = lazyListState10.c;
                                int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                if (iH3 != iA) {
                                    lazyListScrollPosition.a.m(iA);
                                    lazyListScrollPosition.e.c(iH3);
                                }
                                int i32 = lazyListState10.i();
                                Snapshot.p(snapshotJ);
                                snapshotA.c();
                                List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState10.t, lazyListState10.r);
                                float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z11) ? lazyListState10.g : ((Number) lazyListState10.z.g.getF()).floatValue();
                                lazyListItemProvider.h();
                                LazyListItemAnimator lazyListItemAnimator = lazyListState10.q;
                                boolean zD0 = lazyLayoutMeasureScope2.D0();
                                LazyListMeasureResult lazyListMeasureResult2 = lazyListState10.b;
                                ContextScope contextScope8 = lazyListState10.y;
                                if (contextScope8 == null) {
                                    j.x("coroutineScope should be not null");
                                    return null;
                                }
                                final MutableState mutableState = lazyListState10.w;
                                LazyListState lazyListState11 = lazyListState10;
                                Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function9 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj14, Object obj15, Object obj16) {
                                        int iIntValue = ((Number) obj14).intValue();
                                        int iIntValue2 = ((Number) obj15).intValue();
                                        int i33 = iIntValue + i26;
                                        long j2 = j;
                                        int iF = ConstraintsKt.f(j2, i33);
                                        int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                        Map map = EmptyMap.f;
                                        return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj16);
                                    }
                                };
                                if (i30 < 0) {
                                    j.x("invalid beforeContentPadding");
                                    return null;
                                }
                                if (i28 < 0) {
                                    j.x("invalid afterContentPadding");
                                    return null;
                                }
                                boolean z14 = z2;
                                EmptyList emptyList = EmptyList.f;
                                if (iB <= 0) {
                                    int iK = Constraints.k(jH);
                                    int iJ = Constraints.j(jH);
                                    lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z14, zD0, z11, contextScope8);
                                    lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function9.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z14 ? orientation9 : orientation8, i28, iB5);
                                    lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                    lazyListState11 = lazyListState11;
                                } else {
                                    int i33 = i32;
                                    boolean z15 = z11;
                                    boolean z16 = z14;
                                    int i34 = i30;
                                    if (iA >= iB) {
                                        iA = iB - 1;
                                        i33 = 0;
                                    }
                                    int iB6 = MathKt.b(fFloatValue);
                                    int i35 = i33 - iB6;
                                    if (iA == 0 && i35 < 0) {
                                        iB6 += i35;
                                        i35 = 0;
                                    }
                                    ArrayDeque arrayDeque = new ArrayDeque();
                                    int i36 = iA;
                                    int i37 = -i34;
                                    int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                    int i39 = i35 + i38;
                                    int i40 = i36;
                                    int iMax = 0;
                                    while (i39 < 0 && i40 > 0) {
                                        int i41 = iB6;
                                        int i42 = i40 - 1;
                                        int i43 = i37;
                                        LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                        arrayDeque.add(0, lazyListMeasuredItemB);
                                        iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                        i39 += lazyListMeasuredItemB.q;
                                        i40 = i42;
                                        iB6 = i41;
                                        z16 = z16;
                                        i37 = i43;
                                    }
                                    int i44 = iB6;
                                    int i45 = i37;
                                    boolean z17 = z16;
                                    if (i39 < i38) {
                                        i19 = i44 + i39;
                                        i39 = i38;
                                    } else {
                                        i19 = i44;
                                    }
                                    int i46 = i39 - i38;
                                    int i47 = i31 + i28;
                                    int i48 = i47 < 0 ? 0 : i47;
                                    int i49 = iMax;
                                    int i50 = i46;
                                    int i51 = -i46;
                                    int i52 = i40;
                                    int i53 = 0;
                                    boolean z18 = false;
                                    while (i53 < arrayDeque.h) {
                                        if (i51 >= i48) {
                                            arrayDeque.c(i53);
                                            z18 = true;
                                        } else {
                                            i52++;
                                            i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                            i53++;
                                        }
                                    }
                                    int iMax2 = i49;
                                    int i54 = i52;
                                    boolean z19 = z18;
                                    while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                        int i55 = i48;
                                        LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                        boolean z110 = zD0;
                                        int i56 = lazyListMeasuredItemB2.q;
                                        i51 += i56;
                                        if (i51 <= i38) {
                                            i24 = i38;
                                            if (i54 != iB - 1) {
                                                i50 -= i56;
                                                i40 = i54 + 1;
                                                z19 = true;
                                            }
                                            i54++;
                                            i48 = i55;
                                            zD0 = z110;
                                            i38 = i24;
                                        } else {
                                            i24 = i38;
                                        }
                                        int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                        arrayDeque.addLast(lazyListMeasuredItemB2);
                                        iMax2 = iMax3;
                                        i54++;
                                        i48 = i55;
                                        zD0 = z110;
                                        i38 = i24;
                                    }
                                    final boolean z111 = zD0;
                                    if (i51 < i31) {
                                        int i57 = i31 - i51;
                                        int i58 = i51 + i57;
                                        int i59 = i50 - i57;
                                        while (i59 < i34 && i40 > 0) {
                                            int i60 = i40 - 1;
                                            int i61 = i57;
                                            LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                            arrayDeque.add(0, lazyListMeasuredItemB3);
                                            iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                            i59 += lazyListMeasuredItemB3.q;
                                            i40 = i60;
                                            i57 = i61;
                                            i34 = i34;
                                        }
                                        i110 = i34;
                                        i112 = i19 + i57;
                                        if (i59 < 0) {
                                            i112 += i59;
                                            i111 = i58 + i59;
                                            i20 = i40;
                                            i21 = 0;
                                        } else {
                                            i21 = i59;
                                            i111 = i58;
                                            i20 = i40;
                                        }
                                    } else {
                                        i110 = i34;
                                        i111 = i51;
                                        i112 = i19;
                                        i20 = i40;
                                        i21 = i50;
                                    }
                                    int i62 = iMax2;
                                    float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i112) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i112)) ? fFloatValue : i112;
                                    float f3 = fFloatValue - f2;
                                    float f4 = (!z111 || i112 <= i19 || f3 > 0.0f) ? 0.0f : (i112 - i19) + f3;
                                    if (i21 < 0) {
                                        j.x("negative currentFirstItemScrollOffset");
                                        return null;
                                    }
                                    int i63 = -i21;
                                    LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                    if (i110 > 0 || iB5 < 0) {
                                        int i64 = arrayDeque.h;
                                        int i65 = 0;
                                        while (true) {
                                            if (i65 >= i64) {
                                                i22 = i21;
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                break;
                                            }
                                            lazyListMeasuredItem = lazyListMeasuredItem5;
                                            int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                            if (i21 == 0 || i66 > i21) {
                                                i22 = i21;
                                                break;
                                            }
                                            i22 = i21;
                                            if (i65 == arrayDeque.getH() - 1) {
                                                break;
                                            }
                                            i21 = i22 - i66;
                                            i65++;
                                            lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                        }
                                        lazyListMeasuredItem2 = lazyListMeasuredItem;
                                    } else {
                                        i22 = i21;
                                        lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                    }
                                    int iMax4 = Math.max(0, i20);
                                    int i67 = i20 - 1;
                                    List arrayList4 = null;
                                    if (iMax4 <= i67) {
                                        while (true) {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(r1.b(i67));
                                            if (i67 == iMax4) {
                                                break;
                                            }
                                            i67--;
                                        }
                                    }
                                    int size = listA.size() - 1;
                                    if (size >= 0) {
                                        while (true) {
                                            int i68 = size - 1;
                                            int iIntValue = ((Number) listA.get(size)).intValue();
                                            if (iIntValue < iMax4) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(iIntValue));
                                            }
                                            if (i68 < 0) {
                                                break;
                                            }
                                            size = i68;
                                        }
                                    }
                                    if (arrayList4 == null) {
                                        arrayList4 = emptyList;
                                    }
                                    int iMax5 = i62;
                                    int i69 = 0;
                                    for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                        iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                        i69++;
                                    }
                                    int i70 = iB - 1;
                                    int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                    int i71 = iMax5;
                                    int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                    if (i72 <= iMin2) {
                                        ArrayList arrayList5 = null;
                                        while (true) {
                                            if (arrayList5 == null) {
                                                arrayList5 = new ArrayList();
                                            }
                                            z9 = z17;
                                            arrayList = arrayList5;
                                            z10 = z15;
                                            arrayList.add(r1.b(i72));
                                            if (i72 == iMin2) {
                                                break;
                                            }
                                            i72++;
                                            z15 = z10;
                                            arrayList5 = arrayList;
                                            z17 = z9;
                                        }
                                    } else {
                                        z9 = z17;
                                        z10 = z15;
                                        arrayList = null;
                                    }
                                    if (!z111 || lazyListMeasureResult2 == null) {
                                        f2 = f2;
                                        arrayList2 = arrayList;
                                    } else {
                                        List list = lazyListMeasureResult2.g;
                                        if (list.isEmpty()) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            int size3 = list.size() - 1;
                                            ArrayList arrayList6 = arrayList;
                                            while (true) {
                                                if (-1 >= size3) {
                                                    lazyListItemInfo = null;
                                                    break;
                                                }
                                                if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                    lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                    break;
                                                }
                                                size3--;
                                            }
                                            LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                            if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                int i73 = a;
                                                arrayList2 = arrayList6;
                                                while (true) {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    if (arrayList2 != null) {
                                                        int size4 = arrayList2.size();
                                                        int i74 = 0;
                                                        while (true) {
                                                            if (i74 >= size4) {
                                                                obj13 = null;
                                                                break;
                                                            }
                                                            obj13 = arrayList2.get(i74);
                                                            int i75 = size4;
                                                            if (((LazyListMeasuredItem) obj13).a == i73) {
                                                                break;
                                                            }
                                                            i74++;
                                                            size4 = i75;
                                                        }
                                                        lazyListMeasuredItem4 = (LazyListMeasuredItem) obj13;
                                                    } else {
                                                        lazyListMeasuredItem4 = null;
                                                    }
                                                    if (lazyListMeasuredItem4 == null) {
                                                        if (arrayList2 == null) {
                                                            arrayList2 = new ArrayList();
                                                        }
                                                        arrayList2.add(r1.b(i73));
                                                    }
                                                    if (i73 == iMin) {
                                                        break;
                                                    }
                                                    i73++;
                                                    lazyListItemInfo3 = lazyListItemInfo2;
                                                    f2 = f2;
                                                }
                                            } else {
                                                lazyListItemInfo2 = lazyListItemInfo3;
                                                f2 = f2;
                                                arrayList2 = arrayList6;
                                            }
                                            float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                            if (o > 0.0f) {
                                                int a2 = lazyListItemInfo2.getA() + 1;
                                                int i76 = 0;
                                                while (a2 < iB && i76 < o) {
                                                    if (a2 <= iMin2) {
                                                        int h = arrayDeque.getH();
                                                        int i77 = 0;
                                                        while (true) {
                                                            if (i77 >= h) {
                                                                f = o;
                                                                obj12 = null;
                                                                break;
                                                            }
                                                            obj12 = arrayDeque.get(i77);
                                                            f = o;
                                                            if (((LazyListMeasuredItem) obj12).a == a2) {
                                                                break;
                                                            }
                                                            i77++;
                                                            o = f;
                                                        }
                                                        lazyListMeasuredItem3 = (LazyListMeasuredItem) obj12;
                                                    } else {
                                                        f = o;
                                                        if (arrayList2 != null) {
                                                            int size5 = arrayList2.size();
                                                            int i78 = 0;
                                                            while (true) {
                                                                if (i78 >= size5) {
                                                                    obj11 = null;
                                                                    break;
                                                                }
                                                                obj11 = arrayList2.get(i78);
                                                                int i79 = size5;
                                                                if (((LazyListMeasuredItem) obj11).a == a2) {
                                                                    break;
                                                                }
                                                                i78++;
                                                                size5 = i79;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj11;
                                                        } else {
                                                            lazyListMeasuredItem3 = null;
                                                        }
                                                    }
                                                    if (lazyListMeasuredItem3 != null) {
                                                        a2++;
                                                        i23 = lazyListMeasuredItem3.q;
                                                    } else {
                                                        if (arrayList2 == null) {
                                                            arrayList2 = new ArrayList();
                                                        }
                                                        arrayList2.add(r1.b(a2));
                                                        a2++;
                                                        i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                    }
                                                    i76 += i23;
                                                    o = f;
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                        iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                    }
                                    int size6 = listA.size();
                                    for (int i80 = 0; i80 < size6; i80++) {
                                        int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                        if (iIntValue2 > iMin2) {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(r1.b(iIntValue2));
                                        }
                                    }
                                    if (arrayList2 == null) {
                                        arrayList2 = emptyList;
                                    }
                                    int size7 = arrayList2.size();
                                    int iMax6 = i71;
                                    for (int i81 = 0; i81 < size7; i81++) {
                                        iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                    }
                                    boolean z112 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                    int iF = ConstraintsKt.f(jH, z9 ? iMax6 : i111);
                                    if (z9) {
                                        iMax6 = i111;
                                    }
                                    int iE = ConstraintsKt.e(jH, iMax6);
                                    List list2 = arrayList4;
                                    int i82 = z9 ? iE : iF;
                                    boolean z20 = i111 < Math.min(i82, i31);
                                    if (z20 && i63 != 0) {
                                        j.m("non-zero itemsScrollOffset");
                                        return null;
                                    }
                                    LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                    final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                    if (!z20) {
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        function8 = function9;
                                        lazyListState11 = lazyListState11;
                                        lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                        int size8 = list2.size();
                                        int i83 = i63;
                                        for (int i84 = 0; i84 < size8; i84++) {
                                            LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                            i83 -= lazyListMeasuredItem7.q;
                                            lazyListMeasuredItem7.e(i83, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem7);
                                        }
                                        int h2 = arrayDeque.getH();
                                        int i85 = i63;
                                        for (int i86 = 0; i86 < h2; i86++) {
                                            LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                            lazyListMeasuredItem8.e(i85, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem8);
                                            i85 += lazyListMeasuredItem8.q;
                                        }
                                        int size9 = arrayList2.size();
                                        for (int i87 = 0; i87 < size9; i87++) {
                                            LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                            lazyListMeasuredItem9.e(i85, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem9);
                                            i85 += lazyListMeasuredItem9.q;
                                        }
                                    } else {
                                        if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                            j.x("no extra items");
                                            return lazyListMeasuredItem6;
                                        }
                                        int h3 = arrayDeque.getH();
                                        int[] iArr = new int[h3];
                                        for (int i88 = 0; i88 < h3; i88++) {
                                            iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z13 ? i88 : (h3 - i88) - 1)).p;
                                        }
                                        int[] iArr2 = new int[h3];
                                        for (int i89 = 0; i89 < h3; i89++) {
                                            iArr2[i89] = 0;
                                        }
                                        if (z9) {
                                            if (vertical111 == null) {
                                                j.x("null verticalArrangement when isVertical == true");
                                                return lazyListMeasuredItem6;
                                            }
                                            vertical111.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function8 = function9;
                                        } else {
                                            if (horizontal111 == null) {
                                                j.x("null horizontalArrangement when isVertical == false");
                                                return lazyListMeasuredItem6;
                                            }
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function8 = function9;
                                            horizontal111.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                        }
                                        IntProgression intProgressionY = ArraysKt.y(iArr2);
                                        if (z13) {
                                            intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                        }
                                        int i90 = intProgressionY.f;
                                        int i91 = intProgressionY.g;
                                        int i92 = intProgressionY.h;
                                        if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                            while (true) {
                                                int i93 = iArr2[i90];
                                                LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z13 ? i90 : (h3 - i90) - 1);
                                                if (z13) {
                                                    i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                }
                                                lazyListMeasuredItem10.e(i93, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem10);
                                                if (i90 == i91) {
                                                    break;
                                                }
                                                i90 += i92;
                                                i82 = i82;
                                                i92 = i92;
                                            }
                                        }
                                    }
                                    float f5 = f2;
                                    int i94 = (int) f5;
                                    int i95 = i111;
                                    int i96 = i54;
                                    final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                    boolean z21 = z9;
                                    lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z111, z10, contextScope8);
                                    boolean z22 = i96 < iB || i95 > i31;
                                    MeasureResult measureResult = (MeasureResult) function8.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj14) {
                                            LazyListMeasuredItem lazyListMeasuredItem12;
                                            boolean z23;
                                            Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj14;
                                            ArrayList arrayList8 = arrayList7;
                                            int size10 = arrayList8.size();
                                            int i97 = 0;
                                            while (true) {
                                                lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                z23 = z111;
                                                if (i97 >= size10) {
                                                    break;
                                                }
                                                LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                    lazyListMeasuredItem13.d(placementScope, z23);
                                                }
                                                i97++;
                                            }
                                            if (lazyListMeasuredItem12 != null) {
                                                lazyListMeasuredItem12.d(placementScope, z23);
                                            }
                                            mutableState.getF();
                                            return Unit.a;
                                        }
                                    });
                                    if (z112) {
                                        arrayList3 = arrayList7;
                                    } else {
                                        ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                        int size10 = arrayList7.size();
                                        for (int i97 = 0; i97 < size10; i97++) {
                                            Object obj14 = arrayList7.get(i97);
                                            LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj14;
                                            if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                arrayList8.add(obj14);
                                            }
                                        }
                                        arrayList3 = arrayList8;
                                    }
                                    lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z19, arrayList3, i45, i47, iB, z21 ? orientation9 : orientation8, i28, iB5);
                                }
                                LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                lazyListState11.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                return lazyListMeasureResult3;
                            } catch (Throwable th) {
                                Snapshot.p(snapshotJ);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            snapshotA.c();
                            throw th2;
                        }
                    }
                };
                vertical6 = vertical110;
                horizontal7 = horizontal5;
                lazyListState2 = lazyListState;
                kProperty1 = kProperty0;
                composerImpl.C(objF4);
                z4 = false;
            } else {
                composerImpl = composerImplO;
                final Alignment.Vertical vertical111 = vertical4;
                objF4 = new Function2<LazyLayoutMeasureScope, Constraints, LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Code duplicated, block: B:272:0x059f  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider] */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj9, Object obj10) {
                        float d;
                        long jA;
                        int i19;
                        int i110;
                        int i111;
                        int i112;
                        int i20;
                        int i21;
                        int i22;
                        LazyListMeasuredItem lazyListMeasuredItem;
                        LazyListMeasuredItem lazyListMeasuredItem2;
                        boolean z9;
                        boolean z10;
                        ArrayList arrayList;
                        List arrayList2;
                        LazyLayoutMeasureScope lazyLayoutMeasureScope;
                        Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function8;
                        ArrayList arrayList3;
                        LazyListMeasureResult lazyListMeasureResult;
                        LazyListItemInfo lazyListItemInfo;
                        LazyListItemInfo lazyListItemInfo2;
                        float f;
                        LazyListMeasuredItem lazyListMeasuredItem3;
                        Object obj11;
                        int i23;
                        Object obj12;
                        int a;
                        int iMin;
                        LazyListMeasuredItem lazyListMeasuredItem4;
                        Object obj13;
                        int i24;
                        final LazyLayoutMeasureScope lazyLayoutMeasureScope2 = (LazyLayoutMeasureScope) obj9;
                        final long j = ((Constraints) obj10).a;
                        LazyListState lazyListState10 = lazyListState;
                        boolean z11 = lazyListState10.a || lazyLayoutMeasureScope2.D0();
                        Orientation orientation8 = Orientation.g;
                        Orientation orientation9 = Orientation.f;
                        boolean z12 = z2;
                        CheckScrollableContainerConstraintsKt.a(j, z12 ? orientation9 : orientation8);
                        PaddingValues paddingValues2 = paddingValues;
                        int iB1 = z12 ? lazyLayoutMeasureScope2.b1(paddingValues2.b(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope2.getF()));
                        int iB2 = z12 ? lazyLayoutMeasureScope2.b1(paddingValues2.c(lazyLayoutMeasureScope2.getF())) : lazyLayoutMeasureScope2.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope2.getF()));
                        int iB3 = lazyLayoutMeasureScope2.b1(paddingValues2.getB());
                        int iB4 = lazyLayoutMeasureScope2.b1(paddingValues2.getD());
                        final int i25 = iB3 + iB4;
                        final int i26 = iB1 + iB2;
                        int i27 = z12 ? i25 : i26;
                        boolean z13 = z;
                        if (z12 && !z13) {
                            iB2 = iB3;
                        } else if (z12 && z13) {
                            iB2 = iB4;
                        } else if (!z12 && !z13) {
                            iB2 = iB1;
                        }
                        int i28 = i27 - iB2;
                        long jH = ConstraintsKt.h(-i26, -i25, j);
                        lazyListState10.h = lazyLayoutMeasureScope2;
                        LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) kProperty0.invoke();
                        LazyItemScopeImpl c = lazyListItemProvider.getC();
                        int i29 = Constraints.i(jH);
                        int iH = Constraints.h(jH);
                        c.a.m(i29);
                        c.b.m(iH);
                        Arrangement.Horizontal horizontal111 = horizontal6;
                        Arrangement.Vertical vertical112 = vertical5;
                        if (z12) {
                            if (vertical112 == null) {
                                j.x("null verticalArrangement when isVertical == true");
                                return null;
                            }
                            d = vertical112.getD();
                        } else {
                            if (horizontal111 == null) {
                                j.x("null horizontalAlignment when isVertical == false");
                                return null;
                            }
                            d = horizontal111.getD();
                        }
                        int iB5 = lazyLayoutMeasureScope2.b1(d);
                        int iB = lazyListItemProvider.b();
                        int iH2 = z12 ? Constraints.h(j) - i25 : Constraints.i(j) - i26;
                        if (!z13 || iH2 > 0) {
                            jA = IntOffsetKt.a(iB1, iB3);
                        } else {
                            if (!z12) {
                                iB1 += iH2;
                            }
                            if (z12) {
                                iB3 += iH2;
                            }
                            jA = IntOffsetKt.a(iB1, iB3);
                        }
                        int i30 = iB2;
                        int i31 = iH2;
                        ?? r1 = new LazyListMeasuredItemProvider(jH, z2, lazyListItemProvider, lazyLayoutMeasureScope2, iB, iB5, horizontal5, vertical111, z, i30, i28, jA, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                            public final /* synthetic */ boolean d;
                            public final /* synthetic */ LazyLayoutMeasureScope e;
                            public final /* synthetic */ int f;
                            public final /* synthetic */ int g;
                            public final /* synthetic */ Alignment.Horizontal h;
                            public final /* synthetic */ Alignment.Vertical i;
                            public final /* synthetic */ boolean j;
                            public final /* synthetic */ int k;
                            public final /* synthetic */ int l;
                            public final /* synthetic */ long m;
                            public final /* synthetic */ LazyListState n;

                            {
                                this.d = z;
                                this.e = lazyLayoutMeasureScope2;
                                this.f = iB;
                                this.g = iB5;
                                this.h = horizontal;
                                this.i = vertical;
                                this.j = z;
                                this.k = i30;
                                this.l = i28;
                                this.m = jA;
                                this.n = lazyListState;
                            }

                            @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                            public final LazyListMeasuredItem a(int i32, Object obj14, Object obj15, List list) {
                                return new LazyListMeasuredItem(i32, list, this.d, this.h, this.i, this.e.getF(), this.j, this.k, this.l, i32 == this.f + (-1) ? 0 : this.g, this.m, obj14, obj15, this.n.q);
                            }
                        };
                        lazyListState10.s = r1.c;
                        Snapshot snapshotA = Snapshot.Companion.a();
                        try {
                            Snapshot snapshotJ = snapshotA.j();
                            try {
                                int iH3 = lazyListState10.h();
                                LazyListScrollPosition lazyListScrollPosition = lazyListState10.c;
                                int iA = LazyLayoutItemProviderKt.a(iH3, lazyListItemProvider, lazyListScrollPosition.d);
                                if (iH3 != iA) {
                                    lazyListScrollPosition.a.m(iA);
                                    lazyListScrollPosition.e.c(iH3);
                                }
                                int i32 = lazyListState10.i();
                                Snapshot.p(snapshotJ);
                                snapshotA.c();
                                List listA = LazyLayoutBeyondBoundsStateKt.a(lazyListItemProvider, lazyListState10.t, lazyListState10.r);
                                float fFloatValue = (lazyLayoutMeasureScope2.D0() || !z11) ? lazyListState10.g : ((Number) lazyListState10.z.g.getF()).floatValue();
                                lazyListItemProvider.h();
                                LazyListItemAnimator lazyListItemAnimator = lazyListState10.q;
                                boolean zD0 = lazyLayoutMeasureScope2.D0();
                                LazyListMeasureResult lazyListMeasureResult2 = lazyListState10.b;
                                ContextScope contextScope8 = lazyListState10.y;
                                if (contextScope8 == null) {
                                    j.x("coroutineScope should be not null");
                                    return null;
                                }
                                final MutableState mutableState = lazyListState10.w;
                                LazyListState lazyListState11 = lazyListState10;
                                Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function9 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj14, Object obj15, Object obj16) {
                                        int iIntValue = ((Number) obj14).intValue();
                                        int iIntValue2 = ((Number) obj15).intValue();
                                        int i33 = iIntValue + i26;
                                        long j2 = j;
                                        int iF = ConstraintsKt.f(j2, i33);
                                        int iE = ConstraintsKt.e(j2, iIntValue2 + i25);
                                        Map map = EmptyMap.f;
                                        return lazyLayoutMeasureScope2.V(iF, iE, map, (Function1) obj16);
                                    }
                                };
                                if (i30 < 0) {
                                    j.x("invalid beforeContentPadding");
                                    return null;
                                }
                                if (i28 < 0) {
                                    j.x("invalid afterContentPadding");
                                    return null;
                                }
                                boolean z14 = z2;
                                EmptyList emptyList = EmptyList.f;
                                if (iB <= 0) {
                                    int iK = Constraints.k(jH);
                                    int iJ = Constraints.j(jH);
                                    lazyListItemAnimator.b(0, iK, iJ, new ArrayList(), r1, z14, zD0, z11, contextScope8);
                                    lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function9.g(Integer.valueOf(iK), Integer.valueOf(iJ), LazyListMeasureKt$measureLazyList$3.g), 0.0f, false, emptyList, -i30, i31 + i28, 0, z14 ? orientation9 : orientation8, i28, iB5);
                                    lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                    lazyListState11 = lazyListState11;
                                } else {
                                    int i33 = i32;
                                    boolean z15 = z11;
                                    boolean z16 = z14;
                                    int i34 = i30;
                                    if (iA >= iB) {
                                        iA = iB - 1;
                                        i33 = 0;
                                    }
                                    int iB6 = MathKt.b(fFloatValue);
                                    int i35 = i33 - iB6;
                                    if (iA == 0 && i35 < 0) {
                                        iB6 += i35;
                                        i35 = 0;
                                    }
                                    ArrayDeque arrayDeque = new ArrayDeque();
                                    int i36 = iA;
                                    int i37 = -i34;
                                    int i38 = i37 + (iB5 < 0 ? iB5 : 0);
                                    int i39 = i35 + i38;
                                    int i40 = i36;
                                    int iMax = 0;
                                    while (i39 < 0 && i40 > 0) {
                                        int i41 = iB6;
                                        int i42 = i40 - 1;
                                        int i43 = i37;
                                        LazyListMeasuredItem lazyListMeasuredItemB = r1.b(i42);
                                        arrayDeque.add(0, lazyListMeasuredItemB);
                                        iMax = Math.max(iMax, lazyListMeasuredItemB.r);
                                        i39 += lazyListMeasuredItemB.q;
                                        i40 = i42;
                                        iB6 = i41;
                                        z16 = z16;
                                        i37 = i43;
                                    }
                                    int i44 = iB6;
                                    int i45 = i37;
                                    boolean z17 = z16;
                                    if (i39 < i38) {
                                        i19 = i44 + i39;
                                        i39 = i38;
                                    } else {
                                        i19 = i44;
                                    }
                                    int i46 = i39 - i38;
                                    int i47 = i31 + i28;
                                    int i48 = i47 < 0 ? 0 : i47;
                                    int i49 = iMax;
                                    int i50 = i46;
                                    int i51 = -i46;
                                    int i52 = i40;
                                    int i53 = 0;
                                    boolean z18 = false;
                                    while (i53 < arrayDeque.h) {
                                        if (i51 >= i48) {
                                            arrayDeque.c(i53);
                                            z18 = true;
                                        } else {
                                            i52++;
                                            i51 += ((LazyListMeasuredItem) arrayDeque.get(i53)).q;
                                            i53++;
                                        }
                                    }
                                    int iMax2 = i49;
                                    int i54 = i52;
                                    boolean z19 = z18;
                                    while (i54 < iB && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                        int i55 = i48;
                                        LazyListMeasuredItem lazyListMeasuredItemB2 = r1.b(i54);
                                        boolean z110 = zD0;
                                        int i56 = lazyListMeasuredItemB2.q;
                                        i51 += i56;
                                        if (i51 <= i38) {
                                            i24 = i38;
                                            if (i54 != iB - 1) {
                                                i50 -= i56;
                                                i40 = i54 + 1;
                                                z19 = true;
                                            }
                                            i54++;
                                            i48 = i55;
                                            zD0 = z110;
                                            i38 = i24;
                                        } else {
                                            i24 = i38;
                                        }
                                        int iMax3 = Math.max(iMax2, lazyListMeasuredItemB2.r);
                                        arrayDeque.addLast(lazyListMeasuredItemB2);
                                        iMax2 = iMax3;
                                        i54++;
                                        i48 = i55;
                                        zD0 = z110;
                                        i38 = i24;
                                    }
                                    final boolean z111 = zD0;
                                    if (i51 < i31) {
                                        int i57 = i31 - i51;
                                        int i58 = i51 + i57;
                                        int i59 = i50 - i57;
                                        while (i59 < i34 && i40 > 0) {
                                            int i60 = i40 - 1;
                                            int i61 = i57;
                                            LazyListMeasuredItem lazyListMeasuredItemB3 = r1.b(i60);
                                            arrayDeque.add(0, lazyListMeasuredItemB3);
                                            iMax2 = Math.max(iMax2, lazyListMeasuredItemB3.r);
                                            i59 += lazyListMeasuredItemB3.q;
                                            i40 = i60;
                                            i57 = i61;
                                            i34 = i34;
                                        }
                                        i110 = i34;
                                        i112 = i19 + i57;
                                        if (i59 < 0) {
                                            i112 += i59;
                                            i111 = i58 + i59;
                                            i20 = i40;
                                            i21 = 0;
                                        } else {
                                            i21 = i59;
                                            i111 = i58;
                                            i20 = i40;
                                        }
                                    } else {
                                        i110 = i34;
                                        i111 = i51;
                                        i112 = i19;
                                        i20 = i40;
                                        i21 = i50;
                                    }
                                    int i62 = iMax2;
                                    float f2 = (Integer.signum(MathKt.b(fFloatValue)) != Integer.signum(i112) || Math.abs(MathKt.b(fFloatValue)) < Math.abs(i112)) ? fFloatValue : i112;
                                    float f3 = fFloatValue - f2;
                                    float f4 = (!z111 || i112 <= i19 || f3 > 0.0f) ? 0.0f : (i112 - i19) + f3;
                                    if (i21 < 0) {
                                        j.x("negative currentFirstItemScrollOffset");
                                        return null;
                                    }
                                    int i63 = -i21;
                                    LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.first();
                                    if (i110 > 0 || iB5 < 0) {
                                        int i64 = arrayDeque.h;
                                        int i65 = 0;
                                        while (true) {
                                            if (i65 >= i64) {
                                                i22 = i21;
                                                lazyListMeasuredItem = lazyListMeasuredItem5;
                                                break;
                                            }
                                            lazyListMeasuredItem = lazyListMeasuredItem5;
                                            int i66 = ((LazyListMeasuredItem) arrayDeque.get(i65)).q;
                                            if (i21 == 0 || i66 > i21) {
                                                i22 = i21;
                                                break;
                                            }
                                            i22 = i21;
                                            if (i65 == arrayDeque.getH() - 1) {
                                                break;
                                            }
                                            i21 = i22 - i66;
                                            i65++;
                                            lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i65);
                                        }
                                        lazyListMeasuredItem2 = lazyListMeasuredItem;
                                    } else {
                                        i22 = i21;
                                        lazyListMeasuredItem2 = lazyListMeasuredItem5;
                                    }
                                    int iMax4 = Math.max(0, i20);
                                    int i67 = i20 - 1;
                                    List arrayList4 = null;
                                    if (iMax4 <= i67) {
                                        while (true) {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(r1.b(i67));
                                            if (i67 == iMax4) {
                                                break;
                                            }
                                            i67--;
                                        }
                                    }
                                    int size = listA.size() - 1;
                                    if (size >= 0) {
                                        while (true) {
                                            int i68 = size - 1;
                                            int iIntValue = ((Number) listA.get(size)).intValue();
                                            if (iIntValue < iMax4) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                arrayList4.add(r1.b(iIntValue));
                                            }
                                            if (i68 < 0) {
                                                break;
                                            }
                                            size = i68;
                                        }
                                    }
                                    if (arrayList4 == null) {
                                        arrayList4 = emptyList;
                                    }
                                    int iMax5 = i62;
                                    int i69 = 0;
                                    for (int size2 = arrayList4.size(); i69 < size2; size2 = size2) {
                                        iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList4.get(i69)).r);
                                        i69++;
                                    }
                                    int i70 = iB - 1;
                                    int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a, i70);
                                    int i71 = iMax5;
                                    int i72 = ((LazyListMeasuredItem) CollectionsKt.E(arrayDeque)).a + 1;
                                    if (i72 <= iMin2) {
                                        ArrayList arrayList5 = null;
                                        while (true) {
                                            if (arrayList5 == null) {
                                                arrayList5 = new ArrayList();
                                            }
                                            z9 = z17;
                                            arrayList = arrayList5;
                                            z10 = z15;
                                            arrayList.add(r1.b(i72));
                                            if (i72 == iMin2) {
                                                break;
                                            }
                                            i72++;
                                            z15 = z10;
                                            arrayList5 = arrayList;
                                            z17 = z9;
                                        }
                                    } else {
                                        z9 = z17;
                                        z10 = z15;
                                        arrayList = null;
                                    }
                                    if (!z111 || lazyListMeasureResult2 == null) {
                                        f2 = f2;
                                        arrayList2 = arrayList;
                                    } else {
                                        List list = lazyListMeasureResult2.g;
                                        if (list.isEmpty()) {
                                            f2 = f2;
                                            arrayList2 = arrayList;
                                        } else {
                                            int size3 = list.size() - 1;
                                            ArrayList arrayList6 = arrayList;
                                            while (true) {
                                                if (-1 >= size3) {
                                                    lazyListItemInfo = null;
                                                    break;
                                                }
                                                if (((LazyListItemInfo) list.get(size3)).getA() > iMin2 && (size3 == 0 || ((LazyListItemInfo) list.get(size3 - 1)).getA() <= iMin2)) {
                                                    lazyListItemInfo = (LazyListItemInfo) list.get(size3);
                                                    break;
                                                }
                                                size3--;
                                            }
                                            LazyListItemInfo lazyListItemInfo3 = (LazyListItemInfo) CollectionsKt.E(list);
                                            if (lazyListItemInfo != null && (a = lazyListItemInfo.getA()) <= (iMin = Math.min(lazyListItemInfo3.getA(), i70))) {
                                                int i73 = a;
                                                arrayList2 = arrayList6;
                                                while (true) {
                                                    lazyListItemInfo2 = lazyListItemInfo3;
                                                    if (arrayList2 != null) {
                                                        int size4 = arrayList2.size();
                                                        int i74 = 0;
                                                        while (true) {
                                                            if (i74 >= size4) {
                                                                obj13 = null;
                                                                break;
                                                            }
                                                            obj13 = arrayList2.get(i74);
                                                            int i75 = size4;
                                                            if (((LazyListMeasuredItem) obj13).a == i73) {
                                                                break;
                                                            }
                                                            i74++;
                                                            size4 = i75;
                                                        }
                                                        lazyListMeasuredItem4 = (LazyListMeasuredItem) obj13;
                                                    } else {
                                                        lazyListMeasuredItem4 = null;
                                                    }
                                                    if (lazyListMeasuredItem4 == null) {
                                                        if (arrayList2 == null) {
                                                            arrayList2 = new ArrayList();
                                                        }
                                                        arrayList2.add(r1.b(i73));
                                                    }
                                                    if (i73 == iMin) {
                                                        break;
                                                    }
                                                    i73++;
                                                    lazyListItemInfo3 = lazyListItemInfo2;
                                                    f2 = f2;
                                                }
                                            } else {
                                                lazyListItemInfo2 = lazyListItemInfo3;
                                                f2 = f2;
                                                arrayList2 = arrayList6;
                                            }
                                            float o = ((lazyListMeasureResult2.i - lazyListItemInfo2.getO()) - lazyListItemInfo2.getP()) - f2;
                                            if (o > 0.0f) {
                                                int a2 = lazyListItemInfo2.getA() + 1;
                                                int i76 = 0;
                                                while (a2 < iB && i76 < o) {
                                                    if (a2 <= iMin2) {
                                                        int h = arrayDeque.getH();
                                                        int i77 = 0;
                                                        while (true) {
                                                            if (i77 >= h) {
                                                                f = o;
                                                                obj12 = null;
                                                                break;
                                                            }
                                                            obj12 = arrayDeque.get(i77);
                                                            f = o;
                                                            if (((LazyListMeasuredItem) obj12).a == a2) {
                                                                break;
                                                            }
                                                            i77++;
                                                            o = f;
                                                        }
                                                        lazyListMeasuredItem3 = (LazyListMeasuredItem) obj12;
                                                    } else {
                                                        f = o;
                                                        if (arrayList2 != null) {
                                                            int size5 = arrayList2.size();
                                                            int i78 = 0;
                                                            while (true) {
                                                                if (i78 >= size5) {
                                                                    obj11 = null;
                                                                    break;
                                                                }
                                                                obj11 = arrayList2.get(i78);
                                                                int i79 = size5;
                                                                if (((LazyListMeasuredItem) obj11).a == a2) {
                                                                    break;
                                                                }
                                                                i78++;
                                                                size5 = i79;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj11;
                                                        } else {
                                                            lazyListMeasuredItem3 = null;
                                                        }
                                                    }
                                                    if (lazyListMeasuredItem3 != null) {
                                                        a2++;
                                                        i23 = lazyListMeasuredItem3.q;
                                                    } else {
                                                        if (arrayList2 == null) {
                                                            arrayList2 = new ArrayList();
                                                        }
                                                        arrayList2.add(r1.b(a2));
                                                        a2++;
                                                        i23 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).q;
                                                    }
                                                    i76 += i23;
                                                    o = f;
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a > iMin2) {
                                        iMin2 = ((LazyListMeasuredItem) CollectionsKt.E(arrayList2)).a;
                                    }
                                    int size6 = listA.size();
                                    for (int i80 = 0; i80 < size6; i80++) {
                                        int iIntValue2 = ((Number) listA.get(i80)).intValue();
                                        if (iIntValue2 > iMin2) {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(r1.b(iIntValue2));
                                        }
                                    }
                                    if (arrayList2 == null) {
                                        arrayList2 = emptyList;
                                    }
                                    int size7 = arrayList2.size();
                                    int iMax6 = i71;
                                    for (int i81 = 0; i81 < size7; i81++) {
                                        iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayList2.get(i81)).r);
                                    }
                                    boolean z112 = Intrinsics.a(lazyListMeasuredItem2, arrayDeque.first()) && arrayList4.isEmpty() && arrayList2.isEmpty();
                                    int iF = ConstraintsKt.f(jH, z9 ? iMax6 : i111);
                                    if (z9) {
                                        iMax6 = i111;
                                    }
                                    int iE = ConstraintsKt.e(jH, iMax6);
                                    List list2 = arrayList4;
                                    int i82 = z9 ? iE : iF;
                                    boolean z20 = i111 < Math.min(i82, i31);
                                    if (z20 && i63 != 0) {
                                        j.m("non-zero itemsScrollOffset");
                                        return null;
                                    }
                                    LazyListMeasuredItem lazyListMeasuredItem6 = null;
                                    final ArrayList arrayList7 = new ArrayList(arrayList2.size() + list2.size() + arrayDeque.getH());
                                    if (!z20) {
                                        lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                        function8 = function9;
                                        lazyListState11 = lazyListState11;
                                        lazyListMeasuredItem2 = lazyListMeasuredItem2;
                                        int size8 = list2.size();
                                        int i83 = i63;
                                        for (int i84 = 0; i84 < size8; i84++) {
                                            LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list2.get(i84);
                                            i83 -= lazyListMeasuredItem7.q;
                                            lazyListMeasuredItem7.e(i83, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem7);
                                        }
                                        int h2 = arrayDeque.getH();
                                        int i85 = i63;
                                        for (int i86 = 0; i86 < h2; i86++) {
                                            LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque.get(i86);
                                            lazyListMeasuredItem8.e(i85, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem8);
                                            i85 += lazyListMeasuredItem8.q;
                                        }
                                        int size9 = arrayList2.size();
                                        for (int i87 = 0; i87 < size9; i87++) {
                                            LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList2.get(i87);
                                            lazyListMeasuredItem9.e(i85, iF, iE);
                                            arrayList7.add(lazyListMeasuredItem9);
                                            i85 += lazyListMeasuredItem9.q;
                                        }
                                    } else {
                                        if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                            j.x("no extra items");
                                            return lazyListMeasuredItem6;
                                        }
                                        int h3 = arrayDeque.getH();
                                        int[] iArr = new int[h3];
                                        for (int i88 = 0; i88 < h3; i88++) {
                                            iArr[i88] = ((LazyListMeasuredItem) arrayDeque.get(!z13 ? i88 : (h3 - i88) - 1)).p;
                                        }
                                        int[] iArr2 = new int[h3];
                                        for (int i89 = 0; i89 < h3; i89++) {
                                            iArr2[i89] = 0;
                                        }
                                        if (z9) {
                                            if (vertical112 == null) {
                                                j.x("null verticalArrangement when isVertical == true");
                                                return lazyListMeasuredItem6;
                                            }
                                            vertical112.b(lazyLayoutMeasureScope2, i82, iArr, iArr2);
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function8 = function9;
                                        } else {
                                            if (horizontal111 == null) {
                                                j.x("null horizontalArrangement when isVertical == false");
                                                return lazyListMeasuredItem6;
                                            }
                                            lazyLayoutMeasureScope = lazyLayoutMeasureScope2;
                                            function8 = function9;
                                            horizontal111.c(lazyLayoutMeasureScope, i82, iArr, LayoutDirection.f, iArr2);
                                        }
                                        IntProgression intProgressionY = ArraysKt.y(iArr2);
                                        if (z13) {
                                            intProgressionY = new IntProgression(intProgressionY.g, intProgressionY.f, -intProgressionY.h);
                                        }
                                        int i90 = intProgressionY.f;
                                        int i91 = intProgressionY.g;
                                        int i92 = intProgressionY.h;
                                        if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                                            while (true) {
                                                int i93 = iArr2[i90];
                                                LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.get(!z13 ? i90 : (h3 - i90) - 1);
                                                if (z13) {
                                                    i93 = (i82 - i93) - lazyListMeasuredItem10.p;
                                                }
                                                lazyListMeasuredItem10.e(i93, iF, iE);
                                                arrayList7.add(lazyListMeasuredItem10);
                                                if (i90 == i91) {
                                                    break;
                                                }
                                                i90 += i92;
                                                i82 = i82;
                                                i92 = i92;
                                            }
                                        }
                                    }
                                    float f5 = f2;
                                    int i94 = (int) f5;
                                    int i95 = i111;
                                    int i96 = i54;
                                    final LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItem6;
                                    boolean z21 = z9;
                                    lazyListItemAnimator.b(i94, iF, iE, arrayList7, r1, z21, z111, z10, contextScope8);
                                    boolean z22 = i96 < iB || i95 > i31;
                                    MeasureResult measureResult = (MeasureResult) function8.g(Integer.valueOf(iF), Integer.valueOf(iE), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj14) {
                                            LazyListMeasuredItem lazyListMeasuredItem12;
                                            boolean z23;
                                            Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj14;
                                            ArrayList arrayList8 = arrayList7;
                                            int size10 = arrayList8.size();
                                            int i97 = 0;
                                            while (true) {
                                                lazyListMeasuredItem12 = lazyListMeasuredItem11;
                                                z23 = z111;
                                                if (i97 >= size10) {
                                                    break;
                                                }
                                                LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayList8.get(i97);
                                                if (lazyListMeasuredItem13 != lazyListMeasuredItem12) {
                                                    lazyListMeasuredItem13.d(placementScope, z23);
                                                }
                                                i97++;
                                            }
                                            if (lazyListMeasuredItem12 != null) {
                                                lazyListMeasuredItem12.d(placementScope, z23);
                                            }
                                            mutableState.getF();
                                            return Unit.a;
                                        }
                                    });
                                    if (z112) {
                                        arrayList3 = arrayList7;
                                    } else {
                                        ArrayList arrayList8 = new ArrayList(arrayList7.size());
                                        int size10 = arrayList7.size();
                                        for (int i97 = 0; i97 < size10; i97++) {
                                            Object obj14 = arrayList7.get(i97);
                                            LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) obj14;
                                            if (lazyListMeasuredItem12.a >= ((LazyListMeasuredItem) arrayDeque.first()).a && lazyListMeasuredItem12.a <= ((LazyListMeasuredItem) arrayDeque.last()).a) {
                                                arrayList8.add(obj14);
                                            }
                                        }
                                        arrayList3 = arrayList8;
                                    }
                                    lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i22, z22, f5, measureResult, f4, z19, arrayList3, i45, i47, iB, z21 ? orientation9 : orientation8, i28, iB5);
                                }
                                LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult;
                                lazyListState11.g(lazyListMeasureResult3, lazyLayoutMeasureScope.D0(), false);
                                return lazyListMeasureResult3;
                            } catch (Throwable th) {
                                Snapshot.p(snapshotJ);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            snapshotA.c();
                            throw th2;
                        }
                    }
                };
                vertical6 = vertical111;
                horizontal7 = horizontal5;
                lazyListState2 = lazyListState;
                kProperty1 = kProperty0;
                composerImpl.C(objF4);
                z4 = false;
            }
            composerImpl.T(z4);
            Function2 function8 = (Function2) objF4;
            composerImpl.T(z4);
            OverscrollEffect overscrollEffectB7 = ScrollableDefaults.b(composerImpl);
            if (z2) {
                orientation = Orientation.f;
            } else {
                orientation = Orientation.g;
            }
            Orientation orientation8 = orientation;
            composerImpl2 = composerImpl;
            Modifier modifierA13 = LazyLayoutSemanticsKt.a(modifier.K(lazyListState2.o).K(lazyListState2.p), kProperty1, lazyLayoutSemanticState7, orientation8, z3, z, composerImpl2);
            KProperty0 kProperty8 = kProperty1;
            Modifier modifierA14 = ClipScrollableContainerKt.a(modifierA13, orientation8);
            composerImpl2.e(-1877443446);
            composerImpl2.e(511388516);
            zI4 = composerImpl2.I(lazyListState2) | composerImpl2.I(0);
            objF5 = composerImpl2.f();
            if (zI4) {
                objF5 = new LazyListBeyondBoundsState(lazyListState2);
                composerImpl2.C(objF5);
            } else {
                objF5 = new LazyListBeyondBoundsState(lazyListState2);
                composerImpl2.C(objF5);
            }
            composerImpl2.T(false);
            composerImpl2.T(false);
            LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo7 = lazyListState2.r;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal7 = CompositionLocalsKt.k;
            z5 = z;
            LazyListState lazyListState10 = lazyListState2;
            Modifier modifierB7 = ScrollableKt.b(LazyLayoutBeyondBoundsModifierLocalKt.a(modifierA14, (LazyListBeyondBoundsState) objF5, lazyLayoutBeyondBoundsInfo7, z, (LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal7), orientation8, z3, composerImpl2).K(overscrollEffectB7.getS()), lazyListState10, orientation8, overscrollEffectB7, z3, ScrollableDefaults.c((LayoutDirection) composerImpl2.w(staticProvidableCompositionLocal7), orientation8, z5), flingBehavior, lazyListState2.f);
            lazyListState3 = lazyListState10;
            composerImpl3 = composerImpl2;
            LazyLayoutKt.a(kProperty8, modifierB7, lazyListState3.x, function8, composerImpl3, 0);
            vertical7 = vertical5;
            vertical8 = vertical6;
        }
        recomposeScopeImplV = composerImpl3.V();
        if (recomposeScopeImplV != null) {
            final Alignment.Horizontal horizontal111 = horizontal7;
            final boolean z9 = z5;
            final Arrangement.Horizontal horizontal112 = horizontal6;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj9, Object obj10) {
                    ((Number) obj10).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    int iA2 = RecomposeScopeImplKt.a(i2);
                    int i19 = i3;
                    LazyListKt.a(modifier, lazyListState3, paddingValues, z9, z2, flingBehavior, z3, horizontal111, vertical7, vertical8, horizontal112, function1, (Composer) obj9, iA, iA2, i19);
                    return Unit.a;
                }
            };
        }
    }
}
