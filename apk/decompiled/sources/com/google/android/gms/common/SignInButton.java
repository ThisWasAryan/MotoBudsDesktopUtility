package com.google.android.gms.common;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zaaa;
import com.google.android.gms.common.internal.zaz;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.dynamic.RemoteCreator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {
    public int f;
    public int g;
    public View h;
    public View.OnClickListener i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ButtonSize {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorScheme {
    }

    public final void a(int i, int i2) {
        this.f = i;
        this.g = i2;
        Context context = getContext();
        View view = this.h;
        if (view != null) {
            removeView(view);
        }
        try {
            this.h = zaz.c(context, this.f, this.g);
        } catch (RemoteCreator.RemoteCreatorException unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i3 = this.f;
            int i4 = this.g;
            zaaa zaaaVar = new zaaa(context, null, android.R.attr.buttonStyle);
            Resources resources = context.getResources();
            zaaaVar.setTypeface(Typeface.DEFAULT_BOLD);
            zaaaVar.setTextSize(14.0f);
            int i5 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
            zaaaVar.setMinHeight(i5);
            zaaaVar.setMinWidth(i5);
            int iA = zaaa.a(i4, com.motorola.motobuds.R.drawable.common_google_signin_btn_icon_dark, com.motorola.motobuds.R.drawable.common_google_signin_btn_icon_light, com.motorola.motobuds.R.drawable.common_google_signin_btn_icon_light);
            int iA2 = zaaa.a(i4, com.motorola.motobuds.R.drawable.common_google_signin_btn_text_dark, com.motorola.motobuds.R.drawable.common_google_signin_btn_text_light, com.motorola.motobuds.R.drawable.common_google_signin_btn_text_light);
            if (i3 == 0 || i3 == 1) {
                iA = iA2;
            } else if (i3 != 2) {
                StringBuilder sb = new StringBuilder(32);
                sb.append("Unknown button size: ");
                sb.append(i3);
                throw new IllegalStateException(sb.toString());
            }
            Drawable drawable = resources.getDrawable(iA);
            DrawableCompat.j(drawable, resources.getColorStateList(com.motorola.motobuds.R.color.common_google_signin_btn_tint));
            DrawableCompat.k(drawable, PorterDuff.Mode.SRC_ATOP);
            zaaaVar.setBackgroundDrawable(drawable);
            ColorStateList colorStateList = resources.getColorStateList(zaaa.a(i4, com.motorola.motobuds.R.color.common_google_signin_btn_text_dark, com.motorola.motobuds.R.color.common_google_signin_btn_text_light, com.motorola.motobuds.R.color.common_google_signin_btn_text_light));
            Preconditions.f(colorStateList);
            zaaaVar.setTextColor(colorStateList);
            if (i3 == 0) {
                zaaaVar.setText(resources.getString(com.motorola.motobuds.R.string.common_signin_button_text));
            } else if (i3 == 1) {
                zaaaVar.setText(resources.getString(com.motorola.motobuds.R.string.common_signin_button_text_long));
            } else {
                if (i3 != 2) {
                    StringBuilder sb2 = new StringBuilder(32);
                    sb2.append("Unknown button size: ");
                    sb2.append(i3);
                    throw new IllegalStateException(sb2.toString());
                }
                zaaaVar.setText((CharSequence) null);
            }
            zaaaVar.setTransformationMethod(null);
            if (DeviceProperties.a(zaaaVar.getContext())) {
                zaaaVar.setGravity(19);
            }
            this.h = zaaaVar;
        }
        addView(this.h);
        this.h.setEnabled(isEnabled());
        this.h.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.i;
        if (onClickListener == null || view != this.h) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setColorScheme(int i) {
        a(this.f, i);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.h.setEnabled(z);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.i = onClickListener;
        View view = this.h;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public void setScopes(@NonNull Scope[] scopeArr) {
        a(this.f, this.g);
    }

    public void setSize(int i) {
        a(i, this.g);
    }
}
