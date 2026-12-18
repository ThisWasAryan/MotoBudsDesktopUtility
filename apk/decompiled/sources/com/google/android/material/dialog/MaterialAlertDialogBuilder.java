package com.google.android.material.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialAlertDialogBuilder extends AlertDialog.Builder {
    public final MaterialShapeDrawable c;
    public final Rect d;

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialAlertDialogBuilder(Context context, int i) {
        TypedValue typedValueA = MaterialAttributes.a(context, R.attr.materialAlertDialogTheme);
        int i2 = typedValueA == null ? 0 : typedValueA.data;
        Context contextA = MaterialThemeOverlay.a(context, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        contextA = i2 != 0 ? new ContextThemeWrapper(contextA, i2) : contextA;
        if (i == 0) {
            TypedValue typedValueA2 = MaterialAttributes.a(context, R.attr.materialAlertDialogTheme);
            i = typedValueA2 == null ? 0 : typedValueA2.data;
        }
        super(contextA, i);
        android.view.ContextThemeWrapper contextThemeWrapper = this.a.a;
        Resources.Theme theme = contextThemeWrapper.getTheme();
        ThemeEnforcement.a(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int[] iArr = com.google.android.material.R.styleable.q;
        ThemeEnforcement.b(contextThemeWrapper, null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_bottom));
        typedArrayObtainStyledAttributes.recycle();
        if (contextThemeWrapper.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        this.d = new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        int iB = MaterialColors.b(R.attr.colorSurface, contextThemeWrapper, getClass().getCanonicalName());
        TypedArray typedArrayObtainStyledAttributes2 = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int color = typedArrayObtainStyledAttributes2.getColor(4, iB);
        typedArrayObtainStyledAttributes2.recycle();
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        materialShapeDrawable.j(contextThemeWrapper);
        materialShapeDrawable.m(ColorStateList.valueOf(color));
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(android.R.attr.dialogCornerRadius, typedValue, true);
        float dimension = typedValue.getDimension(this.a.a.getResources().getDisplayMetrics());
        if (typedValue.type == 5 && dimension >= 0.0f) {
            ShapeAppearanceModel.Builder builderF = materialShapeDrawable.f.a.f();
            builderF.b(dimension);
            materialShapeDrawable.setShapeAppearanceModel(builderF.a());
        }
        this.c = materialShapeDrawable;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog a() {
        AlertDialog alertDialogA = super.a();
        Window window = alertDialogA.getWindow();
        View decorView = window.getDecorView();
        MaterialShapeDrawable materialShapeDrawable = this.c;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.l(ViewCompat.i(decorView));
        }
        Rect rect = this.d;
        window.setBackgroundDrawable(new InsetDrawable((Drawable) materialShapeDrawable, rect.left, rect.top, rect.right, rect.bottom));
        decorView.setOnTouchListener(new InsetDialogOnTouchListener(alertDialogA, rect));
        return alertDialogA;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public final void b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.b(null, null);
    }

    public final void c(DialogInterface.OnClickListener onClickListener) {
        AlertController.AlertParams alertParams = this.a;
        alertParams.i = alertParams.a.getText(R.string.cancel_title);
        alertParams.j = onClickListener;
    }

    public final void d(String str, DialogInterface.OnClickListener onClickListener) {
        super.b(str, onClickListener);
    }

    public final void e(View view) {
        AlertController.AlertParams alertParams = this.a;
        alertParams.s = view;
        alertParams.r = 0;
    }
}
