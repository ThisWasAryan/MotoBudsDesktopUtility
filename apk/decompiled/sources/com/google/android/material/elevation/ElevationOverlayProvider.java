package com.google.android.material.elevation;

import android.content.Context;
import android.graphics.Color;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.resources.MaterialAttributes;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ElevationOverlayProvider {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public ElevationOverlayProvider(Context context) {
        boolean zB = MaterialAttributes.b(context, R.attr.elevationOverlayEnabled, false);
        int iC = MaterialColors.c(context, R.attr.elevationOverlayColor, 0);
        int iC2 = MaterialColors.c(context, R.attr.elevationOverlayAccentColor, 0);
        int iC3 = MaterialColors.c(context, R.attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zB;
        this.b = iC;
        this.c = iC2;
        this.d = iC3;
        this.e = f2;
    }

    public final int a(int i, float f2) {
        int i2;
        if (!this.a || ColorUtils.f(i, 255) != this.d) {
            return i;
        }
        float f3 = this.e;
        float fMin = (f3 <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iG = MaterialColors.g(fMin, ColorUtils.f(i, 255), this.b);
        if (fMin > 0.0f && (i2 = this.c) != 0) {
            iG = ColorUtils.d(ColorUtils.f(i2, f), iG);
        }
        return ColorUtils.f(iG, iAlpha);
    }
}
