package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.h9;
import defpackage.l;
import defpackage.yb;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class PathParser {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ExtractFloatResult {
        public boolean a;
    }

    public static boolean a(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr.length != pathDataNodeArr2.length) {
            return false;
        }
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            PathDataNode pathDataNode = pathDataNodeArr[i];
            char c = pathDataNode.a;
            PathDataNode pathDataNode2 = pathDataNodeArr2[i];
            if (c != pathDataNode2.a || pathDataNode.b.length != pathDataNode2.b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] b(float[] fArr, int i) {
        if (i < 0) {
            yb.g();
            return null;
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i, length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4 A[Catch: NumberFormatException -> 0x00b2, TryCatch #0 {NumberFormatException -> 0x00b2, blocks: (B:22:0x0054, B:24:0x0067, B:25:0x006e, B:27:0x0074, B:31:0x0080, B:45:0x009f, B:35:0x0089, B:40:0x0095, B:47:0x00a4, B:50:0x00b4, B:54:0x00bb, B:55:0x00be), top: B:70:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb A[Catch: NumberFormatException -> 0x00b2, TryCatch #0 {NumberFormatException -> 0x00b2, blocks: (B:22:0x0054, B:24:0x0067, B:25:0x006e, B:27:0x0074, B:31:0x0080, B:45:0x009f, B:35:0x0089, B:40:0x0095, B:47:0x00a4, B:50:0x00b4, B:54:0x00bb, B:55:0x00be), top: B:70:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static PathDataNode[] c(String str) {
        int i;
        String strTrim;
        float[] fArrB;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i5 < str.length()) {
            while (i5 < str.length()) {
                char cCharAt = str.charAt(i5);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i4, i5).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i3) != 'z' || strTrim.charAt(i3) == 'Z') {
                                fArrB = new float[i3];
                                i2 = i3;
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    ExtractFloatResult extractFloatResult = new ExtractFloatResult();
                                    int length = strTrim.length();
                                    int i6 = i3;
                                    int i7 = 1;
                                    boolean z5 = i3;
                                    while (i7 < length) {
                                        extractFloatResult.a = z5;
                                        boolean z6 = z5;
                                        boolean z7 = z6 ? 1 : 0;
                                        boolean z8 = z7 ? 1 : 0;
                                        int i8 = i7;
                                        boolean z9 = z6;
                                        boolean z10 = z7;
                                        while (i8 < strTrim.length()) {
                                            char cCharAt2 = strTrim.charAt(i8);
                                            if (cCharAt2 == ' ') {
                                                z = false;
                                                z2 = true;
                                                z3 = z10;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                                                        z4 = z8;
                                                        z4 = z8;
                                                        if (i8 != i7 && !z9) {
                                                            extractFloatResult.a = true;
                                                            break;
                                                        } else {
                                                            z = false;
                                                            z3 = z10;
                                                            z2 = z4;
                                                            break;
                                                        }
                                                    case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                                                        z = false;
                                                        z2 = true;
                                                        z3 = z10;
                                                        break;
                                                    case '.':
                                                        if (!z10) {
                                                            z = false;
                                                            z3 = true;
                                                            z2 = z8;
                                                        } else {
                                                            extractFloatResult.a = true;
                                                            z4 = true;
                                                            z = false;
                                                            z3 = z10;
                                                            z2 = z4;
                                                        }
                                                        break;
                                                    default:
                                                        z4 = z8;
                                                        z = false;
                                                        z3 = z10;
                                                        z2 = z4;
                                                        break;
                                                }
                                            } else {
                                                z = true;
                                                z3 = z10;
                                                z2 = z8;
                                            }
                                            if (z2) {
                                                if (i7 < i8) {
                                                    int i9 = (i6 == true ? 1 : 0) + 1;
                                                    fArr[i6 == true ? 1 : 0] = Float.parseFloat(strTrim.substring(i7, i8));
                                                    i6 = i9;
                                                }
                                                if (extractFloatResult.a) {
                                                    i7 = i8;
                                                } else {
                                                    i7 = i8 + 1;
                                                }
                                                z5 = 0;
                                                i6 = i6;
                                            } else {
                                                i8++;
                                                z9 = z;
                                                z10 = z3;
                                                z8 = z2;
                                            }
                                        }
                                        if (i7 < i8) {
                                            int i10 = (i6 == true ? 1 : 0) + 1;
                                            fArr[i6 == true ? 1 : 0] = Float.parseFloat(strTrim.substring(i7, i8));
                                            i6 = i10;
                                        }
                                        if (extractFloatResult.a) {
                                            i7 = i8;
                                        } else {
                                            i7 = i8 + 1;
                                        }
                                        z5 = 0;
                                        i6 = i6;
                                    }
                                    fArrB = b(fArr, i6 == true ? 1 : 0);
                                    i2 = 0;
                                } catch (NumberFormatException e) {
                                    h9.o(l.k("error in parsing \"", strTrim, "\""), e);
                                    return null;
                                }
                            }
                            arrayList.add(new PathDataNode(strTrim.charAt(i2), fArrB));
                        }
                        i4 = i5;
                        i5++;
                        i3 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i5++;
            }
            strTrim = str.substring(i4, i5).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i3) != 'z') {
                    fArrB = new float[i3];
                    i2 = i3;
                } else {
                    fArrB = new float[i3];
                    i2 = i3;
                }
                arrayList.add(new PathDataNode(strTrim.charAt(i2), fArrB));
            }
            i4 = i5;
            i5++;
            i3 = 0;
        }
        if (i5 - i4 != 1 || i4 >= str.length()) {
            i = 0;
        } else {
            i = 0;
            arrayList.add(new PathDataNode(str.charAt(i4), new float[0]));
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[i]);
    }

    public static PathDataNode[] d(PathDataNode[] pathDataNodeArr) {
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            pathDataNodeArr2[i] = new PathDataNode(pathDataNodeArr[i]);
        }
        return pathDataNodeArr2;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class PathDataNode {
        public char a;
        public final float[] b;

        public PathDataNode(PathDataNode pathDataNode) {
            this.a = pathDataNode.a;
            float[] fArr = pathDataNode.b;
            this.b = PathParser.b(fArr, fArr.length);
        }

        public static void a(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            double d;
            double d2;
            double radians = Math.toRadians(f7);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d3 = f;
            double d4 = f2;
            double d5 = f5;
            double d6 = ((d4 * dSin) + (d3 * dCos)) / d5;
            double d7 = f6;
            double d8 = ((d4 * dCos) + (((double) (-f)) * dSin)) / d7;
            double d9 = f4;
            double d10 = ((d9 * dSin) + (((double) f3) * dCos)) / d5;
            double d11 = ((d9 * dCos) + (((double) (-f3)) * dSin)) / d7;
            double d12 = d6 - d10;
            double d13 = d8 - d11;
            double d14 = (d6 + d10) / 2.0d;
            double d15 = (d8 + d11) / 2.0d;
            double d16 = (d13 * d13) + (d12 * d12);
            if (d16 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d17 = (1.0d / d16) - 0.25d;
            if (d17 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d16);
                float fSqrt = (float) (Math.sqrt(d16) / 1.99999d);
                a(path, f, f2, f3, f4, f5 * fSqrt, fSqrt * f6, f7, z, z2);
                return;
            }
            double dSqrt = Math.sqrt(d17);
            double d18 = dSqrt * d12;
            double d19 = dSqrt * d13;
            if (z == z2) {
                d = d14 - d19;
                d2 = d15 + d18;
            } else {
                d = d14 + d19;
                d2 = d15 - d18;
            }
            double dAtan2 = Math.atan2(d8 - d2, d6 - d);
            double dAtan3 = Math.atan2(d11 - d2, d10 - d) - dAtan2;
            if (z2 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d20 = d * d5;
            double d21 = d2 * d7;
            double d22 = (d20 * dCos) - (d21 * dSin);
            double d23 = (d21 * dCos) + (d20 * dSin);
            int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
            double dCos2 = Math.cos(radians);
            double dSin2 = Math.sin(radians);
            double dCos3 = Math.cos(dAtan2);
            double dSin3 = Math.sin(dAtan2);
            double d24 = -d5;
            double d25 = d24 * dCos2;
            double d26 = d7 * dSin2;
            double d27 = (d25 * dSin3) - (d26 * dCos3);
            double d28 = d24 * dSin2;
            double d29 = d7 * dCos2;
            double d30 = dAtan3 / ((double) iCeil);
            double d31 = (dCos3 * d29) + (dSin3 * d28);
            double d32 = d3;
            double d33 = d4;
            int i = 0;
            double d34 = dAtan2;
            while (i < iCeil) {
                double d35 = d34 + d30;
                double dSin4 = Math.sin(d35);
                double dCos4 = Math.cos(d35);
                int i2 = iCeil;
                double d36 = (((d5 * dCos2) * dCos4) + d22) - (d26 * dSin4);
                double d37 = (d29 * dSin4) + (d5 * dSin2 * dCos4) + d23;
                double d38 = (d25 * dSin4) - (d26 * dCos4);
                double d39 = (dCos4 * d29) + (dSin4 * d28);
                double d40 = d35 - d34;
                double dTan = Math.tan(d40 / 2.0d);
                double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d40)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d27 * dSqrt2) + d32), (float) ((d31 * dSqrt2) + d33), (float) (d36 - (dSqrt2 * d38)), (float) (d37 - (dSqrt2 * d39)), (float) d36, (float) d37);
                i++;
                d33 = d37;
                dCos2 = dCos2;
                d28 = d28;
                d34 = d35;
                d31 = d39;
                d32 = d36;
                iCeil = i2;
                d27 = d38;
                d30 = d30;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void b(PathDataNode[] pathDataNodeArr, Path path) {
            int i;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            PathDataNode[] pathDataNodeArr2 = pathDataNodeArr;
            float[] fArr = new float[6];
            int length = pathDataNodeArr2.length;
            int i2 = 0;
            int i3 = 0;
            char c = 'm';
            while (i3 < length) {
                PathDataNode pathDataNode = pathDataNodeArr2[i3];
                char c2 = pathDataNode.a;
                float[] fArr2 = pathDataNode.b;
                float f11 = fArr[i2];
                float f12 = fArr[1];
                float f13 = fArr[2];
                float f14 = fArr[3];
                float f15 = fArr[4];
                int i4 = i2;
                float f16 = fArr[5];
                switch (c2) {
                    case 'A':
                    case 'a':
                        i = 7;
                        break;
                    case 'C':
                    case 'c':
                        i = 6;
                        break;
                    case 'H':
                    case 'V':
                    case 'h':
                    case 'v':
                        i = 1;
                        break;
                    case 'Q':
                    case 'S':
                    case 'q':
                    case 's':
                        i = 4;
                        break;
                    case 'Z':
                    case 'z':
                        path.close();
                        path.moveTo(f15, f16);
                        f11 = f15;
                        f13 = f11;
                        f12 = f16;
                        f14 = f12;
                    default:
                        i = 2;
                        break;
                }
                float f17 = f15;
                float f18 = f16;
                float f19 = f11;
                float f20 = f12;
                int i5 = i4;
                while (i5 < fArr2.length) {
                    if (c2 == 'A') {
                        fArr2 = fArr2;
                        i5 = i5;
                        pathDataNode = pathDataNode;
                        float f21 = f20;
                        i3 = i3;
                        int i6 = i5 + 5;
                        int i7 = i5 + 6;
                        a(path, f19, f21, fArr2[i6], fArr2[i7], fArr2[i5], fArr2[i5 + 1], fArr2[i5 + 2], fArr2[i5 + 3] != 0.0f ? 1 : i4, fArr2[i5 + 4] != 0.0f ? 1 : i4);
                        f13 = fArr2[i6];
                        f = fArr2[i7];
                        f14 = f;
                        f2 = f13;
                    } else if (c2 == 'C') {
                        fArr2 = fArr2;
                        i5 = i5;
                        i3 = i3;
                        pathDataNode = pathDataNode;
                        int i8 = i5 + 2;
                        int i9 = i5 + 3;
                        int i10 = i5 + 4;
                        int i11 = i5 + 5;
                        path.cubicTo(fArr2[i5], fArr2[i5 + 1], fArr2[i8], fArr2[i9], fArr2[i10], fArr2[i11]);
                        float f22 = fArr2[i10];
                        float f23 = fArr2[i11];
                        f13 = fArr2[i8];
                        f14 = fArr2[i9];
                        f = f23;
                        f2 = f22;
                    } else if (c2 == 'H') {
                        fArr2 = fArr2;
                        i5 = i5;
                        pathDataNode = pathDataNode;
                        f = f20;
                        i3 = i3;
                        path.lineTo(fArr2[i5], f);
                        f2 = fArr2[i5];
                    } else if (c2 == 'Q') {
                        fArr2 = fArr2;
                        i5 = i5;
                        i3 = i3;
                        pathDataNode = pathDataNode;
                        int i12 = i5 + 1;
                        int i13 = i5 + 2;
                        int i14 = i5 + 3;
                        path.quadTo(fArr2[i5], fArr2[i12], fArr2[i13], fArr2[i14]);
                        float f24 = fArr2[i5];
                        float f25 = fArr2[i12];
                        float f26 = fArr2[i13];
                        float f27 = fArr2[i14];
                        f13 = f24;
                        f14 = f25;
                        f2 = f26;
                        f = f27;
                    } else if (c2 == 'V') {
                        fArr2 = fArr2;
                        i5 = i5;
                        i3 = i3;
                        pathDataNode = pathDataNode;
                        f2 = f19;
                        path.lineTo(f2, fArr2[i5]);
                        f = fArr2[i5];
                    } else if (c2 != 'a') {
                        if (c2 == 'c') {
                            fArr2 = fArr2;
                            i5 = i5;
                            int i15 = i5 + 2;
                            int i16 = i5 + 3;
                            int i17 = i5 + 4;
                            int i18 = i5 + 5;
                            path.rCubicTo(fArr2[i5], fArr2[i5 + 1], fArr2[i15], fArr2[i16], fArr2[i17], fArr2[i18]);
                            float f28 = fArr2[i15] + f19;
                            float f29 = fArr2[i16] + f20;
                            f19 += fArr2[i17];
                            f20 += fArr2[i18];
                            f13 = f28;
                            f14 = f29;
                        } else if (c2 != 'h') {
                            if (c2 != 'q') {
                                if (c2 != 'v') {
                                    if (c2 == 'L') {
                                        fArr2 = fArr2;
                                        i5 = i5;
                                        int i19 = i5 + 1;
                                        path.lineTo(fArr2[i5], fArr2[i19]);
                                        f2 = fArr2[i5];
                                        f = fArr2[i19];
                                    } else if (c2 == 'M') {
                                        fArr2 = fArr2;
                                        i5 = i5;
                                        f2 = fArr2[i5];
                                        f = fArr2[i5 + 1];
                                        if (i5 > 0) {
                                            path.lineTo(f2, f);
                                        } else {
                                            path.moveTo(f2, f);
                                            f17 = f2;
                                            f18 = f;
                                        }
                                    } else if (c2 == 'S') {
                                        fArr2 = fArr2;
                                        i5 = i5;
                                        if (c == 'c' || c == 's' || c == 'C' || c == 'S') {
                                            f19 = (f19 * 2.0f) - f13;
                                            f20 = (f20 * 2.0f) - f14;
                                        }
                                        float f30 = f19;
                                        float f31 = f20;
                                        int i20 = i5 + 1;
                                        int i21 = i5 + 2;
                                        int i22 = i5 + 3;
                                        path.cubicTo(f30, f31, fArr2[i5], fArr2[i20], fArr2[i21], fArr2[i22]);
                                        f13 = fArr2[i5];
                                        f14 = fArr2[i20];
                                        f2 = fArr2[i21];
                                        f = fArr2[i22];
                                    } else if (c2 == 'T') {
                                        fArr2 = fArr2;
                                        i5 = i5;
                                        if (c == 'q' || c == 't' || c == 'Q' || c == 'T') {
                                            f19 = (f19 * 2.0f) - f13;
                                            f20 = (f20 * 2.0f) - f14;
                                        }
                                        int i23 = i5 + 1;
                                        path.quadTo(f19, f20, fArr2[i5], fArr2[i23]);
                                        f2 = fArr2[i5];
                                        f = fArr2[i23];
                                        pathDataNode = pathDataNode;
                                        f13 = f19;
                                        f14 = f20;
                                    } else if (c2 == 'l') {
                                        fArr2 = fArr2;
                                        i5 = i5;
                                        int i24 = i5 + 1;
                                        path.rLineTo(fArr2[i5], fArr2[i24]);
                                        f19 += fArr2[i5];
                                        f6 = fArr2[i24];
                                    } else if (c2 == 'm') {
                                        fArr2 = fArr2;
                                        i5 = i5;
                                        float f32 = fArr2[i5];
                                        f19 += f32;
                                        float f33 = fArr2[i5 + 1];
                                        f20 += f33;
                                        if (i5 > 0) {
                                            path.rLineTo(f32, f33);
                                        } else {
                                            path.rMoveTo(f32, f33);
                                            pathDataNode = pathDataNode;
                                            f2 = f19;
                                            f17 = f2;
                                            f = f20;
                                            f18 = f;
                                        }
                                    } else if (c2 != 's') {
                                        if (c2 != 't') {
                                            f2 = f19;
                                        } else {
                                            if (c == 'q' || c == 't' || c == 'Q' || c == 'T') {
                                                f9 = f19 - f13;
                                                f10 = f20 - f14;
                                            } else {
                                                f10 = 0.0f;
                                                f9 = 0.0f;
                                            }
                                            int i25 = i5 + 1;
                                            path.rQuadTo(f9, f10, fArr2[i5], fArr2[i25]);
                                            float f34 = f9 + f19;
                                            float f35 = f10 + f20;
                                            float f36 = f19 + fArr2[i5];
                                            f20 += fArr2[i25];
                                            f14 = f35;
                                            f2 = f36;
                                            f13 = f34;
                                        }
                                        f = f20;
                                    } else {
                                        if (c == 'c' || c == 's' || c == 'C' || c == 'S') {
                                            f7 = f20 - f14;
                                            f8 = f19 - f13;
                                        } else {
                                            f8 = 0.0f;
                                            f7 = 0.0f;
                                        }
                                        int i26 = i5;
                                        int i27 = i26 + 1;
                                        int i28 = i26 + 2;
                                        int i29 = i26 + 3;
                                        fArr2 = fArr2;
                                        i5 = i26;
                                        path.rCubicTo(f8, f7, fArr2[i26], fArr2[i27], fArr2[i28], fArr2[i29]);
                                        f3 = fArr2[i5] + f19;
                                        f4 = fArr2[i27] + f20;
                                        f19 += fArr2[i28];
                                        f5 = fArr2[i29];
                                    }
                                    pathDataNode = pathDataNode;
                                } else {
                                    fArr2 = fArr2;
                                    i5 = i5;
                                    path.rLineTo(0.0f, fArr2[i5]);
                                    f6 = fArr2[i5];
                                }
                                f20 += f6;
                            } else {
                                fArr2 = fArr2;
                                i5 = i5;
                                int i30 = i5 + 1;
                                int i31 = i5 + 2;
                                int i32 = i5 + 3;
                                path.rQuadTo(fArr2[i5], fArr2[i30], fArr2[i31], fArr2[i32]);
                                f3 = fArr2[i5] + f19;
                                f4 = fArr2[i30] + f20;
                                f19 += fArr2[i31];
                                f5 = fArr2[i32];
                            }
                            f20 += f5;
                            f13 = f3;
                            f14 = f4;
                        } else {
                            fArr2 = fArr2;
                            i5 = i5;
                            path.rLineTo(fArr2[i5], 0.0f);
                            f19 += fArr2[i5];
                        }
                        pathDataNode = pathDataNode;
                        f2 = f19;
                        f = f20;
                    } else {
                        fArr2 = fArr2;
                        i5 = i5;
                        int i33 = i5 + 5;
                        float f37 = fArr2[i33] + f19;
                        int i34 = i5 + 6;
                        float f38 = fArr2[i34] + f20;
                        pathDataNode = pathDataNode;
                        float f39 = f19;
                        float f40 = f20;
                        i3 = i3;
                        a(path, f39, f40, f37, f38, fArr2[i5], fArr2[i5 + 1], fArr2[i5 + 2], fArr2[i5 + 3] != 0.0f ? 1 : i4, fArr2[i5 + 4] != 0.0f ? 1 : i4);
                        f2 = f39 + fArr2[i33];
                        f = f40 + fArr2[i34];
                        f13 = f2;
                        f14 = f;
                    }
                    i5 += i;
                    path = path;
                    pathDataNode = pathDataNode;
                    c2 = c2;
                    i3 = i3;
                    f19 = f2;
                    f20 = f;
                    c = c2;
                    fArr2 = fArr2;
                }
                fArr[i4] = f19;
                fArr[1] = f20;
                fArr[2] = f13;
                fArr[3] = f14;
                fArr[4] = f17;
                fArr[5] = f18;
                c = pathDataNode.a;
                i3++;
                pathDataNodeArr2 = pathDataNodeArr;
                i2 = i4;
            }
        }

        public PathDataNode(char c, float[] fArr) {
            this.a = c;
            this.b = fArr;
        }
    }
}
