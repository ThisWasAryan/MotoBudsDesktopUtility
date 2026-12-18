package app.cash.sqldelight.driver.android;

import android.util.LruCache;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"app/cash/sqldelight/driver/android/AndroidSqliteDriver$statements$1", "Landroid/util/LruCache;", "", "Lapp/cash/sqldelight/driver/android/AndroidStatement;", "sqldelight-android-driver_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class AndroidSqliteDriver$statements$1 extends LruCache<Integer, AndroidStatement> {
    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Integer num, AndroidStatement androidStatement, AndroidStatement androidStatement2) {
        num.intValue();
        AndroidStatement androidStatement3 = androidStatement;
        androidStatement3.getClass();
        if (z) {
            androidStatement3.close();
        }
    }
}
