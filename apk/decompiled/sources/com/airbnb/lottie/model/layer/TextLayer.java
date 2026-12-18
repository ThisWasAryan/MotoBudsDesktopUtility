package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.TextDelegate;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.MutablePair;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class TextLayer extends BaseLayer {
    public final StringBuilder C;
    public final RectF D;
    public final Matrix E;
    public final Paint F;
    public final Paint G;
    public final HashMap H;
    public final LongSparseArray I;
    public final TextKeyframeAnimation J;
    public final LottieDrawable K;
    public final LottieComposition L;
    public final ColorKeyframeAnimation M;
    public ValueCallbackKeyframeAnimation N;
    public final ColorKeyframeAnimation O;
    public ValueCallbackKeyframeAnimation P;
    public final FloatKeyframeAnimation Q;
    public ValueCallbackKeyframeAnimation R;
    public final FloatKeyframeAnimation S;
    public ValueCallbackKeyframeAnimation T;
    public ValueCallbackKeyframeAnimation U;
    public ValueCallbackKeyframeAnimation V;

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.TextLayer$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 extends Paint {
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.TextLayer$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 extends Paint {
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.TextLayer$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            a = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public TextLayer(LottieDrawable lottieDrawable, Layer layer) {
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableColorValue animatableColorValue;
        AnimatableColorValue animatableColorValue2;
        super(lottieDrawable, layer);
        this.C = new StringBuilder(2);
        this.D = new RectF();
        this.E = new Matrix();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.setStyle(Paint.Style.FILL);
        this.F = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.setStyle(Paint.Style.STROKE);
        this.G = anonymousClass2;
        this.H = new HashMap();
        this.I = new LongSparseArray((Object) null);
        this.K = lottieDrawable;
        this.L = layer.b;
        TextKeyframeAnimation textKeyframeAnimationA = layer.q.a();
        this.J = textKeyframeAnimationA;
        textKeyframeAnimationA.a(this);
        g(textKeyframeAnimationA);
        AnimatableTextProperties animatableTextProperties = layer.r;
        if (animatableTextProperties != null && (animatableColorValue2 = animatableTextProperties.a) != null) {
            BaseKeyframeAnimation baseKeyframeAnimationA = animatableColorValue2.a();
            this.M = (ColorKeyframeAnimation) baseKeyframeAnimationA;
            baseKeyframeAnimationA.a(this);
            g(baseKeyframeAnimationA);
        }
        if (animatableTextProperties != null && (animatableColorValue = animatableTextProperties.b) != null) {
            BaseKeyframeAnimation baseKeyframeAnimationA2 = animatableColorValue.a();
            this.O = (ColorKeyframeAnimation) baseKeyframeAnimationA2;
            baseKeyframeAnimationA2.a(this);
            g(baseKeyframeAnimationA2);
        }
        if (animatableTextProperties != null && (animatableFloatValue2 = animatableTextProperties.c) != null) {
            BaseKeyframeAnimation baseKeyframeAnimationA3 = animatableFloatValue2.a();
            this.Q = (FloatKeyframeAnimation) baseKeyframeAnimationA3;
            baseKeyframeAnimationA3.a(this);
            g(baseKeyframeAnimationA3);
        }
        if (animatableTextProperties == null || (animatableFloatValue = animatableTextProperties.d) == null) {
            return;
        }
        BaseKeyframeAnimation baseKeyframeAnimationA4 = animatableFloatValue.a();
        this.S = (FloatKeyframeAnimation) baseKeyframeAnimationA4;
        baseKeyframeAnimationA4.a(this);
        g(baseKeyframeAnimationA4);
    }

    public static void t(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void u(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        LottieComposition lottieComposition = this.L;
        rectF.set(0.0f, 0.0f, lottieComposition.j.width(), lottieComposition.j.height());
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public final void f(LottieValueCallback lottieValueCallback, Object obj) {
        super.f(lottieValueCallback, obj);
        PointF pointF = LottieProperty.a;
        if (obj == 1) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.N;
            if (valueCallbackKeyframeAnimation != null) {
                p(valueCallbackKeyframeAnimation);
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.N = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.a(this);
            g(this.N);
            return;
        }
        if (obj == 2) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = this.P;
            if (valueCallbackKeyframeAnimation3 != null) {
                p(valueCallbackKeyframeAnimation3);
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation4 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.P = valueCallbackKeyframeAnimation4;
            valueCallbackKeyframeAnimation4.a(this);
            g(this.P);
            return;
        }
        if (obj == LottieProperty.n) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation5 = this.R;
            if (valueCallbackKeyframeAnimation5 != null) {
                p(valueCallbackKeyframeAnimation5);
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation6 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.R = valueCallbackKeyframeAnimation6;
            valueCallbackKeyframeAnimation6.a(this);
            g(this.R);
            return;
        }
        if (obj == LottieProperty.o) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation7 = this.T;
            if (valueCallbackKeyframeAnimation7 != null) {
                p(valueCallbackKeyframeAnimation7);
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation8 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.T = valueCallbackKeyframeAnimation8;
            valueCallbackKeyframeAnimation8.a(this);
            g(this.T);
            return;
        }
        if (obj == LottieProperty.A) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation9 = this.U;
            if (valueCallbackKeyframeAnimation9 != null) {
                p(valueCallbackKeyframeAnimation9);
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation10 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.U = valueCallbackKeyframeAnimation10;
            valueCallbackKeyframeAnimation10.a(this);
            g(this.U);
            return;
        }
        if (obj != LottieProperty.H) {
            if (obj == LottieProperty.J) {
                this.J.l(lottieValueCallback);
                return;
            }
            return;
        }
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation11 = this.V;
        if (valueCallbackKeyframeAnimation11 != null) {
            p(valueCallbackKeyframeAnimation11);
        }
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation12 = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
        this.V = valueCallbackKeyframeAnimation12;
        valueCallbackKeyframeAnimation12.a(this);
        g(this.V);
    }

    /* JADX WARN: Code duplicated, block: B:148:0x03df  */
    /* JADX WARN: Code duplicated, block: B:150:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:152:0x0400  */
    /* JADX WARN: Code duplicated, block: B:153:0x0404  */
    /* JADX WARN: Code duplicated, block: B:154:0x040e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0429  */
    /* JADX WARN: Code duplicated, block: B:161:0x0438  */
    /* JADX WARN: Code duplicated, block: B:177:0x0484  */
    /* JADX WARN: Code duplicated, block: B:178:0x048d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0496 A[LOOP:8: B:179:0x0494->B:180:0x0496, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:184:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:185:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:205:0x0479 A[SYNTHETIC] */
    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public final void k(Canvas canvas, Matrix matrix, int i) {
        FontAssetManager fontAssetManager;
        Typeface typeface;
        Typeface typefaceCreateFromAsset;
        int i2;
        float fFloatValue;
        float fC;
        List listAsList;
        int size;
        int i3;
        String str;
        float length;
        int iOrdinal;
        Canvas canvas2;
        float f;
        int length2;
        int iCodePointAt;
        int iCharCount;
        List list;
        long j;
        LongSparseArray longSparseArray;
        StringBuilder sb;
        int iCharCount2;
        int i4;
        String str2;
        int iCodePointAt2;
        Canvas canvas3;
        float f2;
        List list2;
        float fFloatValue2;
        TextLayer textLayer = this;
        canvas.save();
        LottieDrawable lottieDrawable = textLayer.K;
        if (lottieDrawable.r != null || lottieDrawable.f.g.f() <= 0) {
            canvas.concat(matrix);
        }
        DocumentData documentData = (DocumentData) textLayer.J.f();
        LottieComposition lottieComposition = textLayer.L;
        Font font = (Font) lottieComposition.e.get(documentData.b);
        if (font == null) {
            canvas.restore();
            return;
        }
        String str3 = font.b;
        String str4 = font.a;
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = textLayer.N;
        Paint paint = textLayer.F;
        if (valueCallbackKeyframeAnimation != null) {
            paint.setColor(((Integer) valueCallbackKeyframeAnimation.f()).intValue());
        } else {
            ColorKeyframeAnimation colorKeyframeAnimation = textLayer.M;
            if (colorKeyframeAnimation != null) {
                paint.setColor(((Integer) colorKeyframeAnimation.f()).intValue());
            } else {
                paint.setColor(documentData.h);
            }
        }
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = textLayer.P;
        Paint paint2 = textLayer.G;
        if (valueCallbackKeyframeAnimation2 != null) {
            paint2.setColor(((Integer) valueCallbackKeyframeAnimation2.f()).intValue());
        } else {
            ColorKeyframeAnimation colorKeyframeAnimation2 = textLayer.O;
            if (colorKeyframeAnimation2 != null) {
                paint2.setColor(((Integer) colorKeyframeAnimation2.f()).intValue());
            } else {
                paint2.setColor(documentData.i);
            }
        }
        BaseKeyframeAnimation baseKeyframeAnimation = textLayer.w.j;
        int iIntValue = ((baseKeyframeAnimation == null ? 100 : ((Integer) baseKeyframeAnimation.f()).intValue()) * 255) / 100;
        paint.setAlpha(iIntValue);
        paint2.setAlpha(iIntValue);
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = textLayer.R;
        if (valueCallbackKeyframeAnimation3 != null) {
            paint2.setStrokeWidth(((Float) valueCallbackKeyframeAnimation3.f()).floatValue());
        } else {
            FloatKeyframeAnimation floatKeyframeAnimation = textLayer.Q;
            if (floatKeyframeAnimation != null) {
                paint2.setStrokeWidth(((Float) floatKeyframeAnimation.f()).floatValue());
            } else {
                paint2.setStrokeWidth(Utils.c() * documentData.j * Utils.d(matrix));
            }
        }
        TextDelegate textDelegate = lottieDrawable.r;
        FloatKeyframeAnimation floatKeyframeAnimation2 = textLayer.S;
        if (textDelegate != null || lottieDrawable.f.g.f() <= 0) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation4 = textLayer.V;
            if (valueCallbackKeyframeAnimation4 == null || (typeface = (Typeface) valueCallbackKeyframeAnimation4.f()) == null) {
                if (lottieDrawable.getCallback() == null) {
                    fontAssetManager = null;
                } else {
                    if (lottieDrawable.p == null) {
                        lottieDrawable.p = new FontAssetManager(lottieDrawable.getCallback(), lottieDrawable.q);
                    }
                    fontAssetManager = lottieDrawable.p;
                }
                if (fontAssetManager != null) {
                    MutablePair mutablePair = fontAssetManager.a;
                    mutablePair.a = str4;
                    mutablePair.b = str3;
                    HashMap map = fontAssetManager.b;
                    Typeface typeface2 = (Typeface) map.get(mutablePair);
                    if (typeface2 != null) {
                        typeface = typeface2;
                    } else {
                        HashMap map2 = fontAssetManager.c;
                        Typeface typeface3 = (Typeface) map2.get(str4);
                        if (typeface3 != null) {
                            typefaceCreateFromAsset = typeface3;
                        } else {
                            typefaceCreateFromAsset = Typeface.createFromAsset(fontAssetManager.d, "fonts/" + str4 + fontAssetManager.e);
                            map2.put(str4, typefaceCreateFromAsset);
                        }
                        boolean zContains = str3.contains("Italic");
                        boolean zContains2 = str3.contains("Bold");
                        if (zContains && zContains2) {
                            i2 = 3;
                        } else if (zContains) {
                            i2 = 2;
                        } else {
                            i2 = zContains2 ? 1 : 0;
                        }
                        if (typefaceCreateFromAsset.getStyle() != i2) {
                            typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i2);
                        }
                        map.put(mutablePair, typefaceCreateFromAsset);
                        typeface = typefaceCreateFromAsset;
                    }
                } else {
                    typeface = null;
                }
                if (typeface == null) {
                    typeface = null;
                }
            }
            if (typeface != null) {
                String str5 = documentData.a;
                if (lottieDrawable.r != null) {
                    String str6 = textLayer.p.c;
                }
                paint.setTypeface(typeface);
                ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation5 = textLayer.U;
                float fFloatValue3 = valueCallbackKeyframeAnimation5 != null ? ((Float) valueCallbackKeyframeAnimation5.f()).floatValue() : documentData.c;
                paint.setTextSize(Utils.c() * fFloatValue3);
                paint2.setTypeface(paint.getTypeface());
                paint2.setTextSize(paint.getTextSize());
                float fC2 = Utils.c() * documentData.f;
                float f3 = documentData.e / 10.0f;
                ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation6 = textLayer.T;
                if (valueCallbackKeyframeAnimation6 != null) {
                    fFloatValue = ((Float) valueCallbackKeyframeAnimation6.f()).floatValue();
                } else {
                    if (floatKeyframeAnimation2 != null) {
                        fFloatValue = ((Float) floatKeyframeAnimation2.f()).floatValue();
                    }
                    fC = ((Utils.c() * f3) * fFloatValue3) / 100.0f;
                    listAsList = Arrays.asList(str5.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
                    size = listAsList.size();
                    i3 = 0;
                    while (i3 < size) {
                        str = (String) listAsList.get(i3);
                        length = ((str.length() - 1) * fC) + paint2.measureText(str);
                        canvas.save();
                        iOrdinal = documentData.d.ordinal();
                        if (iOrdinal != 1) {
                            canvas2 = canvas;
                            f = 0.0f;
                            canvas2.translate(-length, 0.0f);
                        } else if (iOrdinal != 2) {
                            canvas2 = canvas;
                            f = 0.0f;
                        } else {
                            canvas2 = canvas;
                            f = 0.0f;
                            canvas2.translate((-length) / 2.0f, 0.0f);
                        }
                        canvas2.translate(f, (i3 * fC2) - (((size - 1) * fC2) / 2.0f));
                        length2 = 0;
                        while (length2 < str.length()) {
                            iCodePointAt = str.codePointAt(length2);
                            iCharCount = Character.charCount(iCodePointAt) + length2;
                            while (true) {
                                if (iCharCount < str.length()) {
                                    list = listAsList;
                                    break;
                                }
                                iCodePointAt2 = str.codePointAt(iCharCount);
                                list = listAsList;
                                if (Character.getType(iCodePointAt2) == 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                                    break;
                                }
                                iCharCount += Character.charCount(iCodePointAt2);
                                iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                listAsList = list;
                            }
                            j = iCodePointAt;
                            longSparseArray = textLayer.I;
                            if (longSparseArray.f(j) >= 0) {
                                str2 = (String) longSparseArray.c(j);
                                i4 = size;
                            } else {
                                sb = textLayer.C;
                                sb.setLength(0);
                                iCharCount2 = length2;
                                while (iCharCount2 < iCharCount) {
                                    int i5 = size;
                                    int iCodePointAt3 = str.codePointAt(iCharCount2);
                                    sb.appendCodePoint(iCodePointAt3);
                                    iCharCount2 += Character.charCount(iCodePointAt3);
                                    size = i5;
                                }
                                i4 = size;
                                String string = sb.toString();
                                longSparseArray.j(j, string);
                                str2 = string;
                            }
                            length2 += str2.length();
                            if (documentData.k) {
                                t(str2, paint, canvas2);
                                t(str2, paint2, canvas2);
                            } else {
                                t(str2, paint2, canvas2);
                                t(str2, paint, canvas2);
                            }
                            canvas2.translate(paint.measureText(str2) + fC, 0.0f);
                            textLayer = this;
                            listAsList = list;
                            size = i4;
                        }
                        canvas2.restore();
                        i3++;
                        textLayer = this;
                    }
                }
                f3 += fFloatValue;
                fC = ((Utils.c() * f3) * fFloatValue3) / 100.0f;
                listAsList = Arrays.asList(str5.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
                size = listAsList.size();
                i3 = 0;
                while (i3 < size) {
                    str = (String) listAsList.get(i3);
                    length = ((str.length() - 1) * fC) + paint2.measureText(str);
                    canvas.save();
                    iOrdinal = documentData.d.ordinal();
                    if (iOrdinal != 1) {
                        canvas2 = canvas;
                        f = 0.0f;
                        canvas2.translate(-length, 0.0f);
                    } else if (iOrdinal != 2) {
                        canvas2 = canvas;
                        f = 0.0f;
                    } else {
                        canvas2 = canvas;
                        f = 0.0f;
                        canvas2.translate((-length) / 2.0f, 0.0f);
                    }
                    canvas2.translate(f, (i3 * fC2) - (((size - 1) * fC2) / 2.0f));
                    length2 = 0;
                    while (length2 < str.length()) {
                        iCodePointAt = str.codePointAt(length2);
                        iCharCount = Character.charCount(iCodePointAt) + length2;
                        while (true) {
                            if (iCharCount < str.length()) {
                                list = listAsList;
                                break;
                            }
                            iCodePointAt2 = str.codePointAt(iCharCount);
                            list = listAsList;
                            if (Character.getType(iCodePointAt2) == 16) {
                            }
                            iCharCount += Character.charCount(iCodePointAt2);
                            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                            listAsList = list;
                        }
                        j = iCodePointAt;
                        longSparseArray = textLayer.I;
                        if (longSparseArray.f(j) >= 0) {
                            str2 = (String) longSparseArray.c(j);
                            i4 = size;
                        } else {
                            sb = textLayer.C;
                            sb.setLength(0);
                            iCharCount2 = length2;
                            while (iCharCount2 < iCharCount) {
                                int i6 = size;
                                int iCodePointAt4 = str.codePointAt(iCharCount2);
                                sb.appendCodePoint(iCodePointAt4);
                                iCharCount2 += Character.charCount(iCodePointAt4);
                                size = i6;
                            }
                            i4 = size;
                            String string2 = sb.toString();
                            longSparseArray.j(j, string2);
                            str2 = string2;
                        }
                        length2 += str2.length();
                        if (documentData.k) {
                            t(str2, paint, canvas2);
                            t(str2, paint2, canvas2);
                        } else {
                            t(str2, paint2, canvas2);
                            t(str2, paint, canvas2);
                        }
                        canvas2.translate(paint.measureText(str2) + fC, 0.0f);
                        textLayer = this;
                        listAsList = list;
                        size = i4;
                    }
                    canvas2.restore();
                    i3++;
                    textLayer = this;
                }
            }
            canvas3 = canvas;
        } else {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation7 = textLayer.U;
            float fFloatValue4 = (valueCallbackKeyframeAnimation7 != null ? ((Float) valueCallbackKeyframeAnimation7.f()).floatValue() : documentData.c) / 100.0f;
            float fD = Utils.d(matrix);
            String str7 = documentData.a;
            float fC3 = Utils.c() * documentData.f;
            List listAsList2 = Arrays.asList(str7.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
            int size2 = listAsList2.size();
            int i7 = 0;
            while (i7 < size2) {
                String str8 = (String) listAsList2.get(i7);
                List list3 = listAsList2;
                int i8 = size2;
                float fC4 = 0.0f;
                int i9 = 0;
                while (i9 < str8.length()) {
                    int i10 = i9;
                    FontCharacter fontCharacter = (FontCharacter) lottieComposition.g.b(FontCharacter.a(str8.charAt(i9), str4, str3));
                    if (fontCharacter != null) {
                        fC4 = (float) ((((double) fD) * ((double) Utils.c()) * ((double) fFloatValue4) * fontCharacter.c) + ((double) fC4));
                    }
                    i9 = i10 + 1;
                    paint2 = paint2;
                }
                Paint paint3 = paint2;
                canvas.save();
                int iOrdinal2 = documentData.d.ordinal();
                if (iOrdinal2 == 1) {
                    f2 = 0.0f;
                    canvas.translate(-fC4, 0.0f);
                } else if (iOrdinal2 != 2) {
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                    canvas.translate((-fC4) / 2.0f, 0.0f);
                }
                canvas.translate(f2, (i7 * fC3) - (((i8 - 1) * fC3) / 2.0f));
                int i11 = 0;
                while (i11 < str8.length()) {
                    FontCharacter fontCharacter2 = (FontCharacter) lottieComposition.g.b(FontCharacter.a(str8.charAt(i11), str4, str3));
                    if (fontCharacter2 == null) {
                        lottieComposition = lottieComposition;
                        i11 = i11;
                        i7 = i7;
                        fD = fD;
                    } else {
                        HashMap map3 = textLayer.H;
                        if (map3.containsKey(fontCharacter2)) {
                            list2 = (List) map3.get(fontCharacter2);
                        } else {
                            ArrayList arrayList = fontCharacter2.a;
                            int size3 = arrayList.size();
                            ArrayList arrayList2 = new ArrayList(size3);
                            int i12 = 0;
                            while (i12 < size3) {
                                arrayList2.add(new ContentGroup(lottieDrawable, textLayer, (ShapeGroup) arrayList.get(i12)));
                                i12++;
                                size3 = size3;
                                arrayList = arrayList;
                            }
                            map3.put(fontCharacter2, arrayList2);
                            list2 = arrayList2;
                        }
                        int i13 = 0;
                        while (i13 < list2.size()) {
                            Path pathW = ((ContentGroup) list2.get(i13)).w();
                            pathW.computeBounds(textLayer.D, false);
                            Matrix matrix2 = textLayer.E;
                            matrix2.set(matrix);
                            int i14 = i13;
                            List list4 = list2;
                            matrix2.preTranslate(0.0f, (-documentData.g) * Utils.c());
                            matrix2.preScale(fFloatValue4, fFloatValue4);
                            pathW.transform(matrix2);
                            if (documentData.k) {
                                u(pathW, paint, canvas);
                                u(pathW, paint3, canvas);
                            } else {
                                u(pathW, paint3, canvas);
                                u(pathW, paint, canvas);
                            }
                            i13 = i14 + 1;
                            list2 = list4;
                        }
                        float fC5 = Utils.c() * ((float) fontCharacter2.c) * fFloatValue4 * fD;
                        float f4 = documentData.e / 10.0f;
                        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation8 = textLayer.T;
                        if (valueCallbackKeyframeAnimation8 != null) {
                            fFloatValue2 = ((Float) valueCallbackKeyframeAnimation8.f()).floatValue();
                        } else {
                            if (floatKeyframeAnimation2 != null) {
                                fFloatValue2 = ((Float) floatKeyframeAnimation2.f()).floatValue();
                            }
                            canvas.translate((f4 * fD) + fC5, 0.0f);
                        }
                        f4 += fFloatValue2;
                        canvas.translate((f4 * fD) + fC5, 0.0f);
                    }
                    i11++;
                    lottieComposition = lottieComposition;
                    i7 = i7;
                    fD = fD;
                }
                canvas.restore();
                i7++;
                paint2 = paint3;
                listAsList2 = list3;
                size2 = i8;
                fD = fD;
            }
            canvas3 = canvas;
        }
        canvas3.restore();
    }
}
