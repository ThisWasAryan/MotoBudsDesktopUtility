package androidx.compose.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import defpackage.r;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/material/ripple/RippleHostView;", "Landroid/view/View;", "", "pressed", "", "setRippleState", "(Z)V", "Companion", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class RippleHostView extends View {
    public static final int[] k = {android.R.attr.state_pressed, android.R.attr.state_enabled};
    public static final int[] l = new int[0];
    public UnprojectedRipple f;
    public Boolean g;
    public Long h;
    public r i;
    public Function0 j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Landroidx/compose/material/ripple/RippleHostView$Companion;", "", "", "MinimumRippleStateChangeTime", "J", "", "PressedState", "[I", "ResetRippleDelayDuration", "RestingState", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    private final void setRippleState(boolean pressed) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.i;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l2 = this.h;
        long jLongValue = jCurrentAnimationTimeMillis - (l2 != null ? l2.longValue() : 0L);
        if (pressed || jLongValue >= 5) {
            int[] iArr = pressed ? k : l;
            UnprojectedRipple unprojectedRipple = this.f;
            if (unprojectedRipple != null) {
                unprojectedRipple.setState(iArr);
            }
        } else {
            r rVar = new r(19, this);
            this.i = rVar;
            postDelayed(rVar, 50L);
        }
        this.h = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(RippleHostView rippleHostView) {
        UnprojectedRipple unprojectedRipple = rippleHostView.f;
        if (unprojectedRipple != null) {
            unprojectedRipple.setState(l);
        }
        rippleHostView.i = null;
    }

    public final void b(PressInteraction.Press press, boolean z, long j, int i, long j2, float f, Function0 function0) {
        if (this.f == null || !Boolean.valueOf(z).equals(this.g)) {
            UnprojectedRipple unprojectedRipple = new UnprojectedRipple(z);
            setBackground(unprojectedRipple);
            this.f = unprojectedRipple;
            this.g = Boolean.valueOf(z);
        }
        UnprojectedRipple unprojectedRipple2 = this.f;
        unprojectedRipple2.getClass();
        this.j = function0;
        e(j, i, j2, f);
        if (z) {
            unprojectedRipple2.setHotspot(Offset.d(press.a), Offset.e(press.a));
        } else {
            unprojectedRipple2.setHotspot(unprojectedRipple2.getBounds().centerX(), unprojectedRipple2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.j = null;
        r rVar = this.i;
        if (rVar != null) {
            removeCallbacks(rVar);
            r rVar2 = this.i;
            rVar2.getClass();
            rVar2.run();
        } else {
            UnprojectedRipple unprojectedRipple = this.f;
            if (unprojectedRipple != null) {
                unprojectedRipple.setState(l);
            }
        }
        UnprojectedRipple unprojectedRipple2 = this.f;
        if (unprojectedRipple2 == null) {
            return;
        }
        unprojectedRipple2.setVisible(false, false);
        unscheduleDrawable(unprojectedRipple2);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(long j, int i, long j2, float f) {
        UnprojectedRipple unprojectedRipple = this.f;
        if (unprojectedRipple == null) {
            return;
        }
        Integer num = unprojectedRipple.h;
        if (num == null || num.intValue() != i) {
            unprojectedRipple.h = Integer.valueOf(i);
            UnprojectedRipple.MRadiusHelper.a.a(unprojectedRipple, i);
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        long jB = Color.b(f, j2);
        Color color = unprojectedRipple.g;
        if (!(color == null ? false : Color.c(color.a, jB))) {
            unprojectedRipple.g = new Color(jB);
            unprojectedRipple.setColor(ColorStateList.valueOf(ColorKt.h(jB)));
        }
        Rect rect = new Rect(0, 0, MathKt.b(Size.d(j)), MathKt.b(Size.b(j)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        unprojectedRipple.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Function0 function0 = this.j;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
