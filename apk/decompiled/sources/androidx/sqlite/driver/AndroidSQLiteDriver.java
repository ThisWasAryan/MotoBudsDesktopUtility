package androidx.sqlite.driver;

import android.database.sqlite.SQLiteDatabase;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.db.framework.FrameworkSQLiteDatabase;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/sqlite/driver/AndroidSQLiteDriver;", "Landroidx/sqlite/SQLiteDriver;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class AndroidSQLiteDriver implements SQLiteDriver {
    @Override // androidx.sqlite.SQLiteDriver
    public final SQLiteConnection a(String str) {
        str.getClass();
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(str, (SQLiteDatabase.CursorFactory) null);
        sQLiteDatabaseOpenOrCreateDatabase.getClass();
        return new SupportSQLiteConnection(new FrameworkSQLiteDatabase(sQLiteDatabaseOpenOrCreateDatabase));
    }

    @Override // androidx.sqlite.SQLiteDriver
    public final boolean b() {
        return true;
    }
}
