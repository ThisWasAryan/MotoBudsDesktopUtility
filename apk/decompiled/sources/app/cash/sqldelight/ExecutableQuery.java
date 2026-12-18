package app.cash.sqldelight;

import androidx.compose.foundation.layout.WindowInsetsSides;
import app.cash.sqldelight.db.QueryResult;
import app.cash.sqldelight.db.SqlCursor;
import defpackage.h9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001¨\u0006\u0003"}, d2 = {"Lapp/cash/sqldelight/ExecutableQuery;", "", "RowType", "runtime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public abstract class ExecutableQuery<RowType> {
    public final Function1 a;

    public ExecutableQuery(Function1 function1) {
        this.a = function1;
    }

    public abstract QueryResult a(Function1 function1);

    public final List b() {
        return (List) ((QueryResult.Value) a(new Function1<SqlCursor, QueryResult<List<Object>>>() { // from class: app.cash.sqldelight.ExecutableQuery$executeAsList$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                SqlCursor sqlCursor = (SqlCursor) obj;
                sqlCursor.getClass();
                ArrayList arrayList = new ArrayList();
                while (((Boolean) sqlCursor.next().b).booleanValue()) {
                    arrayList.add(this.g.a.i(sqlCursor));
                }
                return new QueryResult.Value(arrayList);
            }
        })).b;
    }

    public final Object c() {
        final Query query = (Query) this;
        return a(new Function1<SqlCursor, QueryResult<Object>>() { // from class: app.cash.sqldelight.ExecutableQuery$executeAsOneOrNull$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                SqlCursor sqlCursor = (SqlCursor) obj;
                sqlCursor.getClass();
                if (!((Boolean) sqlCursor.next().b).booleanValue()) {
                    return new QueryResult.Value(null);
                }
                Query query2 = query;
                Object objI = query2.a.i(sqlCursor);
                if (!((Boolean) sqlCursor.next().b).booleanValue()) {
                    return new QueryResult.Value(objI);
                }
                h9.t(query2, "ResultSet returned more than 1 row for ");
                return null;
            }
        }).getB();
    }
}
