package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ChipKt$SelectableChip$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ Function0 i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ Function2 k;
    public final /* synthetic */ TextStyle l;
    public final /* synthetic */ Function2 m;
    public final /* synthetic */ Function2 n;
    public final /* synthetic */ Function2 o;
    public final /* synthetic */ Shape p;
    public final /* synthetic */ SelectableChipColors q;
    public final /* synthetic */ SelectableChipElevation r;
    public final /* synthetic */ BorderStroke s;
    public final /* synthetic */ PaddingValues t;
    public final /* synthetic */ MutableInteractionSource u;
    public final /* synthetic */ int v;
    public final /* synthetic */ int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChipKt$SelectableChip$3(boolean z, Modifier modifier, Function0 function0, boolean z2, Function2 function2, TextStyle textStyle, Function2 function3, Function2 function4, Function2 function5, Shape shape, SelectableChipColors selectableChipColors, SelectableChipElevation selectableChipElevation, BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, int i, int i2) {
        super(2);
        this.g = z;
        this.h = modifier;
        this.i = function0;
        this.j = z2;
        this.k = function2;
        this.l = textStyle;
        this.m = function3;
        this.n = function4;
        this.o = function5;
        this.p = shape;
        this.q = selectableChipColors;
        this.r = selectableChipElevation;
        this.s = borderStroke;
        this.t = paddingValues;
        this.u = mutableInteractionSource;
        this.v = i;
        this.w = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        final boolean z;
        final SelectableChipColors selectableChipColors;
        final boolean z2;
        boolean z3;
        AnimationState animationState;
        MutableInteractionSource mutableInteractionSource;
        ComposerImpl composerImpl;
        BorderStroke borderStroke;
        Function0 function0;
        boolean z4;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.v | 1);
        int iA2 = RecomposeScopeImplKt.a(this.w);
        int i3 = ChipKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(402951308);
        int i4 = iA & 6;
        boolean z5 = this.g;
        if (i4 == 0) {
            i = (composerImplO.c(z5) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i5 = iA & 48;
        Modifier modifier = this.h;
        if (i5 == 0) {
            i |= composerImplO.I(modifier) ? 32 : 16;
        }
        int i6 = iA & 384;
        Function0 function1 = this.i;
        if (i6 == 0) {
            i |= composerImplO.k(function1) ? 256 : 128;
        }
        int i7 = iA & 3072;
        boolean z6 = this.j;
        if (i7 == 0) {
            i |= composerImplO.c(z6) ? 2048 : 1024;
        }
        int i8 = iA & 24576;
        final Function2 function2 = this.k;
        if (i8 == 0) {
            i |= composerImplO.k(function2) ? 16384 : 8192;
        }
        int i9 = iA & 196608;
        int i10 = 16;
        final TextStyle textStyle = this.l;
        if (i9 == 0) {
            i |= composerImplO.I(textStyle) ? 131072 : 65536;
        }
        int i11 = iA & 1572864;
        Function2 function3 = this.m;
        if (i11 == 0) {
            i |= composerImplO.k(function3) ? 1048576 : 524288;
        }
        int i12 = iA & 12582912;
        final Function2 function4 = this.n;
        if (i12 == 0) {
            i |= composerImplO.k(function4) ? 8388608 : 4194304;
        }
        int i13 = iA & 100663296;
        final Function2 function5 = this.o;
        if (i13 == 0) {
            i |= composerImplO.k(function5) ? 67108864 : 33554432;
        }
        int i14 = iA & 805306368;
        Shape shape = this.p;
        if (i14 == 0) {
            i |= composerImplO.I(shape) ? 536870912 : 268435456;
        }
        int i15 = iA2 & 6;
        SelectableChipColors selectableChipColors2 = this.q;
        if (i15 == 0) {
            i2 = iA2 | (composerImplO.I(selectableChipColors2) ? 4 : 2);
        } else {
            i2 = iA2;
        }
        int i16 = iA2 & 48;
        SelectableChipElevation selectableChipElevation = this.r;
        if (i16 == 0) {
            if (composerImplO.I(selectableChipElevation)) {
                i10 = 32;
            }
            i2 |= i10;
        }
        int i17 = iA2 & 384;
        BorderStroke borderStroke2 = this.s;
        if (i17 == 0) {
            i2 |= composerImplO.I(borderStroke2) ? 256 : 128;
        }
        if ((iA2 & 3072) == 0) {
            i2 |= composerImplO.g(32.0f) ? 2048 : 1024;
        }
        int i18 = iA2 & 24576;
        final PaddingValues paddingValues = this.t;
        if (i18 == 0) {
            i2 |= composerImplO.I(paddingValues) ? 16384 : 8192;
        }
        int i19 = iA2 & 196608;
        MutableInteractionSource mutableInteractionSource2 = this.u;
        if (i19 == 0) {
            i2 |= composerImplO.I(mutableInteractionSource2) ? 131072 : 65536;
        }
        int i20 = i2;
        if ((i & 306783379) == 306783378 && (i20 & 74899) == 74898 && composerImplO.r()) {
            composerImplO.v();
            mutableInteractionSource = mutableInteractionSource2;
            composerImpl = composerImplO;
            selectableChipColors = selectableChipColors2;
            shape = shape;
            function3 = function3;
            modifier = modifier;
            borderStroke = borderStroke2;
            function0 = function1;
            z4 = z6;
            z = z5;
        } else {
            Modifier modifierB = SemanticsModifierKt.b(modifier, false, ChipKt$SelectableChip$1.g);
            int i21 = (i >> 9) & 14;
            selectableChipColors2.getClass();
            composerImplO.e(-2126903408);
            z = z5;
            selectableChipColors = selectableChipColors2;
            MutableState mutableStateJ = SnapshotStateKt.j(new Color(0L), composerImplO);
            composerImplO.T(false);
            long j = ((Color) mutableStateJ.getF()).a;
            composerImplO.e(1036687563);
            if (selectableChipElevation == null) {
                mutableInteractionSource2 = mutableInteractionSource2;
                shape = shape;
                function3 = function3;
                modifier = modifier;
                animationState = null;
                z3 = false;
                z2 = z6;
            } else {
                int i22 = i21 | ((i20 >> 12) & 112) | ((i20 << 3) & 896);
                composerImplO.e(-1888175651);
                composerImplO.e(664514136);
                composerImplO.e(-699454882);
                Object objF = composerImplO.f();
                Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                if (objF == composer$Companion$Empty$1) {
                    objF = new SnapshotStateList();
                    composerImplO.C(objF);
                }
                SnapshotStateList snapshotStateList = (SnapshotStateList) objF;
                composerImplO.T(false);
                composerImplO.e(-699454804);
                Object objF2 = composerImplO.f();
                if (objF2 == composer$Companion$Empty$1) {
                    objF2 = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
                    composerImplO.C(objF2);
                }
                MutableState mutableState = (MutableState) objF2;
                composerImplO.T(false);
                composerImplO.e(-699454714);
                boolean z7 = (((i22 & 112) ^ 48) > 32 && composerImplO.I(mutableInteractionSource2)) || (i22 & 48) == 32;
                Object objF3 = composerImplO.f();
                if (z7 || objF3 == composer$Companion$Empty$1) {
                    objF3 = new SelectableChipElevation$animateElevation$1$1(mutableInteractionSource2, snapshotStateList, null);
                    composerImplO.C(objF3);
                }
                composerImplO.T(false);
                EffectsKt.c(composerImplO, mutableInteractionSource2, (Function2) objF3);
                Interaction interaction = (Interaction) CollectionsKt.F(snapshotStateList);
                float f = (!z6 || (interaction instanceof PressInteraction.Press) || (interaction instanceof HoverInteraction.Enter) || (interaction instanceof FocusInteraction.Focus) || !(interaction instanceof DragInteraction.Start)) ? 0.0f : 8.0f;
                composerImplO.e(-699452729);
                Object objF4 = composerImplO.f();
                if (objF4 == composer$Companion$Empty$1) {
                    objF4 = new Animatable(new Dp(f), VectorConvertersKt.c, null, 12);
                    composerImplO.C(objF4);
                }
                Animatable animatable = (Animatable) objF4;
                composerImplO.T(false);
                Dp dp = new Dp(f);
                composerImplO.e(-699452645);
                boolean zK = composerImplO.k(animatable) | composerImplO.g(f) | ((((i22 & 14) ^ 6) > 4 && composerImplO.c(z6)) || (i22 & 6) == 4) | composerImplO.k(interaction);
                Object objF5 = composerImplO.f();
                if (zK || objF5 == composer$Companion$Empty$1) {
                    objF5 = new SelectableChipElevation$animateElevation$2$1(animatable, f, z6, interaction, mutableState, null);
                    z2 = z6;
                    composerImplO.C(objF5);
                } else {
                    z2 = z6;
                }
                z3 = false;
                composerImplO.T(false);
                EffectsKt.c(composerImplO, dp, (Function2) objF5);
                animationState = animatable.c;
                composerImplO.T(false);
                composerImplO.T(false);
            }
            composerImplO.T(z3);
            final Function2 function6 = function3;
            mutableInteractionSource = mutableInteractionSource2;
            composerImpl = composerImplO;
            boolean z8 = z2;
            borderStroke = borderStroke2;
            function0 = function1;
            SurfaceKt.b(z, function0, modifierB, z8, shape, j, 0L, 0.0f, animationState != null ? ((Dp) animationState.g.getF()).f : 0.0f, borderStroke, mutableInteractionSource, ComposableLambdaKt.b(composerImplO, -577614814, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ChipKt$SelectableChip$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Composer composer = (Composer) obj3;
                    if ((((Number) obj4).intValue() & 3) == 2 && composer.r()) {
                        composer.v();
                    } else {
                        SelectableChipColors selectableChipColors3 = selectableChipColors;
                        boolean z9 = z2;
                        boolean z10 = z;
                        if (z9 && !z10) {
                            selectableChipColors3.getClass();
                        } else {
                            selectableChipColors3.getClass();
                        }
                        if (z9 && !z10) {
                            selectableChipColors3.getClass();
                        } else {
                            selectableChipColors3.getClass();
                        }
                        if (z9 && !z10) {
                            selectableChipColors3.getClass();
                        } else {
                            selectableChipColors3.getClass();
                        }
                        ChipKt.a(function2, textStyle, 0L, function6, function4, function5, 0L, 0L, paddingValues, composer, 0);
                    }
                    return Unit.a;
                }
            }), composerImpl, ((i >> 15) & 57344) | (i & 14) | ((i >> 3) & 112) | (i & 7168) | ((i20 << 21) & 1879048192), 64);
            z4 = z8;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new ChipKt$SelectableChip$3(z, modifier, function0, z4, function2, textStyle, function3, function4, function5, shape, selectableChipColors, selectableChipElevation, borderStroke, paddingValues, mutableInteractionSource, iA, iA2);
        }
        return Unit.a;
    }
}
