package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialSwitch extends SwitchCompat {
    public static final int[] o0 = {R.attr.state_with_icon};
    public Drawable b0;
    public Drawable c0;
    public int d0;
    public Drawable e0;
    public Drawable f0;
    public ColorStateList g0;
    public ColorStateList h0;
    public PorterDuff.Mode i0;
    public ColorStateList j0;
    public ColorStateList k0;
    public PorterDuff.Mode l0;
    public int[] m0;
    public int[] n0;

    public MaterialSwitch(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.a(context, attributeSet, i, R.style.Widget_Material3_CompoundButton_MaterialSwitch), attributeSet, i);
        this.d0 = -1;
        Context context2 = getContext();
        this.b0 = super.getThumbDrawable();
        this.g0 = super.getThumbTintList();
        super.setThumbTintList(null);
        this.e0 = super.getTrackDrawable();
        this.j0 = super.getTrackTintList();
        super.setTrackTintList(null);
        ThemeEnforcement.a(context2, attributeSet, i, R.style.Widget_Material3_CompoundButton_MaterialSwitch);
        int[] iArr = com.google.android.material.R.styleable.A;
        ThemeEnforcement.b(context2, attributeSet, iArr, i, R.style.Widget_Material3_CompoundButton_MaterialSwitch, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, R.style.Widget_Material3_CompoundButton_MaterialSwitch);
        TintTypedArray tintTypedArray = new TintTypedArray(context2, typedArrayObtainStyledAttributes);
        this.c0 = tintTypedArray.b(0);
        this.d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        this.h0 = tintTypedArray.a(2);
        int i2 = typedArrayObtainStyledAttributes.getInt(3, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.i0 = ViewUtils.f(i2, mode);
        this.f0 = tintTypedArray.b(4);
        this.k0 = tintTypedArray.a(5);
        this.l0 = ViewUtils.f(typedArrayObtainStyledAttributes.getInt(6, -1), mode);
        tintTypedArray.f();
        setEnforceSwitchWidth(false);
        e();
        f();
    }

    public static void g(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        DrawableCompat.i(drawable, ColorUtils.b(f, colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0)));
    }

    public final void e() {
        this.b0 = DrawableUtils.b(this.b0, this.g0, getThumbTintMode());
        this.c0 = DrawableUtils.b(this.c0, this.h0, this.i0);
        h();
        Drawable drawable = this.b0;
        Drawable drawable2 = this.c0;
        int i = this.d0;
        super.setThumbDrawable(DrawableUtils.a(drawable, drawable2, i, i));
        refreshDrawableState();
    }

    public final void f() {
        this.e0 = DrawableUtils.b(this.e0, this.j0, getTrackTintMode());
        this.f0 = DrawableUtils.b(this.f0, this.k0, this.l0);
        h();
        Drawable layerDrawable = this.e0;
        if (layerDrawable != null && this.f0 != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.e0, this.f0});
        } else if (layerDrawable == null) {
            layerDrawable = this.f0;
        }
        if (layerDrawable != null) {
            setSwitchMinWidth(layerDrawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(layerDrawable);
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public Drawable getThumbDrawable() {
        return this.b0;
    }

    @Nullable
    public Drawable getThumbIconDrawable() {
        return this.c0;
    }

    @Px
    public int getThumbIconSize() {
        return this.d0;
    }

    @Nullable
    public ColorStateList getThumbIconTintList() {
        return this.h0;
    }

    @NonNull
    public PorterDuff.Mode getThumbIconTintMode() {
        return this.i0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public ColorStateList getThumbTintList() {
        return this.g0;
    }

    @Nullable
    public Drawable getTrackDecorationDrawable() {
        return this.f0;
    }

    @Nullable
    public ColorStateList getTrackDecorationTintList() {
        return this.k0;
    }

    @NonNull
    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.l0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public Drawable getTrackDrawable() {
        return this.e0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public ColorStateList getTrackTintList() {
        return this.j0;
    }

    public final void h() {
        if (this.g0 == null && this.h0 == null && this.j0 == null && this.k0 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.g0;
        if (colorStateList != null) {
            g(this.b0, colorStateList, this.m0, this.n0, thumbPosition);
        }
        ColorStateList colorStateList2 = this.h0;
        if (colorStateList2 != null) {
            g(this.c0, colorStateList2, this.m0, this.n0, thumbPosition);
        }
        ColorStateList colorStateList3 = this.j0;
        if (colorStateList3 != null) {
            g(this.e0, colorStateList3, this.m0, this.n0, thumbPosition);
        }
        ColorStateList colorStateList4 = this.k0;
        if (colorStateList4 != null) {
            g(this.f0, colorStateList4, this.m0, this.n0, thumbPosition);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        h();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.c0 != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, o0);
        }
        int[] iArr = new int[iArrOnCreateDrawableState.length];
        int i2 = 0;
        for (int i3 : iArrOnCreateDrawableState) {
            if (i3 != 16842912) {
                iArr[i2] = i3;
                i2++;
            }
        }
        this.m0 = iArr;
        this.n0 = DrawableUtils.c(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(@Nullable Drawable drawable) {
        this.b0 = drawable;
        e();
    }

    public void setThumbIconDrawable(@Nullable Drawable drawable) {
        this.c0 = drawable;
        e();
    }

    public void setThumbIconResource(@DrawableRes int i) {
        setThumbIconDrawable(AppCompatResources.a(getContext(), i));
    }

    public void setThumbIconSize(@Px int i) {
        if (this.d0 != i) {
            this.d0 = i;
            e();
        }
    }

    public void setThumbIconTintList(@Nullable ColorStateList colorStateList) {
        this.h0 = colorStateList;
        e();
    }

    public void setThumbIconTintMode(@NonNull PorterDuff.Mode mode) {
        this.i0 = mode;
        e();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        this.g0 = colorStateList;
        e();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        e();
    }

    public void setTrackDecorationDrawable(@Nullable Drawable drawable) {
        this.f0 = drawable;
        f();
    }

    public void setTrackDecorationResource(@DrawableRes int i) {
        setTrackDecorationDrawable(AppCompatResources.a(getContext(), i));
    }

    public void setTrackDecorationTintList(@Nullable ColorStateList colorStateList) {
        this.k0 = colorStateList;
        f();
    }

    public void setTrackDecorationTintMode(@NonNull PorterDuff.Mode mode) {
        this.l0 = mode;
        f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(@Nullable Drawable drawable) {
        this.e0 = drawable;
        f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        this.j0 = colorStateList;
        f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        f();
    }

    public MaterialSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSwitchStyle);
    }

    public MaterialSwitch(Context context) {
        this(context, null);
    }
}
