package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.google.gson.Gson;
import com.motorola.buds.core.database.BudsDatabaseManager;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/AboutActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AboutActivityViewModel extends ViewModel {
    public BudsDatabaseManager g;
    public MutableLiveData h;
    public MutableLiveData i;
    public MutableLiveData j;
    public Gson k;

    public final void o(String str) {
        str.getClass();
        CloseableCoroutineScope closeableCoroutineScopeA = ViewModelKt.a(this);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
        BuildersKt.c(closeableCoroutineScopeA, defaultIoScheduler, null, new AboutActivityViewModel$fetchValues$1(this, str, null), 2);
        BuildersKt.c(ViewModelKt.a(this), defaultIoScheduler, null, new AboutActivityViewModel$fetchValues$2(this, str, null), 2);
    }
}
