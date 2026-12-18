package com.motorola.motobuds.ui;

import android.content.Context;
import android.util.TypedValue;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"MotoBuds_rowRelease"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BindingUtilsKt {
    public static final int a(Context context, int i) {
        context.getClass();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_MotoBuds);
        TypedValue typedValue = new TypedValue();
        contextThemeWrapper.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }
}
