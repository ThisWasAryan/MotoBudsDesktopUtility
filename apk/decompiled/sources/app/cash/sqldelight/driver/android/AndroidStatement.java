package app.cash.sqldelight.driver.android;

import androidx.compose.foundation.layout.WindowInsetsSides;
import app.cash.sqldelight.db.SqlPreparedStatement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lapp/cash/sqldelight/driver/android/AndroidStatement;", "Lapp/cash/sqldelight/db/SqlPreparedStatement;", "sqldelight-android-driver_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public interface AndroidStatement extends SqlPreparedStatement {
    Object b(Function1 function1);

    void close();

    long l();
}
