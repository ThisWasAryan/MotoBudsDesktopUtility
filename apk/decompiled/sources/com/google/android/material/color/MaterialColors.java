package com.google.android.material.color;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialColors {
    public static int a(int i, int i2) {
        return ColorUtils.f(i, (Color.alpha(i) * i2) / 255);
    }

    public static int b(int i, Context context, String str) {
        TypedValue typedValueC = MaterialAttributes.c(i, context, str);
        int i2 = typedValueC.resourceId;
        return i2 != 0 ? ContextCompat.c(context, i2) : typedValueC.data;
    }

    public static int c(Context context, int i, int i2) {
        Integer numValueOf;
        TypedValue typedValueA = MaterialAttributes.a(context, i);
        if (typedValueA != null) {
            int i3 = typedValueA.resourceId;
            numValueOf = Integer.valueOf(i3 != 0 ? ContextCompat.c(context, i3) : typedValueA.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i2;
    }

    public static int d(View view, int i) {
        Context context = view.getContext();
        TypedValue typedValueC = MaterialAttributes.c(i, view.getContext(), view.getClass().getCanonicalName());
        int i2 = typedValueC.resourceId;
        return i2 != 0 ? ContextCompat.c(context, i2) : typedValueC.data;
    }

    public static ColorStateList e(Context context, int i) {
        TypedValue typedValueA = MaterialAttributes.a(context, i);
        if (typedValueA == null) {
            return null;
        }
        int i2 = typedValueA.resourceId;
        if (i2 != 0) {
            return ResourcesCompat.a(context.getResources(), i2, context.getTheme());
        }
        int i3 = typedValueA.data;
        if (i3 != 0) {
            return ColorStateList.valueOf(i3);
        }
        return null;
    }

    public static boolean f(int i) {
        return i != 0 && ColorUtils.c(i) > 0.5d;
    }

    public static int g(float f, int i, int i2) {
        return ColorUtils.d(ColorUtils.f(i2, Math.round(Color.alpha(i2) * f)), i);
    }
}
