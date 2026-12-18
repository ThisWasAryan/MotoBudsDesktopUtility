package androidx.sqlite.driver;

import android.database.Cursor;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteProgram;
import androidx.sqlite.db.SupportSQLiteQuery;
import defpackage.j;
import defpackage.y5;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteStatement;", "Landroidx/sqlite/SQLiteStatement;", "Companion", "TransactionSQLiteStatement", "JournalModeSetStatement", "RowSQLiteStatement", "OtherSQLiteStatement", "Landroidx/sqlite/driver/SupportSQLiteStatement$JournalModeSetStatement;", "Landroidx/sqlite/driver/SupportSQLiteStatement$OtherSQLiteStatement;", "Landroidx/sqlite/driver/SupportSQLiteStatement$RowSQLiteStatement;", "Landroidx/sqlite/driver/SupportSQLiteStatement$TransactionSQLiteStatement;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public abstract class SupportSQLiteStatement implements SQLiteStatement {
    public final SupportSQLiteDatabase f;
    public final String g;
    public boolean h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteStatement$Companion;", "", "TransactionOperation", "SpecialOperation", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteStatement$Companion$SpecialOperation;", "", "JournalModeOperation", "Landroidx/sqlite/driver/SupportSQLiteStatement$Companion$SpecialOperation$JournalModeOperation;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        public static abstract class SpecialOperation {

            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteStatement$Companion$SpecialOperation$JournalModeOperation;", "Landroidx/sqlite/driver/SupportSQLiteStatement$Companion$SpecialOperation;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
            public static final class JournalModeOperation extends SpecialOperation {
                public static final JournalModeOperation a = new JournalModeOperation();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteStatement$Companion$TransactionOperation;", "", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        public static final class TransactionOperation {
            public static final TransactionOperation f;
            public static final TransactionOperation g;
            public static final TransactionOperation h;
            public static final TransactionOperation i;
            public static final TransactionOperation j;
            public static final /* synthetic */ TransactionOperation[] k;
            public static final /* synthetic */ EnumEntries l;

            static {
                TransactionOperation transactionOperation = new TransactionOperation("END", 0);
                f = transactionOperation;
                TransactionOperation transactionOperation2 = new TransactionOperation("ROLLBACK", 1);
                g = transactionOperation2;
                TransactionOperation transactionOperation3 = new TransactionOperation("BEGIN_EXCLUSIVE", 2);
                h = transactionOperation3;
                TransactionOperation transactionOperation4 = new TransactionOperation("BEGIN_IMMEDIATE", 3);
                i = transactionOperation4;
                TransactionOperation transactionOperation5 = new TransactionOperation("BEGIN_DEFERRED", 4);
                j = transactionOperation5;
                TransactionOperation[] transactionOperationArr = {transactionOperation, transactionOperation2, transactionOperation3, transactionOperation4, transactionOperation5};
                k = transactionOperationArr;
                l = EnumEntriesKt.a(transactionOperationArr);
            }

            public static TransactionOperation valueOf(String str) {
                return (TransactionOperation) Enum.valueOf(TransactionOperation.class, str);
            }

            public static TransactionOperation[] values() {
                return (TransactionOperation[]) k.clone();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteStatement$JournalModeSetStatement;", "Landroidx/sqlite/driver/SupportSQLiteStatement;", "Landroidx/sqlite/SQLiteStatement;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class JournalModeSetStatement extends SupportSQLiteStatement implements SQLiteStatement {
        public final SupportSQLiteStatement i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JournalModeSetStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str, SupportSQLiteStatement supportSQLiteStatement) {
            super(supportSQLiteDatabase, str);
            supportSQLiteDatabase.getClass();
            str.getClass();
            this.i = supportSQLiteStatement;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean J1() {
            RowSQLiteStatement rowSQLiteStatement = (RowSQLiteStatement) this.i;
            boolean zJ1 = rowSQLiteStatement.J1();
            boolean zW = StringsKt.w(rowSQLiteStatement.a1(0), "wal", true);
            SupportSQLiteDatabase supportSQLiteDatabase = this.f;
            if (zW) {
                supportSQLiteDatabase.y0();
                return zJ1;
            }
            supportSQLiteDatabase.K();
            return zJ1;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String a1(int i) {
            return ((RowSQLiteStatement) this.i).a1(i);
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            ((RowSQLiteStatement) this.i).close();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final byte[] getBlob(int i) {
            return ((RowSQLiteStatement) this.i).getBlob(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final int getColumnCount() {
            return ((RowSQLiteStatement) this.i).getColumnCount();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getColumnName(int i) {
            return ((RowSQLiteStatement) this.i).getColumnName(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            return ((RowSQLiteStatement) this.i).getLong(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            return ((RowSQLiteStatement) this.i).isNull(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void p(long j, int i) {
            ((RowSQLiteStatement) this.i).p(j, i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void q0(int i, String str) {
            str.getClass();
            ((RowSQLiteStatement) this.i).q0(i, str);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean r() {
            return this.i.r();
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public final void reset() {
            ((RowSQLiteStatement) this.i).reset();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void s1(byte[] bArr) {
            ((RowSQLiteStatement) this.i).s1(bArr);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void u(int i) {
            ((RowSQLiteStatement) this.i).u(i);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public final void y() {
            ((RowSQLiteStatement) this.i).y();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteStatement$OtherSQLiteStatement;", "Landroidx/sqlite/driver/SupportSQLiteStatement;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class OtherSQLiteStatement extends SupportSQLiteStatement {
        public final androidx.sqlite.db.SupportSQLiteStatement i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OtherSQLiteStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
            super(supportSQLiteDatabase, str);
            supportSQLiteDatabase.getClass();
            str.getClass();
            this.i = supportSQLiteDatabase.U(str);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean J1() {
            a();
            this.i.l();
            return false;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String a1(int i) {
            a();
            SQLite.b(21, "no row");
            throw null;
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws IOException {
            this.i.close();
            this.h = true;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final byte[] getBlob(int i) {
            a();
            SQLite.b(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final int getColumnCount() {
            a();
            return 0;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getColumnName(int i) {
            a();
            SQLite.b(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            a();
            SQLite.b(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            a();
            SQLite.b(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void p(long j, int i) {
            a();
            this.i.p(j, i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void q0(int i, String str) {
            str.getClass();
            a();
            this.i.n(i, str);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void s1(byte[] bArr) {
            a();
            this.i.H0(10, bArr);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void u(int i) {
            a();
            this.i.u(i);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public final void y() {
            a();
            this.i.y();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteStatement$RowSQLiteStatement;", "Landroidx/sqlite/driver/SupportSQLiteStatement;", "Companion", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class RowSQLiteStatement extends SupportSQLiteStatement {
        public int[] i;
        public long[] j;
        public double[] k;
        public String[] l;
        public byte[][] m;
        public Cursor n;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteStatement$RowSQLiteStatement$Companion;", "", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        public static final class Companion {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RowSQLiteStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
            super(supportSQLiteDatabase, str);
            supportSQLiteDatabase.getClass();
            str.getClass();
            this.i = new int[0];
            this.j = new long[0];
            this.k = new double[0];
            this.l = new String[0];
            this.m = new byte[0][];
        }

        public static void e(Cursor cursor, int i) {
            if (i < 0 || i >= cursor.getColumnCount()) {
                SQLite.b(25, "column index out of range");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean J1() {
            a();
            d();
            Cursor cursor = this.n;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            j.m("Required value was null.");
            return false;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String a1(int i) {
            a();
            Cursor cursorF = f();
            e(cursorF, i);
            String string = cursorF.getString(i);
            string.getClass();
            return string;
        }

        public final void c(int i, int i2) {
            int i3 = i2 + 1;
            int[] iArr = this.i;
            if (iArr.length < i3) {
                this.i = Arrays.copyOf(iArr, i3);
            }
            if (i == 1) {
                long[] jArr = this.j;
                if (jArr.length < i3) {
                    this.j = Arrays.copyOf(jArr, i3);
                    return;
                }
                return;
            }
            if (i == 2) {
                double[] dArr = this.k;
                if (dArr.length < i3) {
                    this.k = Arrays.copyOf(dArr, i3);
                    return;
                }
                return;
            }
            if (i == 3) {
                String[] strArr = this.l;
                if (strArr.length < i3) {
                    this.l = (String[]) Arrays.copyOf(strArr, i3);
                    return;
                }
                return;
            }
            if (i != 4) {
                return;
            }
            byte[][] bArr = this.m;
            if (bArr.length < i3) {
                this.m = (byte[][]) Arrays.copyOf(bArr, i3);
            }
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            if (!this.h) {
                y();
                reset();
            }
            this.h = true;
        }

        public final void d() {
            if (this.n == null) {
                this.n = this.f.g1(new SupportSQLiteQuery() { // from class: androidx.sqlite.driver.SupportSQLiteStatement$RowSQLiteStatement$ensureCursor$1
                    @Override // androidx.sqlite.db.SupportSQLiteQuery
                    /* JADX INFO: renamed from: c */
                    public final String getF() {
                        return this.f.g;
                    }

                    @Override // androidx.sqlite.db.SupportSQLiteQuery
                    public final void f(SupportSQLiteProgram supportSQLiteProgram) {
                        SupportSQLiteStatement.RowSQLiteStatement rowSQLiteStatement = this.f;
                        int length = rowSQLiteStatement.i.length;
                        for (int i = 1; i < length; i++) {
                            int i2 = rowSQLiteStatement.i[i];
                            if (i2 == 1) {
                                supportSQLiteProgram.p(rowSQLiteStatement.j[i], i);
                            } else if (i2 == 2) {
                                supportSQLiteProgram.d1(rowSQLiteStatement.k[i], i);
                            } else if (i2 == 3) {
                                String str = rowSQLiteStatement.l[i];
                                str.getClass();
                                supportSQLiteProgram.n(i, str);
                            } else if (i2 == 4) {
                                byte[] bArr = rowSQLiteStatement.m[i];
                                bArr.getClass();
                                supportSQLiteProgram.H0(i, bArr);
                            } else if (i2 == 5) {
                                supportSQLiteProgram.u(i);
                            }
                        }
                    }
                });
            }
        }

        public final Cursor f() {
            Cursor cursor = this.n;
            if (cursor != null) {
                return cursor;
            }
            SQLite.b(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final byte[] getBlob(int i) {
            a();
            Cursor cursorF = f();
            e(cursorF, i);
            byte[] blob = cursorF.getBlob(i);
            blob.getClass();
            return blob;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final int getColumnCount() {
            a();
            d();
            Cursor cursor = this.n;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getColumnName(int i) {
            a();
            d();
            Cursor cursor = this.n;
            if (cursor == null) {
                j.m("Required value was null.");
                return null;
            }
            e(cursor, i);
            String columnName = cursor.getColumnName(i);
            columnName.getClass();
            return columnName;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            a();
            Cursor cursorF = f();
            e(cursorF, i);
            return cursorF.getLong(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            a();
            Cursor cursorF = f();
            e(cursorF, i);
            return cursorF.isNull(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void p(long j, int i) {
            a();
            c(1, i);
            this.i[i] = 1;
            this.j[i] = j;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void q0(int i, String str) {
            str.getClass();
            a();
            c(3, i);
            this.i[i] = 3;
            this.l[i] = str;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public final void reset() {
            a();
            Cursor cursor = this.n;
            if (cursor != null) {
                cursor.close();
            }
            this.n = null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void s1(byte[] bArr) {
            a();
            c(4, 10);
            this.i[10] = 4;
            this.m[10] = bArr;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void u(int i) {
            a();
            c(5, i);
            this.i[i] = 5;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public final void y() {
            a();
            this.i = new int[0];
            this.j = new long[0];
            this.k = new double[0];
            this.l = new String[0];
            this.m = new byte[0][];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteStatement$TransactionSQLiteStatement;", "Landroidx/sqlite/driver/SupportSQLiteStatement;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class TransactionSQLiteStatement extends SupportSQLiteStatement {
        public final Companion.TransactionOperation i;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
        public static final /* synthetic */ class WhenMappings {
            static {
                int[] iArr = new int[Companion.TransactionOperation.values().length];
                try {
                    iArr[0] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    Companion.TransactionOperation transactionOperation = Companion.TransactionOperation.f;
                    iArr[1] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    Companion.TransactionOperation transactionOperation2 = Companion.TransactionOperation.f;
                    iArr[2] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    Companion.TransactionOperation transactionOperation3 = Companion.TransactionOperation.f;
                    iArr[3] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    Companion.TransactionOperation transactionOperation4 = Companion.TransactionOperation.f;
                    iArr[4] = 5;
                } catch (NoSuchFieldError unused5) {
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransactionSQLiteStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str, Companion.TransactionOperation transactionOperation) {
            super(supportSQLiteDatabase, str);
            supportSQLiteDatabase.getClass();
            str.getClass();
            this.i = transactionOperation;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean J1() {
            int iOrdinal = this.i.ordinal();
            SupportSQLiteDatabase supportSQLiteDatabase = this.f;
            if (iOrdinal == 0) {
                supportSQLiteDatabase.A0();
                supportSQLiteDatabase.W0();
            } else if (iOrdinal == 1) {
                supportSQLiteDatabase.W0();
            } else if (iOrdinal == 2) {
                supportSQLiteDatabase.A();
            } else if (iOrdinal == 3) {
                supportSQLiteDatabase.C0();
            } else {
                if (iOrdinal != 4) {
                    y5.d();
                    return false;
                }
                supportSQLiteDatabase.d0();
            }
            return false;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String a1(int i) {
            a();
            SQLite.b(21, "no row");
            throw null;
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            this.h = true;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final byte[] getBlob(int i) {
            a();
            SQLite.b(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final int getColumnCount() {
            a();
            return 0;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getColumnName(int i) {
            a();
            SQLite.b(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            a();
            SQLite.b(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            a();
            SQLite.b(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void p(long j, int i) {
            a();
            SQLite.b(25, "column index out of range");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void q0(int i, String str) {
            str.getClass();
            a();
            SQLite.b(25, "column index out of range");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void s1(byte[] bArr) {
            a();
            SQLite.b(25, "column index out of range");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void u(int i) {
            a();
            SQLite.b(25, "column index out of range");
            throw null;
        }
    }

    public SupportSQLiteStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        this.f = supportSQLiteDatabase;
        this.g = str;
    }

    public final void a() {
        if (this.h) {
            SQLite.b(21, "statement is closed");
            throw null;
        }
    }

    @Override // androidx.sqlite.SQLiteStatement
    public void reset() {
        a();
    }

    @Override // androidx.sqlite.SQLiteStatement
    public void y() {
        a();
    }
}
