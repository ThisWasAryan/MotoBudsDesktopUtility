package androidx.compose.ui.graphics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Connector;
import androidx.compose.ui.graphics.colorspace.Connector$Companion$identity$1;
import androidx.compose.ui.graphics.colorspace.Rgb;
import defpackage.l;
import kotlin.Metadata;
import kotlin.UnsignedKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/graphics/Color;", "", "Companion", "value", "Lkotlin/ULong;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Immutable
@JvmInline
@SourceDebugExtension
public final class Color {
    public static final long b = ColorKt.c(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final /* synthetic */ int h = 0;
    public final long a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/Color$Companion;", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        ColorKt.c(4282664004L);
        ColorKt.c(4287137928L);
        ColorKt.c(4291611852L);
        c = ColorKt.c(4294967295L);
        d = ColorKt.c(4294901760L);
        ColorKt.c(4278255360L);
        e = ColorKt.c(4278190335L);
        ColorKt.c(4294967040L);
        ColorKt.c(4278255615L);
        ColorKt.c(4294902015L);
        f = ColorKt.b(0);
        float[] fArr = ColorSpaces.a;
        g = ColorKt.a(0.0f, 0.0f, 0.0f, 0.0f, ColorSpaces.s);
    }

    public /* synthetic */ Color(long j) {
        this.a = j;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0024 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    /* JADX WARN: Code duplicated, block: B:18:0x002f  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    public static final long a(long j, ColorSpace colorSpace) {
        Connector connector$Companion$identity$1;
        Connector connector;
        ColorSpace colorSpaceF = f(j);
        if (Intrinsics.a(colorSpace, colorSpaceF)) {
            return j;
        }
        Rgb rgb = ColorSpaces.c;
        if (colorSpaceF == rgb) {
            if (colorSpace == rgb) {
                connector$Companion$identity$1 = Connector.e;
            } else if (colorSpace == ColorSpaces.t) {
                connector$Companion$identity$1 = Connector.f;
            } else if (colorSpaceF == colorSpace) {
                Connector$Companion$identity$1 connector$Companion$identity$2 = Connector.e;
                connector$Companion$identity$1 = new Connector$Companion$identity$1(colorSpaceF, colorSpaceF, 1);
            } else {
                if (ColorModel.a(colorSpaceF.b, 12884901888L) || !ColorModel.a(colorSpace.b, 12884901888L)) {
                    connector = new Connector(colorSpaceF, colorSpace, 0);
                } else {
                    connector = new Connector.RgbConnector((Rgb) colorSpaceF, (Rgb) colorSpace);
                }
                connector$Companion$identity$1 = connector;
            }
        } else if (colorSpaceF == ColorSpaces.t && colorSpace == rgb) {
            connector$Companion$identity$1 = Connector.g;
        } else if (colorSpaceF == colorSpace) {
            Connector$Companion$identity$1 connector$Companion$identity$3 = Connector.e;
            connector$Companion$identity$1 = new Connector$Companion$identity$1(colorSpaceF, colorSpaceF, 1);
        } else {
            if (ColorModel.a(colorSpaceF.b, 12884901888L)) {
                connector = new Connector(colorSpaceF, colorSpace, 0);
            } else {
                connector = new Connector(colorSpaceF, colorSpace, 0);
            }
            connector$Companion$identity$1 = connector;
        }
        return connector$Companion$identity$1.a(h(j), g(j), e(j), d(j));
    }

    public static long b(float f2, long j) {
        return ColorKt.a(h(j), g(j), e(j), f2, f(j));
    }

    public static final boolean c(long j, long j2) {
        return j == j2;
    }

    public static final float d(long j) {
        float fA;
        float f2;
        if ((63 & j) == 0) {
            fA = (float) UnsignedKt.a((j >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fA = (float) UnsignedKt.a((j >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fA / f2;
    }

    public static final float e(long j) {
        return (63 & j) == 0 ? ((float) UnsignedKt.a((j >>> 32) & 255)) / 255.0f : Float16.b((short) ((j >>> 16) & 65535));
    }

    public static final ColorSpace f(long j) {
        float[] fArr = ColorSpaces.a;
        return ColorSpaces.u[(int) (j & 63)];
    }

    public static final float g(long j) {
        return (63 & j) == 0 ? ((float) UnsignedKt.a((j >>> 40) & 255)) / 255.0f : Float16.b((short) ((j >>> 32) & 65535));
    }

    public static final float h(long j) {
        return (63 & j) == 0 ? ((float) UnsignedKt.a((j >>> 48) & 255)) / 255.0f : Float16.b((short) ((j >>> 48) & 65535));
    }

    public static String i(long j) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(h(j));
        sb.append(", ");
        sb.append(g(j));
        sb.append(", ");
        sb.append(e(j));
        sb.append(", ");
        sb.append(d(j));
        sb.append(", ");
        return l.o(sb, f(j).a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Color) {
            return this.a == ((Color) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return i(this.a);
    }
}
