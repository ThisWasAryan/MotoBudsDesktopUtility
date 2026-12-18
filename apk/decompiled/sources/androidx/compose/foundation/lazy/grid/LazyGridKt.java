package androidx.compose.foundation.lazy.grid;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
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
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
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
public final class LazyGridKt {
    public static final void a(final Modifier modifier, final LazyGridState lazyGridState, final LazyGridSlotsProvider lazyGridSlotsProvider, final PaddingValues paddingValues, final boolean z, final boolean z2, final FlingBehavior flingBehavior, final boolean z3, final Arrangement.Vertical vertical, final Arrangement.Horizontal horizontal, final Function1 function1, Composer composer, final int i, final int i2) {
        Object obj;
        Object obj2;
        Object obj3;
        boolean z4;
        KProperty0 kProperty0;
        LazyGridState lazyGridState2;
        boolean z5;
        ComposerImpl composerImpl;
        final LazyGridState lazyGridState3 = lazyGridState;
        ComposerImpl composerImplO = composer.o(-649686062);
        int i3 = (i & 14) == 0 ? (composerImplO.I(modifier) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i3 |= composerImplO.I(lazyGridState3) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= composerImplO.I(lazyGridSlotsProvider) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= composerImplO.I(paddingValues) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= composerImplO.c(z) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i3 |= composerImplO.c(z2) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i3 |= composerImplO.I(flingBehavior) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i3 |= composerImplO.c(z3) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            obj = vertical;
            i3 |= composerImplO.I(obj) ? 67108864 : 33554432;
        } else {
            obj = vertical;
        }
        if ((1879048192 & i) == 0) {
            obj2 = horizontal;
            i3 |= composerImplO.I(obj2) ? 536870912 : 268435456;
        } else {
            obj2 = horizontal;
        }
        int i4 = (i2 & 14) == 0 ? i2 | (composerImplO.k(function1) ? 4 : 2) : i2;
        if ((i3 & 1533916891) == 306783378 && (i4 & 11) == 2 && composerImplO.r()) {
            composerImplO.v();
            z5 = z;
            z4 = z2;
            composerImpl = composerImplO;
        } else {
            composerImplO.n0();
            if ((i & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            OverscrollEffect overscrollEffectB = ScrollableDefaults.b(composerImplO);
            composerImplO.e(-1898306282);
            final MutableState mutableStateJ = SnapshotStateKt.j(function1, composerImplO);
            composerImplO.e(1157296644);
            boolean zI = composerImplO.I(lazyGridState3);
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (zI || objF == composer$Companion$Empty$1) {
                final State stateC = SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyGridIntervalContent>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$intervalContentState$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return new LazyGridIntervalContent((Function1) mutableStateJ.getF());
                    }
                });
                objF = new LazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$1(SnapshotStateKt.c(SnapshotStateKt.i(), new Function0<LazyGridItemProviderImpl>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$itemProviderState$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) stateC.getF();
                        LazyGridState lazyGridState4 = lazyGridState3;
                        return new LazyGridItemProviderImpl(lazyGridState4, lazyGridIntervalContent, new NearestRangeKeyIndexMap((IntRange) lazyGridState4.a.e.getF(), lazyGridIntervalContent));
                    }
                }), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            final KProperty0 kProperty1 = (KProperty0) objF;
            composerImplO.T(false);
            composerImplO.e(-1247008005);
            Boolean boolValueOf = Boolean.valueOf(z);
            composerImplO.e(511388516);
            boolean zI2 = composerImplO.I(boolValueOf) | composerImplO.I(lazyGridState3);
            Object objF2 = composerImplO.f();
            if (zI2 || objF2 == composer$Companion$Empty$1) {
                objF2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1
                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final boolean a() {
                        return lazyGridState3.a();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int c() {
                        return lazyGridState3.a.b.f();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int d() {
                        return lazyGridState3.g();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object e(int i5, Continuation continuation) {
                        Object objJ = LazyGridState.j(lazyGridState3, i5, (SuspendLambda) continuation);
                        return objJ == CoroutineSingletons.f ? objJ : Unit.a;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object f(float f, Continuation continuation) {
                        Object objA = ScrollExtensionsKt.a(lazyGridState3, f, AnimationSpecKt.c(7, null), (SuspendLambda) continuation);
                        return objA == CoroutineSingletons.f ? objA : Unit.a;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final CollectionInfo g() {
                        return new CollectionInfo(-1, -1);
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            LazySemanticsKt$rememberLazyGridSemanticState$1$1 lazySemanticsKt$rememberLazyGridSemanticState$1$1 = (LazySemanticsKt$rememberLazyGridSemanticState$1$1) objF2;
            composerImplO.T(false);
            composerImplO.e(773894976);
            composerImplO.e(-492369756);
            Object objF3 = composerImplO.f();
            if (objF3 == composer$Companion$Empty$1) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.e(composerImplO));
                composerImplO.C(compositionScopedCoroutineScopeCanceller);
                objF3 = compositionScopedCoroutineScopeCanceller;
            }
            composerImplO.T(false);
            final ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) objF3).f;
            composerImplO.T(false);
            composerImplO.e(-2068958445);
            Object[] objArr = {lazyGridState3, lazyGridSlotsProvider, paddingValues, Boolean.valueOf(z), Boolean.valueOf(z2), obj2, obj};
            composerImplO.e(-568225417);
            boolean zI3 = false;
            for (int i5 = 0; i5 < 7; i5++) {
                zI3 |= composerImplO.I(objArr[i5]);
            }
            Object objF4 = composerImplO.f();
            if (zI3 || objF4 == composer$Companion$Empty$1) {
                obj3 = new Function2<LazyLayoutMeasureScope, Constraints, LazyGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Code duplicated, block: B:129:0x02f8  */
                    /* JADX WARN: Code duplicated, block: B:169:0x03a3  */
                    /* JADX WARN: Code duplicated, block: B:177:0x03da  */
                    /* JADX WARN: Code duplicated, block: B:181:0x03f9  */
                    /* JADX WARN: Code duplicated, block: B:182:0x03fc  */
                    /* JADX WARN: Code duplicated, block: B:185:0x0407  */
                    /* JADX WARN: Code duplicated, block: B:192:0x043a  */
                    /* JADX WARN: Code duplicated, block: B:196:0x0451  */
                    /* JADX WARN: Code duplicated, block: B:201:0x045d  */
                    /* JADX WARN: Code duplicated, block: B:203:0x0464  */
                    /* JADX WARN: Code duplicated, block: B:205:0x046e A[ADDED_TO_REGION] */
                    /* JADX WARN: Code duplicated, block: B:211:0x048a  */
                    /* JADX WARN: Code duplicated, block: B:213:0x0490  */
                    /* JADX WARN: Code duplicated, block: B:215:0x0497  */
                    /* JADX WARN: Code duplicated, block: B:217:0x049d  */
                    /* JADX WARN: Code duplicated, block: B:219:0x04a4  */
                    /* JADX WARN: Code duplicated, block: B:221:0x04a8  */
                    /* JADX WARN: Code duplicated, block: B:224:0x04b0  */
                    /* JADX WARN: Code duplicated, block: B:225:0x04b3  */
                    /* JADX WARN: Code duplicated, block: B:233:0x04c7 A[LOOP:6: B:232:0x04c5->B:233:0x04c7, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:236:0x04e3  */
                    /* JADX WARN: Code duplicated, block: B:283:0x05bb  */
                    /* JADX WARN: Code duplicated, block: B:285:0x05ce  */
                    /* JADX WARN: Code duplicated, block: B:289:0x05f7 A[LOOP:27: B:286:0x05d0->B:289:0x05f7, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:290:0x05fd  */
                    /* JADX WARN: Code duplicated, block: B:293:0x0609 A[LOOP:28: B:292:0x0607->B:293:0x0609, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:296:0x062d A[LOOP:29: B:295:0x062b->B:296:0x062d, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:300:0x0676  */
                    /* JADX WARN: Code duplicated, block: B:302:0x068d  */
                    /* JADX WARN: Code duplicated, block: B:304:0x06a1  */
                    /* JADX WARN: Code duplicated, block: B:305:0x06a4  */
                    /* JADX WARN: Code duplicated, block: B:308:0x06a9 A[LOOP:11: B:301:0x068b->B:308:0x06a9, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:312:0x06bf  */
                    /* JADX WARN: Code duplicated, block: B:315:0x06da  */
                    /* JADX WARN: Code duplicated, block: B:316:0x06dd  */
                    /* JADX WARN: Code duplicated, block: B:319:0x06ec  */
                    /* JADX WARN: Code duplicated, block: B:320:0x06ef  */
                    /* JADX WARN: Code duplicated, block: B:322:0x06f3  */
                    /* JADX WARN: Code duplicated, block: B:323:0x06fd  */
                    /* JADX WARN: Code duplicated, block: B:326:0x0720  */
                    /* JADX WARN: Code duplicated, block: B:329:0x0733  */
                    /* JADX WARN: Code duplicated, block: B:331:0x073d  */
                    /* JADX WARN: Code duplicated, block: B:333:0x0743  */
                    /* JADX WARN: Code duplicated, block: B:334:0x074f  */
                    /* JADX WARN: Code duplicated, block: B:338:0x075a A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:339:0x075c A[LOOP:12: B:327:0x0721->B:339:0x075c, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:340:0x0763  */
                    /* JADX WARN: Code duplicated, block: B:343:0x076e  */
                    /* JADX WARN: Code duplicated, block: B:345:0x078c  */
                    /* JADX WARN: Code duplicated, block: B:347:0x079e  */
                    /* JADX WARN: Code duplicated, block: B:348:0x07a1  */
                    /* JADX WARN: Code duplicated, block: B:352:0x07b2  */
                    /* JADX WARN: Code duplicated, block: B:354:0x07be  */
                    /* JADX WARN: Code duplicated, block: B:356:0x07c2  */
                    /* JADX WARN: Code duplicated, block: B:360:0x07db  */
                    /* JADX WARN: Code duplicated, block: B:362:0x07df  */
                    /* JADX WARN: Code duplicated, block: B:366:0x07ec  */
                    /* JADX WARN: Code duplicated, block: B:369:0x0801  */
                    /* JADX WARN: Code duplicated, block: B:371:0x0811  */
                    /* JADX WARN: Code duplicated, block: B:372:0x0814  */
                    /* JADX WARN: Code duplicated, block: B:375:0x081a  */
                    /* JADX WARN: Code duplicated, block: B:377:0x081e  */
                    /* JADX WARN: Code duplicated, block: B:380:0x082a  */
                    /* JADX WARN: Code duplicated, block: B:382:0x082e  */
                    /* JADX WARN: Code duplicated, block: B:393:0x0866  */
                    /* JADX WARN: Code duplicated, block: B:395:0x086d  */
                    /* JADX WARN: Code duplicated, block: B:397:0x0871  */
                    /* JADX WARN: Code duplicated, block: B:399:0x087c  */
                    /* JADX WARN: Code duplicated, block: B:401:0x0889  */
                    /* JADX WARN: Code duplicated, block: B:403:0x088f  */
                    /* JADX WARN: Code duplicated, block: B:405:0x089f  */
                    /* JADX WARN: Code duplicated, block: B:406:0x08b9  */
                    /* JADX WARN: Code duplicated, block: B:410:0x08d6  */
                    /* JADX WARN: Code duplicated, block: B:412:0x08da  */
                    /* JADX WARN: Code duplicated, block: B:414:0x08e5 A[LOOP:15: B:344:0x078a->B:414:0x08e5, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:419:0x0925  */
                    /* JADX WARN: Code duplicated, block: B:422:0x0937  */
                    /* JADX WARN: Code duplicated, block: B:424:0x093f  */
                    /* JADX WARN: Code duplicated, block: B:426:0x0943  */
                    /* JADX WARN: Code duplicated, block: B:430:0x0951  */
                    /* JADX WARN: Code duplicated, block: B:434:0x0975  */
                    /* JADX WARN: Code duplicated, block: B:437:0x0987  */
                    /* JADX WARN: Code duplicated, block: B:439:0x098f  */
                    /* JADX WARN: Code duplicated, block: B:441:0x0993  */
                    /* JADX WARN: Code duplicated, block: B:445:0x09a1  */
                    /* JADX WARN: Code duplicated, block: B:449:0x09c6  */
                    /* JADX WARN: Code duplicated, block: B:452:0x09d6  */
                    /* JADX WARN: Code duplicated, block: B:454:0x09e2  */
                    /* JADX WARN: Code duplicated, block: B:456:0x09e8  */
                    /* JADX WARN: Code duplicated, block: B:458:0x0a07  */
                    /* JADX WARN: Code duplicated, block: B:459:0x0a10  */
                    /* JADX WARN: Code duplicated, block: B:461:0x0a14  */
                    /* JADX WARN: Code duplicated, block: B:463:0x0a1d  */
                    /* JADX WARN: Code duplicated, block: B:466:0x0a31  */
                    /* JADX WARN: Code duplicated, block: B:475:0x0a4e  */
                    /* JADX WARN: Code duplicated, block: B:478:0x0a56  */
                    /* JADX WARN: Code duplicated, block: B:479:0x0a5c  */
                    /* JADX WARN: Code duplicated, block: B:481:0x0a64  */
                    /* JADX WARN: Code duplicated, block: B:487:0x0a8d  */
                    /* JADX WARN: Code duplicated, block: B:489:0x0a99 A[LOOP:21: B:450:0x09c7->B:489:0x0a99, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:490:0x0aa7  */
                    /* JADX WARN: Code duplicated, block: B:493:0x0ab2  */
                    /* JADX WARN: Code duplicated, block: B:496:0x0ac4  */
                    /* JADX WARN: Code duplicated, block: B:500:0x0ade  */
                    /* JADX WARN: Code duplicated, block: B:504:0x0b17  */
                    /* JADX WARN: Code duplicated, block: B:507:0x0b29  */
                    /* JADX WARN: Code duplicated, block: B:512:0x0b44  */
                    /* JADX WARN: Code duplicated, block: B:517:0x0b82  */
                    /* JADX WARN: Code duplicated, block: B:521:0x0b8c  */
                    /* JADX WARN: Code duplicated, block: B:524:0x0bad  */
                    /* JADX WARN: Code duplicated, block: B:527:0x0bb6  */
                    /* JADX WARN: Code duplicated, block: B:529:0x0bc6  */
                    /* JADX WARN: Code duplicated, block: B:531:0x0bd3 A[ADDED_TO_REGION] */
                    /* JADX WARN: Code duplicated, block: B:536:0x0be1  */
                    /* JADX WARN: Code duplicated, block: B:537:0x0be4  */
                    /* JADX WARN: Code duplicated, block: B:573:0x03ef A[EDGE_INSN: B:573:0x03ef->B:179:0x03ef BREAK  A[LOOP:4: B:167:0x039b->B:178:0x03e0], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:586:0x06d0 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:587:0x06b7 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:588:0x06b0 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:589:0x0767 A[EDGE_INSN: B:589:0x0767->B:341:0x0767 BREAK  A[LOOP:12: B:327:0x0721->B:339:0x075c], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:590:0x0767 A[EDGE_INSN: B:590:0x0767->B:341:0x0767 BREAK  A[LOOP:12: B:327:0x0721->B:339:0x075c], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:598:0x08fa A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:599:0x07a5 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:600:0x07e5 A[EDGE_INSN: B:600:0x07e5->B:364:0x07e5 BREAK  A[LOOP:16: B:358:0x07d7->B:363:0x07e2], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:602:0x07e2 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:608:0x08bf A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:616:0x0aab A[EDGE_INSN: B:616:0x0aab->B:491:0x0aab BREAK  A[LOOP:21: B:450:0x09c7->B:489:0x0a99], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:617:0x0aab A[EDGE_INSN: B:617:0x0aab->B:491:0x0aab BREAK  A[LOOP:21: B:450:0x09c7->B:489:0x0a99], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:619:0x0a48 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:629:0x0bd8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:631:0x05ff A[EDGE_INSN: B:631:0x05ff->B:291:0x05ff BREAK  A[LOOP:27: B:286:0x05d0->B:289:0x05f7], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:635:0x0484 A[ADDED_TO_REGION, EDGE_INSN: B:635:0x0484->B:209:0x0484 BREAK  A[LOOP:30: B:202:0x0462->B:208:0x0478], REMOVE, SYNTHETIC] */
                    /* JADX WARN: Type inference failed for: r16v1, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1, androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider] */
                    /* JADX WARN: Type inference failed for: r1v8, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider] */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        float d;
                        long jA;
                        int iF;
                        int iC;
                        int i6;
                        int i7;
                        int i8;
                        int i9;
                        int i10;
                        LazyGridMeasuredLine lazyGridMeasuredLine;
                        int size;
                        int i11;
                        ArrayList arrayList;
                        int i12;
                        int i13;
                        int i14;
                        LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider;
                        float f;
                        List list;
                        int i15;
                        List list2;
                        int size2;
                        List arrayList2;
                        int i16;
                        int i17;
                        int i18;
                        int i19;
                        int i20;
                        int i21;
                        int iF2;
                        int i22;
                        int iH;
                        int i23;
                        int i24;
                        int i25;
                        int i26;
                        int h;
                        int i27;
                        int length;
                        int i28;
                        ArrayList arrayList3;
                        boolean z6;
                        int size3;
                        int i29;
                        int i30;
                        int h2;
                        int i31;
                        int i32;
                        int size4;
                        int i33;
                        int i34;
                        int i35;
                        int i36;
                        int i37;
                        int i38;
                        int i39;
                        int i40;
                        LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator;
                        ArrayList arrayList4;
                        MutableScatterMap mutableScatterMap;
                        ArrayList arrayList5;
                        ArrayList arrayList6;
                        ArrayList arrayList7;
                        MutableScatterSet mutableScatterSet;
                        int size5;
                        List list3;
                        int i41;
                        List list4;
                        final ArrayList arrayList8;
                        int i42;
                        int i43;
                        boolean z7;
                        int size6;
                        int i44;
                        ArrayList arrayList9;
                        int i45;
                        int i46;
                        Orientation orientation;
                        LazyGridMeasureResult lazyGridMeasureResult;
                        int i47;
                        LazyGridMeasuredItem lazyGridMeasuredItem;
                        int i48;
                        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap;
                        int i49;
                        long jA2;
                        Object[] objArr2;
                        long[] jArr;
                        int length2;
                        ArrayList arrayList10;
                        int i50;
                        LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator2;
                        int size7;
                        int i51;
                        ArrayList arrayList11;
                        final LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator3;
                        int size8;
                        int iMax;
                        int i52;
                        int i53;
                        int i54;
                        int size9;
                        int iMax2;
                        int i55;
                        int i56;
                        int i57;
                        MutableScatterSet mutableScatterSet2;
                        Object[] objArr3;
                        long[] jArr2;
                        int length3;
                        MutableScatterSet mutableScatterSet3;
                        ArrayList arrayList12;
                        int size10;
                        int i58;
                        int iMax3;
                        int i59;
                        int i60;
                        LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider2;
                        int size11;
                        int i61;
                        int i62;
                        int i63;
                        int i64;
                        int iC2;
                        int i65;
                        int iC3;
                        int i66;
                        long j;
                        Object[] objArr4;
                        long[] jArr3;
                        Object[] objArr5;
                        int i67;
                        int i68;
                        int i69;
                        int i70;
                        long[] jArr4;
                        long j2;
                        Object[] objArr6;
                        int i71;
                        ArrayList arrayList13;
                        Object obj6;
                        ItemInfo itemInfo;
                        int iC4;
                        int i72;
                        long jD;
                        LazyGridMeasuredItem lazyGridMeasuredItemB;
                        LazyLayoutAnimation[] lazyLayoutAnimationArr;
                        int length4;
                        int i73;
                        LazyLayoutAnimation lazyLayoutAnimation;
                        LazyGridMeasuredItem lazyGridMeasuredItem2;
                        int i74;
                        LazyGridMeasuredItem lazyGridMeasuredItem3;
                        int i75;
                        LazyGridMeasuredItem lazyGridMeasuredItem4;
                        Object obj7;
                        boolean z8;
                        List list5;
                        int i76;
                        int size12;
                        int i77;
                        LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator4;
                        int i78;
                        Object v;
                        int i79;
                        LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNode;
                        ItemInfo itemInfo2;
                        LazyLayoutAnimation[] lazyLayoutAnimationArr2;
                        int length5;
                        int i80;
                        long j3;
                        long j4;
                        LazyLayoutAnimation lazyLayoutAnimation2;
                        ArrayList arrayList14;
                        MutableScatterSet mutableScatterSet4;
                        int i81;
                        ItemInfo itemInfo3;
                        long j5;
                        long j6;
                        int size13;
                        int length6;
                        LazyLayoutAnimation[] lazyLayoutAnimationArr3;
                        int size14;
                        int i82;
                        int iC5;
                        long j7;
                        long j8;
                        Object v2;
                        LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNode2;
                        LazyLayoutAnimation[] lazyLayoutAnimationArr4;
                        LazyLayoutAnimation lazyLayoutAnimation3;
                        LazyLayoutAnimation lazyLayoutAnimation4;
                        int i83;
                        long j9;
                        int i84;
                        int i85;
                        int i86;
                        LazyGridMeasuredItem lazyGridMeasuredItem5;
                        int i87;
                        int size15;
                        int i88;
                        int i89;
                        Object v3;
                        LazyGridMeasuredItem lazyGridMeasuredItem6;
                        LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNode3;
                        ArrayDeque arrayDeque;
                        IntProgression intProgressionY;
                        int iIntValue;
                        int iIntValue2;
                        final LazyLayoutMeasureScope lazyLayoutMeasureScope = (LazyLayoutMeasureScope) obj4;
                        final long j10 = ((Constraints) obj5).a;
                        Orientation orientation2 = Orientation.g;
                        Orientation orientation3 = Orientation.f;
                        boolean z9 = z2;
                        CheckScrollableContainerConstraintsKt.a(j10, z9 ? orientation3 : orientation2);
                        PaddingValues paddingValues2 = paddingValues;
                        int iB1 = z9 ? lazyLayoutMeasureScope.b1(paddingValues2.b(lazyLayoutMeasureScope.getF())) : lazyLayoutMeasureScope.b1(PaddingKt.d(paddingValues2, lazyLayoutMeasureScope.getF()));
                        int iB2 = z9 ? lazyLayoutMeasureScope.b1(paddingValues2.c(lazyLayoutMeasureScope.getF())) : lazyLayoutMeasureScope.b1(PaddingKt.c(paddingValues2, lazyLayoutMeasureScope.getF()));
                        int iB3 = lazyLayoutMeasureScope.b1(paddingValues2.getB());
                        int iB4 = lazyLayoutMeasureScope.b1(paddingValues2.getD());
                        final int i90 = iB3 + iB4;
                        final int i91 = iB1 + iB2;
                        int i92 = z9 ? i90 : i91;
                        boolean z10 = z;
                        if (z9 && !z10) {
                            iB2 = iB3;
                        } else if (z9 && z10) {
                            iB2 = iB4;
                        } else if (!z9 && !z10) {
                            iB2 = iB1;
                        }
                        final int i93 = i92 - iB2;
                        long jH = ConstraintsKt.h(-i91, -i90, j10);
                        final LazyGridItemProvider lazyGridItemProvider = (LazyGridItemProvider) kProperty1.invoke();
                        final LazyGridSpanLayoutProvider lazyGridSpanLayoutProviderJ = lazyGridItemProvider.j();
                        final LazyGridSlots lazyGridSlotsA = lazyGridSlotsProvider.a(lazyLayoutMeasureScope, j10);
                        int length7 = lazyGridSlotsA.a.length;
                        if (length7 != lazyGridSpanLayoutProviderJ.i) {
                            lazyGridSpanLayoutProviderJ.i = length7;
                            ArrayList arrayList15 = lazyGridSpanLayoutProviderJ.b;
                            arrayList15.clear();
                            arrayList15.add(new LazyGridSpanLayoutProvider.Bucket(0, 0));
                            lazyGridSpanLayoutProviderJ.c = 0;
                            lazyGridSpanLayoutProviderJ.d = 0;
                            lazyGridSpanLayoutProviderJ.e = 0;
                            lazyGridSpanLayoutProviderJ.f = -1;
                            lazyGridSpanLayoutProviderJ.g.clear();
                        }
                        LazyGridState lazyGridState4 = lazyGridState;
                        lazyGridState4.f = lazyLayoutMeasureScope;
                        LazyGridScrollPosition lazyGridScrollPosition = lazyGridState4.a;
                        lazyGridState4.e.m(length7);
                        Arrangement.Horizontal horizontal2 = horizontal;
                        Arrangement.Vertical vertical2 = vertical;
                        if (z9) {
                            if (vertical2 == null) {
                                j.x("null verticalArrangement when isVertical == true");
                                return null;
                            }
                            d = vertical2.getD();
                        } else {
                            if (horizontal2 == null) {
                                j.x("null horizontalArrangement when isVertical == false");
                                return null;
                            }
                            d = horizontal2.getD();
                        }
                        final int iB5 = lazyLayoutMeasureScope.b1(d);
                        final int iB = lazyGridItemProvider.b();
                        int iH2 = z9 ? Constraints.h(j10) - i90 : Constraints.i(j10) - i91;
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
                        final boolean z11 = z;
                        final int i94 = iB2;
                        final LazyGridState lazyGridState5 = lazyGridState;
                        final boolean z12 = z2;
                        final long j11 = jA;
                        final ?? r1 = new LazyGridMeasuredItemProvider(lazyGridItemProvider, lazyLayoutMeasureScope, iB5, lazyGridState5, z12, z11, i94, i93, j11) { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1
                            public final /* synthetic */ LazyLayoutMeasureScope d;
                            public final /* synthetic */ LazyGridState e;
                            public final /* synthetic */ boolean f;
                            public final /* synthetic */ boolean g;
                            public final /* synthetic */ int h;
                            public final /* synthetic */ int i;
                            public final /* synthetic */ long j;

                            {
                                this.d = lazyLayoutMeasureScope;
                                this.e = lazyGridState5;
                                this.f = z12;
                                this.g = z11;
                                this.h = i94;
                                this.i = i93;
                                this.j = j11;
                            }

                            @Override // androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider
                            public final LazyGridMeasuredItem a(int i95, int i96, int i97, Object obj8, Object obj9, List list6) {
                                LayoutDirection f2 = this.d.getF();
                                LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator5 = this.e.q;
                                return new LazyGridMeasuredItem(i95, obj8, this.f, i96, i97, this.g, f2, this.h, this.i, list6, this.j, obj9, lazyGridItemPlacementAnimator5);
                            }
                        };
                        final ?? r16 = new LazyGridMeasuredLineProvider(z12, lazyGridSlotsA, iB, iB5, r1, lazyGridSpanLayoutProviderJ) { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1
                            public final /* synthetic */ boolean g;
                            public final /* synthetic */ LazyGridSlots h;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(z12, lazyGridSlotsA, iB, iB5, r1, lazyGridSpanLayoutProviderJ);
                                this.g = z12;
                                this.h = lazyGridSlotsA;
                            }

                            @Override // androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider
                            public final LazyGridMeasuredLine b(int i95, LazyGridMeasuredItem[] lazyGridMeasuredItemArr, List list6, int i96) {
                                return new LazyGridMeasuredLine(i95, lazyGridMeasuredItemArr, this.h, list6, this.g, i96);
                            }
                        };
                        int i95 = iB;
                        final LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider3 = lazyGridSpanLayoutProviderJ;
                        lazyGridState5.p.setValue(new Function1<Integer, ArrayList<Pair<? extends Integer, ? extends Constraints>>>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object i(Object obj8) {
                                LazyGridSpanLayoutProvider.LineConfiguration lineConfigurationB = lazyGridSpanLayoutProvider3.b(((Number) obj8).intValue());
                                int i96 = lineConfigurationB.a;
                                List list6 = lineConfigurationB.b;
                                ArrayList arrayList16 = new ArrayList(list6.size());
                                int size16 = list6.size();
                                int i97 = 0;
                                for (int i98 = 0; i98 < size16; i98++) {
                                    int i99 = (int) ((GridItemSpan) list6.get(i98)).a;
                                    arrayList16.add(new Pair(Integer.valueOf(i96), new Constraints(a(i97, i99))));
                                    i96++;
                                    i97 += i99;
                                }
                                return arrayList16;
                            }
                        });
                        Snapshot snapshotA = Snapshot.Companion.a();
                        try {
                            Snapshot snapshotJ = snapshotA.j();
                            try {
                                int iG = lazyGridState4.g();
                                int iA = LazyLayoutItemProviderKt.a(iG, lazyGridItemProvider, lazyGridScrollPosition.d);
                                if (iG != iA) {
                                    lazyGridScrollPosition.a.m(iA);
                                    lazyGridScrollPosition.e.c(iG);
                                }
                                if (iA < i95 || i95 <= 0) {
                                    int iC6 = lazyGridSpanLayoutProvider3.c(iA);
                                    iF = lazyGridScrollPosition.b.f();
                                    iC = iC6;
                                } else {
                                    iC = lazyGridSpanLayoutProvider3.c(i95 - 1);
                                    iF = 0;
                                }
                                Snapshot.p(snapshotJ);
                                snapshotA.c();
                                List listA = LazyLayoutBeyondBoundsStateKt.a(lazyGridItemProvider, lazyGridState4.s, lazyGridState4.r);
                                float f2 = lazyGridState4.d;
                                LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator5 = lazyGridState4.q;
                                final MutableState mutableState = lazyGridState4.t;
                                int i96 = iC;
                                List list6 = listA;
                                LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator6 = lazyGridItemPlacementAnimator5;
                                Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult> function3 = new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object g(Object obj8, Object obj9, Object obj10) {
                                        int iIntValue3 = ((Number) obj8).intValue();
                                        int iIntValue4 = ((Number) obj9).intValue();
                                        int i97 = iIntValue3 + i91;
                                        long j12 = j10;
                                        int iF3 = ConstraintsKt.f(j12, i97);
                                        int iE = ConstraintsKt.e(j12, iIntValue4 + i90);
                                        Map map = EmptyMap.f;
                                        return lazyLayoutMeasureScope.V(iF3, iE, map, (Function1) obj10);
                                    }
                                };
                                if (i94 < 0) {
                                    j.x("negative beforeContentPadding");
                                    return null;
                                }
                                if (i93 < 0) {
                                    j.x("negative afterContentPadding");
                                    return null;
                                }
                                EmptyList emptyList = EmptyList.f;
                                if (i95 <= 0) {
                                    lazyGridMeasureResult = new LazyGridMeasureResult(null, 0, false, 0.0f, (MeasureResult) function3.g(Integer.valueOf(Constraints.k(jH)), Integer.valueOf(Constraints.j(jH)), LazyGridMeasureKt$measureLazyGrid$3.g), false, emptyList, -i94, iH2 + i93, 0, z9 ? orientation3 : orientation2, i93, iB5);
                                } else {
                                    int iB6 = MathKt.b(f2);
                                    int i97 = iF - iB6;
                                    if (i96 == 0 && i97 < 0) {
                                        iB6 += i97;
                                        i97 = 0;
                                    }
                                    ArrayDeque arrayDeque2 = new ArrayDeque();
                                    int i98 = -i94;
                                    int i99 = i98 + (iB5 < 0 ? iB5 : 0);
                                    int i100 = i97 + i99;
                                    while (i100 < 0 && i96 > 0) {
                                        int i101 = iB6;
                                        int i102 = i96 - 1;
                                        int i103 = i98;
                                        LazyGridMeasuredLine lazyGridMeasuredLineC = r16.c(i102);
                                        i96 = i102;
                                        arrayDeque2.add(0, lazyGridMeasuredLineC);
                                        i100 += lazyGridMeasuredLineC.h;
                                        iB6 = i101;
                                        i98 = i103;
                                    }
                                    int i104 = iB6;
                                    int i105 = i98;
                                    if (i100 < i99) {
                                        i6 = i104 + i100;
                                        i100 = i99;
                                    } else {
                                        i6 = i104;
                                    }
                                    int i106 = i100 - i99;
                                    int i107 = iH2 + i93;
                                    int i108 = i107 < 0 ? 0 : i107;
                                    int i109 = i6;
                                    int i110 = -i106;
                                    int i111 = i106;
                                    int i112 = i96;
                                    int i113 = 0;
                                    boolean z13 = false;
                                    while (true) {
                                        lazyGridSpanLayoutProvider3 = lazyGridSpanLayoutProvider3;
                                        if (i113 >= arrayDeque2.h) {
                                            break;
                                        }
                                        if (i110 >= i108) {
                                            arrayDeque2.c(i113);
                                            z13 = true;
                                        } else {
                                            i112++;
                                            i110 += ((LazyGridMeasuredLine) arrayDeque2.get(i113)).h;
                                            i113++;
                                        }
                                    }
                                    boolean z14 = z13;
                                    int i114 = i112;
                                    while (true) {
                                        if (i114 >= i95 || (i110 >= i108 && i110 > 0 && !arrayDeque2.isEmpty())) {
                                            i7 = 1;
                                            break;
                                        }
                                        i7 = 1;
                                        LazyGridMeasuredLine lazyGridMeasuredLineC2 = r16.c(i114);
                                        int i115 = i114;
                                        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = lazyGridMeasuredLineC2.b;
                                        int i116 = i108;
                                        int i117 = lazyGridMeasuredLineC2.h;
                                        if (lazyGridMeasuredItemArr.length == 0) {
                                            break;
                                        }
                                        i110 += i117;
                                        if (i110 > i99) {
                                            arrayDeque2.addLast(lazyGridMeasuredLineC2);
                                        } else {
                                            if (lazyGridMeasuredItemArr.length == 0) {
                                                j.z("Array is empty.");
                                                return null;
                                            }
                                            if (lazyGridMeasuredItemArr[lazyGridMeasuredItemArr.length - 1].a != i95 - 1) {
                                                i111 -= i117;
                                                i96 = i115 + 1;
                                                z14 = true;
                                            } else {
                                                arrayDeque2.addLast(lazyGridMeasuredLineC2);
                                            }
                                        }
                                        i114 = i115 + 1;
                                        i108 = i116;
                                    }
                                    if (i110 < iH2) {
                                        int i118 = iH2 - i110;
                                        int i119 = i110 + i118;
                                        i10 = i111 - i118;
                                        while (i10 < i94 && i96 > 0) {
                                            int i120 = i96 - 1;
                                            LazyGridMeasuredLine lazyGridMeasuredLineC3 = r16.c(i120);
                                            arrayDeque2.add(0, lazyGridMeasuredLineC3);
                                            i10 += lazyGridMeasuredLineC3.h;
                                            i118 = i118;
                                            i96 = i120;
                                        }
                                        int i121 = i109 + i118;
                                        if (i10 < 0) {
                                            i121 += i10;
                                            i8 = i119 + i10;
                                            i10 = 0;
                                        } else {
                                            i8 = i119;
                                        }
                                        i9 = i121;
                                    } else {
                                        i8 = i110;
                                        i9 = i109;
                                        i10 = i111;
                                    }
                                    float f3 = (Integer.signum(MathKt.b(f2)) != Integer.signum(i9) || Math.abs(MathKt.b(f2)) < Math.abs(i9)) ? f2 : i9;
                                    if (i10 < 0) {
                                        j.x("negative initial offset");
                                        return null;
                                    }
                                    int i122 = -i10;
                                    LazyGridMeasuredLine lazyGridMeasuredLine2 = (LazyGridMeasuredLine) arrayDeque2.first();
                                    LazyGridMeasuredItem[] lazyGridMeasuredItemArr2 = lazyGridMeasuredLine2.b;
                                    LazyGridMeasuredItem lazyGridMeasuredItem7 = lazyGridMeasuredItemArr2.length == 0 ? null : lazyGridMeasuredItemArr2[0];
                                    int i123 = lazyGridMeasuredItem7 != null ? lazyGridMeasuredItem7.a : 0;
                                    LazyGridMeasuredLine lazyGridMeasuredLine3 = (LazyGridMeasuredLine) arrayDeque2.k();
                                    if (lazyGridMeasuredLine3 != null) {
                                        LazyGridMeasuredItem[] lazyGridMeasuredItemArr3 = lazyGridMeasuredLine3.b;
                                        lazyGridMeasuredLine = lazyGridMeasuredLine2;
                                        LazyGridMeasuredItem lazyGridMeasuredItem8 = lazyGridMeasuredItemArr3.length == 0 ? null : lazyGridMeasuredItemArr3[lazyGridMeasuredItemArr3.length - 1];
                                        int i124 = lazyGridMeasuredItem8 != null ? lazyGridMeasuredItem8.a : 0;
                                        size = list6.size();
                                        i11 = i124;
                                        arrayList = null;
                                        i12 = 0;
                                        while (true) {
                                            i13 = r1.c;
                                            i14 = i10;
                                            lazyGridSpanLayoutProvider = r16.f;
                                            if (i12 < size) {
                                                break;
                                            }
                                            int i125 = size;
                                            List list7 = list6;
                                            int i126 = i12;
                                            iIntValue2 = ((Number) list7.get(i12)).intValue();
                                            if (iIntValue2 < 0 && iIntValue2 < i123) {
                                                LazyGridMeasuredItem lazyGridMeasuredItemB2 = r1.b(iIntValue2, i13, r16.a(0, lazyGridSpanLayoutProvider.e(iIntValue2)));
                                                ArrayList arrayList16 = arrayList == null ? new ArrayList() : arrayList;
                                                arrayList16.add(lazyGridMeasuredItemB2);
                                                arrayList = arrayList16;
                                            }
                                            i12 = i126 + 1;
                                            i123 = i123;
                                            i10 = i14;
                                            iH2 = iH2;
                                            f3 = f3;
                                            list6 = list7;
                                            size = i125;
                                        }
                                        f = f3;
                                        int i127 = iH2;
                                        list = list6;
                                        i15 = i123;
                                        if (arrayList == null) {
                                            list2 = emptyList;
                                        } else {
                                            list2 = arrayList;
                                        }
                                        size2 = list.size();
                                        arrayList2 = null;
                                        i16 = 0;
                                        while (i16 < size2) {
                                            int i128 = size2;
                                            iIntValue = ((Number) list.get(i16)).intValue();
                                            int i129 = i16;
                                            if (i11 + 1 > iIntValue && iIntValue < i95) {
                                                LazyGridMeasuredItem lazyGridMeasuredItemB3 = r1.b(iIntValue, i13, r16.a(0, lazyGridSpanLayoutProvider.e(iIntValue)));
                                                if (arrayList2 == null) {
                                                    arrayList2 = new ArrayList();
                                                }
                                                arrayList2.add(lazyGridMeasuredItemB3);
                                            }
                                            i16 = i129 + 1;
                                            size2 = i128;
                                            lazyGridSpanLayoutProvider = lazyGridSpanLayoutProvider;
                                            i95 = i95;
                                            lazyGridItemPlacementAnimator6 = lazyGridItemPlacementAnimator6;
                                        }
                                        LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator7 = lazyGridItemPlacementAnimator6;
                                        i17 = i95;
                                        if (arrayList2 == null) {
                                            arrayList2 = emptyList;
                                        }
                                        if (i94 <= 0 || iB5 < 0) {
                                            i18 = arrayDeque2.h;
                                            i19 = i14;
                                            i20 = 0;
                                            while (i20 < i18) {
                                                int i130 = ((LazyGridMeasuredLine) arrayDeque2.get(i20)).h;
                                                if (i19 != 0 || i130 > i19 || i20 == arrayDeque2.getH() - 1) {
                                                    break;
                                                }
                                                i19 -= i130;
                                                i20++;
                                                lazyGridMeasuredLine = (LazyGridMeasuredLine) arrayDeque2.get(i20);
                                            }
                                            i21 = i19;
                                        } else {
                                            i21 = i14;
                                        }
                                        if (z9) {
                                            iF2 = Constraints.i(jH);
                                        } else {
                                            iF2 = ConstraintsKt.f(jH, i8);
                                        }
                                        i22 = iF2;
                                        if (z9) {
                                            iH = ConstraintsKt.e(jH, i8);
                                        } else {
                                            iH = Constraints.h(jH);
                                        }
                                        i23 = iH;
                                        if (z9) {
                                            i24 = i23;
                                        } else {
                                            i24 = i22;
                                        }
                                        i25 = i127;
                                        if (i8 < Math.min(i24, i25)) {
                                            i26 = i7;
                                        } else {
                                            i26 = 0;
                                        }
                                        if (i26 == 0 && i122 != 0) {
                                            j.m("non-zero firstLineScrollOffset");
                                            return null;
                                        }
                                        h = arrayDeque2.getH();
                                        i27 = 0;
                                        length = 0;
                                        while (i27 < h) {
                                            length += ((LazyGridMeasuredLine) arrayDeque2.get(i27)).b.length;
                                            i27++;
                                            i107 = i107;
                                        }
                                        i28 = i107;
                                        arrayList3 = new ArrayList(length);
                                        if (i26 == 0) {
                                            i15 = i15;
                                            z6 = false;
                                            i8 = i8;
                                            i11 = i11;
                                            size3 = list2.size() - 1;
                                            if (size3 >= 0) {
                                                i37 = i122;
                                                while (true) {
                                                    i38 = size3 - 1;
                                                    LazyGridMeasuredItem lazyGridMeasuredItem9 = (LazyGridMeasuredItem) list2.get(size3);
                                                    i39 = i37 - lazyGridMeasuredItem9.n;
                                                    int i131 = i22;
                                                    int i132 = i23;
                                                    lazyGridMeasuredItem9.d(i39, 0, i131, i132, -1, -1);
                                                    i29 = i131;
                                                    i30 = i132;
                                                    arrayList3.add(lazyGridMeasuredItem9);
                                                    if (i38 < 0) {
                                                        break;
                                                    }
                                                    i22 = i29;
                                                    i23 = i30;
                                                    size3 = i38;
                                                    i37 = i39;
                                                }
                                            } else {
                                                i29 = i22;
                                                i30 = i23;
                                            }
                                            h2 = arrayDeque2.getH();
                                            i31 = i122;
                                            for (i32 = 0; i32 < h2; i32++) {
                                                LazyGridMeasuredLine lazyGridMeasuredLine4 = (LazyGridMeasuredLine) arrayDeque2.get(i32);
                                                List listAsList = Arrays.asList(lazyGridMeasuredLine4.a(i31, i29, i30));
                                                listAsList.getClass();
                                                arrayList3.addAll(listAsList);
                                                i31 += lazyGridMeasuredLine4.h;
                                            }
                                            size4 = arrayList2.size();
                                            i33 = i31;
                                            i34 = 0;
                                            while (i34 < size4) {
                                                LazyGridMeasuredItem lazyGridMeasuredItem10 = (LazyGridMeasuredItem) arrayList2.get(i34);
                                                int i133 = i29;
                                                int i134 = i30;
                                                lazyGridMeasuredItem10.d(i33, 0, i133, i134, -1, -1);
                                                arrayList3.add(lazyGridMeasuredItem10);
                                                i33 += lazyGridMeasuredItem10.n;
                                                i34++;
                                                i29 = i133;
                                                i30 = i134;
                                            }
                                            i35 = i29;
                                            i36 = i30;
                                        } else {
                                            if (list2.isEmpty() || !arrayList2.isEmpty()) {
                                                j.x("no items");
                                                return null;
                                            }
                                            int h3 = arrayDeque2.getH();
                                            int[] iArr = new int[h3];
                                            for (int i135 = 0; i135 < h3; i135++) {
                                                iArr[i135] = ((LazyGridMeasuredLine) arrayDeque2.get(!z10 ? i135 : (h3 - i135) - 1)).g;
                                            }
                                            int[] iArr2 = new int[h3];
                                            for (int i136 = 0; i136 < h3; i136++) {
                                                iArr2[i136] = 0;
                                            }
                                            z6 = false;
                                            if (z9) {
                                                if (vertical2 == null) {
                                                    j.x("null verticalArrangement");
                                                    return null;
                                                }
                                                vertical2.b(lazyLayoutMeasureScope, i24, iArr, iArr2);
                                                arrayDeque = arrayDeque2;
                                            } else {
                                                if (horizontal2 == null) {
                                                    j.x("null horizontalArrangement");
                                                    return null;
                                                }
                                                arrayDeque = arrayDeque2;
                                                horizontal2.c(lazyLayoutMeasureScope, i24, iArr, LayoutDirection.f, iArr2);
                                            }
                                            if (z10) {
                                                IntRange intRangeY = ArraysKt.y(iArr2);
                                                intProgressionY = new IntProgression(intRangeY.g, intRangeY.f, -intRangeY.h);
                                            } else {
                                                intProgressionY = ArraysKt.y(iArr2);
                                            }
                                            int i137 = intProgressionY.f;
                                            int i138 = intProgressionY.g;
                                            int i139 = intProgressionY.h;
                                            if ((i139 > 0 && i137 <= i138) || (i139 < 0 && i138 <= i137)) {
                                                while (true) {
                                                    int i140 = iArr2[i137];
                                                    LazyGridMeasuredLine lazyGridMeasuredLine5 = (LazyGridMeasuredLine) arrayDeque.get(!z10 ? i137 : (h3 - i137) - 1);
                                                    if (z10) {
                                                        i140 = (i24 - i140) - lazyGridMeasuredLine5.g;
                                                    }
                                                    List listAsList2 = Arrays.asList(lazyGridMeasuredLine5.a(i140, i22, i23));
                                                    listAsList2.getClass();
                                                    arrayList3.addAll(listAsList2);
                                                    if (i137 == i138) {
                                                        break;
                                                    }
                                                    i137 += i139;
                                                    i139 = i139;
                                                    i24 = i24;
                                                }
                                            }
                                            i35 = i22;
                                            i36 = i23;
                                        }
                                        i40 = (int) f;
                                        lazyGridItemPlacementAnimator = lazyGridItemPlacementAnimator7;
                                        arrayList4 = lazyGridItemPlacementAnimator.h;
                                        mutableScatterMap = lazyGridItemPlacementAnimator.a;
                                        arrayList5 = lazyGridItemPlacementAnimator.g;
                                        arrayList6 = lazyGridItemPlacementAnimator.f;
                                        arrayList7 = lazyGridItemPlacementAnimator.e;
                                        mutableScatterSet = lazyGridItemPlacementAnimator.d;
                                        size5 = arrayList3.size();
                                        list3 = list2;
                                        i41 = 0;
                                        while (true) {
                                            if (i41 < size5) {
                                                i86 = size5;
                                                lazyGridMeasuredItem5 = (LazyGridMeasuredItem) arrayList3.get(i41);
                                                i87 = i41;
                                                size15 = lazyGridMeasuredItem5.i.size();
                                                list4 = arrayList2;
                                                i88 = 0;
                                                while (true) {
                                                    if (i88 < size15) {
                                                        i89 = size15;
                                                        v3 = ((Placeable) lazyGridMeasuredItem5.i.get(i88)).getV();
                                                        lazyGridMeasuredItem6 = lazyGridMeasuredItem5;
                                                        if (v3 instanceof LazyLayoutAnimationSpecsNode) {
                                                            lazyLayoutAnimationSpecsNode3 = (LazyLayoutAnimationSpecsNode) v3;
                                                        } else {
                                                            lazyLayoutAnimationSpecsNode3 = null;
                                                        }
                                                        if (lazyLayoutAnimationSpecsNode3 != null) {
                                                            i88++;
                                                            size15 = i89;
                                                            lazyGridMeasuredItem5 = lazyGridMeasuredItem6;
                                                        }
                                                    } else {
                                                        i41 = i87 + 1;
                                                        size5 = i86;
                                                        arrayList2 = list4;
                                                    }
                                                }
                                            } else {
                                                list4 = arrayList2;
                                                if (mutableScatterMap.c()) {
                                                    mutableScatterMap.d();
                                                    lazyGridItemPlacementAnimator.b = LazyLayoutKeyIndexMap.Empty.a;
                                                    lazyGridItemPlacementAnimator.c = -1;
                                                    arrayList8 = arrayList3;
                                                    i42 = i25;
                                                }
                                                i43 = i11;
                                                if (i43 == i17 - 1 || i8 > i42) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                MeasureResult measureResult = (MeasureResult) function3.g(Integer.valueOf(i35), Integer.valueOf(i36), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$5
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object i(Object obj8) {
                                                        ItemInfo itemInfo4;
                                                        LazyLayoutAnimation[] lazyLayoutAnimationArr5;
                                                        char c;
                                                        int i141;
                                                        int i142;
                                                        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj8;
                                                        ArrayList arrayList17 = arrayList8;
                                                        int size16 = arrayList17.size();
                                                        int i143 = 0;
                                                        while (i143 < size16) {
                                                            LazyGridMeasuredItem lazyGridMeasuredItem11 = (LazyGridMeasuredItem) arrayList17.get(i143);
                                                            boolean z15 = lazyGridMeasuredItem11.c;
                                                            List list8 = lazyGridMeasuredItem11.i;
                                                            if (lazyGridMeasuredItem11.o == Integer.MIN_VALUE) {
                                                                j.x("position() should be called first");
                                                                return null;
                                                            }
                                                            int size17 = list8.size();
                                                            int i144 = 0;
                                                            while (i144 < size17) {
                                                                Placeable placeable = (Placeable) list8.get(i144);
                                                                int i145 = lazyGridMeasuredItem11.p - (lazyGridMeasuredItem11.c ? placeable.g : placeable.f);
                                                                int i146 = lazyGridMeasuredItem11.q;
                                                                int i147 = i143;
                                                                long jA3 = lazyGridMeasuredItem11.r;
                                                                LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator8 = lazyGridMeasuredItem11.l;
                                                                Object obj9 = lazyGridMeasuredItem11.b;
                                                                MutableScatterMap mutableScatterMap2 = lazyGridItemPlacementAnimator8.a;
                                                                LazyLayoutAnimation lazyLayoutAnimation5 = (mutableScatterMap2.c() || (itemInfo4 = (ItemInfo) mutableScatterMap2.b(obj9)) == null || (lazyLayoutAnimationArr5 = itemInfo4.c) == null) ? null : lazyLayoutAnimationArr5[i144];
                                                                if (lazyLayoutAnimation5 != null) {
                                                                    c = ' ';
                                                                    long j12 = ((IntOffset) lazyLayoutAnimation5.g.getF()).a;
                                                                    LazyLayoutAnimation lazyLayoutAnimation6 = lazyLayoutAnimation5;
                                                                    long jA4 = IntOffsetKt.a(((int) (j12 >> 32)) + ((int) (jA3 >> 32)), ((int) (jA3 & 4294967295L)) + ((int) (j12 & 4294967295L)));
                                                                    if ((lazyGridMeasuredItem11.c(jA3) <= i145 && lazyGridMeasuredItem11.c(jA4) <= i145) || (lazyGridMeasuredItem11.c(jA3) >= i146 && lazyGridMeasuredItem11.c(jA4) >= i146)) {
                                                                        lazyLayoutAnimation6.a();
                                                                    }
                                                                    jA3 = jA4;
                                                                } else {
                                                                    c = ' ';
                                                                }
                                                                if (lazyGridMeasuredItem11.e) {
                                                                    int i148 = IntOffset.c;
                                                                    if (z15) {
                                                                        i141 = (int) (jA3 >> c);
                                                                    } else {
                                                                        i141 = (lazyGridMeasuredItem11.o - ((int) (jA3 >> c))) - (z15 ? placeable.g : placeable.f);
                                                                    }
                                                                    if (z15) {
                                                                        i142 = (lazyGridMeasuredItem11.o - ((int) (jA3 & 4294967295L))) - (z15 ? placeable.g : placeable.f);
                                                                    } else {
                                                                        i142 = (int) (jA3 & 4294967295L);
                                                                    }
                                                                    jA3 = IntOffsetKt.a(i141, i142);
                                                                }
                                                                long j13 = lazyGridMeasuredItem11.j;
                                                                int i149 = IntOffset.c;
                                                                long jA5 = IntOffsetKt.a(((int) (jA3 >> c)) + ((int) (j13 >> c)), ((int) (jA3 & 4294967295L)) + ((int) (j13 & 4294967295L)));
                                                                if (z15) {
                                                                    placementScope = placementScope;
                                                                    Placeable.PlacementScope.m(placementScope, placeable, jA5, null, 6);
                                                                } else {
                                                                    placementScope = placementScope;
                                                                    Placeable.PlacementScope.i(placementScope, placeable, jA5, null, 6);
                                                                }
                                                                i144++;
                                                                arrayList17 = arrayList17;
                                                                i143 = i147;
                                                            }
                                                            i143++;
                                                        }
                                                        mutableState.getF();
                                                        return Unit.a;
                                                    }
                                                });
                                                if (list3.isEmpty() || !list4.isEmpty()) {
                                                    ArrayList arrayList17 = new ArrayList(arrayList8.size());
                                                    size6 = arrayList8.size();
                                                    i44 = 0;
                                                    while (i44 < size6) {
                                                        Object obj8 = arrayList8.get(i44);
                                                        i45 = ((LazyGridMeasuredItem) obj8).a;
                                                        i46 = i15;
                                                        if (i46 > i45 && i45 <= i43) {
                                                            arrayList17.add(obj8);
                                                        }
                                                        i44++;
                                                        i15 = i46;
                                                    }
                                                    arrayList9 = arrayList17;
                                                } else {
                                                    arrayList9 = arrayList8;
                                                }
                                                if (z9) {
                                                    orientation = orientation3;
                                                } else {
                                                    orientation = orientation2;
                                                }
                                                lazyGridMeasureResult = new LazyGridMeasureResult(lazyGridMeasuredLine, i21, z7, f, measureResult, z14, arrayList9, i105, i28, i17, orientation, i93, iB5);
                                            }
                                            i47 = lazyGridItemPlacementAnimator.c;
                                            lazyGridMeasuredItem = (LazyGridMeasuredItem) CollectionsKt.y(arrayList3);
                                            if (lazyGridMeasuredItem != null) {
                                                i48 = lazyGridMeasuredItem.a;
                                            } else {
                                                i48 = 0;
                                            }
                                            lazyGridItemPlacementAnimator.c = i48;
                                            lazyLayoutKeyIndexMap = lazyGridItemPlacementAnimator.b;
                                            lazyGridItemPlacementAnimator.b = r1.a.a();
                                            if (z9) {
                                                i49 = i36;
                                            } else {
                                                i49 = i35;
                                            }
                                            if (z9) {
                                                jA2 = IntOffsetKt.a(0, i40);
                                            } else {
                                                jA2 = IntOffsetKt.a(i40, 0);
                                            }
                                            objArr2 = mutableScatterMap.b;
                                            jArr = mutableScatterMap.a;
                                            length2 = jArr.length - 2;
                                            arrayList10 = arrayList5;
                                            if (length2 >= 0) {
                                                i83 = 0;
                                                while (true) {
                                                    j9 = jArr[i83];
                                                    i50 = i13;
                                                    lazyGridItemPlacementAnimator2 = lazyGridItemPlacementAnimator;
                                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        if (i83 != length2) {
                                                            break;
                                                            break;
                                                        }
                                                        i83++;
                                                        i13 = i50;
                                                        lazyGridItemPlacementAnimator = lazyGridItemPlacementAnimator2;
                                                    } else {
                                                        i84 = 8 - ((~(i83 - length2)) >>> 31);
                                                        for (i85 = 0; i85 < i84; i85++) {
                                                            if ((j9 & 255) < 128) {
                                                                mutableScatterSet.c(objArr2[(i83 << 3) + i85]);
                                                            }
                                                            j9 >>= 8;
                                                        }
                                                        if (i84 == 8) {
                                                            break;
                                                        }
                                                        if (i83 != length2) {
                                                            break;
                                                        }
                                                        i83++;
                                                        i13 = i50;
                                                        lazyGridItemPlacementAnimator = lazyGridItemPlacementAnimator2;
                                                    }
                                                }
                                            } else {
                                                i50 = i13;
                                                lazyGridItemPlacementAnimator2 = lazyGridItemPlacementAnimator;
                                            }
                                            size7 = arrayList3.size();
                                            i51 = 0;
                                            while (i51 < size7) {
                                                lazyGridMeasuredItem4 = (LazyGridMeasuredItem) arrayList3.get(i51);
                                                obj7 = lazyGridMeasuredItem4.b;
                                                z8 = lazyGridMeasuredItem4.c;
                                                list5 = lazyGridMeasuredItem4.i;
                                                int i141 = size7;
                                                i76 = lazyGridMeasuredItem4.d;
                                                mutableScatterSet.h(obj7);
                                                size12 = list5.size();
                                                int i142 = i51;
                                                i77 = 0;
                                                while (true) {
                                                    if (i77 < size12) {
                                                        arrayList3 = arrayList3;
                                                        mutableScatterSet = mutableScatterSet;
                                                        i47 = i47;
                                                        lazyGridItemPlacementAnimator4 = lazyGridItemPlacementAnimator2;
                                                        mutableScatterMap.h(obj7);
                                                        break;
                                                    }
                                                    i78 = size12;
                                                    v = ((Placeable) list5.get(i77)).getV();
                                                    i79 = i77;
                                                    if (v instanceof LazyLayoutAnimationSpecsNode) {
                                                        lazyLayoutAnimationSpecsNode = (LazyLayoutAnimationSpecsNode) v;
                                                    } else {
                                                        lazyLayoutAnimationSpecsNode = null;
                                                    }
                                                    if (lazyLayoutAnimationSpecsNode != null) {
                                                        itemInfo2 = (ItemInfo) mutableScatterMap.b(obj7);
                                                        if (itemInfo2 == null) {
                                                            i47 = i47;
                                                            lazyLayoutAnimationArr2 = itemInfo2.c;
                                                            length5 = lazyLayoutAnimationArr2.length;
                                                            i80 = 0;
                                                            while (i80 < length5) {
                                                                LazyLayoutAnimation[] lazyLayoutAnimationArr5 = lazyLayoutAnimationArr2;
                                                                lazyLayoutAnimation2 = lazyLayoutAnimationArr5[i80];
                                                                if (lazyLayoutAnimation2 != null) {
                                                                    i81 = i80;
                                                                    arrayList14 = arrayList3;
                                                                    mutableScatterSet4 = mutableScatterSet;
                                                                    if (!IntOffset.b(lazyLayoutAnimation2.d, LazyLayoutAnimation.k)) {
                                                                        long j12 = lazyLayoutAnimation2.d;
                                                                        lazyLayoutAnimation2.d = IntOffsetKt.a(((int) (j12 >> 32)) + ((int) (jA2 >> 32)), ((int) (jA2 & 4294967295L)) + ((int) (j12 & 4294967295L)));
                                                                    }
                                                                } else {
                                                                    arrayList14 = arrayList3;
                                                                    mutableScatterSet4 = mutableScatterSet;
                                                                    i81 = i80;
                                                                }
                                                                i80 = i81 + 1;
                                                                lazyLayoutAnimationArr2 = lazyLayoutAnimationArr5;
                                                                arrayList3 = arrayList14;
                                                                mutableScatterSet = mutableScatterSet4;
                                                            }
                                                            arrayList3 = arrayList3;
                                                            mutableScatterSet = mutableScatterSet;
                                                            itemInfo2.a = i76;
                                                            j3 = lazyGridMeasuredItem4.r;
                                                            int i143 = IntOffset.c;
                                                            if (z8) {
                                                                j4 = j3 >> 32;
                                                            } else {
                                                                j4 = j3 & 4294967295L;
                                                            }
                                                            itemInfo2.b = (int) j4;
                                                            lazyGridItemPlacementAnimator4 = lazyGridItemPlacementAnimator2;
                                                            lazyGridItemPlacementAnimator4.b(lazyGridMeasuredItem4);
                                                            break;
                                                        }
                                                        j5 = lazyGridMeasuredItem4.r;
                                                        int i144 = IntOffset.c;
                                                        if (z8) {
                                                            j6 = j5 >> 32;
                                                        } else {
                                                            j6 = j5 & 4294967295L;
                                                        }
                                                        int i145 = (int) j6;
                                                        itemInfo3 = new ItemInfo();
                                                        itemInfo3.a = i76;
                                                        itemInfo3.b = i145;
                                                        itemInfo3.c = LazyGridItemPlacementAnimatorKt.a;
                                                        size13 = list5.size();
                                                        length6 = itemInfo3.c.length;
                                                        while (true) {
                                                            lazyLayoutAnimationArr3 = itemInfo3.c;
                                                            if (size13 < length6) {
                                                                break;
                                                            }
                                                            lazyLayoutAnimation4 = lazyLayoutAnimationArr3[size13];
                                                            if (lazyLayoutAnimation4 != null) {
                                                                lazyLayoutAnimation4.f();
                                                            }
                                                            size13++;
                                                        }
                                                        if (lazyLayoutAnimationArr3.length != list5.size()) {
                                                            itemInfo3.c = (LazyLayoutAnimation[]) Arrays.copyOf(itemInfo3.c, list5.size());
                                                        }
                                                        size14 = list5.size();
                                                        i82 = 0;
                                                        while (i82 < size14) {
                                                            v2 = ((Placeable) list5.get(i82)).getV();
                                                            int i146 = size14;
                                                            if (v2 instanceof LazyLayoutAnimationSpecsNode) {
                                                                lazyLayoutAnimationSpecsNode2 = (LazyLayoutAnimationSpecsNode) v2;
                                                            } else {
                                                                lazyLayoutAnimationSpecsNode2 = null;
                                                            }
                                                            lazyLayoutAnimationArr4 = itemInfo3.c;
                                                            if (lazyLayoutAnimationSpecsNode2 == null) {
                                                                lazyLayoutAnimation3 = lazyLayoutAnimationArr4[i82];
                                                                if (lazyLayoutAnimation3 != null) {
                                                                    lazyLayoutAnimation3.f();
                                                                }
                                                                itemInfo3.c[i82] = null;
                                                            } else {
                                                                if (lazyLayoutAnimationArr4[i82] == null) {
                                                                    itemInfo3.c[i82] = new LazyLayoutAnimation(contextScope);
                                                                }
                                                                i82++;
                                                                size14 = i146;
                                                                list5 = list5;
                                                            }
                                                            i82++;
                                                            size14 = i146;
                                                            list5 = list5;
                                                        }
                                                        mutableScatterMap.j(obj7, itemInfo3);
                                                        iC5 = lazyLayoutKeyIndexMap.c(obj7);
                                                        if (iC5 != -1 || lazyGridMeasuredItem4.a == iC5) {
                                                            j7 = lazyGridMeasuredItem4.r;
                                                            int i147 = IntOffset.c;
                                                            if (z8) {
                                                                j8 = j7 & 4294967295L;
                                                            } else {
                                                                j8 = j7 >> 32;
                                                            }
                                                            LazyGridItemPlacementAnimator.a(lazyGridMeasuredItem4, (int) j8, itemInfo3);
                                                        } else if (iC5 < i47) {
                                                            arrayList7.add(lazyGridMeasuredItem4);
                                                        } else {
                                                            arrayList6.add(lazyGridMeasuredItem4);
                                                        }
                                                        lazyGridItemPlacementAnimator4 = lazyGridItemPlacementAnimator2;
                                                        break;
                                                    }
                                                    i77 = i79 + 1;
                                                    size12 = i78;
                                                    list5 = list5;
                                                    arrayList3 = arrayList3;
                                                }
                                                i51 = i142 + 1;
                                                lazyGridItemPlacementAnimator2 = lazyGridItemPlacementAnimator4;
                                                i47 = i47;
                                                size7 = i141;
                                                i25 = i25;
                                                arrayList3 = arrayList3;
                                                mutableScatterSet = mutableScatterSet;
                                            }
                                            arrayList11 = arrayList3;
                                            MutableScatterSet mutableScatterSet5 = mutableScatterSet;
                                            i42 = i25;
                                            lazyGridItemPlacementAnimator3 = lazyGridItemPlacementAnimator2;
                                            if (arrayList7.size() > i7) {
                                                CollectionsKt.Z(arrayList7, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$1
                                                    @Override // java.util.Comparator
                                                    public final int compare(Object obj9, Object obj10) {
                                                        Object obj11 = ((LazyGridMeasuredItem) obj10).b;
                                                        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap;
                                                        return ComparisonsKt.a(Integer.valueOf(lazyLayoutKeyIndexMap2.c(obj11)), Integer.valueOf(lazyLayoutKeyIndexMap2.c(((LazyGridMeasuredItem) obj9).b)));
                                                    }
                                                });
                                            }
                                            size8 = arrayList7.size();
                                            iMax = 0;
                                            i52 = 0;
                                            i53 = -1;
                                            for (i54 = 0; i54 < size8; i54++) {
                                                lazyGridMeasuredItem3 = (LazyGridMeasuredItem) arrayList7.get(i54);
                                                if (z9) {
                                                    i75 = lazyGridMeasuredItem3.s;
                                                } else {
                                                    i75 = lazyGridMeasuredItem3.t;
                                                }
                                                if (i75 == -1 && i75 == i53) {
                                                    iMax = Math.max(iMax, lazyGridMeasuredItem3.m);
                                                } else {
                                                    i52 += iMax;
                                                    iMax = lazyGridMeasuredItem3.m;
                                                    i53 = i75;
                                                }
                                                int i148 = (0 - i52) - lazyGridMeasuredItem3.m;
                                                Object objB = mutableScatterMap.b(lazyGridMeasuredItem3.b);
                                                objB.getClass();
                                                LazyGridItemPlacementAnimator.a(lazyGridMeasuredItem3, i148, (ItemInfo) objB);
                                                lazyGridItemPlacementAnimator3.b(lazyGridMeasuredItem3);
                                            }
                                            if (arrayList6.size() > 1) {
                                                CollectionsKt.Z(arrayList6, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$1
                                                    @Override // java.util.Comparator
                                                    public final int compare(Object obj9, Object obj10) {
                                                        Object obj11 = ((LazyGridMeasuredItem) obj9).b;
                                                        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap;
                                                        return ComparisonsKt.a(Integer.valueOf(lazyLayoutKeyIndexMap2.c(obj11)), Integer.valueOf(lazyLayoutKeyIndexMap2.c(((LazyGridMeasuredItem) obj10).b)));
                                                    }
                                                });
                                            }
                                            size9 = arrayList6.size();
                                            iMax2 = 0;
                                            i55 = 0;
                                            i56 = -1;
                                            for (i57 = 0; i57 < size9; i57++) {
                                                lazyGridMeasuredItem2 = (LazyGridMeasuredItem) arrayList6.get(i57);
                                                if (z9) {
                                                    i74 = lazyGridMeasuredItem2.s;
                                                } else {
                                                    i74 = lazyGridMeasuredItem2.t;
                                                }
                                                if (i74 == -1 && i74 == i56) {
                                                    iMax2 = Math.max(iMax2, lazyGridMeasuredItem2.m);
                                                } else {
                                                    i55 += iMax2;
                                                    iMax2 = lazyGridMeasuredItem2.m;
                                                    i56 = i74;
                                                }
                                                Object objB2 = mutableScatterMap.b(lazyGridMeasuredItem2.b);
                                                objB2.getClass();
                                                LazyGridItemPlacementAnimator.a(lazyGridMeasuredItem2, i49 + i55, (ItemInfo) objB2);
                                                lazyGridItemPlacementAnimator3.b(lazyGridMeasuredItem2);
                                            }
                                            mutableScatterSet2 = mutableScatterSet5;
                                            objArr3 = mutableScatterSet2.b;
                                            jArr2 = mutableScatterSet2.a;
                                            length3 = jArr2.length - 2;
                                            if (length3 >= 0) {
                                                i66 = 0;
                                                while (true) {
                                                    j = jArr2[i66];
                                                    objArr4 = objArr3;
                                                    mutableScatterSet3 = mutableScatterSet2;
                                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        i68 = 8 - ((~(i66 - length3)) >>> 31);
                                                        i69 = 0;
                                                        while (i69 < i68) {
                                                            if ((j & 255) < 128) {
                                                                obj6 = objArr4[(i66 << 3) + i69];
                                                                Object objB3 = mutableScatterMap.b(obj6);
                                                                objB3.getClass();
                                                                i70 = i69;
                                                                itemInfo = (ItemInfo) objB3;
                                                                jArr4 = jArr2;
                                                                iC4 = lazyGridItemPlacementAnimator3.b.c(obj6);
                                                                j2 = j;
                                                                if (iC4 == -1) {
                                                                    mutableScatterMap.h(obj6);
                                                                    objArr6 = objArr4;
                                                                    i71 = i50;
                                                                } else {
                                                                    i72 = itemInfo.a;
                                                                    if (z9) {
                                                                        jD = Constraints.Companion.e(i72);
                                                                    } else {
                                                                        jD = Constraints.Companion.d(i72);
                                                                    }
                                                                    objArr6 = objArr4;
                                                                    i71 = i50;
                                                                    lazyGridMeasuredItemB = r1.b(iC4, i71, jD);
                                                                    lazyGridMeasuredItemB.u = true;
                                                                    lazyLayoutAnimationArr = itemInfo.c;
                                                                    length4 = lazyLayoutAnimationArr.length;
                                                                    i73 = 0;
                                                                    while (true) {
                                                                        if (i73 < length4) {
                                                                            lazyLayoutAnimation = lazyLayoutAnimationArr[i73];
                                                                            int i149 = i73;
                                                                            if (lazyLayoutAnimation == null && lazyLayoutAnimation.b()) {
                                                                            }
                                                                            i73 = i149 + 1;
                                                                            length4 = length4;
                                                                        } else {
                                                                            if (iC4 == lazyLayoutKeyIndexMap.c(obj6)) {
                                                                                mutableScatterMap.h(obj6);
                                                                            }
                                                                            j = j2 >> 8;
                                                                            arrayList10 = arrayList13;
                                                                            i50 = i71;
                                                                            i69 = i70 + 1;
                                                                            jArr2 = jArr4;
                                                                            objArr4 = objArr6;
                                                                        }
                                                                        if (iC4 < lazyGridItemPlacementAnimator3.c) {
                                                                            arrayList13 = arrayList10;
                                                                            arrayList13.add(lazyGridMeasuredItemB);
                                                                        } else {
                                                                            arrayList13 = arrayList10;
                                                                            arrayList4.add(lazyGridMeasuredItemB);
                                                                        }
                                                                        j = j2 >> 8;
                                                                        arrayList10 = arrayList13;
                                                                        i50 = i71;
                                                                        i69 = i70 + 1;
                                                                        jArr2 = jArr4;
                                                                        objArr4 = objArr6;
                                                                    }
                                                                }
                                                            } else {
                                                                i70 = i69;
                                                                jArr4 = jArr2;
                                                                j2 = j;
                                                                objArr6 = objArr4;
                                                                i71 = i50;
                                                            }
                                                            arrayList13 = arrayList10;
                                                            j = j2 >> 8;
                                                            arrayList10 = arrayList13;
                                                            i50 = i71;
                                                            i69 = i70 + 1;
                                                            jArr2 = jArr4;
                                                            objArr4 = objArr6;
                                                        }
                                                        jArr3 = jArr2;
                                                        objArr5 = objArr4;
                                                        i67 = i50;
                                                        arrayList12 = arrayList10;
                                                        if (i68 == 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr3 = jArr2;
                                                        objArr5 = objArr4;
                                                        i67 = i50;
                                                        arrayList12 = arrayList10;
                                                    }
                                                    if (i66 != length3) {
                                                        break;
                                                    }
                                                    i66++;
                                                    objArr3 = objArr5;
                                                    arrayList10 = arrayList12;
                                                    i50 = i67;
                                                    jArr2 = jArr3;
                                                    mutableScatterSet2 = mutableScatterSet3;
                                                }
                                            } else {
                                                mutableScatterSet3 = mutableScatterSet2;
                                                arrayList12 = arrayList10;
                                            }
                                            if (arrayList12.size() > 1) {
                                                CollectionsKt.Z(arrayList12, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$2
                                                    @Override // java.util.Comparator
                                                    public final int compare(Object obj9, Object obj10) {
                                                        LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator8 = lazyGridItemPlacementAnimator3;
                                                        return ComparisonsKt.a(Integer.valueOf(lazyGridItemPlacementAnimator8.b.c(((LazyGridMeasuredItem) obj10).b)), Integer.valueOf(lazyGridItemPlacementAnimator8.b.c(((LazyGridMeasuredItem) obj9).b)));
                                                    }
                                                });
                                            }
                                            size10 = arrayList12.size();
                                            i58 = -1;
                                            iMax3 = 0;
                                            i59 = 0;
                                            i60 = 0;
                                            while (i60 < size10) {
                                                LazyGridMeasuredItem lazyGridMeasuredItem11 = (LazyGridMeasuredItem) arrayList12.get(i60);
                                                int i150 = lazyGridMeasuredItem11.a;
                                                i65 = lazyGridMeasuredItem11.m;
                                                LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider4 = lazyGridSpanLayoutProvider3;
                                                iC3 = lazyGridSpanLayoutProvider4.c(i150);
                                                if (iC3 == -1 && iC3 == i58) {
                                                    iMax3 = Math.max(iMax3, i65);
                                                } else {
                                                    i59 += iMax3;
                                                    i58 = iC3;
                                                    iMax3 = i65;
                                                }
                                                Object objB4 = mutableScatterMap.b(lazyGridMeasuredItem11.b);
                                                objB4.getClass();
                                                lazyGridMeasuredItem11.d((0 - i59) - i65, ((ItemInfo) objB4).b, i35, i36, -1, -1);
                                                arrayList11.add(lazyGridMeasuredItem11);
                                                lazyGridItemPlacementAnimator3.b(lazyGridMeasuredItem11);
                                                i60++;
                                                lazyGridSpanLayoutProvider3 = lazyGridSpanLayoutProvider4;
                                            }
                                            lazyGridSpanLayoutProvider2 = lazyGridSpanLayoutProvider3;
                                            arrayList8 = arrayList11;
                                            if (arrayList4.size() > 1) {
                                                CollectionsKt.Z(arrayList4, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$2
                                                    @Override // java.util.Comparator
                                                    public final int compare(Object obj9, Object obj10) {
                                                        LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator8 = lazyGridItemPlacementAnimator3;
                                                        return ComparisonsKt.a(Integer.valueOf(lazyGridItemPlacementAnimator8.b.c(((LazyGridMeasuredItem) obj9).b)), Integer.valueOf(lazyGridItemPlacementAnimator8.b.c(((LazyGridMeasuredItem) obj10).b)));
                                                    }
                                                });
                                            }
                                            size11 = arrayList4.size();
                                            i61 = -1;
                                            i62 = 0;
                                            i63 = 0;
                                            i64 = 0;
                                            while (i64 < size11) {
                                                LazyGridMeasuredItem lazyGridMeasuredItem12 = (LazyGridMeasuredItem) arrayList4.get(i64);
                                                int i151 = lazyGridMeasuredItem12.a;
                                                int iMax4 = lazyGridMeasuredItem12.m;
                                                iC2 = lazyGridSpanLayoutProvider2.c(i151);
                                                int i152 = size11;
                                                if (iC2 == -1 && iC2 == i61) {
                                                    iMax4 = Math.max(i62, iMax4);
                                                } else {
                                                    i63 += i62;
                                                    i61 = iC2;
                                                }
                                                i62 = iMax4;
                                                Object objB5 = mutableScatterMap.b(lazyGridMeasuredItem12.b);
                                                objB5.getClass();
                                                lazyGridMeasuredItem12.d(i49 + i63, ((ItemInfo) objB5).b, i35, i36, -1, -1);
                                                arrayList8.add(lazyGridMeasuredItem12);
                                                lazyGridItemPlacementAnimator3.b(lazyGridMeasuredItem12);
                                                i64++;
                                                size11 = i152;
                                            }
                                            arrayList7.clear();
                                            arrayList6.clear();
                                            arrayList12.clear();
                                            arrayList4.clear();
                                            mutableScatterSet3.d();
                                            i43 = i11;
                                            if (i43 == i17 - 1) {
                                                z7 = true;
                                            } else {
                                                z7 = true;
                                            }
                                            MeasureResult measureResult2 = (MeasureResult) function3.g(Integer.valueOf(i35), Integer.valueOf(i36), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$5
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object i(Object obj9) {
                                                    ItemInfo itemInfo4;
                                                    LazyLayoutAnimation[] lazyLayoutAnimationArr6;
                                                    char c;
                                                    int i1410;
                                                    int i1411;
                                                    Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj9;
                                                    ArrayList arrayList18 = arrayList8;
                                                    int size16 = arrayList18.size();
                                                    int i1412 = 0;
                                                    while (i1412 < size16) {
                                                        LazyGridMeasuredItem lazyGridMeasuredItem13 = (LazyGridMeasuredItem) arrayList18.get(i1412);
                                                        boolean z15 = lazyGridMeasuredItem13.c;
                                                        List list8 = lazyGridMeasuredItem13.i;
                                                        if (lazyGridMeasuredItem13.o == Integer.MIN_VALUE) {
                                                            j.x("position() should be called first");
                                                            return null;
                                                        }
                                                        int size17 = list8.size();
                                                        int i1413 = 0;
                                                        while (i1413 < size17) {
                                                            Placeable placeable = (Placeable) list8.get(i1413);
                                                            int i1414 = lazyGridMeasuredItem13.p - (lazyGridMeasuredItem13.c ? placeable.g : placeable.f);
                                                            int i1415 = lazyGridMeasuredItem13.q;
                                                            int i1416 = i1412;
                                                            long jA3 = lazyGridMeasuredItem13.r;
                                                            LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator8 = lazyGridMeasuredItem13.l;
                                                            Object obj10 = lazyGridMeasuredItem13.b;
                                                            MutableScatterMap mutableScatterMap2 = lazyGridItemPlacementAnimator8.a;
                                                            LazyLayoutAnimation lazyLayoutAnimation5 = (mutableScatterMap2.c() || (itemInfo4 = (ItemInfo) mutableScatterMap2.b(obj10)) == null || (lazyLayoutAnimationArr6 = itemInfo4.c) == null) ? null : lazyLayoutAnimationArr6[i1413];
                                                            if (lazyLayoutAnimation5 != null) {
                                                                c = ' ';
                                                                long j13 = ((IntOffset) lazyLayoutAnimation5.g.getF()).a;
                                                                LazyLayoutAnimation lazyLayoutAnimation6 = lazyLayoutAnimation5;
                                                                long jA4 = IntOffsetKt.a(((int) (j13 >> 32)) + ((int) (jA3 >> 32)), ((int) (jA3 & 4294967295L)) + ((int) (j13 & 4294967295L)));
                                                                if ((lazyGridMeasuredItem13.c(jA3) <= i1414 && lazyGridMeasuredItem13.c(jA4) <= i1414) || (lazyGridMeasuredItem13.c(jA3) >= i1415 && lazyGridMeasuredItem13.c(jA4) >= i1415)) {
                                                                    lazyLayoutAnimation6.a();
                                                                }
                                                                jA3 = jA4;
                                                            } else {
                                                                c = ' ';
                                                            }
                                                            if (lazyGridMeasuredItem13.e) {
                                                                int i1417 = IntOffset.c;
                                                                if (z15) {
                                                                    i1410 = (int) (jA3 >> c);
                                                                } else {
                                                                    i1410 = (lazyGridMeasuredItem13.o - ((int) (jA3 >> c))) - (z15 ? placeable.g : placeable.f);
                                                                }
                                                                if (z15) {
                                                                    i1411 = (lazyGridMeasuredItem13.o - ((int) (jA3 & 4294967295L))) - (z15 ? placeable.g : placeable.f);
                                                                } else {
                                                                    i1411 = (int) (jA3 & 4294967295L);
                                                                }
                                                                jA3 = IntOffsetKt.a(i1410, i1411);
                                                            }
                                                            long j14 = lazyGridMeasuredItem13.j;
                                                            int i1418 = IntOffset.c;
                                                            long jA5 = IntOffsetKt.a(((int) (jA3 >> c)) + ((int) (j14 >> c)), ((int) (jA3 & 4294967295L)) + ((int) (j14 & 4294967295L)));
                                                            if (z15) {
                                                                placementScope = placementScope;
                                                                Placeable.PlacementScope.m(placementScope, placeable, jA5, null, 6);
                                                            } else {
                                                                placementScope = placementScope;
                                                                Placeable.PlacementScope.i(placementScope, placeable, jA5, null, 6);
                                                            }
                                                            i1413++;
                                                            arrayList18 = arrayList18;
                                                            i1412 = i1416;
                                                        }
                                                        i1412++;
                                                    }
                                                    mutableState.getF();
                                                    return Unit.a;
                                                }
                                            });
                                            if (list3.isEmpty()) {
                                                ArrayList arrayList18 = new ArrayList(arrayList8.size());
                                                size6 = arrayList8.size();
                                                i44 = 0;
                                                while (i44 < size6) {
                                                    Object obj9 = arrayList8.get(i44);
                                                    i45 = ((LazyGridMeasuredItem) obj9).a;
                                                    i46 = i15;
                                                    if (i46 > i45) {
                                                    }
                                                    i44++;
                                                    i15 = i46;
                                                }
                                                arrayList9 = arrayList18;
                                            } else {
                                                ArrayList arrayList19 = new ArrayList(arrayList8.size());
                                                size6 = arrayList8.size();
                                                i44 = 0;
                                                while (i44 < size6) {
                                                    Object obj10 = arrayList8.get(i44);
                                                    i45 = ((LazyGridMeasuredItem) obj10).a;
                                                    i46 = i15;
                                                    if (i46 > i45) {
                                                    }
                                                    i44++;
                                                    i15 = i46;
                                                }
                                                arrayList9 = arrayList19;
                                            }
                                            if (z9) {
                                                orientation = orientation3;
                                            } else {
                                                orientation = orientation2;
                                            }
                                            lazyGridMeasureResult = new LazyGridMeasureResult(lazyGridMeasuredLine, i21, z7, f, measureResult2, z14, arrayList9, i105, i28, i17, orientation, i93, iB5);
                                        }
                                    } else {
                                        lazyGridMeasuredLine = lazyGridMeasuredLine2;
                                    }
                                    size = list6.size();
                                    i11 = i124;
                                    arrayList = null;
                                    i12 = 0;
                                    while (true) {
                                        i13 = r1.c;
                                        i14 = i10;
                                        lazyGridSpanLayoutProvider = r16.f;
                                        if (i12 < size) {
                                            break;
                                            break;
                                        }
                                        int i1210 = size;
                                        List list8 = list6;
                                        int i1211 = i12;
                                        iIntValue2 = ((Number) list8.get(i12)).intValue();
                                        if (iIntValue2 < 0) {
                                        }
                                        i12 = i1211 + 1;
                                        i123 = i123;
                                        i10 = i14;
                                        iH2 = iH2;
                                        f3 = f3;
                                        list6 = list8;
                                        size = i1210;
                                    }
                                    f = f3;
                                    int i1212 = iH2;
                                    list = list6;
                                    i15 = i123;
                                    if (arrayList == null) {
                                        list2 = emptyList;
                                    } else {
                                        list2 = arrayList;
                                    }
                                    size2 = list.size();
                                    arrayList2 = null;
                                    i16 = 0;
                                    while (i16 < size2) {
                                        int i1213 = size2;
                                        iIntValue = ((Number) list.get(i16)).intValue();
                                        int i1214 = i16;
                                        if (i11 + 1 > iIntValue) {
                                        }
                                        i16 = i1214 + 1;
                                        size2 = i1213;
                                        lazyGridSpanLayoutProvider = lazyGridSpanLayoutProvider;
                                        i95 = i95;
                                        lazyGridItemPlacementAnimator6 = lazyGridItemPlacementAnimator6;
                                    }
                                    LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator8 = lazyGridItemPlacementAnimator6;
                                    i17 = i95;
                                    if (arrayList2 == null) {
                                        arrayList2 = emptyList;
                                    }
                                    if (i94 <= 0) {
                                        i18 = arrayDeque2.h;
                                        i19 = i14;
                                        i20 = 0;
                                        while (i20 < i18) {
                                            int i1310 = ((LazyGridMeasuredLine) arrayDeque2.get(i20)).h;
                                            if (i19 != 0) {
                                                break;
                                            }
                                            break;
                                        }
                                        i21 = i19;
                                    } else {
                                        i18 = arrayDeque2.h;
                                        i19 = i14;
                                        i20 = 0;
                                        while (i20 < i18) {
                                            int i1311 = ((LazyGridMeasuredLine) arrayDeque2.get(i20)).h;
                                            if (i19 != 0) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                        }
                                        i21 = i19;
                                    }
                                    if (z9) {
                                        iF2 = Constraints.i(jH);
                                    } else {
                                        iF2 = ConstraintsKt.f(jH, i8);
                                    }
                                    i22 = iF2;
                                    if (z9) {
                                        iH = ConstraintsKt.e(jH, i8);
                                    } else {
                                        iH = Constraints.h(jH);
                                    }
                                    i23 = iH;
                                    if (z9) {
                                        i24 = i23;
                                    } else {
                                        i24 = i22;
                                    }
                                    i25 = i1212;
                                    if (i8 < Math.min(i24, i25)) {
                                        i26 = i7;
                                    } else {
                                        i26 = 0;
                                    }
                                    if (i26 == 0) {
                                    }
                                    h = arrayDeque2.getH();
                                    i27 = 0;
                                    length = 0;
                                    while (i27 < h) {
                                        length += ((LazyGridMeasuredLine) arrayDeque2.get(i27)).b.length;
                                        i27++;
                                        i107 = i107;
                                    }
                                    i28 = i107;
                                    arrayList3 = new ArrayList(length);
                                    if (i26 == 0) {
                                        if (list2.isEmpty()) {
                                        }
                                        j.x("no items");
                                        return null;
                                    }
                                    i15 = i15;
                                    z6 = false;
                                    i8 = i8;
                                    i11 = i11;
                                    size3 = list2.size() - 1;
                                    if (size3 >= 0) {
                                        i37 = i122;
                                        while (true) {
                                            i38 = size3 - 1;
                                            LazyGridMeasuredItem lazyGridMeasuredItem13 = (LazyGridMeasuredItem) list2.get(size3);
                                            i39 = i37 - lazyGridMeasuredItem13.n;
                                            int i1312 = i22;
                                            int i1313 = i23;
                                            lazyGridMeasuredItem13.d(i39, 0, i1312, i1313, -1, -1);
                                            i29 = i1312;
                                            i30 = i1313;
                                            arrayList3.add(lazyGridMeasuredItem13);
                                            if (i38 < 0) {
                                                break;
                                                break;
                                            }
                                            i22 = i29;
                                            i23 = i30;
                                            size3 = i38;
                                            i37 = i39;
                                        }
                                    } else {
                                        i29 = i22;
                                        i30 = i23;
                                    }
                                    h2 = arrayDeque2.getH();
                                    i31 = i122;
                                    while (i32 < h2) {
                                        LazyGridMeasuredLine lazyGridMeasuredLine6 = (LazyGridMeasuredLine) arrayDeque2.get(i32);
                                        List listAsList3 = Arrays.asList(lazyGridMeasuredLine6.a(i31, i29, i30));
                                        listAsList3.getClass();
                                        arrayList3.addAll(listAsList3);
                                        i31 += lazyGridMeasuredLine6.h;
                                    }
                                    size4 = arrayList2.size();
                                    i33 = i31;
                                    i34 = 0;
                                    while (i34 < size4) {
                                        LazyGridMeasuredItem lazyGridMeasuredItem14 = (LazyGridMeasuredItem) arrayList2.get(i34);
                                        int i1314 = i29;
                                        int i1315 = i30;
                                        lazyGridMeasuredItem14.d(i33, 0, i1314, i1315, -1, -1);
                                        arrayList3.add(lazyGridMeasuredItem14);
                                        i33 += lazyGridMeasuredItem14.n;
                                        i34++;
                                        i29 = i1314;
                                        i30 = i1315;
                                    }
                                    i35 = i29;
                                    i36 = i30;
                                    i40 = (int) f;
                                    lazyGridItemPlacementAnimator = lazyGridItemPlacementAnimator8;
                                    arrayList4 = lazyGridItemPlacementAnimator.h;
                                    mutableScatterMap = lazyGridItemPlacementAnimator.a;
                                    arrayList5 = lazyGridItemPlacementAnimator.g;
                                    arrayList6 = lazyGridItemPlacementAnimator.f;
                                    arrayList7 = lazyGridItemPlacementAnimator.e;
                                    mutableScatterSet = lazyGridItemPlacementAnimator.d;
                                    size5 = arrayList3.size();
                                    list3 = list2;
                                    i41 = 0;
                                    while (true) {
                                        if (i41 < size5) {
                                            i86 = size5;
                                            lazyGridMeasuredItem5 = (LazyGridMeasuredItem) arrayList3.get(i41);
                                            i87 = i41;
                                            size15 = lazyGridMeasuredItem5.i.size();
                                            list4 = arrayList2;
                                            i88 = 0;
                                            while (true) {
                                                if (i88 < size15) {
                                                    i89 = size15;
                                                    v3 = ((Placeable) lazyGridMeasuredItem5.i.get(i88)).getV();
                                                    lazyGridMeasuredItem6 = lazyGridMeasuredItem5;
                                                    if (v3 instanceof LazyLayoutAnimationSpecsNode) {
                                                        lazyLayoutAnimationSpecsNode3 = (LazyLayoutAnimationSpecsNode) v3;
                                                    } else {
                                                        lazyLayoutAnimationSpecsNode3 = null;
                                                    }
                                                    if (lazyLayoutAnimationSpecsNode3 != null) {
                                                        i88++;
                                                        size15 = i89;
                                                        lazyGridMeasuredItem5 = lazyGridMeasuredItem6;
                                                    }
                                                } else {
                                                    i41 = i87 + 1;
                                                    size5 = i86;
                                                    arrayList2 = list4;
                                                }
                                            }
                                        } else {
                                            list4 = arrayList2;
                                            if (mutableScatterMap.c()) {
                                                mutableScatterMap.d();
                                                lazyGridItemPlacementAnimator.b = LazyLayoutKeyIndexMap.Empty.a;
                                                lazyGridItemPlacementAnimator.c = -1;
                                                arrayList8 = arrayList3;
                                                i42 = i25;
                                            }
                                            i43 = i11;
                                            if (i43 == i17 - 1) {
                                                z7 = true;
                                            } else {
                                                z7 = true;
                                            }
                                            MeasureResult measureResult3 = (MeasureResult) function3.g(Integer.valueOf(i35), Integer.valueOf(i36), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$5
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object i(Object obj11) {
                                                    ItemInfo itemInfo4;
                                                    LazyLayoutAnimation[] lazyLayoutAnimationArr6;
                                                    char c;
                                                    int i1410;
                                                    int i1411;
                                                    Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj11;
                                                    ArrayList arrayList110 = arrayList8;
                                                    int size16 = arrayList110.size();
                                                    int i1412 = 0;
                                                    while (i1412 < size16) {
                                                        LazyGridMeasuredItem lazyGridMeasuredItem15 = (LazyGridMeasuredItem) arrayList110.get(i1412);
                                                        boolean z15 = lazyGridMeasuredItem15.c;
                                                        List list9 = lazyGridMeasuredItem15.i;
                                                        if (lazyGridMeasuredItem15.o == Integer.MIN_VALUE) {
                                                            j.x("position() should be called first");
                                                            return null;
                                                        }
                                                        int size17 = list9.size();
                                                        int i1413 = 0;
                                                        while (i1413 < size17) {
                                                            Placeable placeable = (Placeable) list9.get(i1413);
                                                            int i1414 = lazyGridMeasuredItem15.p - (lazyGridMeasuredItem15.c ? placeable.g : placeable.f);
                                                            int i1415 = lazyGridMeasuredItem15.q;
                                                            int i1416 = i1412;
                                                            long jA3 = lazyGridMeasuredItem15.r;
                                                            LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator9 = lazyGridMeasuredItem15.l;
                                                            Object obj12 = lazyGridMeasuredItem15.b;
                                                            MutableScatterMap mutableScatterMap2 = lazyGridItemPlacementAnimator9.a;
                                                            LazyLayoutAnimation lazyLayoutAnimation5 = (mutableScatterMap2.c() || (itemInfo4 = (ItemInfo) mutableScatterMap2.b(obj12)) == null || (lazyLayoutAnimationArr6 = itemInfo4.c) == null) ? null : lazyLayoutAnimationArr6[i1413];
                                                            if (lazyLayoutAnimation5 != null) {
                                                                c = ' ';
                                                                long j13 = ((IntOffset) lazyLayoutAnimation5.g.getF()).a;
                                                                LazyLayoutAnimation lazyLayoutAnimation6 = lazyLayoutAnimation5;
                                                                long jA4 = IntOffsetKt.a(((int) (j13 >> 32)) + ((int) (jA3 >> 32)), ((int) (jA3 & 4294967295L)) + ((int) (j13 & 4294967295L)));
                                                                if ((lazyGridMeasuredItem15.c(jA3) <= i1414 && lazyGridMeasuredItem15.c(jA4) <= i1414) || (lazyGridMeasuredItem15.c(jA3) >= i1415 && lazyGridMeasuredItem15.c(jA4) >= i1415)) {
                                                                    lazyLayoutAnimation6.a();
                                                                }
                                                                jA3 = jA4;
                                                            } else {
                                                                c = ' ';
                                                            }
                                                            if (lazyGridMeasuredItem15.e) {
                                                                int i1417 = IntOffset.c;
                                                                if (z15) {
                                                                    i1410 = (int) (jA3 >> c);
                                                                } else {
                                                                    i1410 = (lazyGridMeasuredItem15.o - ((int) (jA3 >> c))) - (z15 ? placeable.g : placeable.f);
                                                                }
                                                                if (z15) {
                                                                    i1411 = (lazyGridMeasuredItem15.o - ((int) (jA3 & 4294967295L))) - (z15 ? placeable.g : placeable.f);
                                                                } else {
                                                                    i1411 = (int) (jA3 & 4294967295L);
                                                                }
                                                                jA3 = IntOffsetKt.a(i1410, i1411);
                                                            }
                                                            long j14 = lazyGridMeasuredItem15.j;
                                                            int i1418 = IntOffset.c;
                                                            long jA5 = IntOffsetKt.a(((int) (jA3 >> c)) + ((int) (j14 >> c)), ((int) (jA3 & 4294967295L)) + ((int) (j14 & 4294967295L)));
                                                            if (z15) {
                                                                placementScope = placementScope;
                                                                Placeable.PlacementScope.m(placementScope, placeable, jA5, null, 6);
                                                            } else {
                                                                placementScope = placementScope;
                                                                Placeable.PlacementScope.i(placementScope, placeable, jA5, null, 6);
                                                            }
                                                            i1413++;
                                                            arrayList110 = arrayList110;
                                                            i1412 = i1416;
                                                        }
                                                        i1412++;
                                                    }
                                                    mutableState.getF();
                                                    return Unit.a;
                                                }
                                            });
                                            if (list3.isEmpty()) {
                                                ArrayList arrayList110 = new ArrayList(arrayList8.size());
                                                size6 = arrayList8.size();
                                                i44 = 0;
                                                while (i44 < size6) {
                                                    Object obj11 = arrayList8.get(i44);
                                                    i45 = ((LazyGridMeasuredItem) obj11).a;
                                                    i46 = i15;
                                                    if (i46 > i45) {
                                                    }
                                                    i44++;
                                                    i15 = i46;
                                                }
                                                arrayList9 = arrayList110;
                                            } else {
                                                ArrayList arrayList111 = new ArrayList(arrayList8.size());
                                                size6 = arrayList8.size();
                                                i44 = 0;
                                                while (i44 < size6) {
                                                    Object obj12 = arrayList8.get(i44);
                                                    i45 = ((LazyGridMeasuredItem) obj12).a;
                                                    i46 = i15;
                                                    if (i46 > i45) {
                                                    }
                                                    i44++;
                                                    i15 = i46;
                                                }
                                                arrayList9 = arrayList111;
                                            }
                                            if (z9) {
                                                orientation = orientation3;
                                            } else {
                                                orientation = orientation2;
                                            }
                                            lazyGridMeasureResult = new LazyGridMeasureResult(lazyGridMeasuredLine, i21, z7, f, measureResult3, z14, arrayList9, i105, i28, i17, orientation, i93, iB5);
                                        }
                                        i47 = lazyGridItemPlacementAnimator.c;
                                        lazyGridMeasuredItem = (LazyGridMeasuredItem) CollectionsKt.y(arrayList3);
                                        if (lazyGridMeasuredItem != null) {
                                            i48 = lazyGridMeasuredItem.a;
                                        } else {
                                            i48 = 0;
                                        }
                                        lazyGridItemPlacementAnimator.c = i48;
                                        lazyLayoutKeyIndexMap = lazyGridItemPlacementAnimator.b;
                                        lazyGridItemPlacementAnimator.b = r1.a.a();
                                        if (z9) {
                                            i49 = i36;
                                        } else {
                                            i49 = i35;
                                        }
                                        if (z9) {
                                            jA2 = IntOffsetKt.a(0, i40);
                                        } else {
                                            jA2 = IntOffsetKt.a(i40, 0);
                                        }
                                        objArr2 = mutableScatterMap.b;
                                        jArr = mutableScatterMap.a;
                                        length2 = jArr.length - 2;
                                        arrayList10 = arrayList5;
                                        if (length2 >= 0) {
                                            i83 = 0;
                                            while (true) {
                                                j9 = jArr[i83];
                                                i50 = i13;
                                                lazyGridItemPlacementAnimator2 = lazyGridItemPlacementAnimator;
                                                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    if (i83 != length2) {
                                                        break;
                                                        break;
                                                    }
                                                    i83++;
                                                    i13 = i50;
                                                    lazyGridItemPlacementAnimator = lazyGridItemPlacementAnimator2;
                                                } else {
                                                    i84 = 8 - ((~(i83 - length2)) >>> 31);
                                                    while (i85 < i84) {
                                                        if ((j9 & 255) < 128) {
                                                            mutableScatterSet.c(objArr2[(i83 << 3) + i85]);
                                                        }
                                                        j9 >>= 8;
                                                    }
                                                    if (i84 == 8) {
                                                        break;
                                                        break;
                                                    }
                                                    if (i83 != length2) {
                                                        break;
                                                        break;
                                                    }
                                                    i83++;
                                                    i13 = i50;
                                                    lazyGridItemPlacementAnimator = lazyGridItemPlacementAnimator2;
                                                }
                                            }
                                        } else {
                                            i50 = i13;
                                            lazyGridItemPlacementAnimator2 = lazyGridItemPlacementAnimator;
                                        }
                                        size7 = arrayList3.size();
                                        i51 = 0;
                                        while (i51 < size7) {
                                            lazyGridMeasuredItem4 = (LazyGridMeasuredItem) arrayList3.get(i51);
                                            obj7 = lazyGridMeasuredItem4.b;
                                            z8 = lazyGridMeasuredItem4.c;
                                            list5 = lazyGridMeasuredItem4.i;
                                            int i1410 = size7;
                                            i76 = lazyGridMeasuredItem4.d;
                                            mutableScatterSet.h(obj7);
                                            size12 = list5.size();
                                            int i1411 = i51;
                                            i77 = 0;
                                            while (true) {
                                                if (i77 < size12) {
                                                    arrayList3 = arrayList3;
                                                    mutableScatterSet = mutableScatterSet;
                                                    i47 = i47;
                                                    lazyGridItemPlacementAnimator4 = lazyGridItemPlacementAnimator2;
                                                    mutableScatterMap.h(obj7);
                                                    break;
                                                    break;
                                                }
                                                i78 = size12;
                                                v = ((Placeable) list5.get(i77)).getV();
                                                i79 = i77;
                                                if (v instanceof LazyLayoutAnimationSpecsNode) {
                                                    lazyLayoutAnimationSpecsNode = (LazyLayoutAnimationSpecsNode) v;
                                                } else {
                                                    lazyLayoutAnimationSpecsNode = null;
                                                }
                                                if (lazyLayoutAnimationSpecsNode != null) {
                                                    itemInfo2 = (ItemInfo) mutableScatterMap.b(obj7);
                                                    if (itemInfo2 == null) {
                                                        i47 = i47;
                                                        lazyLayoutAnimationArr2 = itemInfo2.c;
                                                        length5 = lazyLayoutAnimationArr2.length;
                                                        i80 = 0;
                                                        while (i80 < length5) {
                                                            LazyLayoutAnimation[] lazyLayoutAnimationArr6 = lazyLayoutAnimationArr2;
                                                            lazyLayoutAnimation2 = lazyLayoutAnimationArr6[i80];
                                                            if (lazyLayoutAnimation2 != null) {
                                                                i81 = i80;
                                                                arrayList14 = arrayList3;
                                                                mutableScatterSet4 = mutableScatterSet;
                                                                if (!IntOffset.b(lazyLayoutAnimation2.d, LazyLayoutAnimation.k)) {
                                                                    long j13 = lazyLayoutAnimation2.d;
                                                                    lazyLayoutAnimation2.d = IntOffsetKt.a(((int) (j13 >> 32)) + ((int) (jA2 >> 32)), ((int) (jA2 & 4294967295L)) + ((int) (j13 & 4294967295L)));
                                                                }
                                                            } else {
                                                                arrayList14 = arrayList3;
                                                                mutableScatterSet4 = mutableScatterSet;
                                                                i81 = i80;
                                                            }
                                                            i80 = i81 + 1;
                                                            lazyLayoutAnimationArr2 = lazyLayoutAnimationArr6;
                                                            arrayList3 = arrayList14;
                                                            mutableScatterSet = mutableScatterSet4;
                                                        }
                                                        arrayList3 = arrayList3;
                                                        mutableScatterSet = mutableScatterSet;
                                                        itemInfo2.a = i76;
                                                        j3 = lazyGridMeasuredItem4.r;
                                                        int i1412 = IntOffset.c;
                                                        if (z8) {
                                                            j4 = j3 >> 32;
                                                        } else {
                                                            j4 = j3 & 4294967295L;
                                                        }
                                                        itemInfo2.b = (int) j4;
                                                        lazyGridItemPlacementAnimator4 = lazyGridItemPlacementAnimator2;
                                                        lazyGridItemPlacementAnimator4.b(lazyGridMeasuredItem4);
                                                        break;
                                                        break;
                                                    }
                                                    j5 = lazyGridMeasuredItem4.r;
                                                    int i1413 = IntOffset.c;
                                                    if (z8) {
                                                        j6 = j5 >> 32;
                                                    } else {
                                                        j6 = j5 & 4294967295L;
                                                    }
                                                    int i1414 = (int) j6;
                                                    itemInfo3 = new ItemInfo();
                                                    itemInfo3.a = i76;
                                                    itemInfo3.b = i1414;
                                                    itemInfo3.c = LazyGridItemPlacementAnimatorKt.a;
                                                    size13 = list5.size();
                                                    length6 = itemInfo3.c.length;
                                                    while (true) {
                                                        lazyLayoutAnimationArr3 = itemInfo3.c;
                                                        if (size13 < length6) {
                                                            break;
                                                            break;
                                                        }
                                                        lazyLayoutAnimation4 = lazyLayoutAnimationArr3[size13];
                                                        if (lazyLayoutAnimation4 != null) {
                                                            lazyLayoutAnimation4.f();
                                                        }
                                                        size13++;
                                                    }
                                                    if (lazyLayoutAnimationArr3.length != list5.size()) {
                                                        itemInfo3.c = (LazyLayoutAnimation[]) Arrays.copyOf(itemInfo3.c, list5.size());
                                                    }
                                                    size14 = list5.size();
                                                    i82 = 0;
                                                    while (i82 < size14) {
                                                        v2 = ((Placeable) list5.get(i82)).getV();
                                                        int i1415 = size14;
                                                        if (v2 instanceof LazyLayoutAnimationSpecsNode) {
                                                            lazyLayoutAnimationSpecsNode2 = (LazyLayoutAnimationSpecsNode) v2;
                                                        } else {
                                                            lazyLayoutAnimationSpecsNode2 = null;
                                                        }
                                                        lazyLayoutAnimationArr4 = itemInfo3.c;
                                                        if (lazyLayoutAnimationSpecsNode2 == null) {
                                                            lazyLayoutAnimation3 = lazyLayoutAnimationArr4[i82];
                                                            if (lazyLayoutAnimation3 != null) {
                                                                lazyLayoutAnimation3.f();
                                                            }
                                                            itemInfo3.c[i82] = null;
                                                        } else {
                                                            if (lazyLayoutAnimationArr4[i82] == null) {
                                                                itemInfo3.c[i82] = new LazyLayoutAnimation(contextScope);
                                                            }
                                                            i82++;
                                                            size14 = i1415;
                                                            list5 = list5;
                                                        }
                                                        i82++;
                                                        size14 = i1415;
                                                        list5 = list5;
                                                    }
                                                    mutableScatterMap.j(obj7, itemInfo3);
                                                    iC5 = lazyLayoutKeyIndexMap.c(obj7);
                                                    if (iC5 != -1) {
                                                        j7 = lazyGridMeasuredItem4.r;
                                                        int i1416 = IntOffset.c;
                                                        if (z8) {
                                                            j8 = j7 & 4294967295L;
                                                        } else {
                                                            j8 = j7 >> 32;
                                                        }
                                                        LazyGridItemPlacementAnimator.a(lazyGridMeasuredItem4, (int) j8, itemInfo3);
                                                    } else {
                                                        j7 = lazyGridMeasuredItem4.r;
                                                        int i1417 = IntOffset.c;
                                                        if (z8) {
                                                            j8 = j7 & 4294967295L;
                                                        } else {
                                                            j8 = j7 >> 32;
                                                        }
                                                        LazyGridItemPlacementAnimator.a(lazyGridMeasuredItem4, (int) j8, itemInfo3);
                                                    }
                                                    lazyGridItemPlacementAnimator4 = lazyGridItemPlacementAnimator2;
                                                    break;
                                                    break;
                                                }
                                                i77 = i79 + 1;
                                                size12 = i78;
                                                list5 = list5;
                                                arrayList3 = arrayList3;
                                            }
                                            i51 = i1411 + 1;
                                            lazyGridItemPlacementAnimator2 = lazyGridItemPlacementAnimator4;
                                            i47 = i47;
                                            size7 = i1410;
                                            i25 = i25;
                                            arrayList3 = arrayList3;
                                            mutableScatterSet = mutableScatterSet;
                                        }
                                        arrayList11 = arrayList3;
                                        MutableScatterSet mutableScatterSet6 = mutableScatterSet;
                                        i42 = i25;
                                        lazyGridItemPlacementAnimator3 = lazyGridItemPlacementAnimator2;
                                        if (arrayList7.size() > i7) {
                                            CollectionsKt.Z(arrayList7, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$1
                                                @Override // java.util.Comparator
                                                public final int compare(Object obj13, Object obj14) {
                                                    Object obj15 = ((LazyGridMeasuredItem) obj14).b;
                                                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap;
                                                    return ComparisonsKt.a(Integer.valueOf(lazyLayoutKeyIndexMap2.c(obj15)), Integer.valueOf(lazyLayoutKeyIndexMap2.c(((LazyGridMeasuredItem) obj13).b)));
                                                }
                                            });
                                        }
                                        size8 = arrayList7.size();
                                        iMax = 0;
                                        i52 = 0;
                                        i53 = -1;
                                        while (i54 < size8) {
                                            lazyGridMeasuredItem3 = (LazyGridMeasuredItem) arrayList7.get(i54);
                                            if (z9) {
                                                i75 = lazyGridMeasuredItem3.s;
                                            } else {
                                                i75 = lazyGridMeasuredItem3.t;
                                            }
                                            if (i75 == -1) {
                                                i52 += iMax;
                                                iMax = lazyGridMeasuredItem3.m;
                                                i53 = i75;
                                            } else {
                                                i52 += iMax;
                                                iMax = lazyGridMeasuredItem3.m;
                                                i53 = i75;
                                            }
                                            int i1418 = (0 - i52) - lazyGridMeasuredItem3.m;
                                            Object objB6 = mutableScatterMap.b(lazyGridMeasuredItem3.b);
                                            objB6.getClass();
                                            LazyGridItemPlacementAnimator.a(lazyGridMeasuredItem3, i1418, (ItemInfo) objB6);
                                            lazyGridItemPlacementAnimator3.b(lazyGridMeasuredItem3);
                                        }
                                        if (arrayList6.size() > 1) {
                                            CollectionsKt.Z(arrayList6, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$1
                                                @Override // java.util.Comparator
                                                public final int compare(Object obj13, Object obj14) {
                                                    Object obj15 = ((LazyGridMeasuredItem) obj13).b;
                                                    LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap;
                                                    return ComparisonsKt.a(Integer.valueOf(lazyLayoutKeyIndexMap2.c(obj15)), Integer.valueOf(lazyLayoutKeyIndexMap2.c(((LazyGridMeasuredItem) obj14).b)));
                                                }
                                            });
                                        }
                                        size9 = arrayList6.size();
                                        iMax2 = 0;
                                        i55 = 0;
                                        i56 = -1;
                                        while (i57 < size9) {
                                            lazyGridMeasuredItem2 = (LazyGridMeasuredItem) arrayList6.get(i57);
                                            if (z9) {
                                                i74 = lazyGridMeasuredItem2.s;
                                            } else {
                                                i74 = lazyGridMeasuredItem2.t;
                                            }
                                            if (i74 == -1) {
                                                i55 += iMax2;
                                                iMax2 = lazyGridMeasuredItem2.m;
                                                i56 = i74;
                                            } else {
                                                i55 += iMax2;
                                                iMax2 = lazyGridMeasuredItem2.m;
                                                i56 = i74;
                                            }
                                            Object objB7 = mutableScatterMap.b(lazyGridMeasuredItem2.b);
                                            objB7.getClass();
                                            LazyGridItemPlacementAnimator.a(lazyGridMeasuredItem2, i49 + i55, (ItemInfo) objB7);
                                            lazyGridItemPlacementAnimator3.b(lazyGridMeasuredItem2);
                                        }
                                        mutableScatterSet2 = mutableScatterSet6;
                                        objArr3 = mutableScatterSet2.b;
                                        jArr2 = mutableScatterSet2.a;
                                        length3 = jArr2.length - 2;
                                        if (length3 >= 0) {
                                            i66 = 0;
                                            while (true) {
                                                j = jArr2[i66];
                                                objArr4 = objArr3;
                                                mutableScatterSet3 = mutableScatterSet2;
                                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    i68 = 8 - ((~(i66 - length3)) >>> 31);
                                                    i69 = 0;
                                                    while (i69 < i68) {
                                                        if ((j & 255) < 128) {
                                                            obj6 = objArr4[(i66 << 3) + i69];
                                                            Object objB8 = mutableScatterMap.b(obj6);
                                                            objB8.getClass();
                                                            i70 = i69;
                                                            itemInfo = (ItemInfo) objB8;
                                                            jArr4 = jArr2;
                                                            iC4 = lazyGridItemPlacementAnimator3.b.c(obj6);
                                                            j2 = j;
                                                            if (iC4 == -1) {
                                                                mutableScatterMap.h(obj6);
                                                                objArr6 = objArr4;
                                                                i71 = i50;
                                                            } else {
                                                                i72 = itemInfo.a;
                                                                if (z9) {
                                                                    jD = Constraints.Companion.e(i72);
                                                                } else {
                                                                    jD = Constraints.Companion.d(i72);
                                                                }
                                                                objArr6 = objArr4;
                                                                i71 = i50;
                                                                lazyGridMeasuredItemB = r1.b(iC4, i71, jD);
                                                                lazyGridMeasuredItemB.u = true;
                                                                lazyLayoutAnimationArr = itemInfo.c;
                                                                length4 = lazyLayoutAnimationArr.length;
                                                                i73 = 0;
                                                                while (true) {
                                                                    if (i73 < length4) {
                                                                        lazyLayoutAnimation = lazyLayoutAnimationArr[i73];
                                                                        int i1419 = i73;
                                                                        if (lazyLayoutAnimation == null) {
                                                                        }
                                                                        i73 = i1419 + 1;
                                                                        length4 = length4;
                                                                    } else {
                                                                        if (iC4 == lazyLayoutKeyIndexMap.c(obj6)) {
                                                                            mutableScatterMap.h(obj6);
                                                                        }
                                                                        j = j2 >> 8;
                                                                        arrayList10 = arrayList13;
                                                                        i50 = i71;
                                                                        i69 = i70 + 1;
                                                                        jArr2 = jArr4;
                                                                        objArr4 = objArr6;
                                                                    }
                                                                    if (iC4 < lazyGridItemPlacementAnimator3.c) {
                                                                        arrayList13 = arrayList10;
                                                                        arrayList13.add(lazyGridMeasuredItemB);
                                                                    } else {
                                                                        arrayList13 = arrayList10;
                                                                        arrayList4.add(lazyGridMeasuredItemB);
                                                                    }
                                                                    j = j2 >> 8;
                                                                    arrayList10 = arrayList13;
                                                                    i50 = i71;
                                                                    i69 = i70 + 1;
                                                                    jArr2 = jArr4;
                                                                    objArr4 = objArr6;
                                                                }
                                                            }
                                                        } else {
                                                            i70 = i69;
                                                            jArr4 = jArr2;
                                                            j2 = j;
                                                            objArr6 = objArr4;
                                                            i71 = i50;
                                                        }
                                                        arrayList13 = arrayList10;
                                                        j = j2 >> 8;
                                                        arrayList10 = arrayList13;
                                                        i50 = i71;
                                                        i69 = i70 + 1;
                                                        jArr2 = jArr4;
                                                        objArr4 = objArr6;
                                                    }
                                                    jArr3 = jArr2;
                                                    objArr5 = objArr4;
                                                    i67 = i50;
                                                    arrayList12 = arrayList10;
                                                    if (i68 == 8) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    jArr3 = jArr2;
                                                    objArr5 = objArr4;
                                                    i67 = i50;
                                                    arrayList12 = arrayList10;
                                                }
                                                if (i66 != length3) {
                                                    break;
                                                    break;
                                                }
                                                i66++;
                                                objArr3 = objArr5;
                                                arrayList10 = arrayList12;
                                                i50 = i67;
                                                jArr2 = jArr3;
                                                mutableScatterSet2 = mutableScatterSet3;
                                            }
                                        } else {
                                            mutableScatterSet3 = mutableScatterSet2;
                                            arrayList12 = arrayList10;
                                        }
                                        if (arrayList12.size() > 1) {
                                            CollectionsKt.Z(arrayList12, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$2
                                                @Override // java.util.Comparator
                                                public final int compare(Object obj13, Object obj14) {
                                                    LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator9 = lazyGridItemPlacementAnimator3;
                                                    return ComparisonsKt.a(Integer.valueOf(lazyGridItemPlacementAnimator9.b.c(((LazyGridMeasuredItem) obj14).b)), Integer.valueOf(lazyGridItemPlacementAnimator9.b.c(((LazyGridMeasuredItem) obj13).b)));
                                                }
                                            });
                                        }
                                        size10 = arrayList12.size();
                                        i58 = -1;
                                        iMax3 = 0;
                                        i59 = 0;
                                        i60 = 0;
                                        while (i60 < size10) {
                                            LazyGridMeasuredItem lazyGridMeasuredItem15 = (LazyGridMeasuredItem) arrayList12.get(i60);
                                            int i153 = lazyGridMeasuredItem15.a;
                                            i65 = lazyGridMeasuredItem15.m;
                                            LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider5 = lazyGridSpanLayoutProvider3;
                                            iC3 = lazyGridSpanLayoutProvider5.c(i153);
                                            if (iC3 == -1) {
                                                i59 += iMax3;
                                                i58 = iC3;
                                                iMax3 = i65;
                                            } else {
                                                i59 += iMax3;
                                                i58 = iC3;
                                                iMax3 = i65;
                                            }
                                            Object objB9 = mutableScatterMap.b(lazyGridMeasuredItem15.b);
                                            objB9.getClass();
                                            lazyGridMeasuredItem15.d((0 - i59) - i65, ((ItemInfo) objB9).b, i35, i36, -1, -1);
                                            arrayList11.add(lazyGridMeasuredItem15);
                                            lazyGridItemPlacementAnimator3.b(lazyGridMeasuredItem15);
                                            i60++;
                                            lazyGridSpanLayoutProvider3 = lazyGridSpanLayoutProvider5;
                                        }
                                        lazyGridSpanLayoutProvider2 = lazyGridSpanLayoutProvider3;
                                        arrayList8 = arrayList11;
                                        if (arrayList4.size() > 1) {
                                            CollectionsKt.Z(arrayList4, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$2
                                                @Override // java.util.Comparator
                                                public final int compare(Object obj13, Object obj14) {
                                                    LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator9 = lazyGridItemPlacementAnimator3;
                                                    return ComparisonsKt.a(Integer.valueOf(lazyGridItemPlacementAnimator9.b.c(((LazyGridMeasuredItem) obj13).b)), Integer.valueOf(lazyGridItemPlacementAnimator9.b.c(((LazyGridMeasuredItem) obj14).b)));
                                                }
                                            });
                                        }
                                        size11 = arrayList4.size();
                                        i61 = -1;
                                        i62 = 0;
                                        i63 = 0;
                                        i64 = 0;
                                        while (i64 < size11) {
                                            LazyGridMeasuredItem lazyGridMeasuredItem16 = (LazyGridMeasuredItem) arrayList4.get(i64);
                                            int i154 = lazyGridMeasuredItem16.a;
                                            int iMax5 = lazyGridMeasuredItem16.m;
                                            iC2 = lazyGridSpanLayoutProvider2.c(i154);
                                            int i155 = size11;
                                            if (iC2 == -1) {
                                                i63 += i62;
                                                i61 = iC2;
                                            } else {
                                                i63 += i62;
                                                i61 = iC2;
                                            }
                                            i62 = iMax5;
                                            Object objB10 = mutableScatterMap.b(lazyGridMeasuredItem16.b);
                                            objB10.getClass();
                                            lazyGridMeasuredItem16.d(i49 + i63, ((ItemInfo) objB10).b, i35, i36, -1, -1);
                                            arrayList8.add(lazyGridMeasuredItem16);
                                            lazyGridItemPlacementAnimator3.b(lazyGridMeasuredItem16);
                                            i64++;
                                            size11 = i155;
                                        }
                                        arrayList7.clear();
                                        arrayList6.clear();
                                        arrayList12.clear();
                                        arrayList4.clear();
                                        mutableScatterSet3.d();
                                        i43 = i11;
                                        if (i43 == i17 - 1) {
                                            z7 = true;
                                        } else {
                                            z7 = true;
                                        }
                                        MeasureResult measureResult4 = (MeasureResult) function3.g(Integer.valueOf(i35), Integer.valueOf(i36), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$5
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object i(Object obj13) {
                                                ItemInfo itemInfo4;
                                                LazyLayoutAnimation[] lazyLayoutAnimationArr7;
                                                char c;
                                                int i14110;
                                                int i14111;
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj13;
                                                ArrayList arrayList112 = arrayList8;
                                                int size16 = arrayList112.size();
                                                int i14112 = 0;
                                                while (i14112 < size16) {
                                                    LazyGridMeasuredItem lazyGridMeasuredItem17 = (LazyGridMeasuredItem) arrayList112.get(i14112);
                                                    boolean z15 = lazyGridMeasuredItem17.c;
                                                    List list9 = lazyGridMeasuredItem17.i;
                                                    if (lazyGridMeasuredItem17.o == Integer.MIN_VALUE) {
                                                        j.x("position() should be called first");
                                                        return null;
                                                    }
                                                    int size17 = list9.size();
                                                    int i14113 = 0;
                                                    while (i14113 < size17) {
                                                        Placeable placeable = (Placeable) list9.get(i14113);
                                                        int i14114 = lazyGridMeasuredItem17.p - (lazyGridMeasuredItem17.c ? placeable.g : placeable.f);
                                                        int i14115 = lazyGridMeasuredItem17.q;
                                                        int i14116 = i14112;
                                                        long jA3 = lazyGridMeasuredItem17.r;
                                                        LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator9 = lazyGridMeasuredItem17.l;
                                                        Object obj14 = lazyGridMeasuredItem17.b;
                                                        MutableScatterMap mutableScatterMap2 = lazyGridItemPlacementAnimator9.a;
                                                        LazyLayoutAnimation lazyLayoutAnimation5 = (mutableScatterMap2.c() || (itemInfo4 = (ItemInfo) mutableScatterMap2.b(obj14)) == null || (lazyLayoutAnimationArr7 = itemInfo4.c) == null) ? null : lazyLayoutAnimationArr7[i14113];
                                                        if (lazyLayoutAnimation5 != null) {
                                                            c = ' ';
                                                            long j14 = ((IntOffset) lazyLayoutAnimation5.g.getF()).a;
                                                            LazyLayoutAnimation lazyLayoutAnimation6 = lazyLayoutAnimation5;
                                                            long jA4 = IntOffsetKt.a(((int) (j14 >> 32)) + ((int) (jA3 >> 32)), ((int) (jA3 & 4294967295L)) + ((int) (j14 & 4294967295L)));
                                                            if ((lazyGridMeasuredItem17.c(jA3) <= i14114 && lazyGridMeasuredItem17.c(jA4) <= i14114) || (lazyGridMeasuredItem17.c(jA3) >= i14115 && lazyGridMeasuredItem17.c(jA4) >= i14115)) {
                                                                lazyLayoutAnimation6.a();
                                                            }
                                                            jA3 = jA4;
                                                        } else {
                                                            c = ' ';
                                                        }
                                                        if (lazyGridMeasuredItem17.e) {
                                                            int i14117 = IntOffset.c;
                                                            if (z15) {
                                                                i14110 = (int) (jA3 >> c);
                                                            } else {
                                                                i14110 = (lazyGridMeasuredItem17.o - ((int) (jA3 >> c))) - (z15 ? placeable.g : placeable.f);
                                                            }
                                                            if (z15) {
                                                                i14111 = (lazyGridMeasuredItem17.o - ((int) (jA3 & 4294967295L))) - (z15 ? placeable.g : placeable.f);
                                                            } else {
                                                                i14111 = (int) (jA3 & 4294967295L);
                                                            }
                                                            jA3 = IntOffsetKt.a(i14110, i14111);
                                                        }
                                                        long j15 = lazyGridMeasuredItem17.j;
                                                        int i14118 = IntOffset.c;
                                                        long jA5 = IntOffsetKt.a(((int) (jA3 >> c)) + ((int) (j15 >> c)), ((int) (jA3 & 4294967295L)) + ((int) (j15 & 4294967295L)));
                                                        if (z15) {
                                                            placementScope = placementScope;
                                                            Placeable.PlacementScope.m(placementScope, placeable, jA5, null, 6);
                                                        } else {
                                                            placementScope = placementScope;
                                                            Placeable.PlacementScope.i(placementScope, placeable, jA5, null, 6);
                                                        }
                                                        i14113++;
                                                        arrayList112 = arrayList112;
                                                        i14112 = i14116;
                                                    }
                                                    i14112++;
                                                }
                                                mutableState.getF();
                                                return Unit.a;
                                            }
                                        });
                                        if (list3.isEmpty()) {
                                            ArrayList arrayList112 = new ArrayList(arrayList8.size());
                                            size6 = arrayList8.size();
                                            i44 = 0;
                                            while (i44 < size6) {
                                                Object obj13 = arrayList8.get(i44);
                                                i45 = ((LazyGridMeasuredItem) obj13).a;
                                                i46 = i15;
                                                if (i46 > i45) {
                                                }
                                                i44++;
                                                i15 = i46;
                                            }
                                            arrayList9 = arrayList112;
                                        } else {
                                            ArrayList arrayList113 = new ArrayList(arrayList8.size());
                                            size6 = arrayList8.size();
                                            i44 = 0;
                                            while (i44 < size6) {
                                                Object obj14 = arrayList8.get(i44);
                                                i45 = ((LazyGridMeasuredItem) obj14).a;
                                                i46 = i15;
                                                if (i46 > i45) {
                                                }
                                                i44++;
                                                i15 = i46;
                                            }
                                            arrayList9 = arrayList113;
                                        }
                                        if (z9) {
                                            orientation = orientation3;
                                        } else {
                                            orientation = orientation2;
                                        }
                                        lazyGridMeasureResult = new LazyGridMeasureResult(lazyGridMeasuredLine, i21, z7, f, measureResult4, z14, arrayList9, i105, i28, i17, orientation, i93, iB5);
                                    }
                                }
                                LazyGridMeasureResult lazyGridMeasureResult2 = lazyGridMeasureResult;
                                lazyGridState4.f(lazyGridMeasureResult2, false);
                                return lazyGridMeasureResult2;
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
                z4 = z2;
                kProperty0 = kProperty1;
                lazyGridState2 = lazyGridState;
                composerImplO.C(obj3);
            } else {
                lazyGridState2 = lazyGridState;
                obj3 = objF4;
                kProperty0 = kProperty1;
                z4 = z2;
            }
            composerImplO.T(r11);
            Function2 function2 = (Function2) obj3;
            composerImplO.T(r11);
            lazyGridState2.g = z4;
            Orientation orientation = z4 ? Orientation.f : Orientation.g;
            Modifier modifierA = LazyLayoutSemanticsKt.a(modifier.K(lazyGridState2.n).K(lazyGridState2.o), kProperty0, lazySemanticsKt$rememberLazyGridSemanticState$1$1, orientation, z3, z, composerImplO);
            KProperty0 kProperty2 = kProperty0;
            Modifier modifierA2 = ClipScrollableContainerKt.a(modifierA, orientation);
            composerImplO.e(2004349821);
            composerImplO.e(1157296644);
            boolean zI4 = composerImplO.I(lazyGridState2);
            Object objF5 = composerImplO.f();
            if (zI4 || objF5 == composer$Companion$Empty$1) {
                objF5 = new LazyGridBeyondBoundsState(lazyGridState2);
                composerImplO.C(objF5);
            }
            composerImplO.T(r11);
            composerImplO.T(false);
            LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = lazyGridState2.r;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.k;
            z5 = z;
            LazyGridState lazyGridState4 = lazyGridState2;
            Modifier modifierB = ScrollableKt.b(LazyLayoutBeyondBoundsModifierLocalKt.a(modifierA2, (LazyGridBeyondBoundsState) objF5, lazyLayoutBeyondBoundsInfo, z, (LayoutDirection) composerImplO.w(staticProvidableCompositionLocal), orientation, z3, composerImplO).K(overscrollEffectB.getS()), lazyGridState4, orientation, overscrollEffectB, z3, ScrollableDefaults.c((LayoutDirection) composerImplO.w(staticProvidableCompositionLocal), orientation, z5), flingBehavior, lazyGridState2.c);
            lazyGridState3 = lazyGridState4;
            composerImpl = composerImplO;
            LazyLayoutKt.a(kProperty2, modifierB, lazyGridState3.w, function2, composerImpl, 0);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            final boolean z6 = z4;
            final boolean z7 = z5;
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Number) obj5).intValue();
                    int iA = RecomposeScopeImplKt.a(i | 1);
                    int iA2 = RecomposeScopeImplKt.a(i2);
                    LazyGridKt.a(modifier, lazyGridState3, lazyGridSlotsProvider, paddingValues, z7, z6, flingBehavior, z3, vertical, horizontal, function1, (Composer) obj4, iA, iA2);
                    return Unit.a;
                }
            };
        }
    }
}
