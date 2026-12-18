package androidx.room.util;

import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.framework.FrameworkSQLiteDatabase;
import androidx.sqlite.driver.SupportSQLiteConnection;
import defpackage.l;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/room/util/TableInfo;", "", "CreatedFrom", "Companion", "Column", "ForeignKey", "Index", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public final class TableInfo {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/room/util/TableInfo$Column;", "", "Companion", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @RestrictTo
    public static final class Column {
        public final String a;
        public final String b;
        public final boolean c;
        public final int d;
        public final String e;
        public final int f;
        public final int g;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/util/TableInfo$Column$Companion;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        public Column(String str, String str2, boolean z, int i, String str3, int i2) {
            str.getClass();
            str2.getClass();
            this.a = str;
            this.b = str2;
            this.c = z;
            this.d = i;
            this.e = str3;
            this.f = i2;
            String upperCase = str2.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            this.g = StringsKt.m(upperCase, "INT", false) ? 3 : (StringsKt.m(upperCase, "CHAR", false) || StringsKt.m(upperCase, "CLOB", false) || StringsKt.m(upperCase, "TEXT", false)) ? 2 : StringsKt.m(upperCase, "BLOB", false) ? 5 : (StringsKt.m(upperCase, "REAL", false) || StringsKt.m(upperCase, "FLOA", false) || StringsKt.m(upperCase, "DOUB", false)) ? 4 : 1;
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof Column) {
                    boolean z = this.d > 0;
                    Column column = (Column) obj;
                    int i = column.f;
                    if (z == (column.d > 0) && Intrinsics.a(this.a, column.a) && this.c == column.c) {
                        String str = column.e;
                        int i2 = this.f;
                        String str2 = this.e;
                        if ((i2 != 1 || i != 2 || str2 == null || TableInfoKt.a(str2, str)) && ((i2 != 2 || i != 1 || str == null || TableInfoKt.a(str, str2)) && ((i2 == 0 || i2 != i || (str2 == null ? str == null : TableInfoKt.a(str2, str))) && this.g == column.g))) {
                        }
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
            sb.append(this.a);
            sb.append("',\n            |   type = '");
            sb.append(this.b);
            sb.append("',\n            |   affinity = '");
            sb.append(this.g);
            sb.append("',\n            |   notNull = '");
            sb.append(this.c);
            sb.append("',\n            |   primaryKeyPosition = '");
            sb.append(this.d);
            sb.append("',\n            |   defaultValue = '");
            String str = this.e;
            if (str == null) {
                str = "undefined";
            }
            sb.append(str);
            sb.append("'\n            |}\n        ");
            return StringsKt.G(StringsKt.j0(sb.toString()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/room/util/TableInfo$Companion;", "", "", "CREATED_FROM_UNKNOWN", "I", "CREATED_FROM_ENTITY", "CREATED_FROM_DATABASE", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static TableInfo a(SQLiteConnection sQLiteConnection, String str) {
            long j;
            Map mapB;
            SetBuilder setBuilder;
            sQLiteConnection.getClass();
            SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("PRAGMA table_info(`" + str + "`)");
            try {
                long j2 = 0;
                if (sQLiteStatementS1.J1()) {
                    int iA = SQLiteStatementUtil.a(sQLiteStatementS1, "name");
                    int iA2 = SQLiteStatementUtil.a(sQLiteStatementS1, "type");
                    int iA3 = SQLiteStatementUtil.a(sQLiteStatementS1, "notnull");
                    int iA4 = SQLiteStatementUtil.a(sQLiteStatementS1, "pk");
                    int iA5 = SQLiteStatementUtil.a(sQLiteStatementS1, "dflt_value");
                    MapBuilder mapBuilder = new MapBuilder();
                    while (true) {
                        String strA1 = sQLiteStatementS1.a1(iA);
                        j = j2;
                        mapBuilder.put(strA1, new Column(strA1, sQLiteStatementS1.a1(iA2), sQLiteStatementS1.getLong(iA3) != j2, (int) sQLiteStatementS1.getLong(iA4), sQLiteStatementS1.isNull(iA5) ? null : sQLiteStatementS1.a1(iA5), 2));
                        if (!sQLiteStatementS1.J1()) {
                            break;
                        }
                        j2 = j;
                    }
                    mapB = mapBuilder.b();
                    AutoCloseableKt.a(sQLiteStatementS1, null);
                } else {
                    mapB = EmptyMap.f;
                    AutoCloseableKt.a(sQLiteStatementS1, null);
                    j = 0;
                }
                SQLiteStatement sQLiteStatementS2 = sQLiteConnection.S1("PRAGMA foreign_key_list(`" + str + "`)");
                try {
                    int iA6 = SQLiteStatementUtil.a(sQLiteStatementS2, "id");
                    int iA7 = SQLiteStatementUtil.a(sQLiteStatementS2, "seq");
                    int iA8 = SQLiteStatementUtil.a(sQLiteStatementS2, "table");
                    int iA9 = SQLiteStatementUtil.a(sQLiteStatementS2, "on_delete");
                    int iA10 = SQLiteStatementUtil.a(sQLiteStatementS2, "on_update");
                    List listA = SchemaInfoUtilKt.a(sQLiteStatementS2);
                    sQLiteStatementS2.reset();
                    SetBuilder setBuilder2 = new SetBuilder();
                    while (sQLiteStatementS2.J1()) {
                        if (sQLiteStatementS2.getLong(iA7) == j) {
                            int i = (int) sQLiteStatementS2.getLong(iA6);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            int i2 = iA6;
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : listA) {
                                int i3 = iA7;
                                List list = listA;
                                if (((ForeignKeyWithSequence) obj).f == i) {
                                    arrayList3.add(obj);
                                }
                                iA7 = i3;
                                listA = list;
                            }
                            int i4 = iA7;
                            List list2 = listA;
                            int size = arrayList3.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj2 = arrayList3.get(i5);
                                i5++;
                                ForeignKeyWithSequence foreignKeyWithSequence = (ForeignKeyWithSequence) obj2;
                                arrayList.add(foreignKeyWithSequence.h);
                                arrayList2.add(foreignKeyWithSequence.i);
                                arrayList3 = arrayList3;
                            }
                            setBuilder2.add(new ForeignKey(sQLiteStatementS2.a1(iA8), sQLiteStatementS2.a1(iA9), sQLiteStatementS2.a1(iA10), arrayList, arrayList2));
                            iA6 = i2;
                            iA7 = i4;
                            listA = list2;
                        }
                    }
                    SetBuilder setBuilderA = SetsKt.a(setBuilder2);
                    AutoCloseableKt.a(sQLiteStatementS2, null);
                    SQLiteStatement sQLiteStatementS3 = sQLiteConnection.S1("PRAGMA index_list(`" + str + "`)");
                    try {
                        int iA11 = SQLiteStatementUtil.a(sQLiteStatementS3, "name");
                        int iA12 = SQLiteStatementUtil.a(sQLiteStatementS3, "origin");
                        int iA13 = SQLiteStatementUtil.a(sQLiteStatementS3, "unique");
                        if (iA11 == -1 || iA12 == -1 || iA13 == -1) {
                            AutoCloseableKt.a(sQLiteStatementS3, null);
                            setBuilder = null;
                        } else {
                            SetBuilder setBuilder3 = new SetBuilder();
                            while (sQLiteStatementS3.J1()) {
                                if ("c".equals(sQLiteStatementS3.a1(iA12))) {
                                    Index indexB = SchemaInfoUtilKt.b(sQLiteConnection, sQLiteStatementS3.a1(iA11), sQLiteStatementS3.getLong(iA13) == 1);
                                    if (indexB == null) {
                                        AutoCloseableKt.a(sQLiteStatementS3, null);
                                        setBuilder = null;
                                    } else {
                                        setBuilder3.add(indexB);
                                    }
                                }
                            }
                            SetBuilder setBuilderA2 = SetsKt.a(setBuilder3);
                            AutoCloseableKt.a(sQLiteStatementS3, null);
                            setBuilder = setBuilderA2;
                        }
                        return new TableInfo(str, mapB, setBuilderA, setBuilder);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AutoCloseableKt.a(sQLiteStatementS3, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AutoCloseableKt.a(sQLiteStatementS2, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    AutoCloseableKt.a(sQLiteStatementS1, th5);
                    throw th6;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/room/util/TableInfo$CreatedFrom;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface CreatedFrom {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/util/TableInfo$ForeignKey;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @RestrictTo
    public static final class ForeignKey {
        public final String a;
        public final String b;
        public final String c;
        public final List d;
        public final List e;

        public ForeignKey(String str, String str2, String str3, List list, List list2) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            list.getClass();
            list2.getClass();
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = list;
            this.e = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForeignKey)) {
                return false;
            }
            ForeignKey foreignKey = (ForeignKey) obj;
            if (Intrinsics.a(this.a, foreignKey.a) && Intrinsics.a(this.b, foreignKey.b) && Intrinsics.a(this.c, foreignKey.c) && Intrinsics.a(this.d, foreignKey.d)) {
                return Intrinsics.a(this.e, foreignKey.e);
            }
            return false;
        }

        public final int hashCode() {
            return this.e.hashCode() + l.f(this.d, l.e(this.c, l.e(this.b, this.a.hashCode() * 31, 31), 31), 31);
        }

        public final String toString() {
            return StringsKt.G(StringsKt.j0("\n            |ForeignKey {\n            |   referenceTable = '" + this.a + "',\n            |   onDelete = '" + this.b + "',\n            |   onUpdate = '" + this.c + "',\n            |   columnNames = {" + TableInfoKt.d(CollectionsKt.a0(this.d)) + "\n            |   referenceColumnNames = {" + TableInfoKt.c(CollectionsKt.a0(this.e)) + "\n            |}\n        "));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/room/util/TableInfo$Index;", "", "Companion", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @RestrictTo
    @SourceDebugExtension
    public static final class Index {
        public final String a;
        public final boolean b;
        public final List c;
        public final List d;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/util/TableInfo$Index$Companion;", "", "", "DEFAULT_PREFIX", "Ljava/lang/String;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
        public Index(String str, boolean z, List list, List list2) {
            str.getClass();
            list.getClass();
            list2.getClass();
            this.a = str;
            this.b = z;
            this.c = list;
            this.d = list2;
            if (list2.isEmpty()) {
                int size = list.size();
                list2 = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    list2.add("ASC");
                }
            }
            this.d = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Index) {
                Index index = (Index) obj;
                String str = index.a;
                if (this.b == index.b && Intrinsics.a(this.c, index.c) && Intrinsics.a(this.d, index.d)) {
                    String str2 = this.a;
                    return StringsKt.S(str2, "index_", false) ? StringsKt.S(str, "index_", false) : str2.equals(str);
                }
            }
            return false;
        }

        public final int hashCode() {
            String str = this.a;
            return this.d.hashCode() + l.f(this.c, (((StringsKt.S(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.b ? 1 : 0)) * 31, 31);
        }

        public final String toString() {
            return StringsKt.G(StringsKt.j0("\n            |Index {\n            |   name = '" + this.a + "',\n            |   unique = '" + this.b + "',\n            |   columns = {" + TableInfoKt.d(this.c) + "\n            |   orders = {" + TableInfoKt.c(this.d) + "\n            |}\n        "));
        }
    }

    public TableInfo(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public static final TableInfo a(FrameworkSQLiteDatabase frameworkSQLiteDatabase, String str) {
        return Companion.a(new SupportSQLiteConnection(frameworkSQLiteDatabase), str);
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo)) {
            return false;
        }
        TableInfo tableInfo = (TableInfo) obj;
        if (!this.a.equals(tableInfo.a) || !this.b.equals(tableInfo.b) || !Intrinsics.a(this.c, tableInfo.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = tableInfo.d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.a);
        sb.append("',\n            |    columns = {");
        sb.append(TableInfoKt.b(CollectionsKt.b0(this.b.values(), new TableInfoKt$toStringCommon$$inlined$sortedBy$1())));
        sb.append("\n            |    foreignKeys = {");
        sb.append(TableInfoKt.b(this.c));
        sb.append("\n            |    indices = {");
        Set set = this.d;
        sb.append(TableInfoKt.b(set != null ? CollectionsKt.b0(set, new TableInfoKt$toStringCommon$$inlined$sortedBy$2()) : EmptyList.f));
        sb.append("\n            |}\n        ");
        return StringsKt.j0(sb.toString());
    }
}
