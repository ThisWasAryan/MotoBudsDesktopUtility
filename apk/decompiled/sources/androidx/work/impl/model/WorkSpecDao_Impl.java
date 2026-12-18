package androidx.work.impl.model;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.utils.NetworkRequestCompat;
import defpackage.e3;
import defpackage.wd;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkSpecDao_Impl implements WorkSpecDao {
    public final WorkDatabase_Impl a;
    public final EntityInsertionAdapter b;
    public final EntityDeletionOrUpdateAdapter c;
    public final SharedSQLiteStatement d;
    public final SharedSQLiteStatement e;
    public final SharedSQLiteStatement f;
    public final SharedSQLiteStatement g;
    public final SharedSQLiteStatement h;
    public final SharedSQLiteStatement i;
    public final SharedSQLiteStatement j;
    public final SharedSQLiteStatement k;
    public final SharedSQLiteStatement l;
    public final SharedSQLiteStatement m;
    public final SharedSQLiteStatement n;
    public final SharedSQLiteStatement o;
    public final SharedSQLiteStatement p;
    public final SharedSQLiteStatement q;
    public final SharedSQLiteStatement r;

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends EntityInsertionAdapter<WorkSpec> {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        public final void d(SupportSQLiteStatement supportSQLiteStatement, Object obj) {
            WorkSpec workSpec = (WorkSpec) obj;
            supportSQLiteStatement.n(1, workSpec.id);
            supportSQLiteStatement.p(WorkTypeConverters.stateToInt(workSpec.state), 2);
            supportSQLiteStatement.n(3, workSpec.workerClassName);
            supportSQLiteStatement.n(4, workSpec.inputMergerClassName);
            supportSQLiteStatement.H0(5, Data.toByteArrayInternalV1(workSpec.input));
            supportSQLiteStatement.H0(6, Data.toByteArrayInternalV1(workSpec.output));
            supportSQLiteStatement.p(workSpec.initialDelay, 7);
            supportSQLiteStatement.p(workSpec.intervalDuration, 8);
            supportSQLiteStatement.p(workSpec.flexDuration, 9);
            supportSQLiteStatement.p(workSpec.runAttemptCount, 10);
            supportSQLiteStatement.p(WorkTypeConverters.backoffPolicyToInt(workSpec.backoffPolicy), 11);
            supportSQLiteStatement.p(workSpec.backoffDelayDuration, 12);
            supportSQLiteStatement.p(workSpec.lastEnqueueTime, 13);
            supportSQLiteStatement.p(workSpec.minimumRetentionDuration, 14);
            supportSQLiteStatement.p(workSpec.scheduleRequestedAt, 15);
            supportSQLiteStatement.p(workSpec.expedited ? 1L : 0L, 16);
            supportSQLiteStatement.p(WorkTypeConverters.outOfQuotaPolicyToInt(workSpec.outOfQuotaPolicy), 17);
            supportSQLiteStatement.p(workSpec.getPeriodCount(), 18);
            supportSQLiteStatement.p(workSpec.getGeneration(), 19);
            supportSQLiteStatement.p(workSpec.getNextScheduleTimeOverride(), 20);
            supportSQLiteStatement.p(workSpec.getNextScheduleTimeOverrideGeneration(), 21);
            supportSQLiteStatement.p(workSpec.getStopReason(), 22);
            if (workSpec.getTraceTag() == null) {
                supportSQLiteStatement.u(23);
            } else {
                supportSQLiteStatement.n(23, workSpec.getTraceTag());
            }
            Constraints constraints = workSpec.constraints;
            supportSQLiteStatement.p(WorkTypeConverters.networkTypeToInt(constraints.a), 24);
            supportSQLiteStatement.H0(25, WorkTypeConverters.fromNetworkRequest$work_runtime_release(constraints.b));
            supportSQLiteStatement.p(constraints.c ? 1L : 0L, 26);
            supportSQLiteStatement.p(constraints.d ? 1L : 0L, 27);
            supportSQLiteStatement.p(constraints.e ? 1L : 0L, 28);
            supportSQLiteStatement.p(constraints.f ? 1L : 0L, 29);
            supportSQLiteStatement.p(constraints.g, 30);
            supportSQLiteStatement.p(constraints.h, 31);
            supportSQLiteStatement.H0(32, WorkTypeConverters.setOfTriggersToByteArray(constraints.i));
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$10, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass10 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$11, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass11 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$12, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass12 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$13, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass13 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$14, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass14 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$15, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass15 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$16, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass16 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$17, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass17 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET stop_reason=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 extends EntityDeletionOrUpdateAdapter<WorkSpec> {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        public final void d(SupportSQLiteStatement supportSQLiteStatement, Object obj) {
            WorkSpec workSpec = (WorkSpec) obj;
            supportSQLiteStatement.n(1, workSpec.id);
            supportSQLiteStatement.p(WorkTypeConverters.stateToInt(workSpec.state), 2);
            supportSQLiteStatement.n(3, workSpec.workerClassName);
            supportSQLiteStatement.n(4, workSpec.inputMergerClassName);
            supportSQLiteStatement.H0(5, Data.toByteArrayInternalV1(workSpec.input));
            supportSQLiteStatement.H0(6, Data.toByteArrayInternalV1(workSpec.output));
            supportSQLiteStatement.p(workSpec.initialDelay, 7);
            supportSQLiteStatement.p(workSpec.intervalDuration, 8);
            supportSQLiteStatement.p(workSpec.flexDuration, 9);
            supportSQLiteStatement.p(workSpec.runAttemptCount, 10);
            supportSQLiteStatement.p(WorkTypeConverters.backoffPolicyToInt(workSpec.backoffPolicy), 11);
            supportSQLiteStatement.p(workSpec.backoffDelayDuration, 12);
            supportSQLiteStatement.p(workSpec.lastEnqueueTime, 13);
            supportSQLiteStatement.p(workSpec.minimumRetentionDuration, 14);
            supportSQLiteStatement.p(workSpec.scheduleRequestedAt, 15);
            supportSQLiteStatement.p(workSpec.expedited ? 1L : 0L, 16);
            supportSQLiteStatement.p(WorkTypeConverters.outOfQuotaPolicyToInt(workSpec.outOfQuotaPolicy), 17);
            supportSQLiteStatement.p(workSpec.getPeriodCount(), 18);
            supportSQLiteStatement.p(workSpec.getGeneration(), 19);
            supportSQLiteStatement.p(workSpec.getNextScheduleTimeOverride(), 20);
            supportSQLiteStatement.p(workSpec.getNextScheduleTimeOverrideGeneration(), 21);
            supportSQLiteStatement.p(workSpec.getStopReason(), 22);
            if (workSpec.getTraceTag() == null) {
                supportSQLiteStatement.u(23);
            } else {
                supportSQLiteStatement.n(23, workSpec.getTraceTag());
            }
            Constraints constraints = workSpec.constraints;
            supportSQLiteStatement.p(WorkTypeConverters.networkTypeToInt(constraints.a), 24);
            supportSQLiteStatement.H0(25, WorkTypeConverters.fromNetworkRequest$work_runtime_release(constraints.b));
            supportSQLiteStatement.p(constraints.c ? 1L : 0L, 26);
            supportSQLiteStatement.p(constraints.d ? 1L : 0L, 27);
            supportSQLiteStatement.p(constraints.e ? 1L : 0L, 28);
            supportSQLiteStatement.p(constraints.f ? 1L : 0L, 29);
            supportSQLiteStatement.p(constraints.g, 30);
            supportSQLiteStatement.p(constraints.h, 31);
            supportSQLiteStatement.H0(32, WorkTypeConverters.setOfTriggersToByteArray(constraints.i));
            supportSQLiteStatement.n(33, workSpec.id);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass4 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass5 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass6 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass7 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass8 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$9, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass9 extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String b() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    public WorkSpecDao_Impl(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
        this.b = new AnonymousClass1(workDatabase_Impl);
        this.c = new AnonymousClass2(workDatabase_Impl);
        this.d = new AnonymousClass3(workDatabase_Impl);
        this.e = new AnonymousClass4(workDatabase_Impl);
        this.f = new AnonymousClass5(workDatabase_Impl);
        this.g = new AnonymousClass6(workDatabase_Impl);
        this.h = new AnonymousClass7(workDatabase_Impl);
        this.i = new AnonymousClass8(workDatabase_Impl);
        this.j = new AnonymousClass9(workDatabase_Impl);
        this.k = new AnonymousClass10(workDatabase_Impl);
        this.l = new AnonymousClass11(workDatabase_Impl);
        this.m = new AnonymousClass12(workDatabase_Impl);
        this.n = new AnonymousClass13(workDatabase_Impl);
        this.o = new AnonymousClass14(workDatabase_Impl);
        this.p = new AnonymousClass15(workDatabase_Impl);
        this.q = new AnonymousClass16(workDatabase_Impl);
        this.r = new AnonymousClass17(workDatabase_Impl);
    }

    public final void a(HashMap map) {
        Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            RelationUtil.a(map, new wd(this, 1));
            return;
        }
        StringBuilder sbO = e3.o("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.a(size, sbO);
        sbO.append(")");
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(size, sbO.toString());
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            roomSQLiteQueryA.n(i, (String) it.next());
            i++;
        }
        Cursor cursorE = DBUtil.e(this.a, roomSQLiteQueryA, false);
        try {
            int iA = CursorUtil.a(cursorE, "work_spec_id");
            if (iA == -1) {
                cursorE.close();
                return;
            }
            while (cursorE.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorE.getString(iA));
                if (arrayList != null) {
                    arrayList.add(Data.fromByteArray(cursorE.getBlob(0)));
                }
            }
            cursorE.close();
        } catch (Throwable th) {
            cursorE.close();
            throw th;
        }
    }

    public final void b(HashMap map) {
        Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            RelationUtil.a(map, new wd(this, 0));
            return;
        }
        StringBuilder sbO = e3.o("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.a(size, sbO);
        sbO.append(")");
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(size, sbO.toString());
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            roomSQLiteQueryA.n(i, (String) it.next());
            i++;
        }
        Cursor cursorE = DBUtil.e(this.a, roomSQLiteQueryA, false);
        try {
            int iA = CursorUtil.a(cursorE, "work_spec_id");
            if (iA == -1) {
                cursorE.close();
                return;
            }
            while (cursorE.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorE.getString(iA));
                if (arrayList != null) {
                    arrayList.add(cursorE.getString(0));
                }
            }
            cursorE.close();
        } catch (Throwable th) {
            cursorE.close();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int countNonFinishedContentUriTriggerWorkers() throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            return cursorE.moveToFirst() ? cursorE.getInt(0) : 0;
        } finally {
            cursorE.close();
            roomSQLiteQueryA.d();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void delete(String str) {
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getAllEligibleWorkSpecsForScheduling(int i) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        roomSQLiteQueryA.p(i, 1);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            int iB = CursorUtil.b(cursorE, "id");
            int iB2 = CursorUtil.b(cursorE, "state");
            int iB3 = CursorUtil.b(cursorE, "worker_class_name");
            int iB4 = CursorUtil.b(cursorE, "input_merger_class_name");
            int iB5 = CursorUtil.b(cursorE, "input");
            int iB6 = CursorUtil.b(cursorE, "output");
            int iB7 = CursorUtil.b(cursorE, "initial_delay");
            int iB8 = CursorUtil.b(cursorE, "interval_duration");
            int iB9 = CursorUtil.b(cursorE, "flex_duration");
            int iB10 = CursorUtil.b(cursorE, "run_attempt_count");
            int iB11 = CursorUtil.b(cursorE, "backoff_policy");
            int iB12 = CursorUtil.b(cursorE, "backoff_delay_duration");
            int iB13 = CursorUtil.b(cursorE, "last_enqueue_time");
            int iB14 = CursorUtil.b(cursorE, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryA;
            try {
                int iB15 = CursorUtil.b(cursorE, "schedule_requested_at");
                int iB16 = CursorUtil.b(cursorE, "run_in_foreground");
                int iB17 = CursorUtil.b(cursorE, "out_of_quota_policy");
                int iB18 = CursorUtil.b(cursorE, "period_count");
                int iB19 = CursorUtil.b(cursorE, "generation");
                int iB20 = CursorUtil.b(cursorE, "next_schedule_time_override");
                int iB21 = CursorUtil.b(cursorE, "next_schedule_time_override_generation");
                int iB22 = CursorUtil.b(cursorE, "stop_reason");
                int iB23 = CursorUtil.b(cursorE, "trace_tag");
                int iB24 = CursorUtil.b(cursorE, "required_network_type");
                int iB25 = CursorUtil.b(cursorE, "required_network_request");
                int iB26 = CursorUtil.b(cursorE, "requires_charging");
                int iB27 = CursorUtil.b(cursorE, "requires_device_idle");
                int iB28 = CursorUtil.b(cursorE, "requires_battery_not_low");
                int iB29 = CursorUtil.b(cursorE, "requires_storage_not_low");
                int iB30 = CursorUtil.b(cursorE, "trigger_content_update_delay");
                int iB31 = CursorUtil.b(cursorE, "trigger_max_content_delay");
                int iB32 = CursorUtil.b(cursorE, "content_uri_triggers");
                int i2 = iB14;
                ArrayList arrayList = new ArrayList(cursorE.getCount());
                while (cursorE.moveToNext()) {
                    String string = cursorE.getString(iB);
                    WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(iB2));
                    String string2 = cursorE.getString(iB3);
                    String string3 = cursorE.getString(iB4);
                    Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(iB5));
                    Data dataFromByteArray2 = Data.fromByteArray(cursorE.getBlob(iB6));
                    long j = cursorE.getLong(iB7);
                    long j2 = cursorE.getLong(iB8);
                    long j3 = cursorE.getLong(iB9);
                    int i3 = cursorE.getInt(iB10);
                    BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(iB11));
                    long j4 = cursorE.getLong(iB12);
                    long j5 = cursorE.getLong(iB13);
                    int i4 = i2;
                    long j6 = cursorE.getLong(i4);
                    int i5 = iB13;
                    int i6 = iB15;
                    long j7 = cursorE.getLong(i6);
                    iB15 = i6;
                    int i7 = iB16;
                    boolean z = cursorE.getInt(i7) != 0;
                    iB16 = i7;
                    int i8 = iB17;
                    OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorE.getInt(i8));
                    iB17 = i8;
                    int i9 = iB18;
                    int i10 = cursorE.getInt(i9);
                    iB18 = i9;
                    int i11 = iB19;
                    int i12 = cursorE.getInt(i11);
                    iB19 = i11;
                    int i13 = iB20;
                    long j8 = cursorE.getLong(i13);
                    iB20 = i13;
                    int i14 = iB21;
                    int i15 = cursorE.getInt(i14);
                    iB21 = i14;
                    int i16 = iB22;
                    int i17 = cursorE.getInt(i16);
                    iB22 = i16;
                    int i18 = iB23;
                    String string4 = cursorE.isNull(i18) ? null : cursorE.getString(i18);
                    iB23 = i18;
                    int i19 = iB24;
                    NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorE.getInt(i19));
                    iB24 = i19;
                    int i20 = iB25;
                    NetworkRequestCompat networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(i20));
                    iB25 = i20;
                    int i21 = iB26;
                    boolean z2 = cursorE.getInt(i21) != 0;
                    iB26 = i21;
                    int i22 = iB27;
                    boolean z3 = cursorE.getInt(i22) != 0;
                    iB27 = i22;
                    int i23 = iB28;
                    boolean z4 = cursorE.getInt(i23) != 0;
                    iB28 = i23;
                    int i24 = iB29;
                    boolean z5 = cursorE.getInt(i24) != 0;
                    iB29 = i24;
                    int i25 = iB30;
                    long j9 = cursorE.getLong(i25);
                    iB30 = i25;
                    int i26 = iB31;
                    long j10 = cursorE.getLong(i26);
                    iB31 = i26;
                    int i27 = iB32;
                    iB32 = i27;
                    arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j, j2, j3, new Constraints(networkRequest$work_runtime_release, networkTypeIntToNetworkType, z2, z3, z4, z5, j9, j10, WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(i27))), i3, backoffPolicyIntToBackoffPolicy, j4, j5, j6, j7, z, outOfQuotaPolicyIntToOutOfQuotaPolicy, i10, i12, j8, i15, i17, string4));
                    iB13 = i5;
                    i2 = i4;
                }
                cursorE.close();
                roomSQLiteQuery.d();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorE.close();
                roomSQLiteQuery.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryA;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getAllUnfinishedWork() throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(0, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)");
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getAllWorkSpecIds() throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(0, "SELECT id FROM workspec");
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final LiveData getAllWorkSpecIdsLiveData() {
        final RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(0, "SELECT id FROM workspec");
        return this.a.k().b(new String[]{"workspec"}, true, new Callable<List<String>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.18
            @Override // java.util.concurrent.Callable
            public final List<String> call() {
                WorkDatabase_Impl workDatabase_Impl = WorkSpecDao_Impl.this.a;
                workDatabase_Impl.c();
                try {
                    Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
                    try {
                        ArrayList arrayList = new ArrayList(cursorE.getCount());
                        while (cursorE.moveToNext()) {
                            arrayList.add(cursorE.getString(0));
                        }
                        workDatabase_Impl.w();
                        cursorE.close();
                        workDatabase_Impl.h();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorE.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl.h();
                    throw th2;
                }
            }

            public final void finalize() {
                roomSQLiteQueryA.d();
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getEligibleWorkForScheduling(int i) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        roomSQLiteQueryA.p(i, 1);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            int iB = CursorUtil.b(cursorE, "id");
            int iB2 = CursorUtil.b(cursorE, "state");
            int iB3 = CursorUtil.b(cursorE, "worker_class_name");
            int iB4 = CursorUtil.b(cursorE, "input_merger_class_name");
            int iB5 = CursorUtil.b(cursorE, "input");
            int iB6 = CursorUtil.b(cursorE, "output");
            int iB7 = CursorUtil.b(cursorE, "initial_delay");
            int iB8 = CursorUtil.b(cursorE, "interval_duration");
            int iB9 = CursorUtil.b(cursorE, "flex_duration");
            int iB10 = CursorUtil.b(cursorE, "run_attempt_count");
            int iB11 = CursorUtil.b(cursorE, "backoff_policy");
            int iB12 = CursorUtil.b(cursorE, "backoff_delay_duration");
            int iB13 = CursorUtil.b(cursorE, "last_enqueue_time");
            int iB14 = CursorUtil.b(cursorE, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryA;
            try {
                int iB15 = CursorUtil.b(cursorE, "schedule_requested_at");
                int iB16 = CursorUtil.b(cursorE, "run_in_foreground");
                int iB17 = CursorUtil.b(cursorE, "out_of_quota_policy");
                int iB18 = CursorUtil.b(cursorE, "period_count");
                int iB19 = CursorUtil.b(cursorE, "generation");
                int iB20 = CursorUtil.b(cursorE, "next_schedule_time_override");
                int iB21 = CursorUtil.b(cursorE, "next_schedule_time_override_generation");
                int iB22 = CursorUtil.b(cursorE, "stop_reason");
                int iB23 = CursorUtil.b(cursorE, "trace_tag");
                int iB24 = CursorUtil.b(cursorE, "required_network_type");
                int iB25 = CursorUtil.b(cursorE, "required_network_request");
                int iB26 = CursorUtil.b(cursorE, "requires_charging");
                int iB27 = CursorUtil.b(cursorE, "requires_device_idle");
                int iB28 = CursorUtil.b(cursorE, "requires_battery_not_low");
                int iB29 = CursorUtil.b(cursorE, "requires_storage_not_low");
                int iB30 = CursorUtil.b(cursorE, "trigger_content_update_delay");
                int iB31 = CursorUtil.b(cursorE, "trigger_max_content_delay");
                int iB32 = CursorUtil.b(cursorE, "content_uri_triggers");
                int i2 = iB14;
                ArrayList arrayList = new ArrayList(cursorE.getCount());
                while (cursorE.moveToNext()) {
                    String string = cursorE.getString(iB);
                    WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(iB2));
                    String string2 = cursorE.getString(iB3);
                    String string3 = cursorE.getString(iB4);
                    Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(iB5));
                    Data dataFromByteArray2 = Data.fromByteArray(cursorE.getBlob(iB6));
                    long j = cursorE.getLong(iB7);
                    long j2 = cursorE.getLong(iB8);
                    long j3 = cursorE.getLong(iB9);
                    int i3 = cursorE.getInt(iB10);
                    BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(iB11));
                    long j4 = cursorE.getLong(iB12);
                    long j5 = cursorE.getLong(iB13);
                    int i4 = i2;
                    long j6 = cursorE.getLong(i4);
                    int i5 = iB13;
                    int i6 = iB15;
                    long j7 = cursorE.getLong(i6);
                    iB15 = i6;
                    int i7 = iB16;
                    boolean z = cursorE.getInt(i7) != 0;
                    iB16 = i7;
                    int i8 = iB17;
                    OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorE.getInt(i8));
                    iB17 = i8;
                    int i9 = iB18;
                    int i10 = cursorE.getInt(i9);
                    iB18 = i9;
                    int i11 = iB19;
                    int i12 = cursorE.getInt(i11);
                    iB19 = i11;
                    int i13 = iB20;
                    long j8 = cursorE.getLong(i13);
                    iB20 = i13;
                    int i14 = iB21;
                    int i15 = cursorE.getInt(i14);
                    iB21 = i14;
                    int i16 = iB22;
                    int i17 = cursorE.getInt(i16);
                    iB22 = i16;
                    int i18 = iB23;
                    String string4 = cursorE.isNull(i18) ? null : cursorE.getString(i18);
                    iB23 = i18;
                    int i19 = iB24;
                    NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorE.getInt(i19));
                    iB24 = i19;
                    int i20 = iB25;
                    NetworkRequestCompat networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(i20));
                    iB25 = i20;
                    int i21 = iB26;
                    boolean z2 = cursorE.getInt(i21) != 0;
                    iB26 = i21;
                    int i22 = iB27;
                    boolean z3 = cursorE.getInt(i22) != 0;
                    iB27 = i22;
                    int i23 = iB28;
                    boolean z4 = cursorE.getInt(i23) != 0;
                    iB28 = i23;
                    int i24 = iB29;
                    boolean z5 = cursorE.getInt(i24) != 0;
                    iB29 = i24;
                    int i25 = iB30;
                    long j9 = cursorE.getLong(i25);
                    iB30 = i25;
                    int i26 = iB31;
                    long j10 = cursorE.getLong(i26);
                    iB31 = i26;
                    int i27 = iB32;
                    iB32 = i27;
                    arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j, j2, j3, new Constraints(networkRequest$work_runtime_release, networkTypeIntToNetworkType, z2, z3, z4, z5, j9, j10, WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(i27))), i3, backoffPolicyIntToBackoffPolicy, j4, j5, j6, j7, z, outOfQuotaPolicyIntToOutOfQuotaPolicy, i10, i12, j8, i15, i17, string4));
                    iB13 = i5;
                    i2 = i4;
                }
                cursorE.close();
                roomSQLiteQuery.d();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorE.close();
                roomSQLiteQuery.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryA;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getEligibleWorkForSchedulingWithContentUris() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            int iB = CursorUtil.b(cursorE, "id");
            int iB2 = CursorUtil.b(cursorE, "state");
            int iB3 = CursorUtil.b(cursorE, "worker_class_name");
            int iB4 = CursorUtil.b(cursorE, "input_merger_class_name");
            int iB5 = CursorUtil.b(cursorE, "input");
            int iB6 = CursorUtil.b(cursorE, "output");
            int iB7 = CursorUtil.b(cursorE, "initial_delay");
            int iB8 = CursorUtil.b(cursorE, "interval_duration");
            int iB9 = CursorUtil.b(cursorE, "flex_duration");
            int iB10 = CursorUtil.b(cursorE, "run_attempt_count");
            int iB11 = CursorUtil.b(cursorE, "backoff_policy");
            int iB12 = CursorUtil.b(cursorE, "backoff_delay_duration");
            int iB13 = CursorUtil.b(cursorE, "last_enqueue_time");
            int iB14 = CursorUtil.b(cursorE, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryA;
            try {
                int iB15 = CursorUtil.b(cursorE, "schedule_requested_at");
                int iB16 = CursorUtil.b(cursorE, "run_in_foreground");
                int iB17 = CursorUtil.b(cursorE, "out_of_quota_policy");
                int iB18 = CursorUtil.b(cursorE, "period_count");
                int iB19 = CursorUtil.b(cursorE, "generation");
                int iB20 = CursorUtil.b(cursorE, "next_schedule_time_override");
                int iB21 = CursorUtil.b(cursorE, "next_schedule_time_override_generation");
                int iB22 = CursorUtil.b(cursorE, "stop_reason");
                int iB23 = CursorUtil.b(cursorE, "trace_tag");
                int iB24 = CursorUtil.b(cursorE, "required_network_type");
                int iB25 = CursorUtil.b(cursorE, "required_network_request");
                int iB26 = CursorUtil.b(cursorE, "requires_charging");
                int iB27 = CursorUtil.b(cursorE, "requires_device_idle");
                int iB28 = CursorUtil.b(cursorE, "requires_battery_not_low");
                int iB29 = CursorUtil.b(cursorE, "requires_storage_not_low");
                int iB30 = CursorUtil.b(cursorE, "trigger_content_update_delay");
                int iB31 = CursorUtil.b(cursorE, "trigger_max_content_delay");
                int iB32 = CursorUtil.b(cursorE, "content_uri_triggers");
                int i = iB14;
                ArrayList arrayList = new ArrayList(cursorE.getCount());
                while (cursorE.moveToNext()) {
                    String string = cursorE.getString(iB);
                    WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(iB2));
                    String string2 = cursorE.getString(iB3);
                    String string3 = cursorE.getString(iB4);
                    Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(iB5));
                    Data dataFromByteArray2 = Data.fromByteArray(cursorE.getBlob(iB6));
                    long j = cursorE.getLong(iB7);
                    long j2 = cursorE.getLong(iB8);
                    long j3 = cursorE.getLong(iB9);
                    int i2 = cursorE.getInt(iB10);
                    BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(iB11));
                    long j4 = cursorE.getLong(iB12);
                    long j5 = cursorE.getLong(iB13);
                    int i3 = i;
                    long j6 = cursorE.getLong(i3);
                    i = i3;
                    int i4 = iB15;
                    long j7 = cursorE.getLong(i4);
                    iB15 = i4;
                    int i5 = iB16;
                    boolean z = cursorE.getInt(i5) != 0;
                    iB16 = i5;
                    int i6 = iB17;
                    OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorE.getInt(i6));
                    iB17 = i6;
                    int i7 = iB18;
                    int i8 = cursorE.getInt(i7);
                    iB18 = i7;
                    int i9 = iB19;
                    int i10 = cursorE.getInt(i9);
                    iB19 = i9;
                    int i11 = iB20;
                    long j8 = cursorE.getLong(i11);
                    iB20 = i11;
                    int i12 = iB21;
                    int i13 = cursorE.getInt(i12);
                    iB21 = i12;
                    int i14 = iB22;
                    int i15 = cursorE.getInt(i14);
                    iB22 = i14;
                    int i16 = iB23;
                    String string4 = cursorE.isNull(i16) ? null : cursorE.getString(i16);
                    iB23 = i16;
                    int i17 = iB24;
                    NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorE.getInt(i17));
                    iB24 = i17;
                    int i18 = iB25;
                    NetworkRequestCompat networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(i18));
                    iB25 = i18;
                    int i19 = iB26;
                    boolean z2 = cursorE.getInt(i19) != 0;
                    iB26 = i19;
                    int i20 = iB27;
                    boolean z3 = cursorE.getInt(i20) != 0;
                    iB27 = i20;
                    int i21 = iB28;
                    boolean z4 = cursorE.getInt(i21) != 0;
                    iB28 = i21;
                    int i22 = iB29;
                    boolean z5 = cursorE.getInt(i22) != 0;
                    iB29 = i22;
                    int i23 = iB30;
                    long j9 = cursorE.getLong(i23);
                    iB30 = i23;
                    int i24 = iB31;
                    long j10 = cursorE.getLong(i24);
                    iB31 = i24;
                    int i25 = iB32;
                    iB32 = i25;
                    arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j, j2, j3, new Constraints(networkRequest$work_runtime_release, networkTypeIntToNetworkType, z2, z3, z4, z5, j9, j10, WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(i25))), i2, backoffPolicyIntToBackoffPolicy, j4, j5, j6, j7, z, outOfQuotaPolicyIntToOutOfQuotaPolicy, i8, i10, j8, i13, i15, string4));
                }
                cursorE.close();
                roomSQLiteQuery.d();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorE.close();
                roomSQLiteQuery.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryA;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getInputsFromPrerequisites(String str) throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
        roomSQLiteQueryA.n(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorE.getCount());
            while (cursorE.moveToNext()) {
                arrayList.add(Data.fromByteArray(cursorE.getBlob(0)));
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getRecentlyCompletedWork(long j) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        roomSQLiteQueryA.p(j, 1);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            int iB = CursorUtil.b(cursorE, "id");
            int iB2 = CursorUtil.b(cursorE, "state");
            int iB3 = CursorUtil.b(cursorE, "worker_class_name");
            int iB4 = CursorUtil.b(cursorE, "input_merger_class_name");
            int iB5 = CursorUtil.b(cursorE, "input");
            int iB6 = CursorUtil.b(cursorE, "output");
            int iB7 = CursorUtil.b(cursorE, "initial_delay");
            int iB8 = CursorUtil.b(cursorE, "interval_duration");
            int iB9 = CursorUtil.b(cursorE, "flex_duration");
            int iB10 = CursorUtil.b(cursorE, "run_attempt_count");
            int iB11 = CursorUtil.b(cursorE, "backoff_policy");
            int iB12 = CursorUtil.b(cursorE, "backoff_delay_duration");
            int iB13 = CursorUtil.b(cursorE, "last_enqueue_time");
            int iB14 = CursorUtil.b(cursorE, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryA;
            try {
                int iB15 = CursorUtil.b(cursorE, "schedule_requested_at");
                int iB16 = CursorUtil.b(cursorE, "run_in_foreground");
                int iB17 = CursorUtil.b(cursorE, "out_of_quota_policy");
                int iB18 = CursorUtil.b(cursorE, "period_count");
                int iB19 = CursorUtil.b(cursorE, "generation");
                int iB20 = CursorUtil.b(cursorE, "next_schedule_time_override");
                int iB21 = CursorUtil.b(cursorE, "next_schedule_time_override_generation");
                int iB22 = CursorUtil.b(cursorE, "stop_reason");
                int iB23 = CursorUtil.b(cursorE, "trace_tag");
                int iB24 = CursorUtil.b(cursorE, "required_network_type");
                int iB25 = CursorUtil.b(cursorE, "required_network_request");
                int iB26 = CursorUtil.b(cursorE, "requires_charging");
                int iB27 = CursorUtil.b(cursorE, "requires_device_idle");
                int iB28 = CursorUtil.b(cursorE, "requires_battery_not_low");
                int iB29 = CursorUtil.b(cursorE, "requires_storage_not_low");
                int iB30 = CursorUtil.b(cursorE, "trigger_content_update_delay");
                int iB31 = CursorUtil.b(cursorE, "trigger_max_content_delay");
                int iB32 = CursorUtil.b(cursorE, "content_uri_triggers");
                int i = iB14;
                ArrayList arrayList = new ArrayList(cursorE.getCount());
                while (cursorE.moveToNext()) {
                    String string = cursorE.getString(iB);
                    WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(iB2));
                    String string2 = cursorE.getString(iB3);
                    String string3 = cursorE.getString(iB4);
                    Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(iB5));
                    Data dataFromByteArray2 = Data.fromByteArray(cursorE.getBlob(iB6));
                    long j2 = cursorE.getLong(iB7);
                    long j3 = cursorE.getLong(iB8);
                    long j4 = cursorE.getLong(iB9);
                    int i2 = cursorE.getInt(iB10);
                    BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(iB11));
                    long j5 = cursorE.getLong(iB12);
                    long j6 = cursorE.getLong(iB13);
                    int i3 = i;
                    long j7 = cursorE.getLong(i3);
                    int i4 = iB13;
                    int i5 = iB15;
                    long j8 = cursorE.getLong(i5);
                    iB15 = i5;
                    int i6 = iB16;
                    boolean z = cursorE.getInt(i6) != 0;
                    iB16 = i6;
                    int i7 = iB17;
                    OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorE.getInt(i7));
                    iB17 = i7;
                    int i8 = iB18;
                    int i9 = cursorE.getInt(i8);
                    iB18 = i8;
                    int i10 = iB19;
                    int i11 = cursorE.getInt(i10);
                    iB19 = i10;
                    int i12 = iB20;
                    long j9 = cursorE.getLong(i12);
                    iB20 = i12;
                    int i13 = iB21;
                    int i14 = cursorE.getInt(i13);
                    iB21 = i13;
                    int i15 = iB22;
                    int i16 = cursorE.getInt(i15);
                    iB22 = i15;
                    int i17 = iB23;
                    String string4 = cursorE.isNull(i17) ? null : cursorE.getString(i17);
                    iB23 = i17;
                    int i18 = iB24;
                    NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorE.getInt(i18));
                    iB24 = i18;
                    int i19 = iB25;
                    NetworkRequestCompat networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(i19));
                    iB25 = i19;
                    int i20 = iB26;
                    boolean z2 = cursorE.getInt(i20) != 0;
                    iB26 = i20;
                    int i21 = iB27;
                    boolean z3 = cursorE.getInt(i21) != 0;
                    iB27 = i21;
                    int i22 = iB28;
                    boolean z4 = cursorE.getInt(i22) != 0;
                    iB28 = i22;
                    int i23 = iB29;
                    boolean z5 = cursorE.getInt(i23) != 0;
                    iB29 = i23;
                    int i24 = iB30;
                    long j10 = cursorE.getLong(i24);
                    iB30 = i24;
                    int i25 = iB31;
                    long j11 = cursorE.getLong(i25);
                    iB31 = i25;
                    int i26 = iB32;
                    iB32 = i26;
                    arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j2, j3, j4, new Constraints(networkRequest$work_runtime_release, networkTypeIntToNetworkType, z2, z3, z4, z5, j10, j11, WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(i26))), i2, backoffPolicyIntToBackoffPolicy, j5, j6, j7, j8, z, outOfQuotaPolicyIntToOutOfQuotaPolicy, i9, i11, j9, i14, i16, string4));
                    iB13 = i4;
                    i = i3;
                }
                cursorE.close();
                roomSQLiteQuery.d();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorE.close();
                roomSQLiteQuery.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryA;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getRunningWork() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            int iB = CursorUtil.b(cursorE, "id");
            int iB2 = CursorUtil.b(cursorE, "state");
            int iB3 = CursorUtil.b(cursorE, "worker_class_name");
            int iB4 = CursorUtil.b(cursorE, "input_merger_class_name");
            int iB5 = CursorUtil.b(cursorE, "input");
            int iB6 = CursorUtil.b(cursorE, "output");
            int iB7 = CursorUtil.b(cursorE, "initial_delay");
            int iB8 = CursorUtil.b(cursorE, "interval_duration");
            int iB9 = CursorUtil.b(cursorE, "flex_duration");
            int iB10 = CursorUtil.b(cursorE, "run_attempt_count");
            int iB11 = CursorUtil.b(cursorE, "backoff_policy");
            int iB12 = CursorUtil.b(cursorE, "backoff_delay_duration");
            int iB13 = CursorUtil.b(cursorE, "last_enqueue_time");
            int iB14 = CursorUtil.b(cursorE, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryA;
            try {
                int iB15 = CursorUtil.b(cursorE, "schedule_requested_at");
                int iB16 = CursorUtil.b(cursorE, "run_in_foreground");
                int iB17 = CursorUtil.b(cursorE, "out_of_quota_policy");
                int iB18 = CursorUtil.b(cursorE, "period_count");
                int iB19 = CursorUtil.b(cursorE, "generation");
                int iB20 = CursorUtil.b(cursorE, "next_schedule_time_override");
                int iB21 = CursorUtil.b(cursorE, "next_schedule_time_override_generation");
                int iB22 = CursorUtil.b(cursorE, "stop_reason");
                int iB23 = CursorUtil.b(cursorE, "trace_tag");
                int iB24 = CursorUtil.b(cursorE, "required_network_type");
                int iB25 = CursorUtil.b(cursorE, "required_network_request");
                int iB26 = CursorUtil.b(cursorE, "requires_charging");
                int iB27 = CursorUtil.b(cursorE, "requires_device_idle");
                int iB28 = CursorUtil.b(cursorE, "requires_battery_not_low");
                int iB29 = CursorUtil.b(cursorE, "requires_storage_not_low");
                int iB30 = CursorUtil.b(cursorE, "trigger_content_update_delay");
                int iB31 = CursorUtil.b(cursorE, "trigger_max_content_delay");
                int iB32 = CursorUtil.b(cursorE, "content_uri_triggers");
                int i = iB14;
                ArrayList arrayList = new ArrayList(cursorE.getCount());
                while (cursorE.moveToNext()) {
                    String string = cursorE.getString(iB);
                    WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(iB2));
                    String string2 = cursorE.getString(iB3);
                    String string3 = cursorE.getString(iB4);
                    Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(iB5));
                    Data dataFromByteArray2 = Data.fromByteArray(cursorE.getBlob(iB6));
                    long j = cursorE.getLong(iB7);
                    long j2 = cursorE.getLong(iB8);
                    long j3 = cursorE.getLong(iB9);
                    int i2 = cursorE.getInt(iB10);
                    BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(iB11));
                    long j4 = cursorE.getLong(iB12);
                    long j5 = cursorE.getLong(iB13);
                    int i3 = i;
                    long j6 = cursorE.getLong(i3);
                    i = i3;
                    int i4 = iB15;
                    long j7 = cursorE.getLong(i4);
                    iB15 = i4;
                    int i5 = iB16;
                    boolean z = cursorE.getInt(i5) != 0;
                    iB16 = i5;
                    int i6 = iB17;
                    OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorE.getInt(i6));
                    iB17 = i6;
                    int i7 = iB18;
                    int i8 = cursorE.getInt(i7);
                    iB18 = i7;
                    int i9 = iB19;
                    int i10 = cursorE.getInt(i9);
                    iB19 = i9;
                    int i11 = iB20;
                    long j8 = cursorE.getLong(i11);
                    iB20 = i11;
                    int i12 = iB21;
                    int i13 = cursorE.getInt(i12);
                    iB21 = i12;
                    int i14 = iB22;
                    int i15 = cursorE.getInt(i14);
                    iB22 = i14;
                    int i16 = iB23;
                    String string4 = cursorE.isNull(i16) ? null : cursorE.getString(i16);
                    iB23 = i16;
                    int i17 = iB24;
                    NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorE.getInt(i17));
                    iB24 = i17;
                    int i18 = iB25;
                    NetworkRequestCompat networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(i18));
                    iB25 = i18;
                    int i19 = iB26;
                    boolean z2 = cursorE.getInt(i19) != 0;
                    iB26 = i19;
                    int i20 = iB27;
                    boolean z3 = cursorE.getInt(i20) != 0;
                    iB27 = i20;
                    int i21 = iB28;
                    boolean z4 = cursorE.getInt(i21) != 0;
                    iB28 = i21;
                    int i22 = iB29;
                    boolean z5 = cursorE.getInt(i22) != 0;
                    iB29 = i22;
                    int i23 = iB30;
                    long j9 = cursorE.getLong(i23);
                    iB30 = i23;
                    int i24 = iB31;
                    long j10 = cursorE.getLong(i24);
                    iB31 = i24;
                    int i25 = iB32;
                    iB32 = i25;
                    arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j, j2, j3, new Constraints(networkRequest$work_runtime_release, networkTypeIntToNetworkType, z2, z3, z4, z5, j9, j10, WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(i25))), i2, backoffPolicyIntToBackoffPolicy, j4, j5, j6, j7, z, outOfQuotaPolicyIntToOutOfQuotaPolicy, i8, i10, j8, i13, i15, string4));
                }
                cursorE.close();
                roomSQLiteQuery.d();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorE.close();
                roomSQLiteQuery.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryA;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final LiveData getScheduleRequestedAtLiveData(String str) {
        final RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT schedule_requested_at FROM workspec WHERE id=?");
        roomSQLiteQueryA.n(1, str);
        return this.a.k().b(new String[]{"workspec"}, false, new Callable<Long>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.26
            @Override // java.util.concurrent.Callable
            public final Long call() throws IOException {
                Cursor cursorE = DBUtil.e(WorkSpecDao_Impl.this.a, roomSQLiteQueryA, false);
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getScheduledWork() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            int iB = CursorUtil.b(cursorE, "id");
            int iB2 = CursorUtil.b(cursorE, "state");
            int iB3 = CursorUtil.b(cursorE, "worker_class_name");
            int iB4 = CursorUtil.b(cursorE, "input_merger_class_name");
            int iB5 = CursorUtil.b(cursorE, "input");
            int iB6 = CursorUtil.b(cursorE, "output");
            int iB7 = CursorUtil.b(cursorE, "initial_delay");
            int iB8 = CursorUtil.b(cursorE, "interval_duration");
            int iB9 = CursorUtil.b(cursorE, "flex_duration");
            int iB10 = CursorUtil.b(cursorE, "run_attempt_count");
            int iB11 = CursorUtil.b(cursorE, "backoff_policy");
            int iB12 = CursorUtil.b(cursorE, "backoff_delay_duration");
            int iB13 = CursorUtil.b(cursorE, "last_enqueue_time");
            int iB14 = CursorUtil.b(cursorE, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryA;
            try {
                int iB15 = CursorUtil.b(cursorE, "schedule_requested_at");
                int iB16 = CursorUtil.b(cursorE, "run_in_foreground");
                int iB17 = CursorUtil.b(cursorE, "out_of_quota_policy");
                int iB18 = CursorUtil.b(cursorE, "period_count");
                int iB19 = CursorUtil.b(cursorE, "generation");
                int iB20 = CursorUtil.b(cursorE, "next_schedule_time_override");
                int iB21 = CursorUtil.b(cursorE, "next_schedule_time_override_generation");
                int iB22 = CursorUtil.b(cursorE, "stop_reason");
                int iB23 = CursorUtil.b(cursorE, "trace_tag");
                int iB24 = CursorUtil.b(cursorE, "required_network_type");
                int iB25 = CursorUtil.b(cursorE, "required_network_request");
                int iB26 = CursorUtil.b(cursorE, "requires_charging");
                int iB27 = CursorUtil.b(cursorE, "requires_device_idle");
                int iB28 = CursorUtil.b(cursorE, "requires_battery_not_low");
                int iB29 = CursorUtil.b(cursorE, "requires_storage_not_low");
                int iB30 = CursorUtil.b(cursorE, "trigger_content_update_delay");
                int iB31 = CursorUtil.b(cursorE, "trigger_max_content_delay");
                int iB32 = CursorUtil.b(cursorE, "content_uri_triggers");
                int i = iB14;
                ArrayList arrayList = new ArrayList(cursorE.getCount());
                while (cursorE.moveToNext()) {
                    String string = cursorE.getString(iB);
                    WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(iB2));
                    String string2 = cursorE.getString(iB3);
                    String string3 = cursorE.getString(iB4);
                    Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(iB5));
                    Data dataFromByteArray2 = Data.fromByteArray(cursorE.getBlob(iB6));
                    long j = cursorE.getLong(iB7);
                    long j2 = cursorE.getLong(iB8);
                    long j3 = cursorE.getLong(iB9);
                    int i2 = cursorE.getInt(iB10);
                    BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(iB11));
                    long j4 = cursorE.getLong(iB12);
                    long j5 = cursorE.getLong(iB13);
                    int i3 = i;
                    long j6 = cursorE.getLong(i3);
                    i = i3;
                    int i4 = iB15;
                    long j7 = cursorE.getLong(i4);
                    iB15 = i4;
                    int i5 = iB16;
                    boolean z = cursorE.getInt(i5) != 0;
                    iB16 = i5;
                    int i6 = iB17;
                    OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorE.getInt(i6));
                    iB17 = i6;
                    int i7 = iB18;
                    int i8 = cursorE.getInt(i7);
                    iB18 = i7;
                    int i9 = iB19;
                    int i10 = cursorE.getInt(i9);
                    iB19 = i9;
                    int i11 = iB20;
                    long j8 = cursorE.getLong(i11);
                    iB20 = i11;
                    int i12 = iB21;
                    int i13 = cursorE.getInt(i12);
                    iB21 = i12;
                    int i14 = iB22;
                    int i15 = cursorE.getInt(i14);
                    iB22 = i14;
                    int i16 = iB23;
                    String string4 = cursorE.isNull(i16) ? null : cursorE.getString(i16);
                    iB23 = i16;
                    int i17 = iB24;
                    NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorE.getInt(i17));
                    iB24 = i17;
                    int i18 = iB25;
                    NetworkRequestCompat networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(i18));
                    iB25 = i18;
                    int i19 = iB26;
                    boolean z2 = cursorE.getInt(i19) != 0;
                    iB26 = i19;
                    int i20 = iB27;
                    boolean z3 = cursorE.getInt(i20) != 0;
                    iB27 = i20;
                    int i21 = iB28;
                    boolean z4 = cursorE.getInt(i21) != 0;
                    iB28 = i21;
                    int i22 = iB29;
                    boolean z5 = cursorE.getInt(i22) != 0;
                    iB29 = i22;
                    int i23 = iB30;
                    long j9 = cursorE.getLong(i23);
                    iB30 = i23;
                    int i24 = iB31;
                    long j10 = cursorE.getLong(i24);
                    iB31 = i24;
                    int i25 = iB32;
                    iB32 = i25;
                    arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j, j2, j3, new Constraints(networkRequest$work_runtime_release, networkTypeIntToNetworkType, z2, z3, z4, z5, j9, j10, WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(i25))), i2, backoffPolicyIntToBackoffPolicy, j4, j5, j6, j7, z, outOfQuotaPolicyIntToOutOfQuotaPolicy, i8, i10, j8, i13, i15, string4));
                }
                cursorE.close();
                roomSQLiteQuery.d();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorE.close();
                roomSQLiteQuery.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryA;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final WorkInfo.State getState(String str) throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT state FROM workspec WHERE id=?");
        roomSQLiteQueryA.n(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            WorkInfo.State stateIntToState = null;
            if (cursorE.moveToFirst()) {
                Integer numValueOf = cursorE.isNull(0) ? null : Integer.valueOf(cursorE.getInt(0));
                if (numValueOf != null) {
                    stateIntToState = WorkTypeConverters.intToState(numValueOf.intValue());
                }
            }
            return stateIntToState;
        } finally {
            cursorE.close();
            roomSQLiteQueryA.d();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getUnfinishedWorkWithName(String str) throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getUnfinishedWorkWithTag(String str) throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final WorkSpec getWorkSpec(String str) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT * FROM workspec WHERE id=?");
        roomSQLiteQueryA.n(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            int iB = CursorUtil.b(cursorE, "id");
            int iB2 = CursorUtil.b(cursorE, "state");
            int iB3 = CursorUtil.b(cursorE, "worker_class_name");
            int iB4 = CursorUtil.b(cursorE, "input_merger_class_name");
            int iB5 = CursorUtil.b(cursorE, "input");
            int iB6 = CursorUtil.b(cursorE, "output");
            int iB7 = CursorUtil.b(cursorE, "initial_delay");
            int iB8 = CursorUtil.b(cursorE, "interval_duration");
            int iB9 = CursorUtil.b(cursorE, "flex_duration");
            int iB10 = CursorUtil.b(cursorE, "run_attempt_count");
            int iB11 = CursorUtil.b(cursorE, "backoff_policy");
            int iB12 = CursorUtil.b(cursorE, "backoff_delay_duration");
            int iB13 = CursorUtil.b(cursorE, "last_enqueue_time");
            int iB14 = CursorUtil.b(cursorE, "minimum_retention_duration");
            roomSQLiteQuery = roomSQLiteQueryA;
            try {
                int iB15 = CursorUtil.b(cursorE, "schedule_requested_at");
                int iB16 = CursorUtil.b(cursorE, "run_in_foreground");
                int iB17 = CursorUtil.b(cursorE, "out_of_quota_policy");
                int iB18 = CursorUtil.b(cursorE, "period_count");
                int iB19 = CursorUtil.b(cursorE, "generation");
                int iB20 = CursorUtil.b(cursorE, "next_schedule_time_override");
                int iB21 = CursorUtil.b(cursorE, "next_schedule_time_override_generation");
                int iB22 = CursorUtil.b(cursorE, "stop_reason");
                int iB23 = CursorUtil.b(cursorE, "trace_tag");
                int iB24 = CursorUtil.b(cursorE, "required_network_type");
                int iB25 = CursorUtil.b(cursorE, "required_network_request");
                int iB26 = CursorUtil.b(cursorE, "requires_charging");
                int iB27 = CursorUtil.b(cursorE, "requires_device_idle");
                int iB28 = CursorUtil.b(cursorE, "requires_battery_not_low");
                int iB29 = CursorUtil.b(cursorE, "requires_storage_not_low");
                int iB30 = CursorUtil.b(cursorE, "trigger_content_update_delay");
                int iB31 = CursorUtil.b(cursorE, "trigger_max_content_delay");
                int iB32 = CursorUtil.b(cursorE, "content_uri_triggers");
                WorkSpec workSpec = null;
                if (cursorE.moveToFirst()) {
                    workSpec = new WorkSpec(cursorE.getString(iB), WorkTypeConverters.intToState(cursorE.getInt(iB2)), cursorE.getString(iB3), cursorE.getString(iB4), Data.fromByteArray(cursorE.getBlob(iB5)), Data.fromByteArray(cursorE.getBlob(iB6)), cursorE.getLong(iB7), cursorE.getLong(iB8), cursorE.getLong(iB9), new Constraints(WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(iB25)), WorkTypeConverters.intToNetworkType(cursorE.getInt(iB24)), cursorE.getInt(iB26) != 0, cursorE.getInt(iB27) != 0, cursorE.getInt(iB28) != 0, cursorE.getInt(iB29) != 0, cursorE.getLong(iB30), cursorE.getLong(iB31), WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(iB32))), cursorE.getInt(iB10), WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(iB11)), cursorE.getLong(iB12), cursorE.getLong(iB13), cursorE.getLong(iB14), cursorE.getLong(iB15), cursorE.getInt(iB16) != 0, WorkTypeConverters.intToOutOfQuotaPolicy(cursorE.getInt(iB17)), cursorE.getInt(iB18), cursorE.getInt(iB19), cursorE.getLong(iB20), cursorE.getInt(iB21), cursorE.getInt(iB22), cursorE.isNull(iB23) ? null : cursorE.getString(iB23));
                }
                cursorE.close();
                roomSQLiteQuery.d();
                return workSpec;
            } catch (Throwable th) {
                th = th;
                cursorE.close();
                roomSQLiteQuery.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryA;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getWorkSpecIdAndStatesForName(String str) throws IOException {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        roomSQLiteQueryA.n(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorE.getCount());
            while (cursorE.moveToNext()) {
                String string = cursorE.getString(0);
                WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(1));
                string.getClass();
                stateIntToState.getClass();
                WorkSpec.IdAndState idAndState = new WorkSpec.IdAndState();
                idAndState.a = string;
                idAndState.b = stateIntToState;
                arrayList.add(idAndState);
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final Flow getWorkStatusPojoFlowDataForIds(List list) {
        StringBuilder sbO = e3.o("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.a(size, sbO);
        sbO.append(")");
        final RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(size, sbO.toString());
        Iterator it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            roomSQLiteQueryA.n(i, (String) it.next());
            i++;
        }
        return CoroutinesRoom.a(this.a, true, new String[]{"WorkTag", "WorkProgress", "workspec"}, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.20
            @Override // java.util.concurrent.Callable
            public final List<WorkSpec.WorkInfoPojo> call() {
                WorkSpecDao_Impl workSpecDao_Impl = WorkSpecDao_Impl.this;
                WorkDatabase_Impl workDatabase_Impl = workSpecDao_Impl.a;
                workDatabase_Impl.c();
                try {
                    Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, true);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (cursorE.moveToNext()) {
                            String string = cursorE.getString(0);
                            if (!map.containsKey(string)) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorE.getString(0);
                            if (!map2.containsKey(string2)) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                        cursorE.moveToPosition(-1);
                        workSpecDao_Impl.b(map);
                        workSpecDao_Impl.a(map2);
                        ArrayList arrayList = new ArrayList(cursorE.getCount());
                        while (cursorE.moveToNext()) {
                            String string3 = cursorE.getString(0);
                            WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(1));
                            Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(2));
                            int i2 = cursorE.getInt(3);
                            int i3 = cursorE.getInt(4);
                            arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, cursorE.getLong(14), cursorE.getLong(15), cursorE.getLong(16), new Constraints(WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(6)), WorkTypeConverters.intToNetworkType(cursorE.getInt(5)), cursorE.getInt(7) != 0, cursorE.getInt(8) != 0, cursorE.getInt(9) != 0, cursorE.getInt(10) != 0, cursorE.getLong(11), cursorE.getLong(12), WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(13))), i2, WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(17)), cursorE.getLong(18), cursorE.getLong(19), cursorE.getInt(20), i3, cursorE.getLong(21), cursorE.getInt(22), (ArrayList) map.get(cursorE.getString(0)), (ArrayList) map2.get(cursorE.getString(0))));
                        }
                        workDatabase_Impl.w();
                        cursorE.close();
                        workDatabase_Impl.h();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorE.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl.h();
                    throw th2;
                }
            }

            public final void finalize() {
                roomSQLiteQueryA.d();
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final Flow getWorkStatusPojoFlowForName(String str) {
        final RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        roomSQLiteQueryA.n(1, str);
        Callable<List<WorkSpec.WorkInfoPojo>> callable = new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.24
            @Override // java.util.concurrent.Callable
            public final List<WorkSpec.WorkInfoPojo> call() {
                WorkSpecDao_Impl workSpecDao_Impl = WorkSpecDao_Impl.this;
                WorkDatabase_Impl workDatabase_Impl = workSpecDao_Impl.a;
                workDatabase_Impl.c();
                try {
                    Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, true);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (cursorE.moveToNext()) {
                            String string = cursorE.getString(0);
                            if (!map.containsKey(string)) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorE.getString(0);
                            if (!map2.containsKey(string2)) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                        cursorE.moveToPosition(-1);
                        workSpecDao_Impl.b(map);
                        workSpecDao_Impl.a(map2);
                        ArrayList arrayList = new ArrayList(cursorE.getCount());
                        while (cursorE.moveToNext()) {
                            String string3 = cursorE.getString(0);
                            WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(1));
                            Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(2));
                            int i = cursorE.getInt(3);
                            int i2 = cursorE.getInt(4);
                            arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, cursorE.getLong(14), cursorE.getLong(15), cursorE.getLong(16), new Constraints(WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(6)), WorkTypeConverters.intToNetworkType(cursorE.getInt(5)), cursorE.getInt(7) != 0, cursorE.getInt(8) != 0, cursorE.getInt(9) != 0, cursorE.getInt(10) != 0, cursorE.getLong(11), cursorE.getLong(12), WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(13))), i, WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(17)), cursorE.getLong(18), cursorE.getLong(19), cursorE.getInt(20), i2, cursorE.getLong(21), cursorE.getInt(22), (ArrayList) map.get(cursorE.getString(0)), (ArrayList) map2.get(cursorE.getString(0))));
                        }
                        workDatabase_Impl.w();
                        cursorE.close();
                        workDatabase_Impl.h();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorE.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl.h();
                    throw th2;
                }
            }

            public final void finalize() {
                roomSQLiteQueryA.d();
            }
        };
        return CoroutinesRoom.a(this.a, true, new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, callable);
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final Flow getWorkStatusPojoFlowForTag(String str) {
        final RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
        roomSQLiteQueryA.n(1, str);
        Callable<List<WorkSpec.WorkInfoPojo>> callable = new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.21
            @Override // java.util.concurrent.Callable
            public final List<WorkSpec.WorkInfoPojo> call() {
                WorkSpecDao_Impl workSpecDao_Impl = WorkSpecDao_Impl.this;
                WorkDatabase_Impl workDatabase_Impl = workSpecDao_Impl.a;
                workDatabase_Impl.c();
                try {
                    Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, true);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (cursorE.moveToNext()) {
                            String string = cursorE.getString(0);
                            if (!map.containsKey(string)) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorE.getString(0);
                            if (!map2.containsKey(string2)) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                        cursorE.moveToPosition(-1);
                        workSpecDao_Impl.b(map);
                        workSpecDao_Impl.a(map2);
                        ArrayList arrayList = new ArrayList(cursorE.getCount());
                        while (cursorE.moveToNext()) {
                            String string3 = cursorE.getString(0);
                            WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(1));
                            Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(2));
                            int i = cursorE.getInt(3);
                            int i2 = cursorE.getInt(4);
                            arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, cursorE.getLong(14), cursorE.getLong(15), cursorE.getLong(16), new Constraints(WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(6)), WorkTypeConverters.intToNetworkType(cursorE.getInt(5)), cursorE.getInt(7) != 0, cursorE.getInt(8) != 0, cursorE.getInt(9) != 0, cursorE.getInt(10) != 0, cursorE.getLong(11), cursorE.getLong(12), WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(13))), i, WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(17)), cursorE.getLong(18), cursorE.getLong(19), cursorE.getInt(20), i2, cursorE.getLong(21), cursorE.getInt(22), (ArrayList) map.get(cursorE.getString(0)), (ArrayList) map2.get(cursorE.getString(0))));
                        }
                        workDatabase_Impl.w();
                        cursorE.close();
                        workDatabase_Impl.h();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorE.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl.h();
                    throw th2;
                }
            }

            public final void finalize() {
                roomSQLiteQueryA.d();
            }
        };
        return CoroutinesRoom.a(this.a, true, new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, callable);
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final WorkSpec.WorkInfoPojo getWorkStatusPojoForId(String str) {
        WorkSpec.WorkInfoPojo workInfoPojo;
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id=?");
        roomSQLiteQueryA.n(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, true);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorE.moveToNext()) {
                    String string = cursorE.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorE.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList());
                    }
                }
                cursorE.moveToPosition(-1);
                b(map);
                a(map2);
                if (cursorE.moveToFirst()) {
                    String string3 = cursorE.getString(0);
                    WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(1));
                    Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(2));
                    int i = cursorE.getInt(3);
                    int i2 = cursorE.getInt(4);
                    workInfoPojo = new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, cursorE.getLong(14), cursorE.getLong(15), cursorE.getLong(16), new Constraints(WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(6)), WorkTypeConverters.intToNetworkType(cursorE.getInt(5)), cursorE.getInt(7) != 0, cursorE.getInt(8) != 0, cursorE.getInt(9) != 0, cursorE.getInt(10) != 0, cursorE.getLong(11), cursorE.getLong(12), WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(13))), i, WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(17)), cursorE.getLong(18), cursorE.getLong(19), cursorE.getInt(20), i2, cursorE.getLong(21), cursorE.getInt(22), (ArrayList) map.get(cursorE.getString(0)), (ArrayList) map2.get(cursorE.getString(0)));
                } else {
                    workInfoPojo = null;
                }
                workDatabase_Impl.w();
                cursorE.close();
                roomSQLiteQueryA.d();
                workDatabase_Impl.h();
                return workInfoPojo;
            } catch (Throwable th) {
                cursorE.close();
                roomSQLiteQueryA.d();
                throw th;
            }
        } catch (Throwable th2) {
            workDatabase_Impl.h();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getWorkStatusPojoForIds(List list) {
        StringBuilder sbO = e3.o("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.a(size, sbO);
        sbO.append(")");
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(size, sbO.toString());
        Iterator it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            roomSQLiteQueryA.n(i, (String) it.next());
            i++;
        }
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, true);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorE.moveToNext()) {
                    String string = cursorE.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorE.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList());
                    }
                }
                cursorE.moveToPosition(-1);
                b(map);
                a(map2);
                ArrayList arrayList = new ArrayList(cursorE.getCount());
                while (cursorE.moveToNext()) {
                    arrayList.add(new WorkSpec.WorkInfoPojo(cursorE.getString(0), WorkTypeConverters.intToState(cursorE.getInt(1)), Data.fromByteArray(cursorE.getBlob(2)), cursorE.getLong(14), cursorE.getLong(15), cursorE.getLong(16), new Constraints(WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(6)), WorkTypeConverters.intToNetworkType(cursorE.getInt(5)), cursorE.getInt(7) != 0, cursorE.getInt(8) != 0, cursorE.getInt(9) != 0, cursorE.getInt(10) != 0, cursorE.getLong(11), cursorE.getLong(12), WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(13))), cursorE.getInt(3), WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(17)), cursorE.getLong(18), cursorE.getLong(19), cursorE.getInt(20), cursorE.getInt(4), cursorE.getLong(21), cursorE.getInt(22), (ArrayList) map.get(cursorE.getString(0)), (ArrayList) map2.get(cursorE.getString(0))));
                }
                workDatabase_Impl.w();
                cursorE.close();
                roomSQLiteQueryA.d();
                workDatabase_Impl.h();
                return arrayList;
            } catch (Throwable th) {
                cursorE.close();
                roomSQLiteQueryA.d();
                throw th;
            }
        } catch (Throwable th2) {
            workDatabase_Impl.h();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getWorkStatusPojoForName(String str) {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        roomSQLiteQueryA.n(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, true);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorE.moveToNext()) {
                    String string = cursorE.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorE.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList());
                    }
                }
                cursorE.moveToPosition(-1);
                b(map);
                a(map2);
                ArrayList arrayList = new ArrayList(cursorE.getCount());
                while (cursorE.moveToNext()) {
                    String string3 = cursorE.getString(0);
                    WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(1));
                    Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(2));
                    int i = cursorE.getInt(3);
                    int i2 = cursorE.getInt(4);
                    arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, cursorE.getLong(14), cursorE.getLong(15), cursorE.getLong(16), new Constraints(WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(6)), WorkTypeConverters.intToNetworkType(cursorE.getInt(5)), cursorE.getInt(7) != 0, cursorE.getInt(8) != 0, cursorE.getInt(9) != 0, cursorE.getInt(10) != 0, cursorE.getLong(11), cursorE.getLong(12), WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(13))), i, WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(17)), cursorE.getLong(18), cursorE.getLong(19), cursorE.getInt(20), i2, cursorE.getLong(21), cursorE.getInt(22), (ArrayList) map.get(cursorE.getString(0)), (ArrayList) map2.get(cursorE.getString(0))));
                }
                workDatabase_Impl.w();
                cursorE.close();
                roomSQLiteQueryA.d();
                workDatabase_Impl.h();
                return arrayList;
            } catch (Throwable th) {
                cursorE.close();
                roomSQLiteQueryA.d();
                throw th;
            }
        } catch (Throwable th2) {
            workDatabase_Impl.h();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final List getWorkStatusPojoForTag(String str) {
        RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
        roomSQLiteQueryA.n(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, true);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (cursorE.moveToNext()) {
                    String string = cursorE.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, new ArrayList());
                    }
                    String string2 = cursorE.getString(0);
                    if (!map2.containsKey(string2)) {
                        map2.put(string2, new ArrayList());
                    }
                }
                cursorE.moveToPosition(-1);
                b(map);
                a(map2);
                ArrayList arrayList = new ArrayList(cursorE.getCount());
                while (cursorE.moveToNext()) {
                    String string3 = cursorE.getString(0);
                    WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(1));
                    Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(2));
                    int i = cursorE.getInt(3);
                    int i2 = cursorE.getInt(4);
                    arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, cursorE.getLong(14), cursorE.getLong(15), cursorE.getLong(16), new Constraints(WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(6)), WorkTypeConverters.intToNetworkType(cursorE.getInt(5)), cursorE.getInt(7) != 0, cursorE.getInt(8) != 0, cursorE.getInt(9) != 0, cursorE.getInt(10) != 0, cursorE.getLong(11), cursorE.getLong(12), WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(13))), i, WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(17)), cursorE.getLong(18), cursorE.getLong(19), cursorE.getInt(20), i2, cursorE.getLong(21), cursorE.getInt(22), (ArrayList) map.get(cursorE.getString(0)), (ArrayList) map2.get(cursorE.getString(0))));
                }
                workDatabase_Impl.w();
                cursorE.close();
                roomSQLiteQueryA.d();
                workDatabase_Impl.h();
                return arrayList;
            } catch (Throwable th) {
                cursorE.close();
                roomSQLiteQueryA.d();
                throw th;
            }
        } catch (Throwable th2) {
            workDatabase_Impl.h();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final LiveData getWorkStatusPojoLiveDataForIds(List list) {
        StringBuilder sbO = e3.o("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.a(size, sbO);
        sbO.append(")");
        final RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(size, sbO.toString());
        Iterator it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            roomSQLiteQueryA.n(i, (String) it.next());
            i++;
        }
        return this.a.k().b(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.19
            @Override // java.util.concurrent.Callable
            public final List<WorkSpec.WorkInfoPojo> call() {
                WorkSpecDao_Impl workSpecDao_Impl = WorkSpecDao_Impl.this;
                WorkDatabase_Impl workDatabase_Impl = workSpecDao_Impl.a;
                workDatabase_Impl.c();
                try {
                    Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, true);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (cursorE.moveToNext()) {
                            String string = cursorE.getString(0);
                            if (!map.containsKey(string)) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorE.getString(0);
                            if (!map2.containsKey(string2)) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                        cursorE.moveToPosition(-1);
                        workSpecDao_Impl.b(map);
                        workSpecDao_Impl.a(map2);
                        ArrayList arrayList = new ArrayList(cursorE.getCount());
                        while (cursorE.moveToNext()) {
                            String string3 = cursorE.getString(0);
                            WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(1));
                            Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(2));
                            int i2 = cursorE.getInt(3);
                            int i3 = cursorE.getInt(4);
                            arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, cursorE.getLong(14), cursorE.getLong(15), cursorE.getLong(16), new Constraints(WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(6)), WorkTypeConverters.intToNetworkType(cursorE.getInt(5)), cursorE.getInt(7) != 0, cursorE.getInt(8) != 0, cursorE.getInt(9) != 0, cursorE.getInt(10) != 0, cursorE.getLong(11), cursorE.getLong(12), WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(13))), i2, WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(17)), cursorE.getLong(18), cursorE.getLong(19), cursorE.getInt(20), i3, cursorE.getLong(21), cursorE.getInt(22), (ArrayList) map.get(cursorE.getString(0)), (ArrayList) map2.get(cursorE.getString(0))));
                        }
                        workDatabase_Impl.w();
                        cursorE.close();
                        workDatabase_Impl.h();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorE.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl.h();
                    throw th2;
                }
            }

            public final void finalize() {
                roomSQLiteQueryA.d();
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final LiveData getWorkStatusPojoLiveDataForName(String str) {
        final RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        roomSQLiteQueryA.n(1, str);
        return this.a.k().b(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.23
            @Override // java.util.concurrent.Callable
            public final List<WorkSpec.WorkInfoPojo> call() {
                WorkSpecDao_Impl workSpecDao_Impl = WorkSpecDao_Impl.this;
                WorkDatabase_Impl workDatabase_Impl = workSpecDao_Impl.a;
                workDatabase_Impl.c();
                try {
                    Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, true);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (cursorE.moveToNext()) {
                            String string = cursorE.getString(0);
                            if (!map.containsKey(string)) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorE.getString(0);
                            if (!map2.containsKey(string2)) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                        cursorE.moveToPosition(-1);
                        workSpecDao_Impl.b(map);
                        workSpecDao_Impl.a(map2);
                        ArrayList arrayList = new ArrayList(cursorE.getCount());
                        while (cursorE.moveToNext()) {
                            String string3 = cursorE.getString(0);
                            WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(1));
                            Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(2));
                            int i = cursorE.getInt(3);
                            int i2 = cursorE.getInt(4);
                            arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, cursorE.getLong(14), cursorE.getLong(15), cursorE.getLong(16), new Constraints(WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(6)), WorkTypeConverters.intToNetworkType(cursorE.getInt(5)), cursorE.getInt(7) != 0, cursorE.getInt(8) != 0, cursorE.getInt(9) != 0, cursorE.getInt(10) != 0, cursorE.getLong(11), cursorE.getLong(12), WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(13))), i, WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(17)), cursorE.getLong(18), cursorE.getLong(19), cursorE.getInt(20), i2, cursorE.getLong(21), cursorE.getInt(22), (ArrayList) map.get(cursorE.getString(0)), (ArrayList) map2.get(cursorE.getString(0))));
                        }
                        workDatabase_Impl.w();
                        cursorE.close();
                        workDatabase_Impl.h();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorE.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl.h();
                    throw th2;
                }
            }

            public final void finalize() {
                roomSQLiteQueryA.d();
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final LiveData getWorkStatusPojoLiveDataForTag(String str) {
        final RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
        roomSQLiteQueryA.n(1, str);
        return this.a.k().b(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.22
            @Override // java.util.concurrent.Callable
            public final List<WorkSpec.WorkInfoPojo> call() {
                WorkSpecDao_Impl workSpecDao_Impl = WorkSpecDao_Impl.this;
                WorkDatabase_Impl workDatabase_Impl = workSpecDao_Impl.a;
                workDatabase_Impl.c();
                try {
                    Cursor cursorE = DBUtil.e(workDatabase_Impl, roomSQLiteQueryA, true);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (cursorE.moveToNext()) {
                            String string = cursorE.getString(0);
                            if (!map.containsKey(string)) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorE.getString(0);
                            if (!map2.containsKey(string2)) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                        cursorE.moveToPosition(-1);
                        workSpecDao_Impl.b(map);
                        workSpecDao_Impl.a(map2);
                        ArrayList arrayList = new ArrayList(cursorE.getCount());
                        while (cursorE.moveToNext()) {
                            String string3 = cursorE.getString(0);
                            WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorE.getInt(1));
                            Data dataFromByteArray = Data.fromByteArray(cursorE.getBlob(2));
                            int i = cursorE.getInt(3);
                            int i2 = cursorE.getInt(4);
                            arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, cursorE.getLong(14), cursorE.getLong(15), cursorE.getLong(16), new Constraints(WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(6)), WorkTypeConverters.intToNetworkType(cursorE.getInt(5)), cursorE.getInt(7) != 0, cursorE.getInt(8) != 0, cursorE.getInt(9) != 0, cursorE.getInt(10) != 0, cursorE.getLong(11), cursorE.getLong(12), WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(13))), i, WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(17)), cursorE.getLong(18), cursorE.getLong(19), cursorE.getInt(20), i2, cursorE.getLong(21), cursorE.getInt(22), (ArrayList) map.get(cursorE.getString(0)), (ArrayList) map2.get(cursorE.getString(0))));
                        }
                        workDatabase_Impl.w();
                        cursorE.close();
                        workDatabase_Impl.h();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorE.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl.h();
                    throw th2;
                }
            }

            public final void finalize() {
                roomSQLiteQueryA.d();
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final Flow hasUnfinishedWorkFlow() {
        final RoomSQLiteQuery roomSQLiteQueryA = RoomSQLiteQuery.a(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
        Callable<Boolean> callable = new Callable<Boolean>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.25
            @Override // java.util.concurrent.Callable
            public final Boolean call() throws IOException {
                Boolean boolValueOf;
                Cursor cursorE = DBUtil.e(WorkSpecDao_Impl.this.a, roomSQLiteQueryA, false);
                try {
                    if (cursorE.moveToFirst()) {
                        boolValueOf = Boolean.valueOf(cursorE.getInt(0) != 0);
                    } else {
                        boolValueOf = Boolean.FALSE;
                    }
                    return boolValueOf;
                } finally {
                    cursorE.close();
                }
            }

            public final void finalize() {
                roomSQLiteQueryA.d();
            }
        };
        return CoroutinesRoom.a(this.a, false, new String[]{"workspec"}, callable);
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void incrementGeneration(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.q;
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void incrementPeriodCount(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.g;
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int incrementWorkSpecRunAttemptCount(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.j;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        supportSQLiteStatementA.n(1, str);
        try {
            workDatabase_Impl.c();
            try {
                int iS = supportSQLiteStatementA.S();
                workDatabase_Impl.w();
                workDatabase_Impl.h();
                sharedSQLiteStatement.c(supportSQLiteStatementA);
                return iS;
            } catch (Throwable th) {
                workDatabase_Impl.h();
                throw th;
            }
        } catch (Throwable th2) {
            sharedSQLiteStatement.c(supportSQLiteStatementA);
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void insertWorkSpec(WorkSpec workSpec) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            this.b.e(workSpec);
            workDatabase_Impl.w();
        } finally {
            workDatabase_Impl.h();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int markWorkSpecScheduled(String str, long j) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.n;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        supportSQLiteStatementA.p(j, 1);
        supportSQLiteStatementA.n(2, str);
        try {
            workDatabase_Impl.c();
            try {
                int iS = supportSQLiteStatementA.S();
                workDatabase_Impl.w();
                workDatabase_Impl.h();
                sharedSQLiteStatement.c(supportSQLiteStatementA);
                return iS;
            } catch (Throwable th) {
                workDatabase_Impl.h();
                throw th;
            }
        } catch (Throwable th2) {
            sharedSQLiteStatement.c(supportSQLiteStatementA);
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast() {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.p;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int resetScheduledState() {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.o;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        try {
            workDatabase_Impl.c();
            try {
                int iS = supportSQLiteStatementA.S();
                workDatabase_Impl.w();
                workDatabase_Impl.h();
                sharedSQLiteStatement.c(supportSQLiteStatementA);
                return iS;
            } catch (Throwable th) {
                workDatabase_Impl.h();
                throw th;
            }
        } catch (Throwable th2) {
            sharedSQLiteStatement.c(supportSQLiteStatementA);
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void resetWorkSpecNextScheduleTimeOverride(String str, int i) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.m;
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int resetWorkSpecRunAttemptCount(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.k;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        supportSQLiteStatementA.n(1, str);
        try {
            workDatabase_Impl.c();
            try {
                int iS = supportSQLiteStatementA.S();
                workDatabase_Impl.w();
                workDatabase_Impl.h();
                sharedSQLiteStatement.c(supportSQLiteStatementA);
                return iS;
            } catch (Throwable th) {
                workDatabase_Impl.h();
                throw th;
            }
        } catch (Throwable th2) {
            sharedSQLiteStatement.c(supportSQLiteStatementA);
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int setCancelledState(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.f;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        supportSQLiteStatementA.n(1, str);
        try {
            workDatabase_Impl.c();
            try {
                int iS = supportSQLiteStatementA.S();
                workDatabase_Impl.w();
                workDatabase_Impl.h();
                sharedSQLiteStatement.c(supportSQLiteStatementA);
                return iS;
            } catch (Throwable th) {
                workDatabase_Impl.h();
                throw th;
            }
        } catch (Throwable th2) {
            sharedSQLiteStatement.c(supportSQLiteStatementA);
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void setLastEnqueueTime(String str, long j) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.i;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        supportSQLiteStatementA.p(j, 1);
        supportSQLiteStatementA.n(2, str);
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void setNextScheduleTimeOverride(String str, long j) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.l;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        supportSQLiteStatementA.p(j, 1);
        supportSQLiteStatementA.n(2, str);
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void setOutput(String str, Data data) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.h;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        supportSQLiteStatementA.H0(1, Data.toByteArrayInternalV1(data));
        supportSQLiteStatementA.n(2, str);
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final int setState(WorkInfo.State state, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.e;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        supportSQLiteStatementA.p(WorkTypeConverters.stateToInt(state), 1);
        supportSQLiteStatementA.n(2, str);
        try {
            workDatabase_Impl.c();
            try {
                int iS = supportSQLiteStatementA.S();
                workDatabase_Impl.w();
                workDatabase_Impl.h();
                sharedSQLiteStatement.c(supportSQLiteStatementA);
                return iS;
            } catch (Throwable th) {
                workDatabase_Impl.h();
                throw th;
            }
        } catch (Throwable th2) {
            sharedSQLiteStatement.c(supportSQLiteStatementA);
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void setStopReason(String str, int i) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        SharedSQLiteStatement sharedSQLiteStatement = this.r;
        SupportSQLiteStatement supportSQLiteStatementA = sharedSQLiteStatement.a();
        supportSQLiteStatementA.p(i, 1);
        supportSQLiteStatementA.n(2, str);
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

    @Override // androidx.work.impl.model.WorkSpecDao
    public final void updateWorkSpec(WorkSpec workSpec) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            EntityDeletionOrUpdateAdapter entityDeletionOrUpdateAdapter = this.c;
            SupportSQLiteStatement supportSQLiteStatementA = entityDeletionOrUpdateAdapter.a();
            try {
                entityDeletionOrUpdateAdapter.d(supportSQLiteStatementA, workSpec);
                supportSQLiteStatementA.S();
                entityDeletionOrUpdateAdapter.c(supportSQLiteStatementA);
                workDatabase_Impl.w();
                workDatabase_Impl.h();
            } catch (Throwable th) {
                entityDeletionOrUpdateAdapter.c(supportSQLiteStatementA);
                throw th;
            }
        } catch (Throwable th2) {
            workDatabase_Impl.h();
            throw th2;
        }
    }
}
