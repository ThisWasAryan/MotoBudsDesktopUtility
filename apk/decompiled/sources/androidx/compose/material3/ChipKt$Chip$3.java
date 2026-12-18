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
final class ChipKt$Chip$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ Modifier g;
    public final /* synthetic */ Function0 h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ Function2 j;
    public final /* synthetic */ TextStyle k;
    public final /* synthetic */ long l;
    public final /* synthetic */ Function2 m;
    public final /* synthetic */ Function2 n;
    public final /* synthetic */ Shape o;
    public final /* synthetic */ ChipColors p;
    public final /* synthetic */ ChipElevation q;
    public final /* synthetic */ BorderStroke r;
    public final /* synthetic */ PaddingValues s;
    public final /* synthetic */ MutableInteractionSource t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChipKt$Chip$3(Modifier modifier, Function0 function0, boolean z, Function2 function2, TextStyle textStyle, long j, Function2 function3, Function2 function4, Shape shape, ChipColors chipColors, ChipElevation chipElevation, BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, int i, int i2) {
        super(2);
        this.g = modifier;
        this.h = function0;
        this.i = z;
        this.j = function2;
        this.k = textStyle;
        this.l = j;
        this.m = function3;
        this.n = function4;
        this.o = shape;
        this.p = chipColors;
        this.q = chipElevation;
        this.r = borderStroke;
        this.s = paddingValues;
        this.t = mutableInteractionSource;
        this.u = i;
        this.v = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        boolean z;
        float f;
        Animatable animatable;
        boolean z2;
        AnimationState animationState;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        ComposerImpl composerImpl;
        BorderStroke borderStroke;
        boolean z3;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.u | 1);
        int iA2 = RecomposeScopeImplKt.a(this.v);
        int i4 = ChipKt.a;
        ComposerImpl composerImplO = ((Composer) obj).o(1400504719);
        int i5 = iA & 6;
        Modifier modifier = this.g;
        if (i5 == 0) {
            i = (composerImplO.I(modifier) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i6 = iA & 48;
        int i7 = i;
        Function0 function0 = this.h;
        if (i6 == 0) {
            i2 = (composerImplO.k(function0) ? 32 : 16) | i7;
        } else {
            i2 = i7;
        }
        int i8 = iA & 384;
        boolean z4 = this.i;
        if (i8 == 0) {
            i2 |= composerImplO.c(z4) ? 256 : 128;
        }
        int i9 = iA & 3072;
        final Function2 function5 = this.j;
        if (i9 == 0) {
            i2 |= composerImplO.k(function5) ? 2048 : 1024;
        }
        int i10 = iA & 24576;
        TextStyle textStyle = this.k;
        if (i10 == 0) {
            i2 |= composerImplO.I(textStyle) ? 16384 : 8192;
        }
        int i11 = 196608 & iA;
        int i12 = i2;
        final long j = this.l;
        if (i11 == 0) {
            i12 |= composerImplO.i(j) ? 131072 : 65536;
        }
        int i13 = 1572864 & iA;
        final Function2 function6 = this.m;
        if (i13 == 0) {
            i12 |= composerImplO.k(function6) ? 1048576 : 524288;
        }
        int i14 = 12582912 & iA;
        final Function2 function7 = this.n;
        if (i14 == 0) {
            i12 |= composerImplO.k(function7) ? 8388608 : 4194304;
        }
        int i15 = 100663296 & iA;
        Shape shape = this.o;
        if (i15 == 0) {
            i12 |= composerImplO.I(shape) ? 67108864 : 33554432;
        }
        int i16 = 805306368 & iA;
        final ChipColors chipColors = this.p;
        if (i16 == 0) {
            i12 |= composerImplO.I(chipColors) ? 536870912 : 268435456;
        }
        int i17 = i12;
        int i18 = iA2 & 6;
        ChipElevation chipElevation = this.q;
        if (i18 == 0) {
            i3 = iA2 | (composerImplO.I(chipElevation) ? 4 : 2);
        } else {
            i3 = iA2;
        }
        int i19 = iA2 & 48;
        BorderStroke borderStroke2 = this.r;
        if (i19 == 0) {
            i3 |= composerImplO.I(borderStroke2) ? 32 : 16;
        }
        if ((iA2 & 384) == 0) {
            i3 |= composerImplO.g(32.0f) ? 256 : 128;
        }
        int i20 = iA2 & 3072;
        final PaddingValues paddingValues = this.s;
        if (i20 == 0) {
            i3 |= composerImplO.I(paddingValues) ? 2048 : 1024;
        }
        int i21 = iA2 & 24576;
        MutableInteractionSource mutableInteractionSource = this.t;
        if (i21 == 0) {
            i3 |= composerImplO.I(mutableInteractionSource) ? 16384 : 8192;
        }
        int i22 = i3;
        if ((i17 & 306783379) == 306783378 && (i22 & 9363) == 9362 && composerImplO.r()) {
            composerImplO.v();
            mutableInteractionSource = mutableInteractionSource;
            composerImpl = composerImplO;
            iA2 = iA2;
            modifier = modifier;
            textStyle = textStyle;
            function3 = function6;
            function4 = function7;
            z3 = z4;
            paddingValues = paddingValues;
            function2 = function5;
            borderStroke = borderStroke2;
        } else {
            Modifier modifierB = SemanticsModifierKt.b(modifier, false, ChipKt$Chip$1.g);
            composerImplO.e(64045438);
            if (chipElevation == null) {
                mutableInteractionSource = mutableInteractionSource;
                function0 = function0;
                textStyle = textStyle;
                shape = shape;
                z = z4;
                i22 = i22;
                paddingValues = paddingValues;
                animationState = null;
                f = 0.0f;
                z2 = false;
            } else {
                int i23 = ((i17 >> 6) & 14) | ((i22 >> 9) & 112) | ((i22 << 6) & 896);
                composerImplO.e(1881877139);
                composerImplO.e(-2071499570);
                composerImplO.e(-1373742441);
                Object objF = composerImplO.f();
                Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                if (objF == composer$Companion$Empty$1) {
                    objF = new SnapshotStateList();
                    composerImplO.C(objF);
                }
                SnapshotStateList snapshotStateList = (SnapshotStateList) objF;
                composerImplO.T(false);
                composerImplO.e(-1373742363);
                Object objF2 = composerImplO.f();
                if (objF2 == composer$Companion$Empty$1) {
                    objF2 = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
                    composerImplO.C(objF2);
                }
                MutableState mutableState = (MutableState) objF2;
                composerImplO.T(false);
                composerImplO.e(-1373742273);
                boolean z5 = (((i23 & 112) ^ 48) > 32 && composerImplO.I(mutableInteractionSource)) || (i23 & 48) == 32;
                Object objF3 = composerImplO.f();
                if (z5 || objF3 == composer$Companion$Empty$1) {
                    objF3 = new ChipElevation$animateElevation$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerImplO.C(objF3);
                }
                composerImplO.T(false);
                EffectsKt.c(composerImplO, mutableInteractionSource, (Function2) objF3);
                Interaction interaction = (Interaction) CollectionsKt.F(snapshotStateList);
                float f2 = (!z4 || (interaction instanceof PressInteraction.Press) || (interaction instanceof HoverInteraction.Enter) || (interaction instanceof FocusInteraction.Focus) || !(interaction instanceof DragInteraction.Start)) ? 0.0f : 8.0f;
                composerImplO.e(-1373740288);
                Object objF4 = composerImplO.f();
                if (objF4 == composer$Companion$Empty$1) {
                    objF4 = new Animatable(new Dp(f2), VectorConvertersKt.c, null, 12);
                    composerImplO.C(objF4);
                }
                Animatable animatable2 = (Animatable) objF4;
                composerImplO.T(false);
                Dp dp = new Dp(f2);
                composerImplO.e(-1373740204);
                boolean zK = composerImplO.k(animatable2) | composerImplO.g(f2) | ((((i23 & 14) ^ 6) > 4 && composerImplO.c(z4)) || (i23 & 6) == 4) | composerImplO.k(interaction);
                Object objF5 = composerImplO.f();
                if (zK || objF5 == composer$Companion$Empty$1) {
                    z = z4;
                    f = 0.0f;
                    animatable = animatable2;
                    ChipElevation$animateElevation$2$1 chipElevation$animateElevation$2$1 = new ChipElevation$animateElevation$2$1(animatable, f2, z, interaction, mutableState, null);
                    composerImplO.C(chipElevation$animateElevation$2$1);
                    objF5 = chipElevation$animateElevation$2$1;
                } else {
                    z = z4;
                    f = 0.0f;
                    animatable = animatable2;
                }
                z2 = false;
                composerImplO.T(false);
                EffectsKt.c(composerImplO, dp, (Function2) objF5);
                animationState = animatable.c;
                composerImplO.T(false);
                composerImplO.T(false);
            }
            composerImplO.T(z2);
            if (animationState != null) {
                f = ((Dp) animationState.g.getF()).f;
            }
            final TextStyle textStyle2 = textStyle;
            final boolean z6 = z;
            function2 = function5;
            function3 = function6;
            function4 = function7;
            composerImpl = composerImplO;
            function0 = function0;
            shape = shape;
            SurfaceKt.c(function0, modifierB, z6, shape, 0L, 0L, 0.0f, f, borderStroke2, mutableInteractionSource, ComposableLambdaKt.b(composerImplO, -1985962652, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ChipKt$Chip$2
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
                        ChipKt.a(function5, textStyle2, j, function6, null, function7, 0L, 0L, paddingValues, composer, 24576);
                    }
                    return Unit.a;
                }
            }), composerImpl, ((i17 >> 3) & 14) | (i17 & 896) | ((i17 >> 15) & 7168) | ((i22 << 21) & 234881024) | ((i22 << 15) & 1879048192), 32);
            borderStroke = borderStroke2;
            z3 = z6;
        }
        Shape shape2 = shape;
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new ChipKt$Chip$3(modifier, function0, z3, function2, textStyle, j, function3, function4, shape2, chipColors, chipElevation, borderStroke, paddingValues, mutableInteractionSource, iA, iA2);
        }
        return Unit.a;
    }
}
