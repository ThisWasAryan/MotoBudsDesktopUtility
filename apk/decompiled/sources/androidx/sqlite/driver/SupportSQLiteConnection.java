package androidx.sqlite.driver;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.io.IOException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/sqlite/driver/SupportSQLiteConnection;", "Landroidx/sqlite/SQLiteConnection;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class SupportSQLiteConnection implements SQLiteConnection {
    public final SupportSQLiteDatabase f;

    public SupportSQLiteConnection(SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.getClass();
        this.f = supportSQLiteDatabase;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.sqlite.SQLiteConnection
    public final SQLiteStatement S1(String str) {
        SupportSQLiteStatement.Companion.TransactionOperation transactionOperation;
        int i;
        str.getClass();
        SupportSQLiteDatabase supportSQLiteDatabase = this.f;
        SupportSQLiteStatement.Companion.SpecialOperation.JournalModeOperation journalModeOperation = null;
        if (!supportSQLiteDatabase.isOpen()) {
            SQLite.b(21, "connection is closed");
            throw null;
        }
        String upperCase = StringsKt.f0(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i2 = -1;
        if (length >= 0) {
            int iY = 0;
            loop0: while (iY < length) {
                char cCharAt = upperCase.charAt(iY);
                if (Intrinsics.b(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iY2 = iY + 1;
                            if (upperCase.charAt(iY2) == '*') {
                                do {
                                    iY2 = StringsKt.y(upperCase, '*', iY2 + 1, 4);
                                    if (iY2 < 0) {
                                        break loop0;
                                    }
                                    i = iY2 + 1;
                                    if (i >= length) {
                                        break;
                                    }
                                } while (upperCase.charAt(i) != '/');
                                iY = iY2 + 2;
                            }
                        }
                        i2 = iY;
                        break;
                    }
                    if (upperCase.charAt(iY + 1) != '-') {
                        i2 = iY;
                        break;
                    }
                    iY = StringsKt.y(upperCase, '\n', iY + 2, 4);
                    if (iY < 0) {
                        break;
                    }
                }
                iY++;
            }
        }
        String strSubstring = (i2 < 0 || i2 > upperCase.length()) ? null : upperCase.substring(i2, Math.min(i2 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new SupportSQLiteStatement.OtherSQLiteStatement(supportSQLiteDatabase, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    transactionOperation = null;
                } else if (!StringsKt.m(upperCase, "EXCLUSIVE", false)) {
                    transactionOperation = !StringsKt.m(upperCase, "IMMEDIATE", false) ? SupportSQLiteStatement.Companion.TransactionOperation.j : SupportSQLiteStatement.Companion.TransactionOperation.i;
                } else {
                    transactionOperation = SupportSQLiteStatement.Companion.TransactionOperation.h;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    transactionOperation = null;
                } else {
                    transactionOperation = SupportSQLiteStatement.Companion.TransactionOperation.f;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    transactionOperation = null;
                } else {
                    transactionOperation = SupportSQLiteStatement.Companion.TransactionOperation.f;
                }
                break;
            case 81327:
                transactionOperation = (!strSubstring.equals("ROL") || StringsKt.m(upperCase, " TO ", false)) ? null : SupportSQLiteStatement.Companion.TransactionOperation.g;
                break;
            default:
                transactionOperation = null;
                break;
        }
        if (transactionOperation != null) {
            return new SupportSQLiteStatement.TransactionSQLiteStatement(supportSQLiteDatabase, str, transactionOperation);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (StringsKt.m(StringsKt.V(lowerCase, "journal_mode", ""), "=", false)) {
                journalModeOperation = SupportSQLiteStatement.Companion.SpecialOperation.JournalModeOperation.a;
            }
        }
        if (journalModeOperation != null) {
            return new SupportSQLiteStatement.JournalModeSetStatement(supportSQLiteDatabase, str, new SupportSQLiteStatement.RowSQLiteStatement(supportSQLiteDatabase, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new SupportSQLiteStatement.OtherSQLiteStatement(supportSQLiteDatabase, str) : new SupportSQLiteStatement.RowSQLiteStatement(supportSQLiteDatabase, str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
    }

    @Override // androidx.sqlite.SQLiteConnection
    public final boolean x() {
        return this.f.x();
    }
}
