package androidx.sqlite.driver;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteDriver;", "Landroidx/sqlite/SQLiteDriver;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class SupportSQLiteDriver implements SQLiteDriver {
    public final SupportSQLiteOpenHelper a;

    public SupportSQLiteDriver(SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        supportSQLiteOpenHelper.getClass();
        this.a = supportSQLiteOpenHelper;
    }

    @Override // androidx.sqlite.SQLiteDriver
    public final SQLiteConnection a(String str) {
        str.getClass();
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.a;
        String g = supportSQLiteOpenHelper.getG();
        if (g == null) {
            if (!str.equals(":memory:")) {
                j.v(l.k("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!g.equals(str) && !StringsKt.W('/', g, g).equals(StringsKt.W('/', str, str))) {
            j.v(e3.m("This driver is configured to open a database named '", supportSQLiteOpenHelper.getG(), "' but '", str, "' was requested."));
            return null;
        }
        return new SupportSQLiteConnection(supportSQLiteOpenHelper.N0());
    }

    @Override // androidx.sqlite.SQLiteDriver
    public final boolean b() {
        return true;
    }
}
