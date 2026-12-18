package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zai extends Drawable implements Drawable.Callback {
    public int f;
    public long g;
    public int h;
    public int i;
    public boolean j;
    public zah k;

    public final boolean a() {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i = this.f;
        boolean z = false;
        boolean z2 = true;
        if (i != 1) {
            if (i == 2 && this.g >= 0) {
                float fUptimeMillis = (SystemClock.uptimeMillis() - this.g) / 0.0f;
                z2 = fUptimeMillis >= 1.0f;
                if (z2) {
                    this.f = 0;
                }
                this.i = (int) ((Math.min(fUptimeMillis, 1.0f) * 0.0f) + 0.0f);
            }
            z = z2;
        } else {
            this.g = SystemClock.uptimeMillis();
            this.f = 2;
        }
        int i2 = this.i;
        boolean z3 = this.j;
        if (!z) {
            if (!z3) {
                throw null;
            }
            throw null;
        }
        if (!z3 || i2 == 0 || i2 == this.h) {
            throw null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        zah zahVar = this.k;
        return zahVar.b | changingConfigurations | zahVar.a;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        zah zahVar = this.k;
        if (!a()) {
            return null;
        }
        zahVar.a = getChangingConfigurations();
        return zahVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (super.mutate() != this) {
            return this;
        }
        if (a()) {
            throw null;
        }
        j.m("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.i == this.h) {
            this.i = i;
        }
        this.h = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
