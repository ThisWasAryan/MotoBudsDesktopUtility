package androidx.work.impl.model;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.utils.NetworkRequestCompat;
import defpackage.e3;
import defpackage.ub;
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
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {
    public final WorkDatabase_Impl a;

    public RawWorkInfoDao_Impl(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
    }

    public final void a(HashMap map) {
        Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            RelationUtil.a(map, new ub(this, 1));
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
            RelationUtil.a(map, new ub(this, 0));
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

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public final List getWorkInfoPojos(SupportSQLiteQuery supportSQLiteQuery) throws IOException {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.b();
        Cursor cursorE = DBUtil.e(workDatabase_Impl, supportSQLiteQuery, true);
        try {
            int iA = CursorUtil.a(cursorE, "id");
            int iA2 = CursorUtil.a(cursorE, "state");
            int iA3 = CursorUtil.a(cursorE, "output");
            int iA4 = CursorUtil.a(cursorE, "initial_delay");
            int iA5 = CursorUtil.a(cursorE, "interval_duration");
            int iA6 = CursorUtil.a(cursorE, "flex_duration");
            int iA7 = CursorUtil.a(cursorE, "run_attempt_count");
            int iA8 = CursorUtil.a(cursorE, "backoff_policy");
            int iA9 = CursorUtil.a(cursorE, "backoff_delay_duration");
            int iA10 = CursorUtil.a(cursorE, "last_enqueue_time");
            int iA11 = CursorUtil.a(cursorE, "period_count");
            int iA12 = CursorUtil.a(cursorE, "generation");
            int iA13 = CursorUtil.a(cursorE, "next_schedule_time_override");
            int iA14 = CursorUtil.a(cursorE, "stop_reason");
            int iA15 = CursorUtil.a(cursorE, "required_network_type");
            int iA16 = CursorUtil.a(cursorE, "required_network_request");
            int iA17 = CursorUtil.a(cursorE, "requires_charging");
            int iA18 = CursorUtil.a(cursorE, "requires_device_idle");
            int iA19 = CursorUtil.a(cursorE, "requires_battery_not_low");
            int iA20 = CursorUtil.a(cursorE, "requires_storage_not_low");
            int iA21 = CursorUtil.a(cursorE, "trigger_content_update_delay");
            int iA22 = CursorUtil.a(cursorE, "trigger_max_content_delay");
            int iA23 = CursorUtil.a(cursorE, "content_uri_triggers");
            HashMap map = new HashMap();
            int i5 = iA13;
            HashMap map2 = new HashMap();
            while (cursorE.moveToNext()) {
                int i6 = iA12;
                String string = cursorE.getString(iA);
                if (!map.containsKey(string)) {
                    map.put(string, new ArrayList());
                }
                String string2 = cursorE.getString(iA);
                if (!map2.containsKey(string2)) {
                    map2.put(string2, new ArrayList());
                }
                iA12 = i6;
                iA11 = iA11;
            }
            int i7 = iA11;
            int i8 = iA12;
            int i9 = -1;
            cursorE.moveToPosition(-1);
            b(map);
            a(map2);
            ArrayList arrayList = new ArrayList(cursorE.getCount());
            while (cursorE.moveToNext()) {
                String string3 = iA == i9 ? null : cursorE.getString(iA);
                WorkInfo.State stateIntToState = iA2 == i9 ? null : WorkTypeConverters.intToState(cursorE.getInt(iA2));
                Data dataFromByteArray = iA3 == i9 ? null : Data.fromByteArray(cursorE.getBlob(iA3));
                long j = iA4 == i9 ? 0L : cursorE.getLong(iA4);
                long j2 = iA5 == i9 ? 0L : cursorE.getLong(iA5);
                long j3 = iA6 == i9 ? 0L : cursorE.getLong(iA6);
                boolean z4 = false;
                int i10 = iA7 == i9 ? 0 : cursorE.getInt(iA7);
                BackoffPolicy backoffPolicyIntToBackoffPolicy = iA8 == i9 ? null : WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(iA8));
                long j4 = iA9 == i9 ? 0L : cursorE.getLong(iA9);
                long j5 = iA10 == i9 ? 0L : cursorE.getLong(iA10);
                int i11 = i7;
                if (i11 == i9) {
                    i = i8;
                    i2 = 0;
                } else {
                    i = i8;
                    i2 = cursorE.getInt(i11);
                }
                if (i == i9) {
                    i3 = i5;
                    i4 = 0;
                } else {
                    int i12 = cursorE.getInt(i);
                    i3 = i5;
                    i4 = i12;
                }
                long j6 = i3 == i9 ? 0L : cursorE.getLong(i3);
                int i13 = i3;
                int i14 = iA14;
                int i15 = i14 == i9 ? 0 : cursorE.getInt(i14);
                iA14 = i14;
                int i16 = iA15;
                NetworkType networkTypeIntToNetworkType = i16 == i9 ? null : WorkTypeConverters.intToNetworkType(cursorE.getInt(i16));
                iA15 = i16;
                int i17 = iA16;
                NetworkRequestCompat networkRequest$work_runtime_release = i17 == i9 ? null : WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(i17));
                iA16 = i17;
                int i18 = iA17;
                if (i18 == i9) {
                    z = false;
                } else {
                    z = cursorE.getInt(i18) != 0;
                }
                iA17 = i18;
                int i19 = iA18;
                if (i19 == i9) {
                    z2 = false;
                } else {
                    z2 = cursorE.getInt(i19) != 0;
                }
                iA18 = i19;
                int i20 = iA19;
                if (i20 == i9) {
                    z3 = false;
                } else {
                    z3 = cursorE.getInt(i20) != 0;
                }
                iA19 = i20;
                int i21 = iA20;
                if (i21 != i9 && cursorE.getInt(i21) != 0) {
                    z4 = true;
                }
                iA20 = i21;
                int i22 = iA21;
                boolean z5 = z4;
                long j7 = i22 == i9 ? 0L : cursorE.getLong(i22);
                iA21 = i22;
                int i23 = iA22;
                long j8 = i23 != i9 ? cursorE.getLong(i23) : 0L;
                iA22 = i23;
                int i24 = iA23;
                long j9 = j8;
                HashMap map3 = map;
                arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j, j2, j3, new Constraints(networkRequest$work_runtime_release, networkTypeIntToNetworkType, z, z2, z3, z5, j7, j9, i24 == i9 ? null : WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(i24))), i10, backoffPolicyIntToBackoffPolicy, j4, j5, i2, i4, j6, i15, (ArrayList) map.get(cursorE.getString(iA)), (ArrayList) map2.get(cursorE.getString(iA))));
                iA23 = i24;
                iA2 = iA2;
                map = map3;
                i9 = -1;
                i8 = i;
                i5 = i13;
                i7 = i11;
            }
            return arrayList;
        } finally {
            cursorE.close();
        }
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public final Flow getWorkInfoPojosFlow(final SupportSQLiteQuery supportSQLiteQuery) {
        Callable<List<WorkSpec.WorkInfoPojo>> callable = new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.2
            @Override // java.util.concurrent.Callable
            public final List<WorkSpec.WorkInfoPojo> call() throws IOException {
                int i;
                int i2;
                int i3;
                int i4;
                long j;
                int i5;
                int i6;
                int i7;
                int i8;
                NetworkType networkType;
                int i9;
                NetworkRequestCompat networkRequestCompat;
                int i10;
                boolean z;
                int i11;
                boolean z2;
                int i12;
                boolean z3;
                int i13;
                long j2;
                RawWorkInfoDao_Impl rawWorkInfoDao_Impl = RawWorkInfoDao_Impl.this;
                Cursor cursorE = DBUtil.e(rawWorkInfoDao_Impl.a, supportSQLiteQuery, true);
                try {
                    int iA = CursorUtil.a(cursorE, "id");
                    int iA2 = CursorUtil.a(cursorE, "state");
                    int iA3 = CursorUtil.a(cursorE, "output");
                    int iA4 = CursorUtil.a(cursorE, "initial_delay");
                    int iA5 = CursorUtil.a(cursorE, "interval_duration");
                    int iA6 = CursorUtil.a(cursorE, "flex_duration");
                    int iA7 = CursorUtil.a(cursorE, "run_attempt_count");
                    int iA8 = CursorUtil.a(cursorE, "backoff_policy");
                    int iA9 = CursorUtil.a(cursorE, "backoff_delay_duration");
                    int iA10 = CursorUtil.a(cursorE, "last_enqueue_time");
                    int iA11 = CursorUtil.a(cursorE, "period_count");
                    int iA12 = CursorUtil.a(cursorE, "generation");
                    int iA13 = CursorUtil.a(cursorE, "next_schedule_time_override");
                    int iA14 = CursorUtil.a(cursorE, "stop_reason");
                    int iA15 = CursorUtil.a(cursorE, "required_network_type");
                    int iA16 = CursorUtil.a(cursorE, "required_network_request");
                    int iA17 = CursorUtil.a(cursorE, "requires_charging");
                    int iA18 = CursorUtil.a(cursorE, "requires_device_idle");
                    int iA19 = CursorUtil.a(cursorE, "requires_battery_not_low");
                    int iA20 = CursorUtil.a(cursorE, "requires_storage_not_low");
                    int iA21 = CursorUtil.a(cursorE, "trigger_content_update_delay");
                    int iA22 = CursorUtil.a(cursorE, "trigger_max_content_delay");
                    int iA23 = CursorUtil.a(cursorE, "content_uri_triggers");
                    HashMap map = new HashMap();
                    int i14 = iA13;
                    HashMap map2 = new HashMap();
                    while (cursorE.moveToNext()) {
                        int i15 = iA12;
                        String string = cursorE.getString(iA);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorE.getString(iA);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                        iA12 = i15;
                        iA11 = iA11;
                    }
                    int i16 = iA11;
                    int i17 = iA12;
                    int i18 = -1;
                    cursorE.moveToPosition(-1);
                    rawWorkInfoDao_Impl.b(map);
                    rawWorkInfoDao_Impl.a(map2);
                    ArrayList arrayList = new ArrayList(cursorE.getCount());
                    while (cursorE.moveToNext()) {
                        String string3 = iA == i18 ? null : cursorE.getString(iA);
                        WorkInfo.State stateIntToState = iA2 == i18 ? null : WorkTypeConverters.intToState(cursorE.getInt(iA2));
                        Data dataFromByteArray = iA3 == i18 ? null : Data.fromByteArray(cursorE.getBlob(iA3));
                        long j3 = iA4 == i18 ? 0L : cursorE.getLong(iA4);
                        long j4 = iA5 == i18 ? 0L : cursorE.getLong(iA5);
                        long j5 = iA6 == i18 ? 0L : cursorE.getLong(iA6);
                        boolean z4 = false;
                        int i19 = iA7 == i18 ? 0 : cursorE.getInt(iA7);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = iA8 == i18 ? null : WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(iA8));
                        long j6 = iA9 == i18 ? 0L : cursorE.getLong(iA9);
                        long j7 = iA10 == i18 ? 0L : cursorE.getLong(iA10);
                        int i20 = i16;
                        if (i20 == i18) {
                            i2 = i17;
                            i = 0;
                        } else {
                            i = cursorE.getInt(i20);
                            i2 = i17;
                        }
                        if (i2 == i18) {
                            i4 = i14;
                            i3 = 0;
                        } else {
                            i3 = cursorE.getInt(i2);
                            i4 = i14;
                        }
                        if (i4 == i18) {
                            i5 = iA14;
                            j = 0;
                        } else {
                            j = cursorE.getLong(i4);
                            i5 = iA14;
                        }
                        if (i5 == i18) {
                            i7 = iA15;
                            i6 = 0;
                        } else {
                            i6 = cursorE.getInt(i5);
                            i7 = iA15;
                        }
                        if (i7 == i18) {
                            i8 = iA16;
                            networkType = null;
                        } else {
                            NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorE.getInt(i7));
                            i8 = iA16;
                            networkType = networkTypeIntToNetworkType;
                        }
                        if (i8 == i18) {
                            i9 = iA17;
                            networkRequestCompat = null;
                        } else {
                            NetworkRequestCompat networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(i8));
                            i9 = iA17;
                            networkRequestCompat = networkRequest$work_runtime_release;
                        }
                        if (i9 == i18) {
                            i10 = iA18;
                            z = false;
                        } else {
                            boolean z5 = cursorE.getInt(i9) != 0;
                            i10 = iA18;
                            z = z5;
                        }
                        if (i10 == i18) {
                            i11 = iA19;
                            z2 = false;
                        } else {
                            boolean z6 = cursorE.getInt(i10) != 0;
                            i11 = iA19;
                            z2 = z6;
                        }
                        if (i11 == i18) {
                            i12 = iA20;
                            z3 = false;
                        } else {
                            boolean z7 = cursorE.getInt(i11) != 0;
                            i12 = iA20;
                            z3 = z7;
                        }
                        if (i12 != i18 && cursorE.getInt(i12) != 0) {
                            z4 = true;
                        }
                        int i21 = iA21;
                        int i22 = i12;
                        boolean z8 = z4;
                        if (i21 == i18) {
                            i13 = iA22;
                            j2 = 0;
                        } else {
                            i13 = iA22;
                            j2 = cursorE.getLong(i21);
                        }
                        int i23 = iA23;
                        int i24 = i13;
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j3, j4, j5, new Constraints(networkRequestCompat, networkType, z, z2, z3, z8, j2, i13 != i18 ? cursorE.getLong(i13) : 0L, i23 == i18 ? null : WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(i23))), i19, backoffPolicyIntToBackoffPolicy, j6, j7, i, i3, j, i6, (ArrayList) map.get(cursorE.getString(iA)), (ArrayList) map2.get(cursorE.getString(iA))));
                        iA23 = i23;
                        iA2 = iA2;
                        i17 = i2;
                        i14 = i4;
                        iA14 = i5;
                        iA15 = i7;
                        iA16 = i8;
                        iA17 = i9;
                        iA18 = i10;
                        iA19 = i11;
                        iA20 = i22;
                        iA21 = i21;
                        iA22 = i24;
                        i16 = i20;
                        i18 = -1;
                    }
                    return arrayList;
                } finally {
                    cursorE.close();
                }
            }
        };
        return CoroutinesRoom.a(this.a, false, new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, callable);
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public final LiveData getWorkInfoPojosLiveData(final SupportSQLiteQuery supportSQLiteQuery) {
        return this.a.k().b(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.1
            @Override // java.util.concurrent.Callable
            public final List<WorkSpec.WorkInfoPojo> call() throws IOException {
                int i;
                int i2;
                int i3;
                int i4;
                long j;
                int i5;
                int i6;
                int i7;
                int i8;
                NetworkType networkType;
                int i9;
                NetworkRequestCompat networkRequestCompat;
                int i10;
                boolean z;
                int i11;
                boolean z2;
                int i12;
                boolean z3;
                int i13;
                long j2;
                RawWorkInfoDao_Impl rawWorkInfoDao_Impl = RawWorkInfoDao_Impl.this;
                Cursor cursorE = DBUtil.e(rawWorkInfoDao_Impl.a, supportSQLiteQuery, true);
                try {
                    int iA = CursorUtil.a(cursorE, "id");
                    int iA2 = CursorUtil.a(cursorE, "state");
                    int iA3 = CursorUtil.a(cursorE, "output");
                    int iA4 = CursorUtil.a(cursorE, "initial_delay");
                    int iA5 = CursorUtil.a(cursorE, "interval_duration");
                    int iA6 = CursorUtil.a(cursorE, "flex_duration");
                    int iA7 = CursorUtil.a(cursorE, "run_attempt_count");
                    int iA8 = CursorUtil.a(cursorE, "backoff_policy");
                    int iA9 = CursorUtil.a(cursorE, "backoff_delay_duration");
                    int iA10 = CursorUtil.a(cursorE, "last_enqueue_time");
                    int iA11 = CursorUtil.a(cursorE, "period_count");
                    int iA12 = CursorUtil.a(cursorE, "generation");
                    int iA13 = CursorUtil.a(cursorE, "next_schedule_time_override");
                    int iA14 = CursorUtil.a(cursorE, "stop_reason");
                    int iA15 = CursorUtil.a(cursorE, "required_network_type");
                    int iA16 = CursorUtil.a(cursorE, "required_network_request");
                    int iA17 = CursorUtil.a(cursorE, "requires_charging");
                    int iA18 = CursorUtil.a(cursorE, "requires_device_idle");
                    int iA19 = CursorUtil.a(cursorE, "requires_battery_not_low");
                    int iA20 = CursorUtil.a(cursorE, "requires_storage_not_low");
                    int iA21 = CursorUtil.a(cursorE, "trigger_content_update_delay");
                    int iA22 = CursorUtil.a(cursorE, "trigger_max_content_delay");
                    int iA23 = CursorUtil.a(cursorE, "content_uri_triggers");
                    HashMap map = new HashMap();
                    int i14 = iA13;
                    HashMap map2 = new HashMap();
                    while (cursorE.moveToNext()) {
                        int i15 = iA12;
                        String string = cursorE.getString(iA);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorE.getString(iA);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                        iA12 = i15;
                        iA11 = iA11;
                    }
                    int i16 = iA11;
                    int i17 = iA12;
                    int i18 = -1;
                    cursorE.moveToPosition(-1);
                    rawWorkInfoDao_Impl.b(map);
                    rawWorkInfoDao_Impl.a(map2);
                    ArrayList arrayList = new ArrayList(cursorE.getCount());
                    while (cursorE.moveToNext()) {
                        String string3 = iA == i18 ? null : cursorE.getString(iA);
                        WorkInfo.State stateIntToState = iA2 == i18 ? null : WorkTypeConverters.intToState(cursorE.getInt(iA2));
                        Data dataFromByteArray = iA3 == i18 ? null : Data.fromByteArray(cursorE.getBlob(iA3));
                        long j3 = iA4 == i18 ? 0L : cursorE.getLong(iA4);
                        long j4 = iA5 == i18 ? 0L : cursorE.getLong(iA5);
                        long j5 = iA6 == i18 ? 0L : cursorE.getLong(iA6);
                        boolean z4 = false;
                        int i19 = iA7 == i18 ? 0 : cursorE.getInt(iA7);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = iA8 == i18 ? null : WorkTypeConverters.intToBackoffPolicy(cursorE.getInt(iA8));
                        long j6 = iA9 == i18 ? 0L : cursorE.getLong(iA9);
                        long j7 = iA10 == i18 ? 0L : cursorE.getLong(iA10);
                        int i20 = i16;
                        if (i20 == i18) {
                            i2 = i17;
                            i = 0;
                        } else {
                            i = cursorE.getInt(i20);
                            i2 = i17;
                        }
                        if (i2 == i18) {
                            i4 = i14;
                            i3 = 0;
                        } else {
                            i3 = cursorE.getInt(i2);
                            i4 = i14;
                        }
                        if (i4 == i18) {
                            i5 = iA14;
                            j = 0;
                        } else {
                            j = cursorE.getLong(i4);
                            i5 = iA14;
                        }
                        if (i5 == i18) {
                            i7 = iA15;
                            i6 = 0;
                        } else {
                            i6 = cursorE.getInt(i5);
                            i7 = iA15;
                        }
                        if (i7 == i18) {
                            i8 = iA16;
                            networkType = null;
                        } else {
                            NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorE.getInt(i7));
                            i8 = iA16;
                            networkType = networkTypeIntToNetworkType;
                        }
                        if (i8 == i18) {
                            i9 = iA17;
                            networkRequestCompat = null;
                        } else {
                            NetworkRequestCompat networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorE.getBlob(i8));
                            i9 = iA17;
                            networkRequestCompat = networkRequest$work_runtime_release;
                        }
                        if (i9 == i18) {
                            i10 = iA18;
                            z = false;
                        } else {
                            boolean z5 = cursorE.getInt(i9) != 0;
                            i10 = iA18;
                            z = z5;
                        }
                        if (i10 == i18) {
                            i11 = iA19;
                            z2 = false;
                        } else {
                            boolean z6 = cursorE.getInt(i10) != 0;
                            i11 = iA19;
                            z2 = z6;
                        }
                        if (i11 == i18) {
                            i12 = iA20;
                            z3 = false;
                        } else {
                            boolean z7 = cursorE.getInt(i11) != 0;
                            i12 = iA20;
                            z3 = z7;
                        }
                        if (i12 != i18 && cursorE.getInt(i12) != 0) {
                            z4 = true;
                        }
                        int i21 = iA21;
                        int i22 = i12;
                        boolean z8 = z4;
                        if (i21 == i18) {
                            i13 = iA22;
                            j2 = 0;
                        } else {
                            i13 = iA22;
                            j2 = cursorE.getLong(i21);
                        }
                        int i23 = iA23;
                        int i24 = i13;
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j3, j4, j5, new Constraints(networkRequestCompat, networkType, z, z2, z3, z8, j2, i13 != i18 ? cursorE.getLong(i13) : 0L, i23 == i18 ? null : WorkTypeConverters.byteArrayToSetOfTriggers(cursorE.getBlob(i23))), i19, backoffPolicyIntToBackoffPolicy, j6, j7, i, i3, j, i6, (ArrayList) map.get(cursorE.getString(iA)), (ArrayList) map2.get(cursorE.getString(iA))));
                        iA23 = i23;
                        iA2 = iA2;
                        i17 = i2;
                        i14 = i4;
                        iA14 = i5;
                        iA15 = i7;
                        iA16 = i8;
                        iA17 = i9;
                        iA18 = i10;
                        iA19 = i11;
                        iA20 = i22;
                        iA21 = i21;
                        iA22 = i24;
                        i16 = i20;
                        i18 = -1;
                    }
                    return arrayList;
                } finally {
                    cursorE.close();
                }
            }
        });
    }
}
