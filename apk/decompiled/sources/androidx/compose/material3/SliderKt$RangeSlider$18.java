package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class SliderKt$RangeSlider$18 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ RangeSliderState g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ SliderColors j;
    public final /* synthetic */ MutableInteractionSource k;
    public final /* synthetic */ MutableInteractionSource l;
    public final /* synthetic */ ComposableLambdaImpl m;
    public final /* synthetic */ ComposableLambdaImpl n;
    public final /* synthetic */ ComposableLambdaImpl o;
    public final /* synthetic */ int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$RangeSlider$18(RangeSliderState rangeSliderState, Modifier modifier, boolean z, SliderColors sliderColors, MutableInteractionSource mutableInteractionSource, MutableInteractionSource mutableInteractionSource2, ComposableLambdaImpl composableLambdaImpl, ComposableLambdaImpl composableLambdaImpl2, ComposableLambdaImpl composableLambdaImpl3, int i) {
        super(2);
        this.g = rangeSliderState;
        this.h = modifier;
        this.i = z;
        this.j = sliderColors;
        this.k = mutableInteractionSource;
        this.l = mutableInteractionSource2;
        this.m = composableLambdaImpl;
        this.n = composableLambdaImpl2;
        this.o = composableLambdaImpl3;
        this.p = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.p | 1);
        float f = SliderKt.b;
        ComposerImpl composerImplO = ((Composer) obj).o(511405654);
        int i2 = iA & 6;
        RangeSliderState rangeSliderState = this.g;
        if (i2 == 0) {
            i = (composerImplO.I(rangeSliderState) ? 4 : 2) | iA;
        } else {
            i = iA;
        }
        int i3 = iA & 48;
        Modifier modifier = this.h;
        if (i3 == 0) {
            i |= composerImplO.I(modifier) ? 32 : 16;
        }
        int i4 = iA & 384;
        boolean z = this.i;
        if (i4 == 0) {
            i |= composerImplO.c(z) ? 256 : 128;
        }
        if ((iA & 3072) == 0) {
            i |= 1024;
        }
        int i5 = iA & 24576;
        MutableInteractionSource mutableInteractionSource = this.k;
        if (i5 == 0) {
            i |= composerImplO.I(mutableInteractionSource) ? 16384 : 8192;
        }
        int i6 = 196608 & iA;
        MutableInteractionSource mutableInteractionSource2 = this.l;
        if (i6 == 0) {
            i |= composerImplO.I(mutableInteractionSource2) ? 131072 : 65536;
        }
        int i7 = 1572864 & iA;
        ComposableLambdaImpl composableLambdaImpl = this.m;
        if (i7 == 0) {
            i |= composerImplO.k(composableLambdaImpl) ? 1048576 : 524288;
        }
        int i8 = 12582912 & iA;
        ComposableLambdaImpl composableLambdaImpl2 = this.n;
        if (i8 == 0) {
            i |= composerImplO.k(composableLambdaImpl2) ? 8388608 : 4194304;
        }
        int i9 = 100663296 & iA;
        ComposableLambdaImpl composableLambdaImpl3 = this.o;
        if (i9 == 0) {
            i |= composerImplO.k(composableLambdaImpl3) ? 67108864 : 33554432;
        }
        int i10 = 38347923 & i;
        SliderColors sliderColorsE = this.j;
        if (i10 == 38347922 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.n0();
            if ((iA & 1) == 0 || composerImplO.Z()) {
                sliderColorsE = SliderDefaults.e(composerImplO);
            } else {
                composerImplO.v();
            }
            int i11 = i & (-7169);
            composerImplO.U();
            int i12 = i11 >> 3;
            SliderKt.a(modifier, rangeSliderState, z, mutableInteractionSource, mutableInteractionSource2, composableLambdaImpl, composableLambdaImpl2, composableLambdaImpl3, composerImplO, (i11 & 896) | (i12 & 14) | ((i11 << 3) & 112) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (i12 & 29360128));
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new SliderKt$RangeSlider$18(rangeSliderState, modifier, z, sliderColorsE, mutableInteractionSource, mutableInteractionSource2, composableLambdaImpl, composableLambdaImpl2, composableLambdaImpl3, iA);
        }
        return Unit.a;
    }
}
