package com.motorola.motobuds.viewmodel;

import android.os.Looper;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import dagger.hilt.android.lifecycle.HiltViewModel;
import defpackage.j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/viewmodel/HomeActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HomeActivityViewModel extends ViewModel {
    public BudsDatabaseManager g;
    public final MutableLiveData h;
    public final MutableLiveData i;
    public final MutableLiveData j;
    public final MutableLiveData k;
    public final MutableLiveData l;
    public final MutableLiveData m;
    public final HashSet n;
    public String o;
    public final MutableLiveData p;
    public boolean q;
    public boolean r;
    public boolean s;

    @Inject
    public HomeActivityViewModel() {
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData = new MutableLiveData(bool);
        this.h = mutableLiveData;
        this.i = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.j = mutableLiveData2;
        this.k = mutableLiveData2;
        this.l = new MutableLiveData();
        this.m = new MutableLiveData();
        this.n = new HashSet();
        this.p = new MutableLiveData(bool);
        this.r = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable o(ContinuationImpl continuationImpl) {
        HomeActivityViewModel$getAllScannedBuds$1 homeActivityViewModel$getAllScannedBuds$1;
        if (continuationImpl instanceof HomeActivityViewModel$getAllScannedBuds$1) {
            homeActivityViewModel$getAllScannedBuds$1 = (HomeActivityViewModel$getAllScannedBuds$1) continuationImpl;
            int i = homeActivityViewModel$getAllScannedBuds$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                homeActivityViewModel$getAllScannedBuds$1.k = i - Integer.MIN_VALUE;
            } else {
                homeActivityViewModel$getAllScannedBuds$1 = new HomeActivityViewModel$getAllScannedBuds$1(this, continuationImpl);
            }
        } else {
            homeActivityViewModel$getAllScannedBuds$1 = new HomeActivityViewModel$getAllScannedBuds$1(this, continuationImpl);
        }
        Object objJ = homeActivityViewModel$getAllScannedBuds$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = homeActivityViewModel$getAllScannedBuds$1.k;
        if (i2 == 0) {
            ResultKt.b(objJ);
            BudsDatabaseManager budsDatabaseManager = this.g;
            if (budsDatabaseManager == null) {
                Intrinsics.f("mBudsDatabaseManager");
                throw null;
            }
            homeActivityViewModel$getAllScannedBuds$1.k = 1;
            objJ = budsDatabaseManager.a.a.j(homeActivityViewModel$getAllScannedBuds$1);
            if (objJ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objJ);
        }
        List list = (List) objJ;
        if (list == null) {
            return EmptyList.f;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ScanBudsEntity scanBudsEntity = (ScanBudsEntity) obj;
            if (Intrinsics.a(scanBudsEntity.getAdvertisementAddress(), scanBudsEntity.getPublicAddress())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void p() {
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        BuildersKt.c(closeableCoroutineScopeA, DefaultIoScheduler.h, null, new HomeActivityViewModel$getScannedDevices$1(this, null), 2);
    }

    public final void q(String str, String str2) {
        str.getClass();
        str2.getClass();
        Pair pair = new Pair(str, str2);
        boolean zA = Intrinsics.a(Looper.myLooper(), Looper.getMainLooper());
        MutableLiveData mutableLiveData = this.j;
        if (zA) {
            mutableLiveData.k(pair);
        } else {
            mutableLiveData.i(pair);
        }
    }

    public final void r(boolean z) {
        this.m.i(Boolean.valueOf(z));
    }
}
