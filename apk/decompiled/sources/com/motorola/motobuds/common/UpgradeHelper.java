package com.motorola.motobuds.common;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import defpackage.j;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/UpgradeHelper;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class UpgradeHelper {
    public static final UpgradeHelper a = new UpgradeHelper();

    /* JADX WARN: Code duplicated, block: B:29:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00d2, please report this as an issue */
    public final Object a(FragmentActivity fragmentActivity, long j, UpdateType updateType, MotoBudsPreferencesManager motoBudsPreferencesManager, ContinuationImpl continuationImpl) throws Throwable {
        UpgradeHelper$upgradeIfNeeded$1 upgradeHelper$upgradeIfNeeded$1;
        long j2;
        MotoBudsPreferencesManager motoBudsPreferencesManager2;
        long jLongValue;
        String strValueOf;
        String string;
        int i;
        if (continuationImpl instanceof UpgradeHelper$upgradeIfNeeded$1) {
            upgradeHelper$upgradeIfNeeded$1 = (UpgradeHelper$upgradeIfNeeded$1) continuationImpl;
            int i2 = upgradeHelper$upgradeIfNeeded$1.o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                upgradeHelper$upgradeIfNeeded$1.o = i2 - Integer.MIN_VALUE;
            } else {
                upgradeHelper$upgradeIfNeeded$1 = new UpgradeHelper$upgradeIfNeeded$1(this, continuationImpl);
            }
        } else {
            upgradeHelper$upgradeIfNeeded$1 = new UpgradeHelper$upgradeIfNeeded$1(this, continuationImpl);
        }
        Object objF = upgradeHelper$upgradeIfNeeded$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = upgradeHelper$upgradeIfNeeded$1.o;
        boolean z = true;
        if (i3 == 0) {
            ResultKt.b(objF);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
            UpgradeHelper$upgradeIfNeeded$isInstalled$1 upgradeHelper$upgradeIfNeeded$isInstalled$1 = new UpgradeHelper$upgradeIfNeeded$isInstalled$1(updateType, fragmentActivity, null);
            upgradeHelper$upgradeIfNeeded$1.i = fragmentActivity;
            upgradeHelper$upgradeIfNeeded$1.j = updateType;
            upgradeHelper$upgradeIfNeeded$1.k = motoBudsPreferencesManager;
            upgradeHelper$upgradeIfNeeded$1.l = j;
            upgradeHelper$upgradeIfNeeded$1.o = 1;
            objF = BuildersKt.f(defaultIoScheduler, upgradeHelper$upgradeIfNeeded$isInstalled$1, upgradeHelper$upgradeIfNeeded$1);
            if (objF != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            j = upgradeHelper$upgradeIfNeeded$1.l;
            motoBudsPreferencesManager = upgradeHelper$upgradeIfNeeded$1.k;
            updateType = upgradeHelper$upgradeIfNeeded$1.j;
            fragmentActivity = upgradeHelper$upgradeIfNeeded$1.i;
            ResultKt.b(objF);
        } else {
            if (i3 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = upgradeHelper$upgradeIfNeeded$1.l;
            motoBudsPreferencesManager2 = upgradeHelper$upgradeIfNeeded$1.k;
            updateType = upgradeHelper$upgradeIfNeeded$1.j;
            ResultKt.b(objF);
        }
        jLongValue = ((Number) objF).longValue();
        Log.d("UpgradeHelper", "Type: " + updateType + " | Current: " + jLongValue + " | Online: " + j2);
        updateType.getClass();
        motoBudsPreferencesManager2.getClass();
        if (j2 <= jLongValue) {
            z = false;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            strValueOf = String.valueOf(j2);
            string = motoBudsPreferencesManager2.f().getString("ignored_version_" + updateType.name(), null);
            if (string != null || !string.equals(strValueOf)) {
                motoBudsPreferencesManager2.G(updateType, strValueOf);
                motoBudsPreferencesManager2.F(updateType, 0);
                motoBudsPreferencesManager2.v(updateType, 0L);
            }
            long j3 = motoBudsPreferencesManager2.f().getLong("dismissed_time_" + updateType.name(), 0L);
            i = motoBudsPreferencesManager2.f().getInt("dismiss_count_" + updateType.name(), 0);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j3);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(jCurrentTimeMillis);
            calendar2.set(11, 0);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            long timeInMillis = (calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 86400000;
            Log.d("UpgradeHelper", "dismissCount: " + i);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
            Log.d("UpgradeHelper", " diffDays: " + timeInMillis + " | lastDate=" + simpleDateFormat.format(new Date(calendar.getTimeInMillis())) + " | currentDate=" + simpleDateFormat.format(new Date(calendar2.getTimeInMillis())));
            if (i == 1 ? timeInMillis < 3 : !(i == 2 ? timeInMillis >= 7 : i != 3)) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
        if (!((Boolean) objF).booleanValue()) {
            Log.d("UpgradeHelper", "Type: " + updateType + " is not installed. Skipping upgrade dialog.");
            return Boolean.FALSE;
        }
        DefaultScheduler defaultScheduler2 = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler2 = DefaultIoScheduler.h;
        UpgradeHelper$upgradeIfNeeded$currentVersion$1 upgradeHelper$upgradeIfNeeded$currentVersion$1 = new UpgradeHelper$upgradeIfNeeded$currentVersion$1(updateType, fragmentActivity, null);
        upgradeHelper$upgradeIfNeeded$1.i = null;
        upgradeHelper$upgradeIfNeeded$1.j = updateType;
        upgradeHelper$upgradeIfNeeded$1.k = motoBudsPreferencesManager;
        upgradeHelper$upgradeIfNeeded$1.l = j;
        upgradeHelper$upgradeIfNeeded$1.o = 2;
        objF = BuildersKt.f(defaultIoScheduler2, upgradeHelper$upgradeIfNeeded$currentVersion$1, upgradeHelper$upgradeIfNeeded$1);
        if (objF != coroutineSingletons) {
            j2 = j;
            motoBudsPreferencesManager2 = motoBudsPreferencesManager;
            jLongValue = ((Number) objF).longValue();
            Log.d("UpgradeHelper", "Type: " + updateType + " | Current: " + jLongValue + " | Online: " + j2);
            updateType.getClass();
            motoBudsPreferencesManager2.getClass();
            if (j2 <= jLongValue) {
                z = false;
            } else {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                strValueOf = String.valueOf(j2);
                string = motoBudsPreferencesManager2.f().getString("ignored_version_" + updateType.name(), null);
                if (string != null) {
                    motoBudsPreferencesManager2.G(updateType, strValueOf);
                    motoBudsPreferencesManager2.F(updateType, 0);
                    motoBudsPreferencesManager2.v(updateType, 0L);
                } else {
                    motoBudsPreferencesManager2.G(updateType, strValueOf);
                    motoBudsPreferencesManager2.F(updateType, 0);
                    motoBudsPreferencesManager2.v(updateType, 0L);
                }
                long j4 = motoBudsPreferencesManager2.f().getLong("dismissed_time_" + updateType.name(), 0L);
                i = motoBudsPreferencesManager2.f().getInt("dismiss_count_" + updateType.name(), 0);
                Calendar calendar3 = Calendar.getInstance();
                calendar3.setTimeInMillis(j4);
                calendar3.set(11, 0);
                calendar3.set(12, 0);
                calendar3.set(13, 0);
                calendar3.set(14, 0);
                Calendar calendar4 = Calendar.getInstance();
                calendar4.setTimeInMillis(jCurrentTimeMillis2);
                calendar4.set(11, 0);
                calendar4.set(12, 0);
                calendar4.set(13, 0);
                calendar4.set(14, 0);
                long timeInMillis2 = (calendar4.getTimeInMillis() - calendar3.getTimeInMillis()) / 86400000;
                Log.d("UpgradeHelper", "dismissCount: " + i);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
                Log.d("UpgradeHelper", " diffDays: " + timeInMillis2 + " | lastDate=" + simpleDateFormat2.format(new Date(calendar3.getTimeInMillis())) + " | currentDate=" + simpleDateFormat2.format(new Date(calendar4.getTimeInMillis())));
                if (i == 1) {
                    z = false;
                }
            }
            return Boolean.valueOf(z);
        }
        return coroutineSingletons;
    }
}
