package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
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
public final class IconButtonKt {
    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x0100  */
    /* JADX WARN: Code duplicated, block: B:69:0x0113  */
    /* JADX WARN: Code duplicated, block: B:72:0x0119  */
    /* JADX WARN: Code duplicated, block: B:73:0x011c  */
    /* JADX WARN: Code duplicated, block: B:77:0x013e  */
    /* JADX WARN: Code duplicated, block: B:81:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0171  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01da  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:99:0x021d  */
    public static final void a(final Function0 function0, Modifier modifier, boolean z, IconButtonColors iconButtonColors, MutableInteractionSource mutableInteractionSource, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        Modifier modifier3;
        ColorScheme colorSchemeA;
        IconButtonColors iconButtonColors2;
        long j;
        long j2;
        long jB;
        long j3;
        long j4;
        IconButtonColors iconButtonColors3;
        Object objF;
        MutableInteractionSource mutableInteractionSource2;
        int i7;
        IconButtonColors iconButtonColors4;
        boolean z3;
        long j5;
        int i8;
        Function0 function1;
        Function2 function2;
        long j6;
        final IconButtonColors iconButtonColors5;
        final Modifier modifier4;
        final MutableInteractionSource mutableInteractionSource3;
        final boolean z4;
        RecomposeScopeImpl recomposeScopeImplV;
        int i9;
        ComposerImpl composerImplO = composer.o(-1142896114);
        if ((i & 6) == 0) {
            i3 = (composerImplO.k(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerImplO.I(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (composerImplO.c(z2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    i3 |= 1024;
                }
                i6 = i3 | 24576;
                if ((196608 & i) == 0) {
                    if (composerImplO.k(composableLambdaImpl)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i6 |= i9;
                }
                if ((74899 & i6) == 74898 || !composerImplO.r()) {
                    composerImplO.n0();
                    if ((i & 1) != 0 || composerImplO.Z()) {
                        if (i10 != 0) {
                            modifier3 = Modifier.Companion.f;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        composerImplO.e(-1519621781);
                        colorSchemeA = MaterialTheme.a(composerImplO);
                        composerImplO.e(1437915677);
                        iconButtonColors2 = colorSchemeA.O;
                        if (iconButtonColors2 == null) {
                            long j7 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                            long j8 = Color.f;
                            iconButtonColors2 = new IconButtonColors(j8, j7, j8, Color.b(0.38f, j7));
                            colorSchemeA.O = iconButtonColors2;
                        }
                        j = iconButtonColors2.b;
                        composerImplO.T(false);
                        j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        if (Color.c(j, j2)) {
                            composerImplO.T(false);
                            iconButtonColors3 = iconButtonColors2;
                        } else {
                            jB = Color.b(0.38f, j2);
                            long j9 = iconButtonColors2.a;
                            long j10 = iconButtonColors2.c;
                            j3 = Color.g;
                            if (j2 == j3) {
                                j2 = j;
                            }
                            if (jB != j3) {
                                j4 = jB;
                            } else {
                                j4 = iconButtonColors2.d;
                            }
                            iconButtonColors3 = new IconButtonColors(j9, j2, j10, j4);
                            composerImplO.T(false);
                        }
                        int i11 = i6 & (-7169);
                        composerImplO.e(793644531);
                        objF = composerImplO.f();
                        if (objF == Composer.Companion.a) {
                            objF = InteractionSourceKt.a();
                            composerImplO.C(objF);
                        }
                        mutableInteractionSource2 = (MutableInteractionSource) objF;
                        composerImplO.T(false);
                        modifier2 = modifier3;
                        i7 = i11;
                        iconButtonColors4 = iconButtonColors3;
                    } else {
                        composerImplO.v();
                        mutableInteractionSource2 = mutableInteractionSource;
                        i7 = i6 & (-7169);
                        iconButtonColors4 = iconButtonColors;
                    }
                    z3 = z2;
                    composerImplO.U();
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = InteractiveComponentSizeKt.a;
                    Modifier modifierA = ClipKt.a(SizeKt.k(modifier2.K(MinimumInteractiveModifier.f), 40.0f), ShapesKt.a(ShapeKeyTokens.g, composerImplO));
                    if (z3) {
                        j5 = iconButtonColors4.a;
                    } else {
                        j5 = iconButtonColors4.c;
                    }
                    MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                    Modifier modifierB = ClickableKt.b(BackgroundKt.a(modifierA, j5, RectangleShapeKt.a), mutableInteractionSource4, RippleKt.a(false, 20.0f, 0L, composerImplO, 54, 4), z3, new Role(0), function0, 8);
                    composerImplO.e(733328855);
                    MeasurePolicy measurePolicyC = BoxKt.c(Alignment.Companion.d, false, composerImplO);
                    composerImplO.e(-1323940314);
                    i8 = composerImplO.P;
                    PersistentCompositionLocalMap persistentCompositionLocalMapO = composerImplO.O();
                    ComposeUiNode.b.getClass();
                    function1 = ComposeUiNode.Companion.b;
                    ComposableLambdaImpl composableLambdaImplC = LayoutKt.c(modifierB);
                    composerImplO.q();
                    if (composerImplO.O) {
                        composerImplO.t(function1);
                    } else {
                        composerImplO.A();
                    }
                    Updater.a(composerImplO, measurePolicyC, ComposeUiNode.Companion.g);
                    Updater.a(composerImplO, persistentCompositionLocalMapO, ComposeUiNode.Companion.f);
                    function2 = ComposeUiNode.Companion.j;
                    if (composerImplO.O || !Intrinsics.a(composerImplO.f(), Integer.valueOf(i8))) {
                        l.v(i8, composerImplO, i8, function2);
                    }
                    l.x(0, composableLambdaImplC, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
                    if (z3) {
                        j6 = iconButtonColors4.b;
                    } else {
                        j6 = iconButtonColors4.d;
                    }
                    CompositionLocalKt.a(ContentColorKt.a.b(new Color(j6)), composableLambdaImpl, composerImplO, (i7 >> 12) & 112);
                    l.z(composerImplO, false, true, false, false);
                    iconButtonColors5 = iconButtonColors4;
                    modifier4 = modifier2;
                    mutableInteractionSource3 = mutableInteractionSource4;
                    z4 = z3;
                } else {
                    composerImplO.v();
                    iconButtonColors5 = iconButtonColors;
                    modifier4 = modifier2;
                    z4 = z2;
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconButtonKt$IconButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            IconButtonKt.a(function0, modifier4, z4, iconButtonColors5, mutableInteractionSource3, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i & 3072) == 0) {
                i3 |= 1024;
            }
            i6 = i3 | 24576;
            if ((196608 & i) == 0) {
                if (composerImplO.k(composableLambdaImpl)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i6 |= i9;
            }
            if ((74899 & i6) == 74898) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    composerImplO.e(-1519621781);
                    colorSchemeA = MaterialTheme.a(composerImplO);
                    composerImplO.e(1437915677);
                    iconButtonColors2 = colorSchemeA.O;
                    if (iconButtonColors2 == null) {
                        long j11 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        long j12 = Color.f;
                        iconButtonColors2 = new IconButtonColors(j12, j11, j12, Color.b(0.38f, j11));
                        colorSchemeA.O = iconButtonColors2;
                    }
                    j = iconButtonColors2.b;
                    composerImplO.T(false);
                    j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    if (Color.c(j, j2)) {
                        composerImplO.T(false);
                        iconButtonColors3 = iconButtonColors2;
                    } else {
                        jB = Color.b(0.38f, j2);
                        long j13 = iconButtonColors2.a;
                        long j14 = iconButtonColors2.c;
                        j3 = Color.g;
                        if (j2 == j3) {
                            j2 = j;
                        }
                        if (jB != j3) {
                            j4 = jB;
                        } else {
                            j4 = iconButtonColors2.d;
                        }
                        iconButtonColors3 = new IconButtonColors(j13, j2, j14, j4);
                        composerImplO.T(false);
                    }
                    int i12 = i6 & (-7169);
                    composerImplO.e(793644531);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                    modifier2 = modifier3;
                    i7 = i12;
                    iconButtonColors4 = iconButtonColors3;
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    composerImplO.e(-1519621781);
                    colorSchemeA = MaterialTheme.a(composerImplO);
                    composerImplO.e(1437915677);
                    iconButtonColors2 = colorSchemeA.O;
                    if (iconButtonColors2 == null) {
                        long j15 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        long j16 = Color.f;
                        iconButtonColors2 = new IconButtonColors(j16, j15, j16, Color.b(0.38f, j15));
                        colorSchemeA.O = iconButtonColors2;
                    }
                    j = iconButtonColors2.b;
                    composerImplO.T(false);
                    j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    if (Color.c(j, j2)) {
                        composerImplO.T(false);
                        iconButtonColors3 = iconButtonColors2;
                    } else {
                        jB = Color.b(0.38f, j2);
                        long j17 = iconButtonColors2.a;
                        long j18 = iconButtonColors2.c;
                        j3 = Color.g;
                        if (j2 == j3) {
                            j2 = j;
                        }
                        if (jB != j3) {
                            j4 = jB;
                        } else {
                            j4 = iconButtonColors2.d;
                        }
                        iconButtonColors3 = new IconButtonColors(j17, j2, j18, j4);
                        composerImplO.T(false);
                    }
                    int i13 = i6 & (-7169);
                    composerImplO.e(793644531);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                    modifier2 = modifier3;
                    i7 = i13;
                    iconButtonColors4 = iconButtonColors3;
                }
                z3 = z2;
                composerImplO.U();
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = InteractiveComponentSizeKt.a;
                Modifier modifierA2 = ClipKt.a(SizeKt.k(modifier2.K(MinimumInteractiveModifier.f), 40.0f), ShapesKt.a(ShapeKeyTokens.g, composerImplO));
                if (z3) {
                    j5 = iconButtonColors4.a;
                } else {
                    j5 = iconButtonColors4.c;
                }
                MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                Modifier modifierB2 = ClickableKt.b(BackgroundKt.a(modifierA2, j5, RectangleShapeKt.a), mutableInteractionSource5, RippleKt.a(false, 20.0f, 0L, composerImplO, 54, 4), z3, new Role(0), function0, 8);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC2 = BoxKt.c(Alignment.Companion.d, false, composerImplO);
                composerImplO.e(-1323940314);
                i8 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO2 = composerImplO.O();
                ComposeUiNode.b.getClass();
                function1 = ComposeUiNode.Companion.b;
                ComposableLambdaImpl composableLambdaImplC2 = LayoutKt.c(modifierB2);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function1);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC2, ComposeUiNode.Companion.g);
                Updater.a(composerImplO, persistentCompositionLocalMapO2, ComposeUiNode.Companion.f);
                function2 = ComposeUiNode.Companion.j;
                if (composerImplO.O) {
                    l.v(i8, composerImplO, i8, function2);
                } else {
                    l.v(i8, composerImplO, i8, function2);
                }
                l.x(0, composableLambdaImplC2, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
                if (z3) {
                    j6 = iconButtonColors4.b;
                } else {
                    j6 = iconButtonColors4.d;
                }
                CompositionLocalKt.a(ContentColorKt.a.b(new Color(j6)), composableLambdaImpl, composerImplO, (i7 >> 12) & 112);
                l.z(composerImplO, false, true, false, false);
                iconButtonColors5 = iconButtonColors4;
                modifier4 = modifier2;
                mutableInteractionSource3 = mutableInteractionSource5;
                z4 = z3;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    composerImplO.e(-1519621781);
                    colorSchemeA = MaterialTheme.a(composerImplO);
                    composerImplO.e(1437915677);
                    iconButtonColors2 = colorSchemeA.O;
                    if (iconButtonColors2 == null) {
                        long j19 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        long j110 = Color.f;
                        iconButtonColors2 = new IconButtonColors(j110, j19, j110, Color.b(0.38f, j19));
                        colorSchemeA.O = iconButtonColors2;
                    }
                    j = iconButtonColors2.b;
                    composerImplO.T(false);
                    j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    if (Color.c(j, j2)) {
                        composerImplO.T(false);
                        iconButtonColors3 = iconButtonColors2;
                    } else {
                        jB = Color.b(0.38f, j2);
                        long j111 = iconButtonColors2.a;
                        long j112 = iconButtonColors2.c;
                        j3 = Color.g;
                        if (j2 == j3) {
                            j2 = j;
                        }
                        if (jB != j3) {
                            j4 = jB;
                        } else {
                            j4 = iconButtonColors2.d;
                        }
                        iconButtonColors3 = new IconButtonColors(j111, j2, j112, j4);
                        composerImplO.T(false);
                    }
                    int i14 = i6 & (-7169);
                    composerImplO.e(793644531);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                    modifier2 = modifier3;
                    i7 = i14;
                    iconButtonColors4 = iconButtonColors3;
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    composerImplO.e(-1519621781);
                    colorSchemeA = MaterialTheme.a(composerImplO);
                    composerImplO.e(1437915677);
                    iconButtonColors2 = colorSchemeA.O;
                    if (iconButtonColors2 == null) {
                        long j113 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        long j114 = Color.f;
                        iconButtonColors2 = new IconButtonColors(j114, j113, j114, Color.b(0.38f, j113));
                        colorSchemeA.O = iconButtonColors2;
                    }
                    j = iconButtonColors2.b;
                    composerImplO.T(false);
                    j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    if (Color.c(j, j2)) {
                        composerImplO.T(false);
                        iconButtonColors3 = iconButtonColors2;
                    } else {
                        jB = Color.b(0.38f, j2);
                        long j115 = iconButtonColors2.a;
                        long j116 = iconButtonColors2.c;
                        j3 = Color.g;
                        if (j2 == j3) {
                            j2 = j;
                        }
                        if (jB != j3) {
                            j4 = jB;
                        } else {
                            j4 = iconButtonColors2.d;
                        }
                        iconButtonColors3 = new IconButtonColors(j115, j2, j116, j4);
                        composerImplO.T(false);
                    }
                    int i15 = i6 & (-7169);
                    composerImplO.e(793644531);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                    modifier2 = modifier3;
                    i7 = i15;
                    iconButtonColors4 = iconButtonColors3;
                }
                z3 = z2;
                composerImplO.U();
                StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = InteractiveComponentSizeKt.a;
                Modifier modifierA3 = ClipKt.a(SizeKt.k(modifier2.K(MinimumInteractiveModifier.f), 40.0f), ShapesKt.a(ShapeKeyTokens.g, composerImplO));
                if (z3) {
                    j5 = iconButtonColors4.a;
                } else {
                    j5 = iconButtonColors4.c;
                }
                MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                Modifier modifierB3 = ClickableKt.b(BackgroundKt.a(modifierA3, j5, RectangleShapeKt.a), mutableInteractionSource6, RippleKt.a(false, 20.0f, 0L, composerImplO, 54, 4), z3, new Role(0), function0, 8);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC3 = BoxKt.c(Alignment.Companion.d, false, composerImplO);
                composerImplO.e(-1323940314);
                i8 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO3 = composerImplO.O();
                ComposeUiNode.b.getClass();
                function1 = ComposeUiNode.Companion.b;
                ComposableLambdaImpl composableLambdaImplC3 = LayoutKt.c(modifierB3);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function1);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC3, ComposeUiNode.Companion.g);
                Updater.a(composerImplO, persistentCompositionLocalMapO3, ComposeUiNode.Companion.f);
                function2 = ComposeUiNode.Companion.j;
                if (composerImplO.O) {
                    l.v(i8, composerImplO, i8, function2);
                } else {
                    l.v(i8, composerImplO, i8, function2);
                }
                l.x(0, composableLambdaImplC3, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
                if (z3) {
                    j6 = iconButtonColors4.b;
                } else {
                    j6 = iconButtonColors4.d;
                }
                CompositionLocalKt.a(ContentColorKt.a.b(new Color(j6)), composableLambdaImpl, composerImplO, (i7 >> 12) & 112);
                l.z(composerImplO, false, true, false, false);
                iconButtonColors5 = iconButtonColors4;
                modifier4 = modifier2;
                mutableInteractionSource3 = mutableInteractionSource6;
                z4 = z3;
            }
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconButtonKt$IconButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        IconButtonKt.a(function0, modifier4, z4, iconButtonColors5, mutableInteractionSource3, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (composerImplO.c(z2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                i3 |= 1024;
            }
            i6 = i3 | 24576;
            if ((196608 & i) == 0) {
                if (composerImplO.k(composableLambdaImpl)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i6 |= i9;
            }
            if ((74899 & i6) == 74898) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    composerImplO.e(-1519621781);
                    colorSchemeA = MaterialTheme.a(composerImplO);
                    composerImplO.e(1437915677);
                    iconButtonColors2 = colorSchemeA.O;
                    if (iconButtonColors2 == null) {
                        long j117 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        long j118 = Color.f;
                        iconButtonColors2 = new IconButtonColors(j118, j117, j118, Color.b(0.38f, j117));
                        colorSchemeA.O = iconButtonColors2;
                    }
                    j = iconButtonColors2.b;
                    composerImplO.T(false);
                    j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    if (Color.c(j, j2)) {
                        composerImplO.T(false);
                        iconButtonColors3 = iconButtonColors2;
                    } else {
                        jB = Color.b(0.38f, j2);
                        long j119 = iconButtonColors2.a;
                        long j1110 = iconButtonColors2.c;
                        j3 = Color.g;
                        if (j2 == j3) {
                            j2 = j;
                        }
                        if (jB != j3) {
                            j4 = jB;
                        } else {
                            j4 = iconButtonColors2.d;
                        }
                        iconButtonColors3 = new IconButtonColors(j119, j2, j1110, j4);
                        composerImplO.T(false);
                    }
                    int i16 = i6 & (-7169);
                    composerImplO.e(793644531);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                    modifier2 = modifier3;
                    i7 = i16;
                    iconButtonColors4 = iconButtonColors3;
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    composerImplO.e(-1519621781);
                    colorSchemeA = MaterialTheme.a(composerImplO);
                    composerImplO.e(1437915677);
                    iconButtonColors2 = colorSchemeA.O;
                    if (iconButtonColors2 == null) {
                        long j1111 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        long j1112 = Color.f;
                        iconButtonColors2 = new IconButtonColors(j1112, j1111, j1112, Color.b(0.38f, j1111));
                        colorSchemeA.O = iconButtonColors2;
                    }
                    j = iconButtonColors2.b;
                    composerImplO.T(false);
                    j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    if (Color.c(j, j2)) {
                        composerImplO.T(false);
                        iconButtonColors3 = iconButtonColors2;
                    } else {
                        jB = Color.b(0.38f, j2);
                        long j1113 = iconButtonColors2.a;
                        long j1114 = iconButtonColors2.c;
                        j3 = Color.g;
                        if (j2 == j3) {
                            j2 = j;
                        }
                        if (jB != j3) {
                            j4 = jB;
                        } else {
                            j4 = iconButtonColors2.d;
                        }
                        iconButtonColors3 = new IconButtonColors(j1113, j2, j1114, j4);
                        composerImplO.T(false);
                    }
                    int i17 = i6 & (-7169);
                    composerImplO.e(793644531);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                    modifier2 = modifier3;
                    i7 = i17;
                    iconButtonColors4 = iconButtonColors3;
                }
                z3 = z2;
                composerImplO.U();
                StaticProvidableCompositionLocal staticProvidableCompositionLocal4 = InteractiveComponentSizeKt.a;
                Modifier modifierA4 = ClipKt.a(SizeKt.k(modifier2.K(MinimumInteractiveModifier.f), 40.0f), ShapesKt.a(ShapeKeyTokens.g, composerImplO));
                if (z3) {
                    j5 = iconButtonColors4.a;
                } else {
                    j5 = iconButtonColors4.c;
                }
                MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                Modifier modifierB4 = ClickableKt.b(BackgroundKt.a(modifierA4, j5, RectangleShapeKt.a), mutableInteractionSource7, RippleKt.a(false, 20.0f, 0L, composerImplO, 54, 4), z3, new Role(0), function0, 8);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC4 = BoxKt.c(Alignment.Companion.d, false, composerImplO);
                composerImplO.e(-1323940314);
                i8 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO4 = composerImplO.O();
                ComposeUiNode.b.getClass();
                function1 = ComposeUiNode.Companion.b;
                ComposableLambdaImpl composableLambdaImplC4 = LayoutKt.c(modifierB4);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function1);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC4, ComposeUiNode.Companion.g);
                Updater.a(composerImplO, persistentCompositionLocalMapO4, ComposeUiNode.Companion.f);
                function2 = ComposeUiNode.Companion.j;
                if (composerImplO.O) {
                    l.v(i8, composerImplO, i8, function2);
                } else {
                    l.v(i8, composerImplO, i8, function2);
                }
                l.x(0, composableLambdaImplC4, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
                if (z3) {
                    j6 = iconButtonColors4.b;
                } else {
                    j6 = iconButtonColors4.d;
                }
                CompositionLocalKt.a(ContentColorKt.a.b(new Color(j6)), composableLambdaImpl, composerImplO, (i7 >> 12) & 112);
                l.z(composerImplO, false, true, false, false);
                iconButtonColors5 = iconButtonColors4;
                modifier4 = modifier2;
                mutableInteractionSource3 = mutableInteractionSource7;
                z4 = z3;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    composerImplO.e(-1519621781);
                    colorSchemeA = MaterialTheme.a(composerImplO);
                    composerImplO.e(1437915677);
                    iconButtonColors2 = colorSchemeA.O;
                    if (iconButtonColors2 == null) {
                        long j1115 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        long j1116 = Color.f;
                        iconButtonColors2 = new IconButtonColors(j1116, j1115, j1116, Color.b(0.38f, j1115));
                        colorSchemeA.O = iconButtonColors2;
                    }
                    j = iconButtonColors2.b;
                    composerImplO.T(false);
                    j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    if (Color.c(j, j2)) {
                        composerImplO.T(false);
                        iconButtonColors3 = iconButtonColors2;
                    } else {
                        jB = Color.b(0.38f, j2);
                        long j1117 = iconButtonColors2.a;
                        long j1118 = iconButtonColors2.c;
                        j3 = Color.g;
                        if (j2 == j3) {
                            j2 = j;
                        }
                        if (jB != j3) {
                            j4 = jB;
                        } else {
                            j4 = iconButtonColors2.d;
                        }
                        iconButtonColors3 = new IconButtonColors(j1117, j2, j1118, j4);
                        composerImplO.T(false);
                    }
                    int i18 = i6 & (-7169);
                    composerImplO.e(793644531);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                    modifier2 = modifier3;
                    i7 = i18;
                    iconButtonColors4 = iconButtonColors3;
                } else {
                    if (i10 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    composerImplO.e(-1519621781);
                    colorSchemeA = MaterialTheme.a(composerImplO);
                    composerImplO.e(1437915677);
                    iconButtonColors2 = colorSchemeA.O;
                    if (iconButtonColors2 == null) {
                        long j1119 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                        long j11110 = Color.f;
                        iconButtonColors2 = new IconButtonColors(j11110, j1119, j11110, Color.b(0.38f, j1119));
                        colorSchemeA.O = iconButtonColors2;
                    }
                    j = iconButtonColors2.b;
                    composerImplO.T(false);
                    j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    if (Color.c(j, j2)) {
                        composerImplO.T(false);
                        iconButtonColors3 = iconButtonColors2;
                    } else {
                        jB = Color.b(0.38f, j2);
                        long j11111 = iconButtonColors2.a;
                        long j11112 = iconButtonColors2.c;
                        j3 = Color.g;
                        if (j2 == j3) {
                            j2 = j;
                        }
                        if (jB != j3) {
                            j4 = jB;
                        } else {
                            j4 = iconButtonColors2.d;
                        }
                        iconButtonColors3 = new IconButtonColors(j11111, j2, j11112, j4);
                        composerImplO.T(false);
                    }
                    int i19 = i6 & (-7169);
                    composerImplO.e(793644531);
                    objF = composerImplO.f();
                    if (objF == Composer.Companion.a) {
                        objF = InteractionSourceKt.a();
                        composerImplO.C(objF);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objF;
                    composerImplO.T(false);
                    modifier2 = modifier3;
                    i7 = i19;
                    iconButtonColors4 = iconButtonColors3;
                }
                z3 = z2;
                composerImplO.U();
                StaticProvidableCompositionLocal staticProvidableCompositionLocal5 = InteractiveComponentSizeKt.a;
                Modifier modifierA5 = ClipKt.a(SizeKt.k(modifier2.K(MinimumInteractiveModifier.f), 40.0f), ShapesKt.a(ShapeKeyTokens.g, composerImplO));
                if (z3) {
                    j5 = iconButtonColors4.a;
                } else {
                    j5 = iconButtonColors4.c;
                }
                MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                Modifier modifierB5 = ClickableKt.b(BackgroundKt.a(modifierA5, j5, RectangleShapeKt.a), mutableInteractionSource8, RippleKt.a(false, 20.0f, 0L, composerImplO, 54, 4), z3, new Role(0), function0, 8);
                composerImplO.e(733328855);
                MeasurePolicy measurePolicyC5 = BoxKt.c(Alignment.Companion.d, false, composerImplO);
                composerImplO.e(-1323940314);
                i8 = composerImplO.P;
                PersistentCompositionLocalMap persistentCompositionLocalMapO5 = composerImplO.O();
                ComposeUiNode.b.getClass();
                function1 = ComposeUiNode.Companion.b;
                ComposableLambdaImpl composableLambdaImplC5 = LayoutKt.c(modifierB5);
                composerImplO.q();
                if (composerImplO.O) {
                    composerImplO.t(function1);
                } else {
                    composerImplO.A();
                }
                Updater.a(composerImplO, measurePolicyC5, ComposeUiNode.Companion.g);
                Updater.a(composerImplO, persistentCompositionLocalMapO5, ComposeUiNode.Companion.f);
                function2 = ComposeUiNode.Companion.j;
                if (composerImplO.O) {
                    l.v(i8, composerImplO, i8, function2);
                } else {
                    l.v(i8, composerImplO, i8, function2);
                }
                l.x(0, composableLambdaImplC5, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
                if (z3) {
                    j6 = iconButtonColors4.b;
                } else {
                    j6 = iconButtonColors4.d;
                }
                CompositionLocalKt.a(ContentColorKt.a.b(new Color(j6)), composableLambdaImpl, composerImplO, (i7 >> 12) & 112);
                l.z(composerImplO, false, true, false, false);
                iconButtonColors5 = iconButtonColors4;
                modifier4 = modifier2;
                mutableInteractionSource3 = mutableInteractionSource8;
                z4 = z3;
            }
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconButtonKt$IconButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        IconButtonKt.a(function0, modifier4, z4, iconButtonColors5, mutableInteractionSource3, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            i3 |= 1024;
        }
        i6 = i3 | 24576;
        if ((196608 & i) == 0) {
            if (composerImplO.k(composableLambdaImpl)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i6 |= i9;
        }
        if ((74899 & i6) == 74898) {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                composerImplO.e(-1519621781);
                colorSchemeA = MaterialTheme.a(composerImplO);
                composerImplO.e(1437915677);
                iconButtonColors2 = colorSchemeA.O;
                if (iconButtonColors2 == null) {
                    long j11113 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    long j11114 = Color.f;
                    iconButtonColors2 = new IconButtonColors(j11114, j11113, j11114, Color.b(0.38f, j11113));
                    colorSchemeA.O = iconButtonColors2;
                }
                j = iconButtonColors2.b;
                composerImplO.T(false);
                j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                if (Color.c(j, j2)) {
                    composerImplO.T(false);
                    iconButtonColors3 = iconButtonColors2;
                } else {
                    jB = Color.b(0.38f, j2);
                    long j11115 = iconButtonColors2.a;
                    long j11116 = iconButtonColors2.c;
                    j3 = Color.g;
                    if (j2 == j3) {
                        j2 = j;
                    }
                    if (jB != j3) {
                        j4 = jB;
                    } else {
                        j4 = iconButtonColors2.d;
                    }
                    iconButtonColors3 = new IconButtonColors(j11115, j2, j11116, j4);
                    composerImplO.T(false);
                }
                int i110 = i6 & (-7169);
                composerImplO.e(793644531);
                objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    objF = InteractionSourceKt.a();
                    composerImplO.C(objF);
                }
                mutableInteractionSource2 = (MutableInteractionSource) objF;
                composerImplO.T(false);
                modifier2 = modifier3;
                i7 = i110;
                iconButtonColors4 = iconButtonColors3;
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                composerImplO.e(-1519621781);
                colorSchemeA = MaterialTheme.a(composerImplO);
                composerImplO.e(1437915677);
                iconButtonColors2 = colorSchemeA.O;
                if (iconButtonColors2 == null) {
                    long j11117 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    long j11118 = Color.f;
                    iconButtonColors2 = new IconButtonColors(j11118, j11117, j11118, Color.b(0.38f, j11117));
                    colorSchemeA.O = iconButtonColors2;
                }
                j = iconButtonColors2.b;
                composerImplO.T(false);
                j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                if (Color.c(j, j2)) {
                    composerImplO.T(false);
                    iconButtonColors3 = iconButtonColors2;
                } else {
                    jB = Color.b(0.38f, j2);
                    long j11119 = iconButtonColors2.a;
                    long j111110 = iconButtonColors2.c;
                    j3 = Color.g;
                    if (j2 == j3) {
                        j2 = j;
                    }
                    if (jB != j3) {
                        j4 = jB;
                    } else {
                        j4 = iconButtonColors2.d;
                    }
                    iconButtonColors3 = new IconButtonColors(j11119, j2, j111110, j4);
                    composerImplO.T(false);
                }
                int i111 = i6 & (-7169);
                composerImplO.e(793644531);
                objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    objF = InteractionSourceKt.a();
                    composerImplO.C(objF);
                }
                mutableInteractionSource2 = (MutableInteractionSource) objF;
                composerImplO.T(false);
                modifier2 = modifier3;
                i7 = i111;
                iconButtonColors4 = iconButtonColors3;
            }
            z3 = z2;
            composerImplO.U();
            StaticProvidableCompositionLocal staticProvidableCompositionLocal6 = InteractiveComponentSizeKt.a;
            Modifier modifierA6 = ClipKt.a(SizeKt.k(modifier2.K(MinimumInteractiveModifier.f), 40.0f), ShapesKt.a(ShapeKeyTokens.g, composerImplO));
            if (z3) {
                j5 = iconButtonColors4.a;
            } else {
                j5 = iconButtonColors4.c;
            }
            MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
            Modifier modifierB6 = ClickableKt.b(BackgroundKt.a(modifierA6, j5, RectangleShapeKt.a), mutableInteractionSource9, RippleKt.a(false, 20.0f, 0L, composerImplO, 54, 4), z3, new Role(0), function0, 8);
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC6 = BoxKt.c(Alignment.Companion.d, false, composerImplO);
            composerImplO.e(-1323940314);
            i8 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO6 = composerImplO.O();
            ComposeUiNode.b.getClass();
            function1 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC6 = LayoutKt.c(modifierB6);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function1);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC6, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO6, ComposeUiNode.Companion.f);
            function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O) {
                l.v(i8, composerImplO, i8, function2);
            } else {
                l.v(i8, composerImplO, i8, function2);
            }
            l.x(0, composableLambdaImplC6, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            if (z3) {
                j6 = iconButtonColors4.b;
            } else {
                j6 = iconButtonColors4.d;
            }
            CompositionLocalKt.a(ContentColorKt.a.b(new Color(j6)), composableLambdaImpl, composerImplO, (i7 >> 12) & 112);
            l.z(composerImplO, false, true, false, false);
            iconButtonColors5 = iconButtonColors4;
            modifier4 = modifier2;
            mutableInteractionSource3 = mutableInteractionSource9;
            z4 = z3;
        } else {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                composerImplO.e(-1519621781);
                colorSchemeA = MaterialTheme.a(composerImplO);
                composerImplO.e(1437915677);
                iconButtonColors2 = colorSchemeA.O;
                if (iconButtonColors2 == null) {
                    long j111111 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    long j111112 = Color.f;
                    iconButtonColors2 = new IconButtonColors(j111112, j111111, j111112, Color.b(0.38f, j111111));
                    colorSchemeA.O = iconButtonColors2;
                }
                j = iconButtonColors2.b;
                composerImplO.T(false);
                j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                if (Color.c(j, j2)) {
                    composerImplO.T(false);
                    iconButtonColors3 = iconButtonColors2;
                } else {
                    jB = Color.b(0.38f, j2);
                    long j111113 = iconButtonColors2.a;
                    long j111114 = iconButtonColors2.c;
                    j3 = Color.g;
                    if (j2 == j3) {
                        j2 = j;
                    }
                    if (jB != j3) {
                        j4 = jB;
                    } else {
                        j4 = iconButtonColors2.d;
                    }
                    iconButtonColors3 = new IconButtonColors(j111113, j2, j111114, j4);
                    composerImplO.T(false);
                }
                int i112 = i6 & (-7169);
                composerImplO.e(793644531);
                objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    objF = InteractionSourceKt.a();
                    composerImplO.C(objF);
                }
                mutableInteractionSource2 = (MutableInteractionSource) objF;
                composerImplO.T(false);
                modifier2 = modifier3;
                i7 = i112;
                iconButtonColors4 = iconButtonColors3;
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                composerImplO.e(-1519621781);
                colorSchemeA = MaterialTheme.a(composerImplO);
                composerImplO.e(1437915677);
                iconButtonColors2 = colorSchemeA.O;
                if (iconButtonColors2 == null) {
                    long j111115 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                    long j111116 = Color.f;
                    iconButtonColors2 = new IconButtonColors(j111116, j111115, j111116, Color.b(0.38f, j111115));
                    colorSchemeA.O = iconButtonColors2;
                }
                j = iconButtonColors2.b;
                composerImplO.T(false);
                j2 = ((Color) composerImplO.w(ContentColorKt.a)).a;
                if (Color.c(j, j2)) {
                    composerImplO.T(false);
                    iconButtonColors3 = iconButtonColors2;
                } else {
                    jB = Color.b(0.38f, j2);
                    long j111117 = iconButtonColors2.a;
                    long j111118 = iconButtonColors2.c;
                    j3 = Color.g;
                    if (j2 == j3) {
                        j2 = j;
                    }
                    if (jB != j3) {
                        j4 = jB;
                    } else {
                        j4 = iconButtonColors2.d;
                    }
                    iconButtonColors3 = new IconButtonColors(j111117, j2, j111118, j4);
                    composerImplO.T(false);
                }
                int i113 = i6 & (-7169);
                composerImplO.e(793644531);
                objF = composerImplO.f();
                if (objF == Composer.Companion.a) {
                    objF = InteractionSourceKt.a();
                    composerImplO.C(objF);
                }
                mutableInteractionSource2 = (MutableInteractionSource) objF;
                composerImplO.T(false);
                modifier2 = modifier3;
                i7 = i113;
                iconButtonColors4 = iconButtonColors3;
            }
            z3 = z2;
            composerImplO.U();
            StaticProvidableCompositionLocal staticProvidableCompositionLocal7 = InteractiveComponentSizeKt.a;
            Modifier modifierA7 = ClipKt.a(SizeKt.k(modifier2.K(MinimumInteractiveModifier.f), 40.0f), ShapesKt.a(ShapeKeyTokens.g, composerImplO));
            if (z3) {
                j5 = iconButtonColors4.a;
            } else {
                j5 = iconButtonColors4.c;
            }
            MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
            Modifier modifierB7 = ClickableKt.b(BackgroundKt.a(modifierA7, j5, RectangleShapeKt.a), mutableInteractionSource10, RippleKt.a(false, 20.0f, 0L, composerImplO, 54, 4), z3, new Role(0), function0, 8);
            composerImplO.e(733328855);
            MeasurePolicy measurePolicyC7 = BoxKt.c(Alignment.Companion.d, false, composerImplO);
            composerImplO.e(-1323940314);
            i8 = composerImplO.P;
            PersistentCompositionLocalMap persistentCompositionLocalMapO7 = composerImplO.O();
            ComposeUiNode.b.getClass();
            function1 = ComposeUiNode.Companion.b;
            ComposableLambdaImpl composableLambdaImplC7 = LayoutKt.c(modifierB7);
            composerImplO.q();
            if (composerImplO.O) {
                composerImplO.t(function1);
            } else {
                composerImplO.A();
            }
            Updater.a(composerImplO, measurePolicyC7, ComposeUiNode.Companion.g);
            Updater.a(composerImplO, persistentCompositionLocalMapO7, ComposeUiNode.Companion.f);
            function2 = ComposeUiNode.Companion.j;
            if (composerImplO.O) {
                l.v(i8, composerImplO, i8, function2);
            } else {
                l.v(i8, composerImplO, i8, function2);
            }
            l.x(0, composableLambdaImplC7, new SkippableUpdater(composerImplO), composerImplO, 2058660585);
            if (z3) {
                j6 = iconButtonColors4.b;
            } else {
                j6 = iconButtonColors4.d;
            }
            CompositionLocalKt.a(ContentColorKt.a.b(new Color(j6)), composableLambdaImpl, composerImplO, (i7 >> 12) & 112);
            l.z(composerImplO, false, true, false, false);
            iconButtonColors5 = iconButtonColors4;
            modifier4 = modifier2;
            mutableInteractionSource3 = mutableInteractionSource10;
            z4 = z3;
        }
        recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconButtonKt$IconButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    IconButtonKt.a(function0, modifier4, z4, iconButtonColors5, mutableInteractionSource3, composableLambdaImpl, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }
}
