package androidx.work.impl.model;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.IOException;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceDao_Impl implements PreferenceDao {
    public final WorkDatabase_Impl a;
    public final EntityInsertionAdapter b;

    /* JADX INFO: renamed from: androidx.work.impl.model.PreferenceDao_Impl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends EntityInsertionAdapter<Preference> {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        public final void d(SupportSQLiteStatement supportSQLiteStatement, Object obj) {
            Preference preference = (Preference) obj;
            supportSQLiteStatement.n(1, preference.getKey());
            if (preference.getValue() == null) {
                supportSQLiteStatement.u(2);
            } else {
                supportSQLiteStatement.p(preference.getValue().longValue(), 2);
            }
        }
    }

    public PreferenceDao_Impl(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
        this.b = new AnonymousClass1(workDatabase_Impl);
    }

    @Override // androidx.work.impl.model.PreferenceDao
    public final Long getLongValue(String str) throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT long_value FROM Preference where `key`=?");
        roomSQLiteQueryA.n(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            Long lValueOf = null;
            if (cursorE.moveToFirst() && !cursorE.isNull(0)) {
                lValueOf = Long.valueOf(cursorE.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorE.close();
            roomSQLiteQueryA.d();
        }
    }

    @Override // androidx.work.impl.model.PreferenceDao
    public final LiveData getObservableLongValue(String str) {
        final RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT long_value FROM Preference where `key`=?");
        roomSQLiteQueryA.n(1, str);
        return this.a.k().b(new String[]{"Preference"}, false, new Callable<Long>() { // from class: androidx.work.impl.model.PreferenceDao_Impl.2
            @Override // java.util.concurrent.Callable
            public final Long call() throws IOException {
                Cursor cursorE = DBUtil.e(PreferenceDao_Impl.this.a, roomSQLiteQueryA, false);
                try {
                    Long lValueOf = null;
                    if (cursorE.moveToFirst() && !cursorE.isNull(0)) {
                        lValueOf = Long.valueOf(cursorE.getLong(0));
                    }
                    return lValueOf;
                } finally {
                    cursorE.close();
                }
            }

            public final void finalize() {
                roomSQLiteQueryA.d();
            }
        });
    }

    @Override // androidx.work.impl.model.PreferenceDao
    public final void insertPreference(Preference preference) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            this.b.e(preference);
            workDatabase_Impl.w();
        } finally {
            workDatabase_Impl.h();
        }
    }
}
