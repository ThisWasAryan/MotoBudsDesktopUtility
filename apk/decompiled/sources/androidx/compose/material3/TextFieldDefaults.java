package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/TextFieldDefaults;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldDefaults {
    public static final TextFieldDefaults a = new TextFieldDefaults();

    public static PaddingValuesImpl b() {
        float f = TextFieldImplKt.b;
        return new PaddingValuesImpl(f, TextFieldImplKt.d, f, 0.0f);
    }

    public final void a(final boolean z, final boolean z2, final InteractionSource interactionSource, final TextFieldColors textFieldColors, final Shape shape, Composer composer, final int i) {
        int i2;
        ComposerImpl composerImplO = composer.o(918564008);
        if ((i & 6) == 0) {
            i2 = (composerImplO.c(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.c(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.I(interactionSource) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.I(textFieldColors) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImplO.I(shape) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImplO.I(this) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.n0();
            if ((i & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            BoxKt.a(ComposedModifierKt.a(BackgroundKt.a(Modifier.Companion.f, ((Color) textFieldColors.a(z, z2, interactionSource, composerImplO, i2 & 8190).getF()).a, shape), InspectableValueKt.a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.material3.TextFieldDefaults$indicatorLine$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object g(Object obj, Object obj2, Object obj3) {
                    Composer composer2 = (Composer) obj2;
                    ((Number) obj3).intValue();
                    composer2.e(-891038934);
                    final BorderStroke borderStroke = (BorderStroke) TextFieldDefaultsKt.a(z, z2, interactionSource, textFieldColors, 2.0f, 1.0f, composer2, 0).getF();
                    final float f = borderStroke.a;
                    Modifier modifierD = DrawModifierKt.d(Modifier.Companion.f, new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material3.TextFieldKt$drawIndicatorLine$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj4) {
                            ContentDrawScope contentDrawScope = (ContentDrawScope) obj4;
                            contentDrawScope.v1();
                            float f2 = f;
                            if (!Dp.a(f2, 0.0f)) {
                                float g = contentDrawScope.getG() * f2;
                                float fB = Size.b(contentDrawScope.t()) - (g / 2.0f);
                                contentDrawScope.r1(borderStroke.b, OffsetKt.a(0.0f, fB), OffsetKt.a(Size.d(contentDrawScope.t()), fB), g, (432 & 64) != 0 ? 1.0f : 0.0f);
                            }
                            return Unit.a;
                        }
                    });
                    composer2.G();
                    return modifierD;
                }
            }), composerImplO, 0);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$ContainerBox$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    this.g.a(z, z2, interactionSource, textFieldColors, shape, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
