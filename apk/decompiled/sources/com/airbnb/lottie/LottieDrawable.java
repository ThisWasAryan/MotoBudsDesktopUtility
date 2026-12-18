package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.LayerParser;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import defpackage.j;
import defpackage.l;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {
    public static final /* synthetic */ int P = 0;
    public RenderMode A;
    public boolean B;
    public final Matrix C;
    public Bitmap D;
    public Canvas E;
    public Rect F;
    public RectF G;
    public LPaint H;
    public Rect I;
    public Rect J;
    public RectF K;
    public RectF L;
    public Matrix M;
    public Matrix N;
    public boolean O;
    public LottieComposition f;
    public final LottieValueAnimator g;
    public boolean h;
    public boolean i;
    public boolean j;
    public OnVisibleAction k;
    public final ArrayList l;
    public ImageAssetManager m;
    public String n;
    public ImageAssetDelegate o;
    public FontAssetManager p;
    public FontAssetDelegate q;
    public TextDelegate r;
    public boolean s;
    public boolean t;
    public boolean u;
    public CompositionLayer v;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 extends LottieValueCallback<Object> {
        @Override // com.airbnb.lottie.value.LottieValueCallback
        public final Object a(LottieFrameInfo lottieFrameInfo) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface LazyCompositionTask {
        void run();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class OnVisibleAction {
        public static final OnVisibleAction f;
        public static final OnVisibleAction g;
        public static final OnVisibleAction h;
        public static final /* synthetic */ OnVisibleAction[] i;

        static {
            OnVisibleAction onVisibleAction = new OnVisibleAction("NONE", 0);
            f = onVisibleAction;
            OnVisibleAction onVisibleAction2 = new OnVisibleAction("PLAY", 1);
            g = onVisibleAction2;
            OnVisibleAction onVisibleAction3 = new OnVisibleAction("RESUME", 2);
            h = onVisibleAction3;
            i = new OnVisibleAction[]{onVisibleAction, onVisibleAction2, onVisibleAction3};
        }

        public static OnVisibleAction valueOf(String str) {
            return (OnVisibleAction) Enum.valueOf(OnVisibleAction.class, str);
        }

        public static OnVisibleAction[] values() {
            return (OnVisibleAction[]) i.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    public LottieDrawable() {
        LottieValueAnimator lottieValueAnimator = new LottieValueAnimator();
        lottieValueAnimator.h = 1.0f;
        lottieValueAnimator.i = false;
        lottieValueAnimator.j = 0L;
        lottieValueAnimator.k = 0.0f;
        lottieValueAnimator.l = 0;
        lottieValueAnimator.m = -2.1474836E9f;
        lottieValueAnimator.n = 2.1474836E9f;
        lottieValueAnimator.p = false;
        this.g = lottieValueAnimator;
        this.h = true;
        this.i = false;
        this.j = false;
        this.k = OnVisibleAction.f;
        this.l = new ArrayList();
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.airbnb.lottie.LottieDrawable.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LottieDrawable lottieDrawable = LottieDrawable.this;
                CompositionLayer compositionLayer = lottieDrawable.v;
                if (compositionLayer != null) {
                    compositionLayer.s(lottieDrawable.g.c());
                }
            }
        };
        this.t = false;
        this.u = true;
        this.w = 255;
        this.A = RenderMode.f;
        this.B = false;
        this.C = new Matrix();
        this.O = false;
        lottieValueAnimator.addUpdateListener(animatorUpdateListener);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public final void a(final KeyPath keyPath, final Object obj, final LottieValueCallback lottieValueCallback) {
        CompositionLayer compositionLayer = this.v;
        if (compositionLayer == null) {
            this.l.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.e
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void run() {
                    int i = LottieDrawable.P;
                    this.a.a(keyPath, obj, lottieValueCallback);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (keyPath == KeyPath.c) {
            compositionLayer.f(lottieValueCallback, obj);
        } else {
            KeyPathElement keyPathElement = keyPath.b;
            if (keyPathElement != null) {
                keyPathElement.f(lottieValueCallback, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.v.c(keyPath, 0, arrayList, new KeyPath(new String[0]));
                for (int i = 0; i < arrayList.size(); i++) {
                    ((KeyPath) arrayList.get(i)).b.f(lottieValueCallback, obj);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == LottieProperty.z) {
                r(this.g.c());
            }
        }
    }

    public final boolean b() {
        return this.h || this.i;
    }

    public final void c() {
        LottieComposition lottieComposition = this.f;
        if (lottieComposition == null) {
            return;
        }
        JsonReader.Options options = LayerParser.a;
        Rect rect = lottieComposition.j;
        List list = Collections.EMPTY_LIST;
        CompositionLayer compositionLayer = new CompositionLayer(this, new Layer(list, lottieComposition, "__container", -1L, Layer.LayerType.f, -1L, null, list, new AnimatableTransform(null, null, null, null, null, null, null, null, null), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, Layer.MatteType.f, null, false, null, null), lottieComposition.i, lottieComposition);
        this.v = compositionLayer;
        if (this.y) {
            compositionLayer.r(true);
        }
        this.v.H = this.u;
    }

    public final void d() {
        LottieValueAnimator lottieValueAnimator = this.g;
        if (lottieValueAnimator.p) {
            lottieValueAnimator.cancel();
            if (!isVisible()) {
                this.k = OnVisibleAction.f;
            }
        }
        this.f = null;
        this.v = null;
        this.m = null;
        lottieValueAnimator.o = null;
        lottieValueAnimator.m = -2.1474836E9f;
        lottieValueAnimator.n = 2.1474836E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.j;
        boolean z2 = this.B;
        if (z) {
            try {
                if (z2) {
                    j(canvas, this.v);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused) {
                Logger.a.getClass();
            }
        } else if (z2) {
            j(canvas, this.v);
        } else {
            g(canvas);
        }
        this.O = false;
        L.a();
    }

    public final void e() {
        LottieComposition lottieComposition = this.f;
        if (lottieComposition == null) {
            return;
        }
        RenderMode renderMode = this.A;
        int i = lottieComposition.n;
        int iOrdinal = renderMode.ordinal();
        boolean z = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || i > 4)) {
            z = true;
        }
        this.B = z;
    }

    public final void g(Canvas canvas) {
        CompositionLayer compositionLayer = this.v;
        LottieComposition lottieComposition = this.f;
        if (compositionLayer == null || lottieComposition == null) {
            return;
        }
        Matrix matrix = this.C;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            matrix.preScale(bounds.width() / lottieComposition.j.width(), bounds.height() / lottieComposition.j.height());
        }
        compositionLayer.h(canvas, matrix, this.w);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.w;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        LottieComposition lottieComposition = this.f;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.j.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        LottieComposition lottieComposition = this.f;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.j.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h() {
        this.l.clear();
        this.g.i(true);
        if (isVisible()) {
            return;
        }
        this.k = OnVisibleAction.f;
    }

    public final void i() {
        if (this.v == null) {
            this.l.add(new f(this, 1));
            return;
        }
        e();
        boolean zB = b();
        LottieValueAnimator lottieValueAnimator = this.g;
        if (zB || lottieValueAnimator.getRepeatCount() == 0) {
            if (isVisible()) {
                lottieValueAnimator.p = true;
                boolean zH = lottieValueAnimator.h();
                Iterator it = lottieValueAnimator.g.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(lottieValueAnimator, zH);
                }
                lottieValueAnimator.j((int) (lottieValueAnimator.h() ? lottieValueAnimator.d() : lottieValueAnimator.f()));
                lottieValueAnimator.j = 0L;
                lottieValueAnimator.l = 0;
                if (lottieValueAnimator.p) {
                    lottieValueAnimator.i(false);
                    Choreographer.getInstance().postFrameCallback(lottieValueAnimator);
                }
            } else {
                this.k = OnVisibleAction.g;
            }
        }
        if (b()) {
            return;
        }
        l((int) (lottieValueAnimator.h < 0.0f ? lottieValueAnimator.f() : lottieValueAnimator.d()));
        lottieValueAnimator.i(true);
        lottieValueAnimator.a(lottieValueAnimator.h());
        if (isVisible()) {
            return;
        }
        this.k = OnVisibleAction.f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.O) {
            return;
        }
        this.O = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        LottieValueAnimator lottieValueAnimator = this.g;
        if (lottieValueAnimator == null) {
            return false;
        }
        return lottieValueAnimator.p;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d3  */
    public final void j(Canvas canvas, CompositionLayer compositionLayer) {
        boolean z;
        if (this.f == null || compositionLayer == null) {
            return;
        }
        if (this.E == null) {
            this.E = new Canvas();
            this.L = new RectF();
            this.M = new Matrix();
            this.N = new Matrix();
            this.F = new Rect();
            this.G = new RectF();
            this.H = new LPaint();
            this.I = new Rect();
            this.J = new Rect();
            this.K = new RectF();
        }
        canvas.getMatrix(this.M);
        canvas.getClipBounds(this.F);
        Rect rect = this.F;
        this.G.set(rect.left, rect.top, rect.right, rect.bottom);
        this.M.mapRect(this.G);
        f(this.F, this.G);
        boolean z2 = this.u;
        RectF rectF = this.L;
        if (z2) {
            rectF.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            compositionLayer.e(rectF, null, false);
        }
        this.M.mapRect(this.L);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF2 = this.L;
        rectF2.set(rectF2.left * fWidth, rectF2.top * fHeight, rectF2.right * fWidth, rectF2.bottom * fHeight);
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ViewParent parent = ((View) callback).getParent();
            if (parent instanceof ViewGroup) {
                z = !((ViewGroup) parent).getClipChildren();
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            RectF rectF3 = this.L;
            Rect rect2 = this.F;
            rectF3.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        int iCeil = (int) Math.ceil(this.L.width());
        int iCeil2 = (int) Math.ceil(this.L.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        Bitmap bitmap = this.D;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.D.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.D = bitmapCreateBitmap;
            this.E.setBitmap(bitmapCreateBitmap);
            this.O = true;
        } else if (this.D.getWidth() > iCeil || this.D.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.D, 0, 0, iCeil, iCeil2);
            this.D = bitmapCreateBitmap2;
            this.E.setBitmap(bitmapCreateBitmap2);
            this.O = true;
        }
        if (this.O) {
            Matrix matrix = this.M;
            Matrix matrix2 = this.C;
            matrix2.set(matrix);
            matrix2.preScale(fWidth, fHeight);
            RectF rectF4 = this.L;
            matrix2.postTranslate(-rectF4.left, -rectF4.top);
            this.D.eraseColor(0);
            compositionLayer.h(this.E, matrix2, this.w);
            this.M.invert(this.N);
            this.N.mapRect(this.K, this.L);
            f(this.J, this.K);
        }
        this.I.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.D, this.I, this.J, this.H);
    }

    public final void k() {
        if (this.v == null) {
            this.l.add(new f(this, 0));
            return;
        }
        e();
        boolean zB = b();
        LottieValueAnimator lottieValueAnimator = this.g;
        if (zB || lottieValueAnimator.getRepeatCount() == 0) {
            if (isVisible()) {
                lottieValueAnimator.p = true;
                lottieValueAnimator.i(false);
                Choreographer.getInstance().postFrameCallback(lottieValueAnimator);
                lottieValueAnimator.j = 0L;
                if (lottieValueAnimator.h() && lottieValueAnimator.k == lottieValueAnimator.f()) {
                    lottieValueAnimator.k = lottieValueAnimator.d();
                } else if (!lottieValueAnimator.h() && lottieValueAnimator.k == lottieValueAnimator.d()) {
                    lottieValueAnimator.k = lottieValueAnimator.f();
                }
            } else {
                this.k = OnVisibleAction.h;
            }
        }
        if (b()) {
            return;
        }
        l((int) (lottieValueAnimator.h < 0.0f ? lottieValueAnimator.f() : lottieValueAnimator.d()));
        lottieValueAnimator.i(true);
        lottieValueAnimator.a(lottieValueAnimator.h());
        if (isVisible()) {
            return;
        }
        this.k = OnVisibleAction.f;
    }

    public final void l(int i) {
        if (this.f != null) {
            this.g.j(i);
        } else {
            this.l.add(new g(this, i, 0));
        }
    }

    public final void m(int i) {
        if (this.f == null) {
            this.l.add(new g(this, i, 1));
        } else {
            LottieValueAnimator lottieValueAnimator = this.g;
            lottieValueAnimator.k(lottieValueAnimator.m, i + 0.99f);
        }
    }

    public final void n(String str) {
        LottieComposition lottieComposition = this.f;
        if (lottieComposition == null) {
            this.l.add(new b(this, str, 1));
            return;
        }
        Marker markerC = lottieComposition.c(str);
        if (markerC != null) {
            m((int) (markerC.b + markerC.c));
        } else {
            j.x(l.k("Cannot find marker with name ", str, "."));
        }
    }

    public final void o(String str) {
        LottieComposition lottieComposition = this.f;
        ArrayList arrayList = this.l;
        if (lottieComposition == null) {
            arrayList.add(new b(this, str, 0));
            return;
        }
        Marker markerC = lottieComposition.c(str);
        if (markerC == null) {
            j.x(l.k("Cannot find marker with name ", str, "."));
            return;
        }
        int i = (int) markerC.b;
        int i2 = ((int) markerC.c) + i;
        if (this.f == null) {
            arrayList.add(new d(this, i, i2));
        } else {
            this.g.k(i, i2 + 0.99f);
        }
    }

    public final void p(int i) {
        if (this.f == null) {
            this.l.add(new g(this, i, 2));
        } else {
            LottieValueAnimator lottieValueAnimator = this.g;
            lottieValueAnimator.k(i, (int) lottieValueAnimator.n);
        }
    }

    public final void q(String str) {
        LottieComposition lottieComposition = this.f;
        if (lottieComposition == null) {
            this.l.add(new b(this, str, 2));
            return;
        }
        Marker markerC = lottieComposition.c(str);
        if (markerC != null) {
            p((int) markerC.b);
        } else {
            j.x(l.k("Cannot find marker with name ", str, "."));
        }
    }

    public final void r(float f) {
        LottieComposition lottieComposition = this.f;
        if (lottieComposition == null) {
            this.l.add(new c(this, f, 2));
        } else {
            this.g.j(MiscUtils.d(lottieComposition.k, lottieComposition.l, f));
            L.a();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.w = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Logger.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        OnVisibleAction onVisibleAction = OnVisibleAction.h;
        if (z) {
            OnVisibleAction onVisibleAction2 = this.k;
            if (onVisibleAction2 == OnVisibleAction.g) {
                i();
                return visible;
            }
            if (onVisibleAction2 == onVisibleAction) {
                k();
                return visible;
            }
        } else {
            if (this.g.p) {
                h();
                this.k = onVisibleAction;
                return visible;
            }
            if (zIsVisible) {
                this.k = OnVisibleAction.f;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View) || ((View) callback).isInEditMode()) {
            return;
        }
        i();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.l.clear();
        LottieValueAnimator lottieValueAnimator = this.g;
        lottieValueAnimator.i(true);
        lottieValueAnimator.a(lottieValueAnimator.h());
        if (isVisible()) {
            return;
        }
        this.k = OnVisibleAction.f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
