package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.PrimaryNavigationTabTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class TabRowDefaults$PrimaryIndicator$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ TabRowDefaults g;
    public final /* synthetic */ Modifier h;
    public final /* synthetic */ float i;
    public final /* synthetic */ float j;
    public final /* synthetic */ long k;
    public final /* synthetic */ Shape l;
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowDefaults$PrimaryIndicator$1(TabRowDefaults tabRowDefaults, Modifier modifier, float f, float f2, long j, Shape shape, int i) {
        super(2);
        this.g = tabRowDefaults;
        this.h = modifier;
        this.i = f;
        this.j = f2;
        this.k = j;
        this.l = shape;
        this.m = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(this.m | 1);
        ComposerImpl composerImplO = ((Composer) obj).o(-1895596205);
        Modifier modifier = this.h;
        int i = (composerImplO.I(modifier) ? 4 : 2) | iA;
        int i2 = iA & 48;
        float f = this.i;
        if (i2 == 0) {
            i |= composerImplO.g(f) ? 32 : 16;
        }
        int i3 = (i | 25984) & 9363;
        float f2 = this.j;
        long jD = this.k;
        Shape shape = this.l;
        if (i3 == 9362 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.n0();
            if ((iA & 1) == 0 || composerImplO.Z()) {
                RoundedCornerShape roundedCornerShape = PrimaryNavigationTabTokens.a;
                jD = ColorSchemeKt.d(ColorSchemeKeyTokens.m, composerImplO);
                shape = PrimaryNavigationTabTokens.a;
                f2 = 3.0f;
            } else {
                composerImplO.v();
            }
            composerImplO.U();
            SpacerKt.a(composerImplO, BackgroundKt.a(SizeKt.j(SizeKt.f(modifier, f2), f), jD, shape));
        }
        Shape shape2 = shape;
        long j = jD;
        float f3 = f2;
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new TabRowDefaults$PrimaryIndicator$1(this.g, modifier, f, f3, j, shape2, iA);
        }
        return Unit.a;
    }
}
