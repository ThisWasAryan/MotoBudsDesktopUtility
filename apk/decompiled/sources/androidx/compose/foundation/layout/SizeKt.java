package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SizeKt {
    public static final FillElement a = new FillElement(Direction.g);
    public static final FillElement b;
    public static final FillElement c;
    public static final WrapContentElement d;
    public static final WrapContentElement e;
    public static final WrapContentElement f;
    public static final WrapContentElement g;

    static {
        Direction direction = Direction.f;
        b = new FillElement(direction);
        Direction direction2 = Direction.h;
        c = new FillElement(direction2);
        BiasAlignment.Vertical vertical = Alignment.Companion.i;
        d = new WrapContentElement(direction, new WrapContentElement$Companion$height$1(vertical), vertical);
        BiasAlignment.Vertical vertical2 = Alignment.Companion.h;
        e = new WrapContentElement(direction, new WrapContentElement$Companion$height$1(vertical2), vertical2);
        BiasAlignment biasAlignment = Alignment.Companion.d;
        f = new WrapContentElement(direction2, new WrapContentElement$Companion$size$1(biasAlignment), biasAlignment);
        BiasAlignment biasAlignment2 = Alignment.Companion.a;
        g = new WrapContentElement(direction2, new WrapContentElement$Companion$size$1(biasAlignment2), biasAlignment2);
    }

    public static final Modifier a(Modifier modifier, float f2, float f3) {
        return modifier.K(new UnspecifiedConstraintsElement(f2, f3));
    }

    public static /* synthetic */ Modifier b(Modifier modifier, float f2, int i) {
        float f3 = (i & 1) != 0 ? Float.NaN : 24.0f;
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return a(modifier, f3, f2);
    }

    public static final Modifier c(Modifier modifier, float f2) {
        return modifier.K(new SizeElement(0.0f, f2, 0.0f, f2, true, InspectableValueKt.a(), 5));
    }

    public static final Modifier d(Modifier modifier, float f2, float f3) {
        return modifier.K(new SizeElement(0.0f, f2, 0.0f, f3, true, InspectableValueKt.a(), 5));
    }

    public static /* synthetic */ Modifier e(Modifier modifier, float f2, int i) {
        if ((i & 1) != 0) {
            f2 = Float.NaN;
        }
        return d(modifier, f2, (i & 2) == 0 ? 568.0f : Float.NaN);
    }

    public static final Modifier f(Modifier modifier, float f2) {
        return modifier.K(new SizeElement(0.0f, f2, 0.0f, f2, false, InspectableValueKt.a(), 5));
    }

    public static final Modifier g(Modifier modifier, float f2) {
        return modifier.K(new SizeElement(f2, f2, f2, f2, false, InspectableValueKt.a()));
    }

    public static final Modifier h(Modifier modifier, float f2, float f3) {
        return modifier.K(new SizeElement(f2, f3, f2, f3, false, InspectableValueKt.a()));
    }

    public static Modifier i(Modifier modifier) {
        return modifier.K(new SizeElement(20.0f, 20.0f, Float.NaN, Float.NaN, false, InspectableValueKt.a()));
    }

    public static final Modifier j(Modifier modifier, float f2) {
        return modifier.K(new SizeElement(f2, 0.0f, f2, 0.0f, false, InspectableValueKt.a(), 10));
    }

    public static final Modifier k(Modifier modifier, float f2) {
        return modifier.K(new SizeElement(f2, f2, f2, f2, true, InspectableValueKt.a()));
    }

    public static final Modifier l(Modifier modifier, float f2, float f3) {
        return modifier.K(new SizeElement(f2, f3, f2, f3, true, InspectableValueKt.a()));
    }

    public static Modifier m(Modifier modifier, float f2, float f3, float f4, int i) {
        return modifier.K(new SizeElement(f2, (i & 2) != 0 ? Float.NaN : f3, (i & 4) != 0 ? Float.NaN : f4, Float.NaN, true, InspectableValueKt.a()));
    }

    public static final Modifier n(Modifier modifier, float f2) {
        return modifier.K(new SizeElement(f2, 0.0f, f2, 0.0f, true, InspectableValueKt.a(), 10));
    }

    public static Modifier o(Modifier modifier, float f2, int i) {
        return modifier.K(new SizeElement((i & 1) != 0 ? Float.NaN : 80.0f, 0.0f, (i & 2) != 0 ? Float.NaN : f2, 0.0f, true, InspectableValueKt.a(), 10));
    }

    public static Modifier p(Modifier modifier) {
        WrapContentElement wrapContentElement;
        BiasAlignment.Vertical vertical = Alignment.Companion.i;
        if (Intrinsics.a(vertical, vertical)) {
            wrapContentElement = d;
        } else if (Intrinsics.a(vertical, Alignment.Companion.h)) {
            wrapContentElement = e;
        } else {
            wrapContentElement = new WrapContentElement(Direction.f, new WrapContentElement$Companion$height$1(vertical), vertical);
        }
        return modifier.K(wrapContentElement);
    }

    public static Modifier q(Modifier modifier, BiasAlignment biasAlignment, int i) {
        WrapContentElement wrapContentElement;
        int i2 = i & 1;
        BiasAlignment biasAlignment2 = Alignment.Companion.d;
        if (i2 != 0) {
            biasAlignment = biasAlignment2;
        }
        if (biasAlignment.equals(biasAlignment2)) {
            wrapContentElement = f;
        } else if (biasAlignment.equals(Alignment.Companion.a)) {
            wrapContentElement = g;
        } else {
            wrapContentElement = new WrapContentElement(Direction.h, new WrapContentElement$Companion$size$1(biasAlignment), biasAlignment);
        }
        return modifier.K(wrapContentElement);
    }
}
