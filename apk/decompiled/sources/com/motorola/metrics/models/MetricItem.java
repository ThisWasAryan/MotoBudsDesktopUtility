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
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\r\b\u0081\b\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R \u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0014\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/motorola/metrics/models/MetricItem;", "", "", "tag", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "Lkotlinx/serialization/json/JsonObject;", "event", "Lkotlinx/serialization/json/JsonObject;", "getEvent", "()Lkotlinx/serialization/json/JsonObject;", "", "deviceTs", "J", "getDeviceTs", "()J", "tz", "getTz", "metricsVersion", "getMetricsVersion", "getMetricsVersion$annotations", "()V", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class MetricItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private final long deviceTs;

    @NotNull
    private final JsonObject event;

    @NotNull
    private final String metricsVersion;

    @NotNull
    private final String tag;
    private final long tz;

    public /* synthetic */ MetricItem(int i, String str, JsonObject jsonObject, long j, long j2, String str2) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.a(i, 31, MetricItem$$serializer.INSTANCE.getB());
            throw null;
        }
        this.tag = str;
        this.event = jsonObject;
        this.deviceTs = j;
        this.tz = j2;
        this.metricsVersion = str2;
    }

    public static final /* synthetic */ void a(MetricItem metricItem, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, metricItem.tag);
        compositeEncoder.y(serialDescriptor, 1, JsonObjectSerializer.a, metricItem.event);
        compositeEncoder.D(serialDescriptor, 2, metricItem.deviceTs);
        compositeEncoder.D(serialDescriptor, 3, metricItem.tz);
        compositeEncoder.t(serialDescriptor, 4, metricItem.metricsVersion);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetricItem)) {
            return false;
        }
        MetricItem metricItem = (MetricItem) obj;
        return Intrinsics.a(this.tag, metricItem.tag) && Intrinsics.a(this.event, metricItem.event) && this.deviceTs == metricItem.deviceTs && this.tz == metricItem.tz && Intrinsics.a(this.metricsVersion, metricItem.metricsVersion);
    }

    public final int hashCode() {
        return this.metricsVersion.hashCode() + l.b(l.b((this.event.f.hashCode() + (this.tag.hashCode() * 31)) * 31, 31, this.deviceTs), 31, this.tz);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MetricItem(tag=");
        sb.append(this.tag);
        sb.append(", event=");
        sb.append(this.event);
        sb.append(", deviceTs=");
        sb.append(this.deviceTs);
        sb.append(", tz=");
        sb.append(this.tz);
        sb.append(", metricsVersion=");
        return l.o(sb, this.metricsVersion, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/MetricItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/MetricItem;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<MetricItem> serializer() {
            return MetricItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public MetricItem(String str, JsonObject jsonObject, long j, long j2, String str2) {
        str.getClass();
        str2.getClass();
        this.tag = str;
        this.event = jsonObject;
        this.deviceTs = j;
        this.tz = j2;
        this.metricsVersion = str2;
    }
}
