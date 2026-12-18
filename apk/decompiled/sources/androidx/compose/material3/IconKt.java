package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterModifierKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.platform.InspectableValueKt;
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
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class IconKt {
    public static final Modifier a = SizeKt.k(Modifier.Companion.f, 24.0f);

    /* JADX WARN: Code duplicated, block: B:78:0x0117  */
    public static final void a(final Painter painter, final String str, final Modifier modifier, final long j, Composer composer, final int i) {
        Painter painter2;
        int i2;
        Modifier modifierB;
        ComposerImpl composerImplO = composer.o(-2142239481);
        if ((i & 6) == 0) {
            painter2 = painter;
            i2 = (composerImplO.k(painter2) ? 4 : 2) | i;
        } else {
            painter2 = painter;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImplO.I(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImplO.I(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImplO.i(j) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
        } else {
            composerImplO.n0();
            if ((i & 1) != 0 && !composerImplO.Z()) {
                composerImplO.v();
            }
            composerImplO.U();
            composerImplO.e(69356724);
            boolean z = (((i2 & 7168) ^ 3072) > 2048 && composerImplO.i(j)) || (i2 & 3072) == 2048;
            Object objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
            if (z || objF == composer$Companion$Empty$1) {
                objF = Color.c(j, Color.g) ? null : ColorFilter.Companion.a(j, 5);
                composerImplO.C(objF);
            }
            ColorFilter colorFilter = (ColorFilter) objF;
            composerImplO.T(false);
            composerImplO.e(69356847);
            Modifier modifier2 = Modifier.Companion.f;
            if (str != null) {
                composerImplO.e(69356912);
                boolean z2 = (i2 & 112) == 32;
                Object objF2 = composerImplO.f();
                if (z2 || objF2 == composer$Companion$Empty$1) {
                    objF2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object i(Object obj) {
                            SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                            SemanticsPropertiesKt.k(semanticsPropertyReceiver, str);
                            SemanticsPropertiesKt.q(semanticsPropertyReceiver, 5);
                            return Unit.a;
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                modifierB = SemanticsModifierKt.b(modifier2, false, (Function1) objF2);
            } else {
                modifierB = modifier2;
            }
            composerImplO.T(false);
            Function1 function1 = InspectableValueKt.a;
            Modifier modifier3 = modifierB;
            if (Size.a(painter2.c(), Size.c)) {
                modifier2 = a;
            } else {
                long jC = painter2.c();
                if (Float.isInfinite(Size.d(jC)) && Float.isInfinite(Size.b(jC))) {
                    modifier2 = a;
                }
            }
            BoxKt.a(PainterModifierKt.a(modifier.K(modifier2), painter2, ContentScale.Companion.b, 0.0f, colorFilter, 22).K(modifier3), composerImplO, 0);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    IconKt.a(painter, str, modifier, j, (Composer) obj, RecomposeScopeImplKt.a(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final ImageVector imageVector, String str, Modifier modifier, long j, Composer composer, final int i, final int i2) {
        int i3;
        final String str2;
        final Modifier modifier2;
        final long j2;
        ComposerImpl composerImplO = composer.o(-126890956);
        int i4 = (composerImplO.I(imageVector) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= composerImplO.I(str) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
        } else {
            i3 = i4 | (composerImplO.I(modifier) ? 256 : 128);
        }
        int i6 = i3 | 1024;
        if ((i6 & 1171) == 1170 && composerImplO.r()) {
            composerImplO.v();
            j2 = j;
            modifier2 = modifier;
            str2 = str;
        } else {
            composerImplO.n0();
            if ((i & 1) == 0 || composerImplO.Z()) {
                if (i5 != 0) {
                    modifier = Modifier.Companion.f;
                }
                j = ((Color) composerImplO.w(ContentColorKt.a)).a;
            } else {
                composerImplO.v();
            }
            int i7 = i6 & (-7169);
            Modifier modifier3 = modifier;
            long j3 = j;
            composerImplO.U();
            a(VectorPainterKt.c(imageVector, composerImplO), str, modifier3, j3, composerImplO, (i7 & 112) | 8 | (i7 & 896));
            str2 = str;
            modifier2 = modifier3;
            j2 = j3;
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.IconKt$Icon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    IconKt.b(imageVector, str2, modifier2, j2, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }
}
