package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalMaterial3Api
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/BottomSheetDefaults;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Stable
@SourceDebugExtension
public final class BottomSheetDefaults {
    public static final BottomSheetDefaults a = new BottomSheetDefaults();

    public final void a(Modifier modifier, float f, float f2, Shape shape, long j, Composer composer, final int i) {
        Modifier modifier2;
        final float f3;
        final float f4;
        Shape shape2;
        long j2;
        ComposerImpl composerImpl;
        final Modifier modifier3;
        final float f5;
        final float f6;
        final Shape shape3;
        final long j3;
        ComposerImpl composerImplO = composer.o(-1364277227);
        if (((i | 9654) & 9363) == 9362 && composerImplO.r()) {
            composerImplO.v();
            modifier3 = modifier;
            f5 = f;
            f6 = f2;
            shape3 = shape;
            j3 = j;
            composerImpl = composerImplO;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                CornerBasedShape cornerBasedShape = ((Shapes) composerImplO.w(ShapesKt.a)).e;
                long jB = Color.b(0.4f, ColorSchemeKt.d(ColorSchemeKeyTokens.k, composerImplO));
                modifier2 = Modifier.Companion.f;
                f3 = 32.0f;
                f4 = 4.0f;
                shape2 = cornerBasedShape;
                j2 = jB;
            } else {
                composerImplO.v();
                modifier2 = modifier;
                f3 = f;
                f4 = f2;
                shape2 = shape;
                j2 = j;
            }
            composerImplO.U();
            final String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_bottom_sheet_drag_handle_description, composerImplO);
            Modifier modifierH = PaddingKt.h(modifier2, 0.0f, 22.0f, 1);
            composerImplO.e(-363350248);
            boolean zI = composerImplO.I(strA);
            Object objF = composerImplO.f();
            if (zI || objF == Composer.Companion.a) {
                objF = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        SemanticsPropertiesKt.k((SemanticsPropertyReceiver) obj, strA);
                        return Unit.a;
                    }
                };
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            composerImpl = composerImplO;
            SurfaceKt.a(SemanticsModifierKt.b(modifierH, false, (Function1) objF), shape2, j2, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.b(composerImplO, -1039573072, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composer2.r()) {
                        composer2.v();
                    } else {
                        BoxKt.a(SizeKt.l(Modifier.Companion.f, f3, f4), composer2, 0);
                    }
                    return Unit.a;
                }
            }), composerImpl, 12582912, 120);
            modifier3 = modifier2;
            f5 = f3;
            f6 = f4;
            shape3 = shape2;
            j3 = j2;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(modifier3, f5, f6, shape3, j3, i) { // from class: androidx.compose.material3.BottomSheetDefaults$DragHandle$3
                public final /* synthetic */ Modifier h;
                public final /* synthetic */ float i;
                public final /* synthetic */ float j;
                public final /* synthetic */ Shape k;
                public final /* synthetic */ long l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(196609);
                    this.g.a(this.h, this.i, this.j, this.k, this.l, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }
}
