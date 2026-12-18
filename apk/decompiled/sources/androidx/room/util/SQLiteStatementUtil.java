package androidx.room.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLiteStatement;
import defpackage.j;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/room/util/SQLiteStatementUtil__StatementUtilKt", "androidx/room/util/SQLiteStatementUtil__StatementUtil_androidKt"}, k = 4, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class SQLiteStatementUtil {
    public static final int a(SQLiteStatement sQLiteStatement, String str) {
        sQLiteStatement.getClass();
        int iB = b(sQLiteStatement, str);
        if (iB >= 0) {
            return iB;
        }
        int iB2 = b(sQLiteStatement, "`" + str + '`');
        if (iB2 >= 0) {
            return iB2;
        }
        return -1;
    }

    public static final int b(SQLiteStatement sQLiteStatement, String str) {
        sQLiteStatement.getClass();
        if (sQLiteStatement instanceof MappedColumnsSQLiteStatementWrapper) {
            throw null;
        }
        int columnCount = sQLiteStatement.getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            if (str.equals(sQLiteStatement.getColumnName(i))) {
                return i;
            }
        }
        return -1;
    }

    public static final int c(SQLiteStatement sQLiteStatement, String str) {
        sQLiteStatement.getClass();
        int iA = a(sQLiteStatement, str);
        if (iA >= 0) {
            return iA;
        }
        int columnCount = sQLiteStatement.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i = 0; i < columnCount; i++) {
            arrayList.add(sQLiteStatement.getColumnName(i));
        }
        j.q("Column '", str, "' does not exist. Available columns: [", CollectionsKt.D(arrayList, null, null, null, null, 63), 93);
        return 0;
    }
}
