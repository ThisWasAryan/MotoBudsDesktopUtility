package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0002('R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006R\u0019\u0010 \u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/motorola/metrics/models/RegistrationConfigJson;", "", "", "no_of_instant_metrics_per_day", "Ljava/lang/Long;", "h", "()Ljava/lang/Long;", "daily_metric_worker_repeat_interval", "g", "registration_period", "k", "config_version", "f", "Lcom/motorola/metrics/models/BlackList;", "blacklist", "Lcom/motorola/metrics/models/BlackList;", "e", "()Lcom/motorola/metrics/models/BlackList;", "optin_request_limit", "j", "optin_request_interval_days", "i", "activation_request_limit", "b", "activation_request_interval_days", "a", "auth_request_limit", "d", "auth_request_interval_days", "c", "user_consent_request_limit", "n", "user_consent_request_interval_days", "m", "Lcom/motorola/metrics/models/UploadBatchMetrics;", "upload_batch_metrics", "Lcom/motorola/metrics/models/UploadBatchMetrics;", "l", "()Lcom/motorola/metrics/models/UploadBatchMetrics;", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class RegistrationConfigJson {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @Nullable
    private final Long activation_request_interval_days;

    @Nullable
    private final Long activation_request_limit;

    @Nullable
    private final Long auth_request_interval_days;

    @Nullable
    private final Long auth_request_limit;

    @Nullable
    private final BlackList blacklist;

    @Nullable
    private final Long config_version;

    @Nullable
    private final Long daily_metric_worker_repeat_interval;

    @Nullable
    private final Long no_of_instant_metrics_per_day;

    @Nullable
    private final Long optin_request_interval_days;

    @Nullable
    private final Long optin_request_limit;

    @Nullable
    private final Long registration_period;

    @Nullable
    private final UploadBatchMetrics upload_batch_metrics;

    @Nullable
    private final Long user_consent_request_interval_days;

    @Nullable
    private final Long user_consent_request_limit;

    public /* synthetic */ RegistrationConfigJson(int i, Long l, Long l2, Long l3, Long l4, BlackList blackList, Long l5, Long l6, Long l7, Long l8, Long l9, Long l10, Long l11, Long l12, UploadBatchMetrics uploadBatchMetrics) {
        if ((i & 1) == 0) {
            this.no_of_instant_metrics_per_day = null;
        } else {
            this.no_of_instant_metrics_per_day = l;
        }
        if ((i & 2) == 0) {
            this.daily_metric_worker_repeat_interval = null;
        } else {
            this.daily_metric_worker_repeat_interval = l2;
        }
        if ((i & 4) == 0) {
            this.registration_period = null;
        } else {
            this.registration_period = l3;
        }
        if ((i & 8) == 0) {
            this.config_version = null;
        } else {
            this.config_version = l4;
        }
        if ((i & 16) == 0) {
            this.blacklist = null;
        } else {
            this.blacklist = blackList;
        }
        if ((i & 32) == 0) {
            this.optin_request_limit = null;
        } else {
            this.optin_request_limit = l5;
        }
        if ((i & 64) == 0) {
            this.optin_request_interval_days = null;
        } else {
            this.optin_request_interval_days = l6;
        }
        if ((i & 128) == 0) {
            this.activation_request_limit = null;
        } else {
            this.activation_request_limit = l7;
        }
        if ((i & 256) == 0) {
            this.activation_request_interval_days = null;
        } else {
            this.activation_request_interval_days = l8;
        }
        if ((i & 512) == 0) {
            this.auth_request_limit = null;
        } else {
            this.auth_request_limit = l9;
        }
        if ((i & 1024) == 0) {
            this.auth_request_interval_days = null;
        } else {
            this.auth_request_interval_days = l10;
        }
        if ((i & 2048) == 0) {
            this.user_consent_request_limit = null;
        } else {
            this.user_consent_request_limit = l11;
        }
        if ((i & 4096) == 0) {
            this.user_consent_request_interval_days = null;
        } else {
            this.user_consent_request_interval_days = l12;
        }
        if ((i & 8192) == 0) {
            this.upload_batch_metrics = null;
        } else {
            this.upload_batch_metrics = uploadBatchMetrics;
        }
    }

    public static final /* synthetic */ void o(RegistrationConfigJson registrationConfigJson, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.no_of_instant_metrics_per_day != null) {
            compositeEncoder.l(serialDescriptor, 0, LongSerializer.a, registrationConfigJson.no_of_instant_metrics_per_day);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.daily_metric_worker_repeat_interval != null) {
            compositeEncoder.l(serialDescriptor, 1, LongSerializer.a, registrationConfigJson.daily_metric_worker_repeat_interval);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.registration_period != null) {
            compositeEncoder.l(serialDescriptor, 2, LongSerializer.a, registrationConfigJson.registration_period);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.config_version != null) {
            compositeEncoder.l(serialDescriptor, 3, LongSerializer.a, registrationConfigJson.config_version);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.blacklist != null) {
            compositeEncoder.l(serialDescriptor, 4, BlackList$$serializer.INSTANCE, registrationConfigJson.blacklist);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.optin_request_limit != null) {
            compositeEncoder.l(serialDescriptor, 5, LongSerializer.a, registrationConfigJson.optin_request_limit);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.optin_request_interval_days != null) {
            compositeEncoder.l(serialDescriptor, 6, LongSerializer.a, registrationConfigJson.optin_request_interval_days);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.activation_request_limit != null) {
            compositeEncoder.l(serialDescriptor, 7, LongSerializer.a, registrationConfigJson.activation_request_limit);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.activation_request_interval_days != null) {
            compositeEncoder.l(serialDescriptor, 8, LongSerializer.a, registrationConfigJson.activation_request_interval_days);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.auth_request_limit != null) {
            compositeEncoder.l(serialDescriptor, 9, LongSerializer.a, registrationConfigJson.auth_request_limit);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.auth_request_interval_days != null) {
            compositeEncoder.l(serialDescriptor, 10, LongSerializer.a, registrationConfigJson.auth_request_interval_days);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.user_consent_request_limit != null) {
            compositeEncoder.l(serialDescriptor, 11, LongSerializer.a, registrationConfigJson.user_consent_request_limit);
        }
        if (compositeEncoder.E(serialDescriptor) || registrationConfigJson.user_consent_request_interval_days != null) {
            compositeEncoder.l(serialDescriptor, 12, LongSerializer.a, registrationConfigJson.user_consent_request_interval_days);
        }
        if (!compositeEncoder.E(serialDescriptor) && registrationConfigJson.upload_batch_metrics == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 13, UploadBatchMetrics$$serializer.INSTANCE, registrationConfigJson.upload_batch_metrics);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getActivation_request_interval_days() {
        return this.activation_request_interval_days;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getActivation_request_limit() {
        return this.activation_request_limit;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getAuth_request_interval_days() {
        return this.auth_request_interval_days;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getAuth_request_limit() {
        return this.auth_request_limit;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final BlackList getBlacklist() {
        return this.blacklist;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegistrationConfigJson)) {
            return false;
        }
        RegistrationConfigJson registrationConfigJson = (RegistrationConfigJson) obj;
        return Intrinsics.a(this.no_of_instant_metrics_per_day, registrationConfigJson.no_of_instant_metrics_per_day) && Intrinsics.a(this.daily_metric_worker_repeat_interval, registrationConfigJson.daily_metric_worker_repeat_interval) && Intrinsics.a(this.registration_period, registrationConfigJson.registration_period) && Intrinsics.a(this.config_version, registrationConfigJson.config_version) && Intrinsics.a(this.blacklist, registrationConfigJson.blacklist) && Intrinsics.a(this.optin_request_limit, registrationConfigJson.optin_request_limit) && Intrinsics.a(this.optin_request_interval_days, registrationConfigJson.optin_request_interval_days) && Intrinsics.a(this.activation_request_limit, registrationConfigJson.activation_request_limit) && Intrinsics.a(this.activation_request_interval_days, registrationConfigJson.activation_request_interval_days) && Intrinsics.a(this.auth_request_limit, registrationConfigJson.auth_request_limit) && Intrinsics.a(this.auth_request_interval_days, registrationConfigJson.auth_request_interval_days) && Intrinsics.a(this.user_consent_request_limit, registrationConfigJson.user_consent_request_limit) && Intrinsics.a(this.user_consent_request_interval_days, registrationConfigJson.user_consent_request_interval_days) && Intrinsics.a(this.upload_batch_metrics, registrationConfigJson.upload_batch_metrics);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Long getConfig_version() {
        return this.config_version;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Long getDaily_metric_worker_repeat_interval() {
        return this.daily_metric_worker_repeat_interval;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Long getNo_of_instant_metrics_per_day() {
        return this.no_of_instant_metrics_per_day;
    }

    public final int hashCode() {
        Long l = this.no_of_instant_metrics_per_day;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.daily_metric_worker_repeat_interval;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.registration_period;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.config_version;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        BlackList blackList = this.blacklist;
        int iHashCode5 = (iHashCode4 + (blackList == null ? 0 : blackList.hashCode())) * 31;
        Long l5 = this.optin_request_limit;
        int iHashCode6 = (iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.optin_request_interval_days;
        int iHashCode7 = (iHashCode6 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.activation_request_limit;
        int iHashCode8 = (iHashCode7 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.activation_request_interval_days;
        int iHashCode9 = (iHashCode8 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.auth_request_limit;
        int iHashCode10 = (iHashCode9 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.auth_request_interval_days;
        int iHashCode11 = (iHashCode10 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.user_consent_request_limit;
        int iHashCode12 = (iHashCode11 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.user_consent_request_interval_days;
        int iHashCode13 = (iHashCode12 + (l12 == null ? 0 : l12.hashCode())) * 31;
        UploadBatchMetrics uploadBatchMetrics = this.upload_batch_metrics;
        return iHashCode13 + (uploadBatchMetrics != null ? uploadBatchMetrics.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Long getOptin_request_interval_days() {
        return this.optin_request_interval_days;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Long getOptin_request_limit() {
        return this.optin_request_limit;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Long getRegistration_period() {
        return this.registration_period;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final UploadBatchMetrics getUpload_batch_metrics() {
        return this.upload_batch_metrics;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Long getUser_consent_request_interval_days() {
        return this.user_consent_request_interval_days;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Long getUser_consent_request_limit() {
        return this.user_consent_request_limit;
    }

    public final String toString() {
        return "RegistrationConfigJson(no_of_instant_metrics_per_day=" + this.no_of_instant_metrics_per_day + ", daily_metric_worker_repeat_interval=" + this.daily_metric_worker_repeat_interval + ", registration_period=" + this.registration_period + ", config_version=" + this.config_version + ", blacklist=" + this.blacklist + ", optin_request_limit=" + this.optin_request_limit + ", optin_request_interval_days=" + this.optin_request_interval_days + ", activation_request_limit=" + this.activation_request_limit + ", activation_request_interval_days=" + this.activation_request_interval_days + ", auth_request_limit=" + this.auth_request_limit + ", auth_request_interval_days=" + this.auth_request_interval_days + ", user_consent_request_limit=" + this.user_consent_request_limit + ", user_consent_request_interval_days=" + this.user_consent_request_interval_days + ", upload_batch_metrics=" + this.upload_batch_metrics + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/RegistrationConfigJson$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/RegistrationConfigJson;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<RegistrationConfigJson> serializer() {
            return RegistrationConfigJson$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public RegistrationConfigJson() {
        this.no_of_instant_metrics_per_day = null;
        this.daily_metric_worker_repeat_interval = null;
        this.registration_period = null;
        this.config_version = null;
        this.blacklist = null;
        this.optin_request_limit = null;
        this.optin_request_interval_days = null;
        this.activation_request_limit = null;
        this.activation_request_interval_days = null;
        this.auth_request_limit = null;
        this.auth_request_interval_days = null;
        this.user_consent_request_limit = null;
        this.user_consent_request_interval_days = null;
        this.upload_batch_metrics = null;
    }
}
