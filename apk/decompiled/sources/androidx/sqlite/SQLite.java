package androidx.sqlite;

import android.database.SQLException;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jdk7.AutoCloseableKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/sqlite/SQLite__SQLiteKt", "androidx/sqlite/SQLite__SQLite_nonWebKt"}, k = 4, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class SQLite {
    public static final void a(SQLiteConnection sQLiteConnection, String str) {
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1(str);
        try {
            sQLiteStatementS1.J1();
            AutoCloseableKt.a(sQLiteStatementS1, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.a(sQLiteStatementS1, th);
                throw th2;
            }
        }
    }

    public static final void b(int i, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error code: " + i);
        sb.append(", message: ".concat(str));
        throw new SQLException(sb.toString());
    }
}
