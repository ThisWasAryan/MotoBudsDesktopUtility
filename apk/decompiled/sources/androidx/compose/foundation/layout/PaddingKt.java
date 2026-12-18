package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PaddingKt {
    public static PaddingValuesImpl a(int i, float f) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        float f2 = (i & 2) == 0 ? 40.0f : 0.0f;
        return new PaddingValuesImpl(f, f2, f, f2);
    }

    public static PaddingValuesImpl b(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return new PaddingValuesImpl(f, f2, f3, f4);
    }

    public static final float c(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.f ? paddingValues.c(layoutDirection) : paddingValues.b(layoutDirection);
    }

    public static final float d(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.f ? paddingValues.b(layoutDirection) : paddingValues.c(layoutDirection);
    }

    public static final Modifier e(Modifier modifier, final PaddingValues paddingValues) {
        return modifier.K(new PaddingValuesElement(paddingValues, new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                ((InspectorInfo) obj).getClass();
                throw null;
            }
        }));
    }

    public static final Modifier f(Modifier modifier, float f) {
        return modifier.K(new PaddingElement(f, f, f, f, new PaddingKt$padding$3(1)));
    }

    public static final Modifier g(Modifier modifier, float f, float f2) {
        return modifier.K(new PaddingElement(f, f2, f, f2, new PaddingKt$padding$2(1)));
    }

    public static Modifier h(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return g(modifier, f, f2);
    }

    public static final Modifier i(Modifier modifier, float f, float f2, float f3, float f4) {
        return modifier.K(new PaddingElement(f, f2, f3, f4, new PaddingKt$padding$1(1)));
    }

    public static Modifier j(Modifier modifier, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return i(modifier, f, f2, f3, f4);
    }
}
