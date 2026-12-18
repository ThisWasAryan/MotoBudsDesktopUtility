package com.airbnb.lottie.model.layer;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.collection.IndexBasedArrayIterator;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.PerformanceTracker;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.content.DrawingContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.MaskKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.parser.DropShadowEffect;
import com.airbnb.lottie.utils.MeanCalculator;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseLayer implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElement {
    public float A;
    public BlurMaskFilter B;
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final LPaint d = new LPaint(1);
    public final LPaint e;
    public final LPaint f;
    public final LPaint g;
    public final LPaint h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final Matrix n;
    public final LottieDrawable o;
    public final Layer p;
    public final MaskKeyframeAnimation q;
    public final FloatKeyframeAnimation r;
    public BaseLayer s;
    public BaseLayer t;
    public List u;
    public final ArrayList v;
    public final TransformKeyframeAnimation w;
    public boolean x;
    public boolean y;
    public LPaint z;

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.BaseLayer$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            b = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            a = iArr2;
            try {
                iArr2[4] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[0] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[1] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[2] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[3] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[5] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[6] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public BaseLayer(LottieDrawable lottieDrawable, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new LPaint(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new LPaint(mode2);
        LPaint lPaint = new LPaint(1);
        this.g = lPaint;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        LPaint lPaint2 = new LPaint();
        lPaint2.setXfermode(new PorterDuffXfermode(mode3));
        this.h = lPaint2;
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Matrix();
        this.v = new ArrayList();
        this.x = true;
        this.A = 0.0f;
        this.o = lottieDrawable;
        this.p = layer;
        String str = layer.c;
        List list = layer.h;
        str.concat("#draw");
        if (layer.u == Layer.MatteType.g) {
            lPaint.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            lPaint.setXfermode(new PorterDuffXfermode(mode));
        }
        AnimatableTransform animatableTransform = layer.i;
        animatableTransform.getClass();
        TransformKeyframeAnimation transformKeyframeAnimation = new TransformKeyframeAnimation(animatableTransform);
        this.w = transformKeyframeAnimation;
        transformKeyframeAnimation.b(this);
        if (list != null && !list.isEmpty()) {
            MaskKeyframeAnimation maskKeyframeAnimation = new MaskKeyframeAnimation(list);
            this.q = maskKeyframeAnimation;
            ArrayList arrayList = maskKeyframeAnimation.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((BaseKeyframeAnimation) obj).a(this);
            }
            ArrayList arrayList2 = this.q.b;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                BaseKeyframeAnimation baseKeyframeAnimation = (BaseKeyframeAnimation) obj2;
                g(baseKeyframeAnimation);
                baseKeyframeAnimation.a(this);
            }
        }
        Layer layer2 = this.p;
        if (layer2.t.isEmpty()) {
            if (true != this.x) {
                this.x = true;
                this.o.invalidateSelf();
                return;
            }
            return;
        }
        FloatKeyframeAnimation floatKeyframeAnimation = new FloatKeyframeAnimation(layer2.t);
        this.r = floatKeyframeAnimation;
        floatKeyframeAnimation.b = true;
        floatKeyframeAnimation.a(new BaseKeyframeAnimation.AnimationListener() { // from class: m2
            @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
            public final void a() {
                BaseLayer baseLayer = this.a;
                boolean z = baseLayer.r.l() == 1.0f;
                if (z != baseLayer.x) {
                    baseLayer.x = z;
                    baseLayer.o.invalidateSelf();
                }
            }
        });
        boolean z = ((Float) this.r.f()).floatValue() == 1.0f;
        if (z != this.x) {
            this.x = z;
            this.o.invalidateSelf();
        }
        g(this.r);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void a() {
        this.o.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final void c(KeyPath keyPath, int i, ArrayList arrayList, KeyPath keyPath2) {
        BaseLayer baseLayer = this.s;
        Layer layer = this.p;
        if (baseLayer != null) {
            String str = baseLayer.p.c;
            KeyPath keyPath3 = new KeyPath(keyPath2);
            keyPath3.a.add(str);
            if (keyPath.a(i, this.s.p.c)) {
                BaseLayer baseLayer2 = this.s;
                KeyPath keyPath4 = new KeyPath(keyPath3);
                keyPath4.b = baseLayer2;
                arrayList.add(keyPath4);
            }
            if (keyPath.d(i, layer.c)) {
                this.s.q(keyPath, keyPath.b(i, this.s.p.c) + i, arrayList, keyPath3);
            }
        }
        String str2 = layer.c;
        String str3 = layer.c;
        if (keyPath.c(i, str2)) {
            if (!"__container".equals(str3)) {
                KeyPath keyPath5 = new KeyPath(keyPath2);
                keyPath5.a.add(str3);
                if (keyPath.a(i, str3)) {
                    KeyPath keyPath6 = new KeyPath(keyPath5);
                    keyPath6.b = this;
                    arrayList.add(keyPath6);
                }
                keyPath2 = keyPath5;
            }
            if (keyPath.d(i, str3)) {
                q(keyPath, keyPath.b(i, str3) + i, arrayList, keyPath2);
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void e(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.n;
        matrix2.set(matrix);
        if (z) {
            List list = this.u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((BaseLayer) this.u.get(size)).w.e());
                }
            } else {
                BaseLayer baseLayer = this.t;
                if (baseLayer != null) {
                    matrix2.preConcat(baseLayer.w.e());
                }
            }
        }
        matrix2.preConcat(this.w.e());
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void f(LottieValueCallback lottieValueCallback, Object obj) {
        this.w.c(lottieValueCallback, obj);
    }

    public final void g(BaseKeyframeAnimation baseKeyframeAnimation) {
        if (baseKeyframeAnimation == null) {
            return;
        }
        this.v.add(baseKeyframeAnimation);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0108  */
    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public final void h(Canvas canvas, Matrix matrix, int i) {
        float f;
        RectF rectF;
        LPaint lPaint;
        if (this.x) {
            Layer layer = this.p;
            if (!layer.v) {
                i();
                Matrix matrix2 = this.b;
                matrix2.reset();
                matrix2.set(matrix);
                int i2 = 1;
                for (int size = this.u.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((BaseLayer) this.u.get(size)).w.e());
                }
                L.a();
                TransformKeyframeAnimation transformKeyframeAnimation = this.w;
                BaseKeyframeAnimation baseKeyframeAnimation = transformKeyframeAnimation.j;
                int iIntValue = (int) ((((i / 255.0f) * (baseKeyframeAnimation == null ? 100 : ((Integer) baseKeyframeAnimation.f()).intValue())) / 100.0f) * 255.0f);
                if (this.s == null && !n()) {
                    matrix2.preConcat(transformKeyframeAnimation.e());
                    k(canvas, matrix2, iIntValue);
                    L.a();
                    L.a();
                    o();
                    return;
                }
                RectF rectF2 = this.i;
                e(rectF2, matrix2, false);
                if (this.s != null && layer.u != Layer.MatteType.g) {
                    RectF rectF3 = this.l;
                    rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                    this.s.e(rectF3, matrix, true);
                    if (!rectF2.intersect(rectF3)) {
                        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                }
                matrix2.preConcat(transformKeyframeAnimation.e());
                RectF rectF4 = this.k;
                rectF4.set(0.0f, 0.0f, 0.0f, 0.0f);
                boolean zN = n();
                int i3 = 3;
                int i4 = 2;
                MaskKeyframeAnimation maskKeyframeAnimation = this.q;
                Path path = this.a;
                if (zN) {
                    int size2 = maskKeyframeAnimation.c.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size2) {
                            Mask mask = (Mask) maskKeyframeAnimation.c.get(i5);
                            Path path2 = (Path) ((BaseKeyframeAnimation) maskKeyframeAnimation.a.get(i5)).f();
                            if (path2 != null) {
                                path.set(path2);
                                path.transform(matrix2);
                                int iOrdinal = mask.a.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal != i2) {
                                        if (iOrdinal != i4) {
                                            if (iOrdinal == i3) {
                                            }
                                            rectF = this.m;
                                            path.computeBounds(rectF, false);
                                            if (i5 == 0) {
                                                rectF4.set(rectF);
                                            } else {
                                                rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                                            }
                                        }
                                    }
                                }
                                if (mask.d) {
                                }
                                rectF = this.m;
                                path.computeBounds(rectF, false);
                                if (i5 == 0) {
                                    rectF4.set(rectF);
                                } else {
                                    rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                                }
                            }
                            i5++;
                            i2 = 1;
                            i3 = 3;
                            i4 = 2;
                        } else if (!rectF2.intersect(rectF4)) {
                            f = 0.0f;
                            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                            break;
                        }
                        f = 0.0f;
                        break;
                    }
                } else {
                    f = 0.0f;
                }
                float width = canvas.getWidth();
                float height = canvas.getHeight();
                RectF rectF5 = this.j;
                rectF5.set(f, f, width, height);
                Matrix matrix3 = this.c;
                canvas.getMatrix(matrix3);
                if (!matrix3.isIdentity()) {
                    matrix3.invert(matrix3);
                    matrix3.mapRect(rectF5);
                }
                if (!rectF2.intersect(rectF5)) {
                    rectF2.set(f, f, f, f);
                }
                L.a();
                if (rectF2.width() >= 1.0f && rectF2.height() >= 1.0f) {
                    LPaint lPaint2 = this.d;
                    lPaint2.setAlpha(255);
                    ThreadLocal threadLocal = Utils.a;
                    canvas.saveLayer(rectF2, lPaint2);
                    L.a();
                    L.a();
                    j(canvas);
                    k(canvas, matrix2, iIntValue);
                    L.a();
                    if (n()) {
                        LPaint lPaint3 = this.e;
                        canvas.saveLayer(rectF2, lPaint3);
                        L.a();
                        L.a();
                        int i6 = 0;
                        while (true) {
                            List list = maskKeyframeAnimation.c;
                            ArrayList arrayList = maskKeyframeAnimation.a;
                            if (i6 >= list.size()) {
                                break;
                            }
                            Mask mask2 = (Mask) list.get(i6);
                            BaseKeyframeAnimation baseKeyframeAnimation2 = (BaseKeyframeAnimation) arrayList.get(i6);
                            BaseKeyframeAnimation baseKeyframeAnimation3 = (BaseKeyframeAnimation) maskKeyframeAnimation.b.get(i6);
                            Mask.MaskMode maskMode = mask2.a;
                            boolean z = mask2.d;
                            int iOrdinal2 = maskMode.ordinal();
                            int i7 = i6;
                            LPaint lPaint4 = this.f;
                            if (iOrdinal2 != 0) {
                                if (iOrdinal2 == 1) {
                                    if (i7 == 0) {
                                        lPaint2.setColor(-16777216);
                                        lPaint2.setAlpha(255);
                                        canvas.drawRect(rectF2, lPaint2);
                                    }
                                    if (z) {
                                        canvas.saveLayer(rectF2, lPaint4);
                                        L.a();
                                        canvas.drawRect(rectF2, lPaint2);
                                        lPaint4.setAlpha((int) (((Integer) baseKeyframeAnimation3.f()).intValue() * 2.55f));
                                        path.set((Path) baseKeyframeAnimation2.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, lPaint4);
                                        canvas.restore();
                                    } else {
                                        path.set((Path) baseKeyframeAnimation2.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, lPaint4);
                                    }
                                } else if (iOrdinal2 != 2) {
                                    if (iOrdinal2 == 3 && !arrayList.isEmpty()) {
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 >= list.size()) {
                                                lPaint2.setAlpha(255);
                                                canvas.drawRect(rectF2, lPaint2);
                                                break;
                                            } else if (((Mask) list.get(i8)).a != Mask.MaskMode.i) {
                                                break;
                                            } else {
                                                i8++;
                                            }
                                        }
                                    }
                                } else if (z) {
                                    canvas.saveLayer(rectF2, lPaint3);
                                    L.a();
                                    canvas.drawRect(rectF2, lPaint2);
                                    lPaint4.setAlpha((int) (((Integer) baseKeyframeAnimation3.f()).intValue() * 2.55f));
                                    path.set((Path) baseKeyframeAnimation2.f());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, lPaint4);
                                    canvas.restore();
                                } else {
                                    canvas.saveLayer(rectF2, lPaint3);
                                    L.a();
                                    path.set((Path) baseKeyframeAnimation2.f());
                                    path.transform(matrix2);
                                    lPaint2.setAlpha((int) (((Integer) baseKeyframeAnimation3.f()).intValue() * 2.55f));
                                    canvas.drawPath(path, lPaint2);
                                    canvas.restore();
                                }
                            } else if (z) {
                                canvas.saveLayer(rectF2, lPaint2);
                                L.a();
                                canvas.drawRect(rectF2, lPaint2);
                                path.set((Path) baseKeyframeAnimation2.f());
                                path.transform(matrix2);
                                lPaint2.setAlpha((int) (((Integer) baseKeyframeAnimation3.f()).intValue() * 2.55f));
                                canvas.drawPath(path, lPaint4);
                                canvas.restore();
                            } else {
                                path.set((Path) baseKeyframeAnimation2.f());
                                path.transform(matrix2);
                                lPaint2.setAlpha((int) (((Integer) baseKeyframeAnimation3.f()).intValue() * 2.55f));
                                canvas.drawPath(path, lPaint2);
                            }
                            i6 = i7 + 1;
                        }
                        canvas.restore();
                        L.a();
                    }
                    if (this.s != null) {
                        canvas.saveLayer(rectF2, this.g);
                        L.a();
                        L.a();
                        j(canvas);
                        this.s.h(canvas, matrix, iIntValue);
                        canvas.restore();
                        L.a();
                        L.a();
                    }
                    canvas.restore();
                    L.a();
                }
                if (this.y && (lPaint = this.z) != null) {
                    lPaint.setStyle(Paint.Style.STROKE);
                    this.z.setColor(-251901);
                    this.z.setStrokeWidth(4.0f);
                    canvas.drawRect(rectF2, this.z);
                    this.z.setStyle(Paint.Style.FILL);
                    this.z.setColor(1357638635);
                    canvas.drawRect(rectF2, this.z);
                }
                L.a();
                o();
                return;
            }
        }
        L.a();
    }

    public final void i() {
        if (this.u != null) {
            return;
        }
        if (this.t == null) {
            this.u = Collections.EMPTY_LIST;
            return;
        }
        this.u = new ArrayList();
        for (BaseLayer baseLayer = this.t; baseLayer != null; baseLayer = baseLayer.t) {
            this.u.add(baseLayer);
        }
    }

    public final void j(Canvas canvas) {
        RectF rectF = this.i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
        L.a();
    }

    public abstract void k(Canvas canvas, Matrix matrix, int i);

    public BlurEffect l() {
        return this.p.w;
    }

    public DropShadowEffect m() {
        return this.p.x;
    }

    public final boolean n() {
        MaskKeyframeAnimation maskKeyframeAnimation = this.q;
        return (maskKeyframeAnimation == null || maskKeyframeAnimation.a.isEmpty()) ? false : true;
    }

    public final void o() {
        PerformanceTracker performanceTracker = this.o.f.a;
        String str = this.p.c;
        HashMap map = performanceTracker.c;
        if (!performanceTracker.a) {
            return;
        }
        MeanCalculator meanCalculator = (MeanCalculator) map.get(str);
        if (meanCalculator == null) {
            meanCalculator = new MeanCalculator();
            map.put(str, meanCalculator);
        }
        int i = meanCalculator.a + 1;
        meanCalculator.a = i;
        if (i == Integer.MAX_VALUE) {
            meanCalculator.a = i / 2;
        }
        if (!str.equals("__container")) {
            return;
        }
        Iterator it = performanceTracker.b.iterator();
        while (true) {
            IndexBasedArrayIterator indexBasedArrayIterator = (IndexBasedArrayIterator) it;
            if (!indexBasedArrayIterator.hasNext()) {
                return;
            } else {
                ((PerformanceTracker.FrameListener) indexBasedArrayIterator.next()).a();
            }
        }
    }

    public final void p(BaseKeyframeAnimation baseKeyframeAnimation) {
        this.v.remove(baseKeyframeAnimation);
    }

    public void r(boolean z) {
        if (z && this.z == null) {
            this.z = new LPaint();
        }
        this.y = z;
    }

    public void s(float f) {
        TransformKeyframeAnimation transformKeyframeAnimation = this.w;
        BaseKeyframeAnimation baseKeyframeAnimation = transformKeyframeAnimation.j;
        if (baseKeyframeAnimation != null) {
            baseKeyframeAnimation.j(f);
        }
        BaseKeyframeAnimation baseKeyframeAnimation2 = transformKeyframeAnimation.m;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.j(f);
        }
        BaseKeyframeAnimation baseKeyframeAnimation3 = transformKeyframeAnimation.n;
        if (baseKeyframeAnimation3 != null) {
            baseKeyframeAnimation3.j(f);
        }
        BaseKeyframeAnimation baseKeyframeAnimation4 = transformKeyframeAnimation.f;
        if (baseKeyframeAnimation4 != null) {
            baseKeyframeAnimation4.j(f);
        }
        BaseKeyframeAnimation baseKeyframeAnimation5 = transformKeyframeAnimation.g;
        if (baseKeyframeAnimation5 != null) {
            baseKeyframeAnimation5.j(f);
        }
        BaseKeyframeAnimation baseKeyframeAnimation6 = transformKeyframeAnimation.h;
        if (baseKeyframeAnimation6 != null) {
            baseKeyframeAnimation6.j(f);
        }
        BaseKeyframeAnimation baseKeyframeAnimation7 = transformKeyframeAnimation.i;
        if (baseKeyframeAnimation7 != null) {
            baseKeyframeAnimation7.j(f);
        }
        FloatKeyframeAnimation floatKeyframeAnimation = transformKeyframeAnimation.k;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.j(f);
        }
        FloatKeyframeAnimation floatKeyframeAnimation2 = transformKeyframeAnimation.l;
        if (floatKeyframeAnimation2 != null) {
            floatKeyframeAnimation2.j(f);
        }
        int i = 0;
        MaskKeyframeAnimation maskKeyframeAnimation = this.q;
        if (maskKeyframeAnimation != null) {
            ArrayList arrayList = maskKeyframeAnimation.a;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((BaseKeyframeAnimation) arrayList.get(i2)).j(f);
            }
        }
        FloatKeyframeAnimation floatKeyframeAnimation3 = this.r;
        if (floatKeyframeAnimation3 != null) {
            floatKeyframeAnimation3.j(f);
        }
        BaseLayer baseLayer = this.s;
        if (baseLayer != null) {
            baseLayer.s(f);
        }
        while (true) {
            ArrayList arrayList2 = this.v;
            if (i >= arrayList2.size()) {
                return;
            }
            ((BaseKeyframeAnimation) arrayList2.get(i)).j(f);
            i++;
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public final void b(List list, List list2) {
    }

    public void q(KeyPath keyPath, int i, ArrayList arrayList, KeyPath keyPath2) {
    }
}
