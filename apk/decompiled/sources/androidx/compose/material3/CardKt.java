package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import defpackage.e3;
import defpackage.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CardKt {
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b9 A[PHI: r1 r2
  0x00b9: PHI (r1v15 int) = (r1v10 int), (r1v9 int), (r1v16 int) binds: [B:72:0x00c8, B:66:0x00b5, B:67:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x00b9: PHI (r2v9 androidx.compose.material3.CardElevation) = 
  (r2v5 androidx.compose.material3.CardElevation)
  (r2v4 androidx.compose.material3.CardElevation)
  (r2v4 androidx.compose.material3.CardElevation)
 binds: [B:72:0x00c8, B:66:0x00b5, B:67:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x013b  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void a(final Modifier modifier, final Shape shape, final CardColors cardColors, CardElevation cardElevation, BorderStroke borderStroke, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        int i3;
        CardElevation cardElevationB;
        final BorderStroke borderStroke2;
        BorderStroke borderStroke3;
        float f;
        Object objF;
        ComposerImpl composerImpl;
        final CardElevation cardElevation2;
        RecomposeScopeImpl recomposeScopeImplV;
        int i4;
        ComposerImpl composerImplO = composer.o(1179621553);
        if ((i & 6) == 0) {
            i3 = (composerImplO.I(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImplO.I(shape) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImplO.I(cardColors) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                cardElevationB = cardElevation;
                int i5 = composerImplO.I(cardElevationB) ? 2048 : 1024;
                i3 |= i5;
            } else {
                cardElevationB = cardElevation;
            }
            i3 |= i5;
        } else {
            cardElevationB = cardElevation;
        }
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((i & 24576) == 0) {
                borderStroke2 = borderStroke;
                i3 |= composerImplO.I(borderStroke2) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                if (composerImplO.k(composableLambdaImpl)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                i3 |= i4;
            }
            if ((74899 & i3) == 74898 || !composerImplO.r()) {
                composerImplO.n0();
                if ((i & 1) != 0 || composerImplO.Z()) {
                    if ((i2 & 8) != 0) {
                        cardElevationB = CardDefaults.b(63, composerImplO);
                        i3 &= -7169;
                    }
                    if (i6 != 0) {
                        borderStroke3 = null;
                    }
                    composerImplO.U();
                    long j = cardColors.a;
                    long j2 = cardColors.b;
                    f = cardElevationB.a;
                    composerImplO.e(-1763481333);
                    composerImplO.e(-1409178619);
                    composerImplO.e(-1409178567);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = SnapshotStateKt.e(new Dp(f), StructuralEqualityPolicy.a);
                        composerImplO.C(objF);
                    }
                    composerImplO.G();
                    composerImplO.G();
                    composerImplO.G();
                    composerImpl = composerImplO;
                    SurfaceKt.a(modifier, shape, j, j2, f, ((Dp) ((MutableState) objF).getF()).f, borderStroke3, ComposableLambdaKt.b(composerImplO, 664103990, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                                composer2.v();
                            } else {
                                composer2.e(-483455358);
                                MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer2);
                                composer2.e(-1323940314);
                                int p = composer2.getP();
                                PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                                ComposeUiNode.b.getClass();
                                Function0 function0 = ComposeUiNode.Companion.b;
                                ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(Modifier.Companion.f);
                                if (composer2.s() == null) {
                                    ComposablesKt.b();
                                    throw null;
                                }
                                composer2.q();
                                if (composer2.getO()) {
                                    composer2.t(function0);
                                } else {
                                    composer2.A();
                                }
                                Updater.a(composer2, measurePolicyA, ComposeUiNode.Companion.g);
                                Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                                Function2 function2 = ComposeUiNode.Companion.j;
                                if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                    e3.t(p, composer2, p, function2);
                                }
                                l.w(0, composableLambdaImplC, new SkippableUpdater(composer2), composer2, 2058660585);
                                composableLambdaImpl.g(ColumnScopeInstance.a, composer2, 6);
                                composer2.G();
                                composer2.H();
                                composer2.G();
                                composer2.G();
                            }
                            return Unit.a;
                        }
                    }), composerImpl, (i3 & 14) | 12582912 | (i3 & 112) | ((i3 << 6) & 3670016), 0);
                    borderStroke2 = borderStroke3;
                } else {
                    composerImplO.v();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                }
                borderStroke3 = borderStroke2;
                composerImplO.U();
                long j3 = cardColors.a;
                long j4 = cardColors.b;
                f = cardElevationB.a;
                composerImplO.e(-1763481333);
                composerImplO.e(-1409178619);
                composerImplO.e(-1409178567);
                objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    objF = SnapshotStateKt.e(new Dp(f), StructuralEqualityPolicy.a);
                    composerImplO.C(objF);
                }
                composerImplO.G();
                composerImplO.G();
                composerImplO.G();
                composerImpl = composerImplO;
                SurfaceKt.a(modifier, shape, j3, j4, f, ((Dp) ((MutableState) objF).getF()).f, borderStroke3, ComposableLambdaKt.b(composerImplO, 664103990, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                            composer2.v();
                        } else {
                            composer2.e(-483455358);
                            MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer2);
                            composer2.e(-1323940314);
                            int p = composer2.getP();
                            PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                            ComposeUiNode.b.getClass();
                            Function0 function0 = ComposeUiNode.Companion.b;
                            ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(Modifier.Companion.f);
                            if (composer2.s() == null) {
                                ComposablesKt.b();
                                throw null;
                            }
                            composer2.q();
                            if (composer2.getO()) {
                                composer2.t(function0);
                            } else {
                                composer2.A();
                            }
                            Updater.a(composer2, measurePolicyA, ComposeUiNode.Companion.g);
                            Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                            Function2 function2 = ComposeUiNode.Companion.j;
                            if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                                e3.t(p, composer2, p, function2);
                            }
                            l.w(0, composableLambdaImplC, new SkippableUpdater(composer2), composer2, 2058660585);
                            composableLambdaImpl.g(ColumnScopeInstance.a, composer2, 6);
                            composer2.G();
                            composer2.H();
                            composer2.G();
                            composer2.G();
                        }
                        return Unit.a;
                    }
                }), composerImpl, (i3 & 14) | 12582912 | (i3 & 112) | ((i3 << 6) & 3670016), 0);
                borderStroke2 = borderStroke3;
            } else {
                composerImplO.v();
                composerImpl = composerImplO;
            }
            cardElevation2 = cardElevationB;
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        CardKt.a(modifier, shape, cardColors, cardElevation2, borderStroke2, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 24576;
        borderStroke2 = borderStroke;
        if ((196608 & i) == 0) {
            if (composerImplO.k(composableLambdaImpl)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i3 |= i4;
        }
        if ((74899 & i3) == 74898) {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    cardElevationB = CardDefaults.b(63, composerImplO);
                    i3 &= -7169;
                }
                if (i6 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke2;
                }
            } else {
                if ((i2 & 8) != 0) {
                    cardElevationB = CardDefaults.b(63, composerImplO);
                    i3 &= -7169;
                }
                if (i6 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke2;
                }
            }
            composerImplO.U();
            long j5 = cardColors.a;
            long j6 = cardColors.b;
            f = cardElevationB.a;
            composerImplO.e(-1763481333);
            composerImplO.e(-1409178619);
            composerImplO.e(-1409178567);
            objF = composerImplO.f();
            if (objF == Composer.Companion.a) {
                objF = SnapshotStateKt.e(new Dp(f), StructuralEqualityPolicy.a);
                composerImplO.C(objF);
            }
            composerImplO.G();
            composerImplO.G();
            composerImplO.G();
            composerImpl = composerImplO;
            SurfaceKt.a(modifier, shape, j5, j6, f, ((Dp) ((MutableState) objF).getF()).f, borderStroke3, ComposableLambdaKt.b(composerImplO, 664103990, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        composer2.e(-483455358);
                        MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function0 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(Modifier.Companion.f);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function0);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyA, ComposeUiNode.Companion.g);
                        Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function2 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function2);
                        }
                        l.w(0, composableLambdaImplC, new SkippableUpdater(composer2), composer2, 2058660585);
                        composableLambdaImpl.g(ColumnScopeInstance.a, composer2, 6);
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                    }
                    return Unit.a;
                }
            }), composerImpl, (i3 & 14) | 12582912 | (i3 & 112) | ((i3 << 6) & 3670016), 0);
            borderStroke2 = borderStroke3;
        } else {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    cardElevationB = CardDefaults.b(63, composerImplO);
                    i3 &= -7169;
                }
                if (i6 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke2;
                }
            } else {
                if ((i2 & 8) != 0) {
                    cardElevationB = CardDefaults.b(63, composerImplO);
                    i3 &= -7169;
                }
                if (i6 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke2;
                }
            }
            composerImplO.U();
            long j7 = cardColors.a;
            long j8 = cardColors.b;
            f = cardElevationB.a;
            composerImplO.e(-1763481333);
            composerImplO.e(-1409178619);
            composerImplO.e(-1409178567);
            objF = composerImplO.f();
            if (objF == Composer.Companion.a) {
                objF = SnapshotStateKt.e(new Dp(f), StructuralEqualityPolicy.a);
                composerImplO.C(objF);
            }
            composerImplO.G();
            composerImplO.G();
            composerImplO.G();
            composerImpl = composerImplO;
            SurfaceKt.a(modifier, shape, j7, j8, f, ((Dp) ((MutableState) objF).getF()).f, borderStroke3, ComposableLambdaKt.b(composerImplO, 664103990, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        composer2.e(-483455358);
                        MeasurePolicy measurePolicyA = ColumnKt.a(Arrangement.c, Alignment.Companion.k, composer2);
                        composer2.e(-1323940314);
                        int p = composer2.getP();
                        PersistentCompositionLocalMap persistentCompositionLocalMapZ = composer2.z();
                        ComposeUiNode.b.getClass();
                        Function0 function0 = ComposeUiNode.Companion.b;
                        ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(Modifier.Companion.f);
                        if (composer2.s() == null) {
                            ComposablesKt.b();
                            throw null;
                        }
                        composer2.q();
                        if (composer2.getO()) {
                            composer2.t(function0);
                        } else {
                            composer2.A();
                        }
                        Updater.a(composer2, measurePolicyA, ComposeUiNode.Companion.g);
                        Updater.a(composer2, persistentCompositionLocalMapZ, ComposeUiNode.Companion.f);
                        Function2 function2 = ComposeUiNode.Companion.j;
                        if (composer2.getO() || !Intrinsics.a(composer2.f(), Integer.valueOf(p))) {
                            e3.t(p, composer2, p, function2);
                        }
                        l.w(0, composableLambdaImplC, new SkippableUpdater(composer2), composer2, 2058660585);
                        composableLambdaImpl.g(ColumnScopeInstance.a, composer2, 6);
                        composer2.G();
                        composer2.H();
                        composer2.G();
                        composer2.G();
                    }
                    return Unit.a;
                }
            }), composerImpl, (i3 & 14) | 12582912 | (i3 & 112) | ((i3 << 6) & 3670016), 0);
            borderStroke2 = borderStroke3;
        }
        cardElevation2 = cardElevationB;
        recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    CardKt.a(modifier, shape, cardColors, cardElevation2, borderStroke2, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }
}
