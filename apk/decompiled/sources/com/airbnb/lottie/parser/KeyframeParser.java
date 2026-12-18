package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class KeyframeParser {
    public static SparseArrayCompat b;
    public static final LinearInterpolator a = new LinearInterpolator();
    public static final JsonReader.Options c = JsonReader.Options.a("t", "s", "e", "o", "i", "h", "to", "ti");
    public static final JsonReader.Options d = JsonReader.Options.a("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        WeakReference weakReference;
        Interpolator interpolatorA;
        pointF.x = MiscUtils.b(pointF.x, -1.0f, 1.0f);
        pointF.y = MiscUtils.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = MiscUtils.b(pointF2.x, -1.0f, 1.0f);
        float fB = MiscUtils.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        ThreadLocal threadLocal = Utils.a;
        int i = f != 0.0f ? (int) (527.0f * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        if (fB != 0.0f) {
            i = (int) (i * 31 * fB);
        }
        synchronized (KeyframeParser.class) {
            if (b == null) {
                b = new SparseArrayCompat(0);
            }
            weakReference = (WeakReference) b.b(i);
        }
        Interpolator interpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
        if (weakReference != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorA = PathInterpolatorCompat.a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            interpolatorA = "The Path cannot loop back on itself.".equals(e.getMessage()) ? PathInterpolatorCompat.a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        try {
            WeakReference weakReference2 = new WeakReference(interpolatorA);
            synchronized (KeyframeParser.class) {
                b.d(i, weakReference2);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return interpolatorA;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0215  */
    public static Keyframe b(JsonReader jsonReader, LottieComposition lottieComposition, float f, ValueParser valueParser, boolean z, boolean z2) {
        Object obj;
        Interpolator interpolatorA;
        Object obj2;
        Interpolator interpolatorA2;
        Interpolator interpolatorA3;
        Interpolator interpolatorA4;
        Keyframe keyframe;
        JsonReader.Options options;
        PointF pointF;
        PointF pointF2;
        PointF pointF3;
        JsonReader.Options options2 = c;
        LinearInterpolator linearInterpolator = a;
        if (!z || !z2) {
            JsonReader.Options options3 = options2;
            if (!z) {
                return new Keyframe(valueParser.a(jsonReader, f));
            }
            jsonReader.c();
            PointF pointFB = null;
            Object objA = null;
            boolean z3 = false;
            PointF pointFB2 = null;
            float fI = 0.0f;
            PointF pointFB3 = null;
            PointF pointFB4 = null;
            Object objA2 = null;
            while (jsonReader.f()) {
                JsonReader.Options options4 = options3;
                switch (jsonReader.O(options4)) {
                    case 0:
                        fI = (float) jsonReader.i();
                        break;
                    case 1:
                        objA2 = valueParser.a(jsonReader, f);
                        break;
                    case 2:
                        objA = valueParser.a(jsonReader, f);
                        break;
                    case 3:
                        pointFB2 = JsonUtils.b(jsonReader, 1.0f);
                        break;
                    case 4:
                        pointFB = JsonUtils.b(jsonReader, 1.0f);
                        break;
                    case 5:
                        z3 = jsonReader.k() == 1;
                        break;
                    case 6:
                        pointFB3 = JsonUtils.b(jsonReader, f);
                        break;
                    case 7:
                        pointFB4 = JsonUtils.b(jsonReader, f);
                        break;
                    default:
                        jsonReader.T();
                        break;
                }
                options3 = options4;
            }
            jsonReader.e();
            if (!z3) {
                if (pointFB2 == null || pointFB == null) {
                    obj = objA;
                } else {
                    interpolatorA = a(pointFB2, pointFB);
                    obj = objA;
                }
                Keyframe keyframe2 = new Keyframe(lottieComposition, objA2, obj, interpolatorA, fI, (Float) null);
                keyframe2.o = pointFB3;
                keyframe2.p = pointFB4;
                return keyframe2;
            }
            obj = objA2;
            interpolatorA = linearInterpolator;
            Keyframe keyframe3 = new Keyframe(lottieComposition, objA2, obj, interpolatorA, fI, (Float) null);
            keyframe3.o = pointFB3;
            keyframe3.p = pointFB4;
            return keyframe3;
        }
        jsonReader.c();
        PointF pointF4 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z4 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF5 = null;
        Object objA3 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        float fI2 = 0.0f;
        Object objA4 = null;
        while (jsonReader.f()) {
            int iO = jsonReader.O(options2);
            JsonReader.Options options5 = d;
            linearInterpolator = linearInterpolator;
            JsonReader.Token token = JsonReader.Token.h;
            z4 = z4;
            JsonReader.Token token2 = JsonReader.Token.l;
            switch (iO) {
                case 0:
                    options = options2;
                    pointF = pointFB5;
                    fI2 = (float) jsonReader.i();
                    pointFB6 = pointFB6;
                    pointFB5 = pointF;
                    options2 = options;
                    break;
                case 1:
                    objA3 = valueParser.a(jsonReader, f);
                    options2 = options2;
                    linearInterpolator = linearInterpolator;
                    break;
                case 2:
                    objA4 = valueParser.a(jsonReader, f);
                    options2 = options2;
                    linearInterpolator = linearInterpolator;
                    break;
                case 3:
                    JsonReader.Options options6 = options2;
                    pointFB5 = pointFB5;
                    PointF pointF8 = pointFB6;
                    objA3 = objA3;
                    if (jsonReader.H() == token) {
                        jsonReader.c();
                        float fI3 = 0.0f;
                        float fI4 = 0.0f;
                        float fI5 = 0.0f;
                        float fI6 = 0.0f;
                        while (jsonReader.f()) {
                            int iO2 = jsonReader.O(options5);
                            if (iO2 != 0) {
                                if (iO2 != 1) {
                                    jsonReader.T();
                                } else if (jsonReader.H() == token2) {
                                    fI6 = (float) jsonReader.i();
                                    fI4 = fI6;
                                } else {
                                    jsonReader.a();
                                    fI4 = (float) jsonReader.i();
                                    fI6 = jsonReader.H() == token2 ? (float) jsonReader.i() : fI4;
                                    jsonReader.d();
                                }
                            } else if (jsonReader.H() == token2) {
                                fI5 = (float) jsonReader.i();
                                fI3 = fI5;
                            } else {
                                jsonReader.a();
                                fI3 = (float) jsonReader.i();
                                fI5 = jsonReader.H() == token2 ? (float) jsonReader.i() : fI3;
                                jsonReader.d();
                            }
                        }
                        PointF pointF9 = new PointF(fI3, fI4);
                        pointF6 = new PointF(fI5, fI6);
                        jsonReader.e();
                        pointF5 = pointF9;
                    } else {
                        pointFB7 = JsonUtils.b(jsonReader, f);
                    }
                    options2 = options6;
                    linearInterpolator = linearInterpolator;
                    pointFB6 = pointF8;
                    break;
                case 4:
                    Object obj3 = objA3;
                    if (jsonReader.H() != token) {
                        options2 = options2;
                        pointFB8 = JsonUtils.b(jsonReader, f);
                        objA3 = obj3;
                        options2 = options2;
                        linearInterpolator = linearInterpolator;
                    } else {
                        jsonReader.c();
                        float fI7 = 0.0f;
                        float fI8 = 0.0f;
                        float fI9 = 0.0f;
                        float fI10 = 0.0f;
                        while (jsonReader.f()) {
                            JsonReader.Options options7 = options2;
                            int iO3 = jsonReader.O(options5);
                            if (iO3 != 0) {
                                pointF3 = pointFB6;
                                if (iO3 != 1) {
                                    jsonReader.T();
                                } else if (jsonReader.H() == token2) {
                                    fI10 = (float) jsonReader.i();
                                    pointFB5 = pointFB5;
                                    fI8 = fI10;
                                } else {
                                    pointF2 = pointFB5;
                                    jsonReader.a();
                                    fI8 = (float) jsonReader.i();
                                    fI10 = jsonReader.H() == token2 ? (float) jsonReader.i() : fI8;
                                    jsonReader.d();
                                    pointFB5 = pointF2;
                                }
                            } else {
                                pointF2 = pointFB5;
                                pointF3 = pointFB6;
                                if (jsonReader.H() == token2) {
                                    fI9 = (float) jsonReader.i();
                                    pointFB5 = pointF2;
                                    fI7 = fI9;
                                } else {
                                    jsonReader.a();
                                    fI7 = (float) jsonReader.i();
                                    fI9 = jsonReader.H() == token2 ? (float) jsonReader.i() : fI7;
                                    jsonReader.d();
                                    pointFB5 = pointF2;
                                }
                            }
                            options2 = options7;
                            pointFB6 = pointF3;
                        }
                        options = options2;
                        pointF = pointFB5;
                        PointF pointF10 = new PointF(fI7, fI8);
                        pointF4 = new PointF(fI9, fI10);
                        jsonReader.e();
                        objA3 = obj3;
                        pointF7 = pointF10;
                        pointFB5 = pointF;
                        options2 = options;
                    }
                    break;
                case 5:
                    z4 = jsonReader.k() == 1;
                    linearInterpolator = linearInterpolator;
                    break;
                case 6:
                    pointFB5 = JsonUtils.b(jsonReader, f);
                    z4 = z4;
                    linearInterpolator = linearInterpolator;
                    break;
                case 7:
                    pointFB6 = JsonUtils.b(jsonReader, f);
                    z4 = z4;
                    linearInterpolator = linearInterpolator;
                    break;
                default:
                    jsonReader.T();
                    z4 = z4;
                    linearInterpolator = linearInterpolator;
                    break;
            }
        }
        PointF pointF11 = pointFB5;
        PointF pointF12 = pointFB6;
        LinearInterpolator linearInterpolator2 = linearInterpolator;
        boolean z5 = z4;
        Object obj4 = objA3;
        jsonReader.e();
        if (!z5) {
            if (pointFB7 != null && pointFB8 != null) {
                interpolatorA4 = a(pointFB7, pointFB8);
                obj2 = objA4;
                interpolatorA2 = null;
                interpolatorA3 = null;
            } else if (pointF5 == null || pointF6 == null || pointF7 == null || pointF4 == null) {
                obj2 = objA4;
            } else {
                interpolatorA2 = a(pointF5, pointF7);
                interpolatorA3 = a(pointF6, pointF4);
                obj2 = objA4;
                interpolatorA4 = null;
            }
            if (interpolatorA2 != null || interpolatorA3 == null) {
                keyframe = new Keyframe(lottieComposition, obj4, obj2, interpolatorA4, fI2, (Float) null);
            } else {
                keyframe = new Keyframe(lottieComposition, obj4, obj2, interpolatorA2, interpolatorA3, fI2);
            }
            keyframe.o = pointF11;
            keyframe.p = pointF12;
            return keyframe;
        }
        obj2 = obj4;
        interpolatorA4 = linearInterpolator2;
        interpolatorA2 = null;
        interpolatorA3 = null;
        if (interpolatorA2 != null) {
            keyframe = new Keyframe(lottieComposition, obj4, obj2, interpolatorA4, fI2, (Float) null);
        } else {
            keyframe = new Keyframe(lottieComposition, obj4, obj2, interpolatorA4, fI2, (Float) null);
        }
        keyframe.o = pointF11;
        keyframe.p = pointF12;
        return keyframe;
    }
}
