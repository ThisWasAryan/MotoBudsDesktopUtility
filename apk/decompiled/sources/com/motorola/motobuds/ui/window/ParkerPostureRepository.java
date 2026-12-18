package com.motorola.motobuds.ui.window;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.WindowStateManager;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/window/ParkerPostureRepository;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ParkerPostureRepository {
    public static final MutableStateFlow a;
    public static final StateFlow b;
    public static final MutableStateFlow c;
    public static final StateFlow d;
    public static final MutableStateFlow e;
    public static final StateFlow f;
    public static final MutableStateFlow g;
    public static final StateFlow h;
    public static final MutableStateFlow i;
    public static final StateFlow j;
    public static Job k;

    static {
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(new PostureState());
        a = mutableStateFlowA;
        b = FlowKt.c(mutableStateFlowA);
        MutableStateFlow mutableStateFlowA2 = StateFlowKt.a(null);
        c = mutableStateFlowA2;
        d = FlowKt.c(mutableStateFlowA2);
        MutableStateFlow mutableStateFlowA3 = StateFlowKt.a(null);
        e = mutableStateFlowA3;
        f = FlowKt.c(mutableStateFlowA3);
        MutableStateFlow mutableStateFlowA4 = StateFlowKt.a(Boolean.FALSE);
        g = mutableStateFlowA4;
        h = FlowKt.c(mutableStateFlowA4);
        MutableStateFlow mutableStateFlowA5 = StateFlowKt.a(null);
        i = mutableStateFlowA5;
        j = FlowKt.c(mutableStateFlowA5);
    }

    public static Boolean a() {
        return (Boolean) e.getValue();
    }

    public static PostureState b() {
        return (PostureState) a.getValue();
    }

    public static void c(boolean z) {
        Job job = k;
        if (job != null) {
            job.i(null);
        }
        if (z) {
            g.setValue(Boolean.TRUE);
        } else {
            DefaultScheduler defaultScheduler = Dispatchers.a;
            k = BuildersKt.c(CoroutineScopeKt.a(MainDispatcherLoader.a), null, null, new ParkerPostureRepository$updateBudsDetailActive$1(2, null), 3);
        }
    }

    public static void d(PostureState postureState) {
        a.setValue(postureState);
        e.setValue(Boolean.valueOf(postureState.b));
    }

    public static void e(WindowStateManager.WindowState windowState) {
        windowState.getClass();
        c.setValue(windowState);
        boolean z = !windowState.o;
        e.setValue(Boolean.valueOf(z));
        MutableStateFlow mutableStateFlow = a;
        PostureState postureState = (PostureState) mutableStateFlow.getValue();
        boolean z2 = windowState.b;
        mutableStateFlow.setValue(PostureState.a(postureState, z, (postureState.a && z2) ? false : windowState.m, windowState.o, z2, 49));
    }
}
