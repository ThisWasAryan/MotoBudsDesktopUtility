package com.motorola.metrics.entity;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Entity
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/motorola/metrics/entity/InstantMetricEntity;", "", "tag", "", "event", "Lkotlinx/serialization/json/JsonObject;", "id", "", "timestamp", "metricTimestamp", "metricTimezone", "metricsVersion", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;JJJJLjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "getEvent", "()Lkotlinx/serialization/json/JsonObject;", "getId", "()J", "getTimestamp", "getMetricTimestamp", "getMetricTimezone", "getMetricsVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class InstantMetricEntity {

    @NotNull
    private final JsonObject event;

    @PrimaryKey
    private final long id;
    private final long metricTimestamp;
    private final long metricTimezone;

    @NotNull
    private final String metricsVersion;

    @NotNull
    private final String tag;
    private final long timestamp;

    public InstantMetricEntity(@NotNull String str, @NotNull JsonObject jsonObject, long j, long j2, long j3, long j4, @NotNull String str2) {
        str.getClass();
        jsonObject.getClass();
        str2.getClass();
        this.tag = str;
        this.event = jsonObject;
        this.id = j;
        this.timestamp = j2;
        this.metricTimestamp = j3;
        this.metricTimezone = j4;
        this.metricsVersion = str2;
    }

    public static /* synthetic */ InstantMetricEntity copy$default(InstantMetricEntity instantMetricEntity, String str, JsonObject jsonObject, long j, long j2, long j3, long j4, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = instantMetricEntity.tag;
        }
        if ((i & 2) != 0) {
            jsonObject = instantMetricEntity.event;
        }
        if ((i & 4) != 0) {
            j = instantMetricEntity.id;
        }
        if ((i & 8) != 0) {
            j2 = instantMetricEntity.timestamp;
        }
        if ((i & 16) != 0) {
            j3 = instantMetricEntity.metricTimestamp;
        }
        if ((i & 32) != 0) {
            j4 = instantMetricEntity.metricTimezone;
        }
        if ((i & 64) != 0) {
            str2 = instantMetricEntity.metricsVersion;
        }
        String str3 = str2;
        long j5 = j4;
        long j6 = j3;
        long j7 = j2;
        return instantMetricEntity.copy(str, jsonObject, j, j7, j6, j5, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonObject getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getMetricTimestamp() {
        return this.metricTimestamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getMetricTimezone() {
        return this.metricTimezone;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMetricsVersion() {
        return this.metricsVersion;
    }

    @NotNull
    public final InstantMetricEntity copy(@NotNull String tag, @NotNull JsonObject event, long id, long timestamp, long metricTimestamp, long metricTimezone, @NotNull String metricsVersion) {
        tag.getClass();
        event.getClass();
        metricsVersion.getClass();
        return new InstantMetricEntity(tag, event, id, timestamp, metricTimestamp, metricTimezone, metricsVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstantMetricEntity)) {
            return false;
        }
        InstantMetricEntity instantMetricEntity = (InstantMetricEntity) other;
        return Intrinsics.a(this.tag, instantMetricEntity.tag) && Intrinsics.a(this.event, instantMetricEntity.event) && this.id == instantMetricEntity.id && this.timestamp == instantMetricEntity.timestamp && this.metricTimestamp == instantMetricEntity.metricTimestamp && this.metricTimezone == instantMetricEntity.metricTimezone && Intrinsics.a(this.metricsVersion, instantMetricEntity.metricsVersion);
    }

    @NotNull
    public final JsonObject getEvent() {
        return this.event;
    }

    public final long getId() {
        return this.id;
    }

    public final long getMetricTimestamp() {
        return this.metricTimestamp;
    }

    public final long getMetricTimezone() {
        return this.metricTimezone;
    }

    @NotNull
    public final String getMetricsVersion() {
        return this.metricsVersion;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.metricsVersion.hashCode() + l.b(l.b(l.b(l.b((this.event.f.hashCode() + (this.tag.hashCode() * 31)) * 31, 31, this.id), 31, this.timestamp), 31, this.metricTimestamp), 31, this.metricTimezone);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("InstantMetricEntity(tag=");
        sb.append(this.tag);
        sb.append(", event=");
        sb.append(this.event);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", metricTimestamp=");
        sb.append(this.metricTimestamp);
        sb.append(", metricTimezone=");
        sb.append(this.metricTimezone);
        sb.append(", metricsVersion=");
        return l.o(sb, this.metricsVersion, ')');
    }

    public /* synthetic */ InstantMetricEntity(String str, JsonObject jsonObject, long j, long j2, long j3, long j4, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jsonObject, (i & 4) != 0 ? 0L : j, j2, j3, j4, str2);
    }
}
