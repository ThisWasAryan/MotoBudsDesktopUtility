package app.cash.sqldelight.driver.android;

import android.database.AbstractWindowedCursor;
import android.database.CursorWindow;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lapp/cash/sqldelight/driver/android/Api28Impl;", "", "Landroid/database/AbstractWindowedCursor;", "", "windowSizeBytes", "", "a", "(Landroid/database/AbstractWindowedCursor;J)V", "sqldelight-android-driver_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class Api28Impl {
    @JvmStatic
    @DoNotInline
    public static final void a(@NotNull AbstractWindowedCursor abstractWindowedCursor, long j) {
        abstractWindowedCursor.getClass();
        abstractWindowedCursor.setWindow(new CursorWindow(null, j));
    }
}
