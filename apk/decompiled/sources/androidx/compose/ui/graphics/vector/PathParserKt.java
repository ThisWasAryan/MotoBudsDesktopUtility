package androidx.compose.ui.graphics.vector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.graphics.Path;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PathParserKt {
    public static final void a(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d5;
        double d11 = (d7 / 180.0d) * 3.141592653589793d;
        double dCos = Math.cos(d11);
        double dSin = Math.sin(d11);
        double d12 = ((d2 * dSin) + (d * dCos)) / d10;
        double d13 = ((d2 * dCos) + ((-d) * dSin)) / d6;
        double d14 = ((d4 * dSin) + (d3 * dCos)) / d10;
        double d15 = ((d4 * dCos) + ((-d3) * dSin)) / d6;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = (d12 + d14) / 2.0d;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d17 * d17) + (d16 * d16);
        if (d20 == 0.0d) {
            return;
        }
        double d21 = (1.0d / d20) - 0.25d;
        if (d21 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d20) / 1.99999d);
            a(path, d, d2, d3, d4, d10 * dSqrt, d6 * dSqrt, d7, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d21);
        double d22 = d16 * dSqrt2;
        double d23 = dSqrt2 * d17;
        if (z == z2) {
            d8 = d18 - d23;
            d9 = d19 + d22;
        } else {
            d8 = d18 + d23;
            d9 = d19 - d22;
        }
        double dAtan2 = Math.atan2(d13 - d9, d12 - d8);
        double dAtan3 = Math.atan2(d15 - d9, d14 - d8) - dAtan2;
        if (z2 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d24 = d8 * d10;
        double d25 = d9 * d6;
        double d26 = (d24 * dCos) - (d25 * dSin);
        double d27 = (d25 * dCos) + (d24 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(d11);
        double dSin2 = Math.sin(d11);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d28 = -d10;
        double d29 = d28 * dCos2;
        double d30 = d6 * dSin2;
        double d31 = (d29 * dSin3) - (d30 * dCos3);
        double d32 = d28 * dSin2;
        double d33 = d6 * dCos2;
        double d34 = (dCos3 * d33) + (dSin3 * d32);
        double d35 = dAtan3 / ((double) iCeil);
        double d36 = dAtan2;
        double d37 = d31;
        int i = 0;
        double d38 = d34;
        double d39 = d2;
        while (i < iCeil) {
            double d40 = d36 + d35;
            double dSin4 = Math.sin(d40);
            double dCos4 = Math.cos(d40);
            int i2 = iCeil;
            double d41 = (((d10 * dCos2) * dCos4) + d26) - (d30 * dSin4);
            double d42 = (d33 * dSin4) + (d10 * dSin2 * dCos4) + d27;
            double d43 = (d29 * dSin4) - (d30 * dCos4);
            double d44 = (dCos4 * d33) + (dSin4 * d32);
            double d45 = d40 - d36;
            double dTan = Math.tan(d45 / 2.0d);
            double dSqrt3 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d45)) / 3.0d;
            path.b((float) ((d37 * dSqrt3) + d), (float) ((d38 * dSqrt3) + d39), (float) (d41 - (dSqrt3 * d43)), (float) (d42 - (dSqrt3 * d44)), (float) d41, (float) d42);
            d35 = d35;
            d = d41;
            i++;
            d32 = d32;
            dSin2 = dSin2;
            d26 = d26;
            d36 = d40;
            d38 = d44;
            d37 = d43;
            iCeil = i2;
            d39 = d42;
            d10 = d5;
        }
    }

    public static final void b(List list, Path path) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        List list2 = list;
        Path path2 = path;
        int i = path2.i();
        path2.j();
        path2.h(i);
        PathNode pathNode = list2.isEmpty() ? PathNode.Close.c : (PathNode) list2.get(0);
        int size = list2.size();
        float f9 = 0.0f;
        int i2 = 0;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        while (i2 < size) {
            PathNode pathNode2 = (PathNode) list2.get(i2);
            if (pathNode2 instanceof PathNode.Close) {
                path2.close();
                path2.a(f12, f13);
                f10 = f12;
                f14 = f10;
                f11 = f13;
                f15 = f11;
            } else if (pathNode2 instanceof PathNode.RelativeMoveTo) {
                PathNode.RelativeMoveTo relativeMoveTo = (PathNode.RelativeMoveTo) pathNode2;
                float f16 = relativeMoveTo.c;
                f14 += f16;
                float f17 = relativeMoveTo.d;
                f15 += f17;
                path2.d(f16, f17);
                f12 = f14;
                f13 = f15;
            } else if (pathNode2 instanceof PathNode.MoveTo) {
                PathNode.MoveTo moveTo = (PathNode.MoveTo) pathNode2;
                float f18 = moveTo.c;
                float f19 = moveTo.d;
                path2.a(f18, f19);
                f13 = f19;
                f15 = f13;
                f12 = f18;
                f14 = f12;
            } else if (pathNode2 instanceof PathNode.RelativeLineTo) {
                PathNode.RelativeLineTo relativeLineTo = (PathNode.RelativeLineTo) pathNode2;
                float f20 = relativeLineTo.d;
                float f21 = relativeLineTo.c;
                path2.m(f21, f20);
                f14 += f21;
                f15 += f20;
            } else if (pathNode2 instanceof PathNode.LineTo) {
                PathNode.LineTo lineTo = (PathNode.LineTo) pathNode2;
                float f22 = lineTo.d;
                float f23 = lineTo.c;
                path2.c(f23, f22);
                f14 = f23;
                f15 = f22;
            } else if (pathNode2 instanceof PathNode.RelativeHorizontalTo) {
                float f24 = ((PathNode.RelativeHorizontalTo) pathNode2).c;
                path2.m(f24, f9);
                f14 += f24;
            } else if (pathNode2 instanceof PathNode.HorizontalTo) {
                float f25 = ((PathNode.HorizontalTo) pathNode2).c;
                path2.c(f25, f15);
                f14 = f25;
            } else if (pathNode2 instanceof PathNode.RelativeVerticalTo) {
                float f26 = ((PathNode.RelativeVerticalTo) pathNode2).c;
                path2.m(f9, f26);
                f15 += f26;
            } else {
                if (pathNode2 instanceof PathNode.VerticalTo) {
                    float f27 = ((PathNode.VerticalTo) pathNode2).c;
                    path2.c(f14, f27);
                    f15 = f27;
                } else {
                    if (pathNode2 instanceof PathNode.RelativeCurveTo) {
                        PathNode.RelativeCurveTo relativeCurveTo = (PathNode.RelativeCurveTo) pathNode2;
                        path2.e(relativeCurveTo.c, relativeCurveTo.d, relativeCurveTo.e, relativeCurveTo.f, relativeCurveTo.g, relativeCurveTo.h);
                        f6 = relativeCurveTo.e + f14;
                        f7 = relativeCurveTo.f + f15;
                        f14 += relativeCurveTo.g;
                        f8 = relativeCurveTo.h;
                    } else if (pathNode2 instanceof PathNode.CurveTo) {
                        PathNode.CurveTo curveTo = (PathNode.CurveTo) pathNode2;
                        path.b(curveTo.c, curveTo.d, curveTo.e, curveTo.f, curveTo.g, curveTo.h);
                        float f28 = curveTo.e;
                        float f29 = curveTo.f;
                        f14 = curveTo.g;
                        f15 = curveTo.h;
                        size = size;
                        i2 = i2;
                        pathNode2 = pathNode2;
                        f9 = 0.0f;
                        f10 = f28;
                        f11 = f29;
                    } else if (pathNode2 instanceof PathNode.RelativeReflectiveCurveTo) {
                        if (pathNode.a) {
                            float f30 = f14 - f10;
                            f5 = f15 - f11;
                            f4 = f30;
                        } else {
                            f4 = 0.0f;
                            f5 = 0.0f;
                        }
                        PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (PathNode.RelativeReflectiveCurveTo) pathNode2;
                        path.e(f4, f5, relativeReflectiveCurveTo.c, relativeReflectiveCurveTo.d, relativeReflectiveCurveTo.e, relativeReflectiveCurveTo.f);
                        f6 = relativeReflectiveCurveTo.c + f14;
                        f7 = relativeReflectiveCurveTo.d + f15;
                        f14 += relativeReflectiveCurveTo.e;
                        f8 = relativeReflectiveCurveTo.f;
                    } else {
                        if (pathNode2 instanceof PathNode.ReflectiveCurveTo) {
                            if (pathNode.a) {
                                f14 = (f14 * 2.0f) - f10;
                                f15 = (2.0f * f15) - f11;
                            }
                            PathNode.ReflectiveCurveTo reflectiveCurveTo = (PathNode.ReflectiveCurveTo) pathNode2;
                            path.b(f14, f15, reflectiveCurveTo.c, reflectiveCurveTo.d, reflectiveCurveTo.e, reflectiveCurveTo.f);
                            f3 = reflectiveCurveTo.c;
                            float f31 = reflectiveCurveTo.d;
                            f14 = reflectiveCurveTo.e;
                            f15 = reflectiveCurveTo.f;
                            f9 = 0.0f;
                            f11 = f31;
                        } else if (pathNode2 instanceof PathNode.RelativeQuadTo) {
                            PathNode.RelativeQuadTo relativeQuadTo = (PathNode.RelativeQuadTo) pathNode2;
                            float f32 = relativeQuadTo.f;
                            float f33 = relativeQuadTo.e;
                            float f34 = relativeQuadTo.d;
                            float f35 = relativeQuadTo.c;
                            path.g(f35, f34, f33, f32);
                            float f36 = f35 + f14;
                            float f37 = f34 + f15;
                            f14 += f33;
                            f15 += f32;
                            f10 = f36;
                            f11 = f37;
                            size = size;
                            i2 = i2;
                            pathNode2 = pathNode2;
                            f9 = 0.0f;
                        } else {
                            if (pathNode2 instanceof PathNode.QuadTo) {
                                PathNode.QuadTo quadTo = (PathNode.QuadTo) pathNode2;
                                float f38 = quadTo.f;
                                float f39 = quadTo.e;
                                float f40 = quadTo.d;
                                f3 = quadTo.c;
                                path.f(f3, f40, f39, f38);
                                f15 = f38;
                                f14 = f39;
                                f11 = f40;
                            } else if (pathNode2 instanceof PathNode.RelativeReflectiveQuadTo) {
                                if (pathNode.b) {
                                    f = f14 - f10;
                                    f2 = f15 - f11;
                                } else {
                                    f = 0.0f;
                                    f2 = 0.0f;
                                }
                                PathNode.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (PathNode.RelativeReflectiveQuadTo) pathNode2;
                                float f41 = relativeReflectiveQuadTo.d;
                                float f42 = relativeReflectiveQuadTo.c;
                                path.g(f, f2, f42, f41);
                                f3 = f + f14;
                                float f43 = f2 + f15;
                                f14 += f42;
                                f15 += f41;
                                f11 = f43;
                            } else if (pathNode2 instanceof PathNode.ReflectiveQuadTo) {
                                if (pathNode.b) {
                                    f14 = (f14 * 2.0f) - f10;
                                    f15 = (2.0f * f15) - f11;
                                }
                                PathNode.ReflectiveQuadTo reflectiveQuadTo = (PathNode.ReflectiveQuadTo) pathNode2;
                                float f44 = reflectiveQuadTo.d;
                                float f45 = reflectiveQuadTo.c;
                                path.f(f14, f15, f45, f44);
                                size = size;
                                i2 = i2;
                                f11 = f15;
                                pathNode2 = pathNode2;
                                f9 = 0.0f;
                                f15 = f44;
                                f10 = f14;
                                f14 = f45;
                            } else if (pathNode2 instanceof PathNode.RelativeArcTo) {
                                PathNode.RelativeArcTo relativeArcTo = (PathNode.RelativeArcTo) pathNode2;
                                float f46 = relativeArcTo.h + f14;
                                float f47 = relativeArcTo.i + f15;
                                i2 = i2;
                                size = size;
                                f9 = 0.0f;
                                a(path, f14, f15, f46, f47, relativeArcTo.c, relativeArcTo.d, relativeArcTo.e, relativeArcTo.f, relativeArcTo.g);
                                f12 = f12;
                                f13 = f13;
                                f10 = f46;
                                f14 = f10;
                                f11 = f47;
                                f15 = f11;
                                pathNode2 = pathNode2;
                            } else {
                                size = size;
                                i2 = i2;
                                float f48 = f12;
                                float f49 = f13;
                                f9 = 0.0f;
                                if (pathNode2 instanceof PathNode.ArcTo) {
                                    PathNode.ArcTo arcTo = (PathNode.ArcTo) pathNode2;
                                    float f50 = arcTo.i;
                                    float f51 = arcTo.h;
                                    pathNode2 = pathNode2;
                                    a(path, f14, f15, f51, f50, arcTo.c, arcTo.d, arcTo.e, arcTo.f, arcTo.g);
                                    f11 = f50;
                                    f15 = f11;
                                    f12 = f48;
                                    f13 = f49;
                                    f10 = f51;
                                    f14 = f10;
                                } else {
                                    pathNode2 = pathNode2;
                                    f12 = f48;
                                    f13 = f49;
                                }
                            }
                            f9 = 0.0f;
                        }
                        f10 = f3;
                    }
                    f15 += f8;
                    f10 = f6;
                    f11 = f7;
                    size = size;
                    i2 = i2;
                    pathNode2 = pathNode2;
                    f9 = 0.0f;
                }
                i2++;
                list2 = list;
                path2 = path;
                size = size;
                pathNode = pathNode2;
                f9 = f9;
            }
            pathNode2 = pathNode2;
            i2++;
            list2 = list;
            path2 = path;
            size = size;
            pathNode = pathNode2;
            f9 = f9;
        }
    }
}
