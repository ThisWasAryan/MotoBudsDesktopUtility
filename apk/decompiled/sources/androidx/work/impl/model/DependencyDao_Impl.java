package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class DependencyDao_Impl implements DependencyDao {
    public final WorkDatabase_Impl a;
    public final EntityInsertionAdapter b;

    /* JADX INFO: renamed from: androidx.work.impl.model.DependencyDao_Impl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends EntityInsertionAdapter<Dependency> {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        public final void d(SupportSQLiteStatement supportSQLiteStatement, Object obj) {
            Dependency dependency = (Dependency) obj;
            supportSQLiteStatement.n(1, dependency.getWorkSpecId());
            supportSQLiteStatement.n(2, dependency.getPrerequisiteId());
        }
    }

    public DependencyDao_Impl(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
        this.b = new AnonymousClass1(workDatabase_Impl);
    }

    @Override // androidx.work.impl.model.DependencyDao
    public final List getDependentWorkIds(String str) throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        roomSQLiteQueryA.n(1, str);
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

    @Override // androidx.work.impl.model.DependencyDao
    public final List getPrerequisites(String str) throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT prerequisite_id FROM dependency WHERE work_spec_id=?");
        roomSQLiteQueryA.n(1, str);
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

    @Override // androidx.work.impl.model.DependencyDao
    public final boolean hasCompletedAllPrerequisites(String str) throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        roomSQLiteQueryA.n(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        boolean z = false;
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            if (cursorE.moveToFirst()) {
                z = cursorE.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorE.close();
            roomSQLiteQueryA.d();
        }
    }

    @Override // androidx.work.impl.model.DependencyDao
    public final boolean hasDependents(String str) throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
        roomSQLiteQueryA.n(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        boolean z = false;
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            if (cursorE.moveToFirst()) {
                z = cursorE.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorE.close();
            roomSQLiteQueryA.d();
        }
    }

    @Override // androidx.work.impl.model.DependencyDao
    public final void insertDependency(Dependency dependency) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            this.b.e(dependency);
            workDatabase_Impl.w();
        } finally {
            workDatabase_Impl.h();
        }
    }
}
