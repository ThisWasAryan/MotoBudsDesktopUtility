package com.motorola.metrics.livedata;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.metrics.models.OperationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 $2\u00020\u0001:\u0001$J-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\bJ-\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\bJ-\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\bJ-\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\bJ-\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\bR\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013R\u001f\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u001f\u0010\u0013R\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b!\u0010\u0011\u001a\u0004\b\"\u0010\u0013¨\u0006%"}, d2 = {"Lcom/motorola/metrics/livedata/LiveDataRepo;", "", "", "status", "reason", "description", "", "updateAuthLiveData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "updateDailyMetricLiveData", "updateUserConsentLiveData", "updateInstantMetricLiveData", "updateOptinLiveData", "updateActivationLiveData", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/motorola/metrics/models/OperationStatus;", "b", "Lkotlinx/coroutines/flow/StateFlow;", "getAuthStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "authStatus", "d", "getDailyMetricStatus", "dailyMetricStatus", "f", "getUserConsentStatus", "userConsentStatus", "h", "getInstantMetricStatus", "instantMetricStatus", "j", "getOptinStatus", "optinStatus", "l", "getActivationStatus", "activationStatus", "Companion", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class LiveDataRepo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static LiveDataRepo m;
    public final MutableStateFlow a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StateFlow authStatus;
    public final MutableStateFlow c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final StateFlow dailyMetricStatus;
    public final MutableStateFlow e;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final StateFlow userConsentStatus;
    public final MutableStateFlow g;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final StateFlow instantMetricStatus;
    public final MutableStateFlow i;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final StateFlow optinStatus;
    public final MutableStateFlow k;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final StateFlow activationStatus;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/livedata/LiveDataRepo$Companion;", "", "Lcom/motorola/metrics/livedata/LiveDataRepo;", "getInstance", "()Lcom/motorola/metrics/livedata/LiveDataRepo;", "inst", "Lcom/motorola/metrics/livedata/LiveDataRepo;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final LiveDataRepo getInstance() {
            LiveDataRepo liveDataRepo = LiveDataRepo.m;
            if (liveDataRepo != null) {
                return liveDataRepo;
            }
            LiveDataRepo liveDataRepo2 = new LiveDataRepo(null);
            LiveDataRepo.m = liveDataRepo2;
            return liveDataRepo2;
        }
    }

    public LiveDataRepo(DefaultConstructorMarker defaultConstructorMarker) {
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(null);
        this.a = mutableStateFlowA;
        this.authStatus = FlowKt.c(mutableStateFlowA);
        MutableStateFlow mutableStateFlowA2 = StateFlowKt.a(null);
        this.c = mutableStateFlowA2;
        this.dailyMetricStatus = FlowKt.c(mutableStateFlowA2);
        MutableStateFlow mutableStateFlowA3 = StateFlowKt.a(null);
        this.e = mutableStateFlowA3;
        this.userConsentStatus = FlowKt.c(mutableStateFlowA3);
        MutableStateFlow mutableStateFlowA4 = StateFlowKt.a(null);
        this.g = mutableStateFlowA4;
        this.instantMetricStatus = FlowKt.c(mutableStateFlowA4);
        MutableStateFlow mutableStateFlowA5 = StateFlowKt.a(null);
        this.i = mutableStateFlowA5;
        this.optinStatus = FlowKt.c(mutableStateFlowA5);
        MutableStateFlow mutableStateFlowA6 = StateFlowKt.a(null);
        this.k = mutableStateFlowA6;
        this.activationStatus = FlowKt.c(mutableStateFlowA6);
    }

    public static /* synthetic */ void updateActivationLiveData$default(LiveDataRepo liveDataRepo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        liveDataRepo.updateActivationLiveData(str, str2, str3);
    }

    public static /* synthetic */ void updateAuthLiveData$default(LiveDataRepo liveDataRepo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        liveDataRepo.updateAuthLiveData(str, str2, str3);
    }

    public static /* synthetic */ void updateDailyMetricLiveData$default(LiveDataRepo liveDataRepo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        liveDataRepo.updateDailyMetricLiveData(str, str2, str3);
    }

    public static /* synthetic */ void updateInstantMetricLiveData$default(LiveDataRepo liveDataRepo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        liveDataRepo.updateInstantMetricLiveData(str, str2, str3);
    }

    public static /* synthetic */ void updateOptinLiveData$default(LiveDataRepo liveDataRepo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        liveDataRepo.updateOptinLiveData(str, str2, str3);
    }

    public static /* synthetic */ void updateUserConsentLiveData$default(LiveDataRepo liveDataRepo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        liveDataRepo.updateUserConsentLiveData(str, str2, str3);
    }

    @NotNull
    public final StateFlow<OperationStatus> getActivationStatus() {
        return this.activationStatus;
    }

    @NotNull
    public final StateFlow<OperationStatus> getAuthStatus() {
        return this.authStatus;
    }

    @NotNull
    public final StateFlow<OperationStatus> getDailyMetricStatus() {
        return this.dailyMetricStatus;
    }

    @NotNull
    public final StateFlow<OperationStatus> getInstantMetricStatus() {
        return this.instantMetricStatus;
    }

    @NotNull
    public final StateFlow<OperationStatus> getOptinStatus() {
        return this.optinStatus;
    }

    @NotNull
    public final StateFlow<OperationStatus> getUserConsentStatus() {
        return this.userConsentStatus;
    }

    public final void updateActivationLiveData(@NotNull String status, @Nullable String reason, @Nullable String description) {
        status.getClass();
        this.k.setValue(new OperationStatus(status, reason, description));
    }

    public final void updateAuthLiveData(@NotNull String status, @Nullable String reason, @Nullable String description) {
        status.getClass();
        this.a.setValue(new OperationStatus(status, reason, description));
    }

    public final void updateDailyMetricLiveData(@NotNull String status, @Nullable String reason, @Nullable String description) {
        status.getClass();
        this.c.setValue(new OperationStatus(status, reason, description));
    }

    public final void updateInstantMetricLiveData(@NotNull String status, @Nullable String reason, @Nullable String description) {
        status.getClass();
        this.g.setValue(new OperationStatus(status, reason, description));
    }

    public final void updateOptinLiveData(@NotNull String status, @Nullable String reason, @Nullable String description) {
        status.getClass();
        this.i.setValue(new OperationStatus(status, reason, description));
    }

    public final void updateUserConsentLiveData(@NotNull String status, @Nullable String reason, @Nullable String description) {
        status.getClass();
        this.e.setValue(new OperationStatus(status, reason, description));
    }
}
