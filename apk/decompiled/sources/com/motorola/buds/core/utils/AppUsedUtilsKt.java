package com.motorola.buds.core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"buds-core_release"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AppUsedUtilsKt {
    public static final void a(Object obj) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        try {
            Context context = obj instanceof Context ? (Context) obj : null;
            SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences("settings_pref", 0) : null;
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutBoolean = editorEdit.putBoolean("app_used", false)) == null) {
                return;
            }
            editorPutBoolean.apply();
        } catch (Exception e) {
            Log.e("AppUsedUtils", "Failed to reset app_used preference", e);
        }
    }
}
