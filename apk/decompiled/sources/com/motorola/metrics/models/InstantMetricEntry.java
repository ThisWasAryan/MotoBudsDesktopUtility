package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0013\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/motorola/metrics/models/InstantMetricEntry;", "", "", "tag", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "event", "b", "", "deviceTs", "J", "a", "()J", "timeZone", "e", "metricsVersion", "c", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class InstantMetricEntry {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private final long deviceTs;

    @NotNull
    private final String event;

    @NotNull
    private final String metricsVersion;

    @NotNull
    private final String tag;
    private final long timeZone;

    public /* synthetic */ InstantMetricEntry(int i, String str, String str2, long j, long j2, String str3) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.a(i, 31, InstantMetricEntry$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.tag = str;
        this.event = str2;
        this.deviceTs = j;
        this.timeZone = j2;
        this.metricsVersion = str3;
    }

    public static final /* synthetic */ void f(InstantMetricEntry instantMetricEntry, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, instantMetricEntry.tag);
        compositeEncoder.t(serialDescriptor, 1, instantMetricEntry.event);
        compositeEncoder.D(serialDescriptor, 2, instantMetricEntry.deviceTs);
        compositeEncoder.D(serialDescriptor, 3, instantMetricEntry.timeZone);
        compositeEncoder.t(serialDescriptor, 4, instantMetricEntry.metricsVersion);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getDeviceTs() {
        return this.deviceTs;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMetricsVersion() {
        return this.metricsVersion;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getTimeZone() {
        return this.timeZone;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstantMetricEntry)) {
            return false;
        }
        InstantMetricEntry instantMetricEntry = (InstantMetricEntry) obj;
        return Intrinsics.a(this.tag, instantMetricEntry.tag) && Intrinsics.a(this.event, instantMetricEntry.event) && this.deviceTs == instantMetricEntry.deviceTs && this.timeZone == instantMetricEntry.timeZone && Intrinsics.a(this.metricsVersion, instantMetricEntry.metricsVersion);
    }

    public final int hashCode() {
        return this.metricsVersion.hashCode() + l.b(l.b(l.e(this.event, this.tag.hashCode() * 31, 31), 31, this.deviceTs), 31, this.timeZone);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstantMetricEntry(tag=");
        sb.append(this.tag);
        sb.append(", event=");
        sb.append(this.event);
        sb.append(", deviceTs=");
        sb.append(this.deviceTs);
        sb.append(", timeZone=");
        sb.append(this.timeZone);
        sb.append(", metricsVersion=");
        return l.o(sb, this.metricsVersion, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/InstantMetricEntry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/InstantMetricEntry;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<InstantMetricEntry> serializer() {
            return InstantMetricEntry$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }
}
