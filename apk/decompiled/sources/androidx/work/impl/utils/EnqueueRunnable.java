package androidx.work.impl.utils;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.work.Configuration;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.WorkRequest;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkContinuationImpl;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.Dependency;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkName;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import defpackage.h9;
import defpackage.qa;
import defpackage.z3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class EnqueueRunnable {
    public static final String a = Logger.g("EnqueueRunnable");

    public static void a(WorkContinuationImpl workContinuationImpl) {
        boolean z;
        WorkManagerImpl workManagerImpl = workContinuationImpl.a;
        HashSet hashSet = new HashSet();
        hashSet.addAll(workContinuationImpl.e);
        HashSet hashSetB = WorkContinuationImpl.b(workContinuationImpl);
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                hashSet.removeAll(workContinuationImpl.e);
                z = false;
                break;
            } else if (hashSetB.contains((String) it.next())) {
                z = true;
                break;
            }
        }
        if (z) {
            h9.v(workContinuationImpl, ")", "WorkContinuation has cycles (");
            return;
        }
        WorkDatabase workDatabase = workManagerImpl.c;
        Configuration configuration = workManagerImpl.b;
        workDatabase.c();
        try {
            EnqueueUtilsKt.a(workDatabase, configuration, workContinuationImpl);
            boolean zB = b(workContinuationImpl);
            workDatabase.w();
            workDatabase.h();
            if (zB) {
                Schedulers.b(configuration, workManagerImpl.c, workManagerImpl.e);
            }
        } catch (Throwable th) {
            workDatabase.h();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0182  */
    public static boolean b(WorkContinuationImpl workContinuationImpl) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        WorkDatabase workDatabase;
        boolean z5;
        boolean z6;
        boolean z7;
        HashSet hashSetB = WorkContinuationImpl.b(workContinuationImpl);
        WorkManagerImpl workManagerImpl = workContinuationImpl.a;
        List list = workContinuationImpl.d;
        String[] strArr = (String[]) hashSetB.toArray(new String[0]);
        String str = workContinuationImpl.b;
        ExistingWorkPolicy existingWorkPolicy = workContinuationImpl.c;
        workManagerImpl.b.d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase2 = workManagerImpl.c;
        boolean z8 = strArr != null && strArr.length > 0;
        WorkInfo.State state = WorkInfo.State.h;
        WorkInfo.State state2 = WorkInfo.State.k;
        WorkInfo.State state3 = WorkInfo.State.i;
        if (z8) {
            int length = strArr.length;
            int i = 0;
            z2 = false;
            z3 = false;
            z = true;
            while (true) {
                if (i < length) {
                    String str2 = strArr[i];
                    List list2 = list;
                    WorkSpec workSpec = workDatabase2.E().getWorkSpec(str2);
                    if (workSpec == null) {
                        Logger.e().c(a, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    } else {
                        WorkInfo.State state4 = workSpec.state;
                        z &= state4 == state;
                        if (state4 == state3) {
                            z3 = true;
                        } else if (state4 == state2) {
                            z2 = true;
                        }
                        i++;
                        list = list2;
                    }
                }
                z7 = true;
                z6 = false;
                workContinuationImpl.g = z7;
                return z6;
            }
        }
        z = true;
        z2 = false;
        z3 = false;
        List<WorkRequest> list3 = list;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        WorkInfo.State state5 = WorkInfo.State.f;
        if (zIsEmpty || z8) {
            z4 = zIsEmpty;
            workDatabase = workDatabase2;
            z5 = false;
        } else {
            List<WorkSpec.IdAndState> workSpecIdAndStatesForName = workDatabase2.E().getWorkSpecIdAndStatesForName(str);
            if (workSpecIdAndStatesForName.isEmpty()) {
                z4 = zIsEmpty;
                workDatabase = workDatabase2;
            } else {
                ExistingWorkPolicy existingWorkPolicy2 = ExistingWorkPolicy.h;
                z4 = zIsEmpty;
                ExistingWorkPolicy existingWorkPolicy3 = ExistingWorkPolicy.i;
                if (existingWorkPolicy == existingWorkPolicy2 || existingWorkPolicy == existingWorkPolicy3) {
                    DependencyDao dependencyDaoY = workDatabase2.y();
                    ArrayList arrayList = new ArrayList();
                    Iterator<WorkSpec.IdAndState> it = workSpecIdAndStatesForName.iterator();
                    while (it.hasNext()) {
                        WorkDatabase workDatabase3 = workDatabase2;
                        WorkSpec.IdAndState next = it.next();
                        Iterator<WorkSpec.IdAndState> it2 = it;
                        if (!dependencyDaoY.hasDependents(next.a)) {
                            WorkInfo.State state6 = next.b;
                            z &= state6 == state;
                            if (state6 == state3) {
                                z3 = true;
                            } else if (state6 == state2) {
                                z2 = true;
                            }
                            arrayList.add(next.a);
                        }
                        it = it2;
                        workDatabase2 = workDatabase3;
                    }
                    workDatabase = workDatabase2;
                    List list4 = arrayList;
                    list4 = arrayList;
                    if (existingWorkPolicy == existingWorkPolicy3 && (z2 || z3)) {
                        WorkSpecDao workSpecDaoE = workDatabase.E();
                        Iterator<WorkSpec.IdAndState> it3 = workSpecDaoE.getWorkSpecIdAndStatesForName(str).iterator();
                        while (it3.hasNext()) {
                            workSpecDaoE.delete(it3.next().a);
                        }
                        z2 = false;
                        z3 = false;
                        list4 = Collections.EMPTY_LIST;
                    }
                    strArr = (String[]) list4.toArray(strArr);
                    z8 = strArr.length > 0;
                } else {
                    if (existingWorkPolicy == ExistingWorkPolicy.g) {
                        Iterator<WorkSpec.IdAndState> it4 = workSpecIdAndStatesForName.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                WorkInfo.State state7 = it4.next().b;
                                if (state7 == state5 || state7 == WorkInfo.State.g) {
                                    z7 = true;
                                    z6 = false;
                                    workContinuationImpl.g = z7;
                                    return z6;
                                }
                            }
                        }
                    }
                    str.getClass();
                    workDatabase2.getClass();
                    workDatabase2.v(new qa(7, new z3(0, workDatabase2, str, workManagerImpl)));
                    WorkSpecDao workSpecDaoE2 = workDatabase2.E();
                    Iterator<WorkSpec.IdAndState> it5 = workSpecIdAndStatesForName.iterator();
                    while (it5.hasNext()) {
                        workSpecDaoE2.delete(it5.next().a);
                    }
                    workDatabase = workDatabase2;
                    z5 = true;
                }
            }
            z5 = false;
        }
        for (WorkRequest workRequest : list3) {
            WorkSpec workSpec2 = workRequest.b;
            UUID uuid = workRequest.a;
            if (!z8 || z) {
                workSpec2.lastEnqueueTime = jCurrentTimeMillis;
            } else if (z3) {
                workSpec2.state = state3;
            } else if (z2) {
                workSpec2.state = state2;
            } else {
                workSpec2.state = WorkInfo.State.j;
            }
            if (workSpec2.state == state5) {
                z5 = true;
            }
            boolean z9 = z5;
            workDatabase.E().insertWorkSpec(EnqueueUtilsKt.b(workManagerImpl.e, workSpec2));
            if (z8) {
                int length2 = strArr.length;
                int i2 = 0;
                while (i2 < length2) {
                    String str3 = strArr[i2];
                    WorkManagerImpl workManagerImpl2 = workManagerImpl;
                    String string = uuid.toString();
                    string.getClass();
                    workDatabase.y().insertDependency(new Dependency(string, str3));
                    i2++;
                    strArr = strArr;
                    workManagerImpl = workManagerImpl2;
                }
            }
            String[] strArr2 = strArr;
            WorkManagerImpl workManagerImpl3 = workManagerImpl;
            WorkTagDao workTagDaoF = workDatabase.F();
            String string2 = uuid.toString();
            string2.getClass();
            workTagDaoF.insertTags(string2, workRequest.c);
            if (!z4) {
                WorkNameDao workNameDaoC = workDatabase.C();
                String string3 = uuid.toString();
                string3.getClass();
                workNameDaoC.insert(new WorkName(str, string3));
            }
            z5 = z9;
            strArr = strArr2;
            workManagerImpl = workManagerImpl3;
        }
        z6 = z5;
        z7 = true;
        workContinuationImpl.g = z7;
        return z6;
    }
}
