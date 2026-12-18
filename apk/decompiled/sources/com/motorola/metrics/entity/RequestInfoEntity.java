package com.motorola.metrics.entity;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Entity
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/motorola/metrics/entity/RequestInfoEntity;", "", "requestTime", "", "requestType", "", "id", "<init>", "(JLjava/lang/String;J)V", "getRequestTime", "()J", "getRequestType", "()Ljava/lang/String;", "getId", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class RequestInfoEntity {

    @PrimaryKey
    private final long id;
    private final long requestTime;

    @NotNull
    private final String requestType;

    public /* synthetic */ RequestInfoEntity(long j, String str, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? 0L : j2);
    }

    public final long getId() {
        return this.id;
    }

    public final long getRequestTime() {
        return this.requestTime;
    }

    @NotNull
    public final String getRequestType() {
        return this.requestType;
    }

    public RequestInfoEntity(long j, @NotNull String str, long j2) {
        str.getClass();
        this.requestTime = j;
        this.requestType = str;
        this.id = j2;
    }
}
