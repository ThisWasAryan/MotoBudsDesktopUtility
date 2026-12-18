package com.google.android.material.progressindicator;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import androidx.core.math.MathUtils;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class DeterminateDrawable<S extends BaseProgressIndicatorSpec> extends DrawableWithAnimatedVisibilityChange {
    public static final FloatPropertyCompat v = new AnonymousClass1();
    public final DrawingDelegate q;
    public final SpringForce r;
    public final SpringAnimation s;
    public final DrawingDelegate.ActiveIndicator t;
    public boolean u;

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.DeterminateDrawable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 extends FloatPropertyCompat<DeterminateDrawable<?>> {
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float a(DeterminateDrawable determinateDrawable) {
            return determinateDrawable.t.b * 10000.0f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void b(DeterminateDrawable determinateDrawable, float f) {
            FloatPropertyCompat floatPropertyCompat = DeterminateDrawable.v;
            determinateDrawable.t.b = f / 10000.0f;
            determinateDrawable.invalidateSelf();
        }
    }

    public DeterminateDrawable(Context context, BaseProgressIndicatorSpec baseProgressIndicatorSpec, DrawingDelegate drawingDelegate) {
        super(context, baseProgressIndicatorSpec);
        this.u = false;
        this.q = drawingDelegate;
        this.t = new DrawingDelegate.ActiveIndicator();
        SpringForce springForce = new SpringForce();
        this.r = springForce;
        springForce.b = 1.0d;
        springForce.c = false;
        springForce.a(50.0f);
        SpringAnimation springAnimation = new SpringAnimation(this);
        springAnimation.t = Float.MAX_VALUE;
        springAnimation.u = false;
        this.s = springAnimation;
        springAnimation.s = springForce;
        if (this.m != 1.0f) {
            this.m = 1.0f;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public final void c() {
        super.f(false, false, false);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            Rect bounds = getBounds();
            float fB = b();
            boolean zE = super.e();
            boolean zD = super.d();
            DrawingDelegate drawingDelegate = this.q;
            drawingDelegate.a.a();
            drawingDelegate.a(canvas, bounds, fB, zE, zD);
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.n;
            paint.setStyle(style);
            paint.setAntiAlias(true);
            BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.g;
            int i = baseProgressIndicatorSpec.c[0];
            DrawingDelegate.ActiveIndicator activeIndicator = this.t;
            activeIndicator.c = i;
            int iA = baseProgressIndicatorSpec.g;
            DrawingDelegate drawingDelegate2 = this.q;
            if (iA > 0) {
                if (!(drawingDelegate2 instanceof LinearDrawingDelegate)) {
                    iA = (int) ((MathUtils.a(activeIndicator.b, 0.0f, 0.01f) * iA) / 0.01f);
                }
                this.q.d(canvas, paint, activeIndicator.b, 1.0f, baseProgressIndicatorSpec.d, this.o, iA);
            } else {
                drawingDelegate2.d(canvas, paint, 0.0f, 1.0f, baseProgressIndicatorSpec.d, this.o, 0);
            }
            int i2 = this.o;
            DrawingDelegate drawingDelegate3 = this.q;
            drawingDelegate3.c(canvas, paint, activeIndicator, i2);
            drawingDelegate3.b(canvas, paint, baseProgressIndicatorSpec.c[0], this.o);
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public final boolean g(boolean z, boolean z2, boolean z3) {
        boolean zG = super.g(z, z2, z3);
        AnimatorDurationScaleProvider animatorDurationScaleProvider = this.h;
        ContentResolver contentResolver = this.f.getContentResolver();
        animatorDurationScaleProvider.getClass();
        float f = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f == 0.0f) {
            this.u = true;
            return zG;
        }
        this.u = false;
        this.r.a(50.0f / f);
        return zG;
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.q.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.q.f();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public final /* bridge */ /* synthetic */ int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.s.e();
        this.t.b = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean z = this.u;
        DrawingDelegate.ActiveIndicator activeIndicator = this.t;
        SpringAnimation springAnimation = this.s;
        if (z) {
            springAnimation.e();
            activeIndicator.b = i / 10000.0f;
            invalidateSelf();
        } else {
            springAnimation.b = activeIndicator.b * 10000.0f;
            springAnimation.c = true;
            springAnimation.d(i);
        }
        return true;
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        return f(z, z2, true);
    }
}
