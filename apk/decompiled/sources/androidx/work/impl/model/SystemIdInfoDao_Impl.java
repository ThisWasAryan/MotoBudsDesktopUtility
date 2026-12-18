package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class SystemIdInfoDao_Impl implements SystemIdInfoDao {
    public final WorkDatabase_Impl a;
    public final EntityInsertionAdapter b;
    public final SharedSQLiteStatement c;
    public final SharedSQLiteStatement d;

    /* JADX INFO: renamed from: androidx.work.impl.model.SystemIdInfoDao_Impl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends EntityInsertionAdapter<SystemIdInfo> {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        public final void d(SupportSQLiteStatement supportSQLiteStatement, Object obj) {
            SystemIdInfo systemIdInfo = (SystemIdInfo) obj;
            supportSQLiteStatement.n(1, systemIdInfo.workSpecId);
            supportSQLiteStatement.p(systemIdInfo.getGeneration(), 2);
            supportSQLiteStatement.p(systemIdInfo.systemId, 3);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.SystemIdInfoDao_Impl$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.SystemIdInfoDao_Impl$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public SystemIdInfoDao_Impl(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
        this.b = new AnonymousClass1(workDatabase_Impl);
        this.c = new AnonymousClass2(workDatabase_Impl);
        this.d = new AnonymousClass3(workDatabase_Impl);
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public final SystemIdInfo getSystemIdInfo(String str, int i) throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        roomSQLiteQueryA.n(1, str);
        roomSQLiteQueryA.p(i, 2);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            return cursorE.moveToFirst() ? new SystemIdInfo(cursorE.getString(CursorUtil.b(cursorE, "work_spec_id")), cursorE.getInt(CursorUtil.b(cursorE, "generation")), cursorE.getInt(CursorUtil.b(cursorE, "system_id"))) : null;
        } finally {
            cursorE.close();
            roomSQLiteQueryA.d();
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public final List getWorkSpecIds() throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorE.getCount());
            while (cursorE.moveToNext()) {
                arrayList.add(cursorE.getString(0));
            }
            cursorE.close();
            roomSQLiteQueryA.d();
            return arrayList;
        } catch (Throwable th) {
            cursorE.close();
            roomSQLiteQueryA.d();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public final void insertSystemIdInfo(SystemIdInfo systemIdInfo) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            this.b.e(systemIdInfo);
            workDatabase_Impl.w();
        } finally {
            workDatabase_Impl.h();
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public final void removeSystemIdInfo(String str, int i) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.c;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        supportSQLiteStatementA.n(1, str);
        supportSQLiteStatementA.p(i, 2);
        try {
            workDatabase_Impl.c();
            try {
                supportSQLiteStatementA.S();
                workDatabase_Impl.w();
                workDatabase_Impl.h();
                sharedSQLiteStatement.c(supportSQLiteStatementA);
            } catch (Throwable th) {
                workDatabase_Impl.h();
                throw th;
            }
        } catch (Throwable th2) {
            sharedSQLiteStatement.c(supportSQLiteStatementA);
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public final void removeSystemIdInfo(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.d;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        supportSQLiteStatementA.n(1, str);
        try {
            workDatabase_Impl.c();
            try {
                supportSQLiteStatementA.S();
                workDatabase_Impl.w();
                workDatabase_Impl.h();
                sharedSQLiteStatement.c(supportSQLiteStatementA);
            } catch (Throwable th) {
                workDatabase_Impl.h();
                throw th;
            }
        } catch (Throwable th2) {
            sharedSQLiteStatement.c(supportSQLiteStatementA);
            throw th2;
        }
    }
}
