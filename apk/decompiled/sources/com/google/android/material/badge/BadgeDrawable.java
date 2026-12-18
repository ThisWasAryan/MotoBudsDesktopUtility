package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.OptIn;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.motorola.motobuds.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@OptIn
public class BadgeDrawable extends Drawable implements TextDrawableHelper.TextDrawableDelegate {
    public final WeakReference f;
    public final MaterialShapeDrawable g;
    public final TextDrawableHelper h;
    public final Rect i;
    public final BadgeState j;
    public float k;
    public float l;
    public final int m;
    public float n;
    public float o;
    public float p;
    public WeakReference q;
    public WeakReference r;

    /* JADX INFO: renamed from: com.google.android.material.badge.BadgeDrawable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface BadgeGravity {
    }

    public BadgeDrawable(Context context, BadgeState.State state) {
        TextAppearance textAppearance;
        WeakReference weakReference = new WeakReference(context);
        this.f = weakReference;
        ThemeEnforcement.c(context, ThemeEnforcement.b, "Theme.MaterialComponents");
        this.i = new Rect();
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.h = textDrawableHelper;
        Paint.Align align = Paint.Align.CENTER;
        TextPaint textPaint = textDrawableHelper.a;
        textPaint.setTextAlign(align);
        BadgeState badgeState = new BadgeState(context, state);
        this.j = badgeState;
        boolean zF = f();
        BadgeState.State state2 = badgeState.b;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(ShapeAppearanceModel.a(context, zF ? state2.l.intValue() : state2.j.intValue(), f() ? state2.m.intValue() : state2.k.intValue()).a());
        this.g = materialShapeDrawable;
        h();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && textDrawableHelper.g != (textAppearance = new TextAppearance(context2, state2.i.intValue()))) {
            textDrawableHelper.c(textAppearance, context2);
            textPaint.setColor(state2.h.intValue());
            invalidateSelf();
            j();
            invalidateSelf();
        }
        int i = state2.q;
        if (i != -2) {
            this.m = ((int) Math.pow(10.0d, ((double) i) - 1.0d)) - 1;
        } else {
            this.m = state2.r;
        }
        textDrawableHelper.e = true;
        j();
        invalidateSelf();
        textDrawableHelper.e = true;
        h();
        j();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(state2.g.intValue());
        if (materialShapeDrawable.f.c != colorStateListValueOf) {
            materialShapeDrawable.m(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(state2.h.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.q;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.q.get();
            WeakReference weakReference3 = this.r;
            i(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        j();
        setVisible(state2.y.booleanValue(), false);
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        BadgeState badgeState = this.j;
        BadgeState.State state = badgeState.b;
        BadgeState.State state2 = badgeState.b;
        String str = state.o;
        WeakReference weakReference = this.f;
        if (str == null) {
            if (!g()) {
                return null;
            }
            int i = this.m;
            if (i == -2 || e() <= i) {
                return NumberFormat.getInstance(state2.s).format(e());
            }
            Context context = (Context) weakReference.get();
            return context == null ? "" : String.format(state2.s, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(i), "+");
        }
        int i2 = state.q;
        if (i2 == -2 || str == null || str.length() <= i2) {
            return str;
        }
        Context context2 = (Context) weakReference.get();
        if (context2 == null) {
            return "";
        }
        return String.format(context2.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i2 - 1), "…");
    }

    public final CharSequence c() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        BadgeState badgeState = this.j;
        BadgeState.State state = badgeState.b;
        if (state.o != null) {
            CharSequence charSequence = state.t;
            return charSequence != null ? charSequence : badgeState.b.o;
        }
        boolean zG = g();
        BadgeState.State state2 = badgeState.b;
        if (!zG) {
            return state2.u;
        }
        if (state2.v == 0 || (context = (Context) this.f.get()) == null) {
            return null;
        }
        int i = this.m;
        return (i == -2 || e() <= i) ? context.getResources().getQuantityString(state2.v, e(), Integer.valueOf(e())) : context.getString(state2.w, Integer.valueOf(i));
    }

    public final FrameLayout d() {
        WeakReference weakReference = this.r;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strB;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.g.draw(canvas);
        if (!f() || (strB = b()) == null) {
            return;
        }
        Rect rect = new Rect();
        TextDrawableHelper textDrawableHelper = this.h;
        textDrawableHelper.a.getTextBounds(strB, 0, strB.length(), rect);
        float fExactCenterY = this.l - rect.exactCenterY();
        canvas.drawText(strB, this.k, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), textDrawableHelper.a);
    }

    public final int e() {
        int i = this.j.b.p;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    public final boolean f() {
        return this.j.b.o != null || g();
    }

    public final boolean g() {
        BadgeState.State state = this.j.b;
        return state.o == null && state.p != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.j.b.n;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.i.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.i.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h() {
        Context context = (Context) this.f.get();
        if (context == null) {
            return;
        }
        boolean zF = f();
        BadgeState badgeState = this.j;
        this.g.setShapeAppearanceModel(ShapeAppearanceModel.a(context, zF ? badgeState.b.l.intValue() : badgeState.b.j.intValue(), f() ? badgeState.b.m.intValue() : badgeState.b.k.intValue()).a());
        invalidateSelf();
    }

    public final void i(View view, FrameLayout frameLayout) {
        this.q = new WeakReference(view);
        this.r = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        j();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0237  */
    /* JADX WARN: Code duplicated, block: B:101:0x024f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0254  */
    /* JADX WARN: Code duplicated, block: B:107:0x0261  */
    /* JADX WARN: Code duplicated, block: B:110:0x026e  */
    /* JADX WARN: Code duplicated, block: B:113:0x027b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0216  */
    /* JADX WARN: Code duplicated, block: B:97:0x022e  */
    public final void j() {
        float y;
        float x;
        float y2;
        float x2;
        float height;
        float width;
        WeakReference weakReference = this.f;
        Context context = (Context) weakReference.get();
        WeakReference weakReference2 = this.q;
        View view = weakReference2 != null ? (View) weakReference2.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.i;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference3 = this.r;
        ViewGroup viewGroup = weakReference3 != null ? (ViewGroup) weakReference3.get() : null;
        if (viewGroup != null) {
            viewGroup.offsetDescendantRectToMyCoords(view, rect3);
        }
        boolean zF = f();
        BadgeState badgeState = this.j;
        float f = zF ? badgeState.d : badgeState.c;
        this.n = f;
        if (f != -1.0f) {
            this.o = f;
            this.p = f;
        } else {
            this.o = Math.round((f() ? badgeState.g : badgeState.e) / 2.0f);
            this.p = Math.round((f() ? badgeState.h : badgeState.f) / 2.0f);
        }
        if (f()) {
            String strB = b();
            float f2 = this.o;
            TextDrawableHelper textDrawableHelper = this.h;
            this.o = Math.max(f2, (textDrawableHelper.a(strB) / 2.0f) + badgeState.b.z.intValue());
            float f3 = this.p;
            if (textDrawableHelper.e) {
                textDrawableHelper.b(strB);
            }
            float fMax = Math.max(f3, (textDrawableHelper.d / 2.0f) + badgeState.b.A.intValue());
            this.p = fMax;
            this.o = Math.max(this.o, fMax);
        }
        BadgeState.State state = badgeState.b;
        BadgeState.State state2 = badgeState.b;
        int i = badgeState.k;
        int iIntValue = state.C.intValue();
        if (f()) {
            iIntValue = state.E.intValue();
            Context context2 = (Context) weakReference.get();
            if (context2 != null) {
                iIntValue = AnimationUtils.c(AnimationUtils.b(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), iIntValue, iIntValue - state.H.intValue());
            }
        }
        if (i == 0) {
            iIntValue -= Math.round(this.p);
        }
        int iIntValue2 = state.G.intValue() + iIntValue;
        int iIntValue3 = state2.x.intValue();
        if (iIntValue3 == 8388691 || iIntValue3 == 8388693) {
            this.l = rect3.bottom - iIntValue2;
        } else {
            this.l = rect3.top + iIntValue2;
        }
        int iIntValue4 = f() ? state.D.intValue() : state2.B.intValue();
        if (i == 1) {
            iIntValue4 += f() ? badgeState.j : badgeState.i;
        }
        int iIntValue5 = state.F.intValue() + iIntValue4;
        int iIntValue6 = state2.x.intValue();
        if (iIntValue6 == 8388659 || iIntValue6 == 8388691) {
            WeakHashMap weakHashMap = ViewCompat.a;
            this.k = view.getLayoutDirection() == 0 ? (rect3.left - this.o) + iIntValue5 : (rect3.right + this.o) - iIntValue5;
        } else {
            WeakHashMap weakHashMap2 = ViewCompat.a;
            this.k = view.getLayoutDirection() == 0 ? (rect3.right + this.o) - iIntValue5 : (rect3.left - this.o) + iIntValue5;
        }
        if (state.I.booleanValue()) {
            View viewD = d();
            if (viewD != null) {
                FrameLayout frameLayoutD = d();
                if (frameLayoutD == null || frameLayoutD.getId() != R.id.mtrl_anchor_parent) {
                    y = 0.0f;
                    x = 0.0f;
                } else if (viewD.getParent() instanceof View) {
                    y = viewD.getY();
                    x = viewD.getX();
                    viewD = (View) viewD.getParent();
                }
                y2 = viewD.getY() + (this.l - this.p) + y;
                x2 = viewD.getX() + (this.k - this.o) + x;
                if (viewD.getParent() instanceof View) {
                    height = ((this.l + this.p) - (((View) viewD.getParent()).getHeight() - viewD.getY())) + y;
                } else {
                    height = 0.0f;
                }
                if (viewD.getParent() instanceof View) {
                    width = ((this.k + this.o) - (((View) viewD.getParent()).getWidth() - viewD.getX())) + x;
                } else {
                    width = 0.0f;
                }
                if (y2 < 0.0f) {
                    this.l = Math.abs(y2) + this.l;
                }
                if (x2 < 0.0f) {
                    this.k = Math.abs(x2) + this.k;
                }
                if (height > 0.0f) {
                    this.l -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.k -= Math.abs(width);
                }
            } else if (view.getParent() instanceof View) {
                float y3 = view.getY();
                x = view.getX();
                View view2 = (View) view.getParent();
                y = y3;
                viewD = view2;
                y2 = viewD.getY() + (this.l - this.p) + y;
                x2 = viewD.getX() + (this.k - this.o) + x;
                if (viewD.getParent() instanceof View) {
                    height = ((this.l + this.p) - (((View) viewD.getParent()).getHeight() - viewD.getY())) + y;
                } else {
                    height = 0.0f;
                }
                if (viewD.getParent() instanceof View) {
                    width = ((this.k + this.o) - (((View) viewD.getParent()).getWidth() - viewD.getX())) + x;
                } else {
                    width = 0.0f;
                }
                if (y2 < 0.0f) {
                    this.l = Math.abs(y2) + this.l;
                }
                if (x2 < 0.0f) {
                    this.k = Math.abs(x2) + this.k;
                }
                if (height > 0.0f) {
                    this.l -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.k -= Math.abs(width);
                }
            }
        }
        float f4 = this.k;
        float f5 = this.l;
        float f6 = this.o;
        float f7 = this.p;
        rect2.set((int) (f4 - f6), (int) (f5 - f7), (int) (f4 + f6), (int) (f5 + f7));
        float f8 = this.n;
        MaterialShapeDrawable materialShapeDrawable = this.g;
        if (f8 != -1.0f) {
            ShapeAppearanceModel.Builder builderF = materialShapeDrawable.f.a.f();
            builderF.b(f8);
            materialShapeDrawable.setShapeAppearanceModel(builderF.a());
        }
        if (rect.equals(rect2)) {
            return;
        }
        materialShapeDrawable.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        BadgeState badgeState = this.j;
        badgeState.a.n = i;
        badgeState.b.n = i;
        this.h.a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
