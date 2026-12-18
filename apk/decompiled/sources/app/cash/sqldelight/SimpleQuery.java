package app.cash.sqldelight;

import androidx.compose.foundation.layout.WindowInsetsSides;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.driver.android.AndroidSqliteDriver;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lapp/cash/sqldelight/SimpleQuery;", "", "RowType", "Lapp/cash/sqldelight/Query;", "runtime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class SimpleQuery<RowType> extends Query<RowType> {
    public final int b;
    public final AndroidSqliteDriver c;
    public final String d;
    public final String e;
    public final String f;

    public SimpleQuery(int i, String[] strArr, AndroidSqliteDriver androidSqliteDriver, String str, String str2, Function1 function1) {
        super(function1);
        this.b = i;
        this.c = androidSqliteDriver;
        this.d = "OTALib.sq";
        this.e = str;
        this.f = str2;
    }

    @Override // app.cash.sqldelight.ExecutableQuery
    public final QueryResult a(Function1 function1) {
        return this.c.d(Integer.valueOf(this.b), this.f, function1, 0, null);
    }

    public final String toString() {
        return this.d + ':' + this.e;
    }
}
