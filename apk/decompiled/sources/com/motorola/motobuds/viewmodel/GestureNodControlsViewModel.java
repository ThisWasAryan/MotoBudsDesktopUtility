package com.motorola.motobuds.viewmodel;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import dagger.hilt.android.lifecycle.HiltViewModel;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/GestureNodControlsViewModel;", "Landroidx/lifecycle/ViewModel;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class GestureNodControlsViewModel extends ViewModel {
    public final Context g;
    public final DeviceClientImpl h;
    public final BudsDatabaseManager i;
    public final MutableLiveData j;
    public final MutableLiveData k;
    public ToggleConfigs l;
    public String m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public Job q;

    public GestureNodControlsViewModel(Context context, DeviceClientImpl deviceClientImpl, BudsDatabaseManager budsDatabaseManager) {
        deviceClientImpl.getClass();
        budsDatabaseManager.getClass();
        this.g = context;
        this.h = deviceClientImpl;
        this.i = budsDatabaseManager;
        this.j = new MutableLiveData();
        this.k = new MutableLiveData();
        this.n = new MutableLiveData();
        this.o = new MutableLiveData();
        this.p = new MutableLiveData();
    }

    public final String o(Integer num) {
        Context context = this.g;
        if (num != null && num.intValue() == 0) {
            return context.getResources().getString(R.string.off_title);
        }
        if (num != null && num.intValue() == 5) {
            return context.getResources().getString(R.string.accept_call_toggle_subtitle);
        }
        if (num != null && num.intValue() == 6) {
            return context.getResources().getString(R.string.decline_call_toggle_subtitle);
        }
        return null;
    }

    public final void p() {
        try {
            String str = this.m;
            if (str != null) {
                Job job = this.q;
                if (job != null) {
                    job.i(null);
                }
                CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
                DefaultScheduler defaultScheduler = Dispatchers.a;
                this.q = BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new GestureNodControlsViewModel$init$1$1(this, str, null), 2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void q() {
        String str = this.m;
        if (str != null) {
            CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new GestureNodControlsViewModel$resetGestureSettings$1$1(this, str, null), 2);
        }
        Boolean bool = Boolean.FALSE;
        this.j.i(bool);
        this.n.i(6);
        this.k.i(bool);
        this.o.i(5);
    }

    public final void r(Integer num, Integer num2, Integer num3) {
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "updateGestureToggleState, Bud: " + num + " Index: " + num2 + " Gesture: " + num3);
        try {
            ToggleUnit toggleUnit = new ToggleUnit(num.intValue(), num2.intValue(), num3.intValue());
            String str = this.m;
            if (str != null) {
                this.h.H(str, toggleUnit);
            }
        } catch (RemoteException e) {
            boolean z2 = Logger.a;
            Log.e(Logger.Companion.a(), e.toString());
            e.printStackTrace();
        }
    }

    public final void s(int i, int i2) {
        boolean z = Logger.a;
        e3.s(i, i2, "updateLocalToggleSettingOnOff gestureIndex ", " actionIndex ", Logger.Companion.a());
        String str = this.m;
        if (str != null) {
            CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new GestureNodControlsViewModel$updateLocalToggleSettingOnOff$1$1(this, str, i2, i, null), 2);
        }
    }
}
