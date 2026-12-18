package androidx.room.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"room-runtime"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SchemaInfoUtilKt {
    public static final List a(SQLiteStatement sQLiteStatement) {
        int iA = SQLiteStatementUtil.a(sQLiteStatement, "id");
        int iA2 = SQLiteStatementUtil.a(sQLiteStatement, "seq");
        int iA3 = SQLiteStatementUtil.a(sQLiteStatement, "from");
        int iA4 = SQLiteStatementUtil.a(sQLiteStatement, "to");
        ListBuilder listBuilderR = CollectionsKt.r();
        while (sQLiteStatement.J1()) {
            listBuilderR.add(new ForeignKeyWithSequence((int) sQLiteStatement.getLong(iA), (int) sQLiteStatement.getLong(iA2), sQLiteStatement.a1(iA3), sQLiteStatement.a1(iA4)));
        }
        return CollectionsKt.a0(CollectionsKt.n(listBuilderR));
    }

    public static final TableInfo.Index b(SQLiteConnection sQLiteConnection, String str, boolean z) {
        SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iA = SQLiteStatementUtil.a(sQLiteStatementS1, "seqno");
            int iA2 = SQLiteStatementUtil.a(sQLiteStatementS1, "cid");
            int iA3 = SQLiteStatementUtil.a(sQLiteStatementS1, "name");
            int iA4 = SQLiteStatementUtil.a(sQLiteStatementS1, "desc");
            if (iA != -1 && iA2 != -1 && iA3 != -1 && iA4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (sQLiteStatementS1.J1()) {
                    if (((int) sQLiteStatementS1.getLong(iA2)) >= 0) {
                        int i = (int) sQLiteStatementS1.getLong(iA);
                        String strA1 = sQLiteStatementS1.a1(iA3);
                        String str2 = sQLiteStatementS1.getLong(iA4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i), strA1);
                        linkedHashMap2.put(Integer.valueOf(i), str2);
                    }
                }
                List listB0 = CollectionsKt.b0(linkedHashMap.entrySet(), new SchemaInfoUtilKt$readIndex$lambda$13$$inlined$sortedBy$1());
                ArrayList arrayList = new ArrayList(CollectionsKt.o(listB0, 10));
                Iterator it = listB0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listK0 = CollectionsKt.k0(arrayList);
                List listB1 = CollectionsKt.b0(linkedHashMap2.entrySet(), new SchemaInfoUtilKt$readIndex$lambda$13$$inlined$sortedBy$2());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.o(listB1, 10));
                Iterator it2 = listB1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                TableInfo.Index index = new TableInfo.Index(str, z, listK0, CollectionsKt.k0(arrayList2));
                AutoCloseableKt.a(sQLiteStatementS1, null);
                return index;
            }
            AutoCloseableKt.a(sQLiteStatementS1, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.a(sQLiteStatementS1, th);
                throw th2;
            }
        }
    }
}
