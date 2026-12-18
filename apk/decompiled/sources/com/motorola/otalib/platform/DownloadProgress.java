package com.motorola.otalib.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBE\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/motorola/otalib/platform/DownloadProgress;", "", "", "bytesDownloaded", "totalBytes", "", "percentage", "", "failed", "", "errorMessage", "<init>", "(JJIZLjava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IJJIZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "J", "a", "()J", "e", "I", "d", "()I", "Z", "c", "()Z", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class DownloadProgress {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private final long bytesDownloaded;

    @Nullable
    private final String errorMessage;
    private final boolean failed;
    private final int percentage;
    private final long totalBytes;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/platform/DownloadProgress$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/platform/DownloadProgress;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<DownloadProgress> serializer() {
            return DownloadProgress$$serializer.a;
        }
    }

    public /* synthetic */ DownloadProgress(int i, long j, long j2, int i2, boolean z, String str, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.a(i, 3, DownloadProgress$$serializer.a.getB());
            throw null;
        }
        this.bytesDownloaded = j;
        this.totalBytes = j2;
        if ((i & 4) == 0) {
            this.percentage = j2 > 0 ? (int) ((j * 100) / j2) : 0;
        } else {
            this.percentage = i2;
        }
        if ((i & 8) == 0) {
            this.failed = false;
        } else {
            this.failed = z;
        }
        if ((i & 16) == 0) {
            this.errorMessage = null;
        } else {
            this.errorMessage = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    public static final /* synthetic */ void f(DownloadProgress downloadProgress, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.D(serialDescriptor, 0, downloadProgress.bytesDownloaded);
        compositeEncoder.D(serialDescriptor, 1, downloadProgress.totalBytes);
        if (compositeEncoder.E(serialDescriptor)) {
            compositeEncoder.n(2, downloadProgress.percentage, serialDescriptor);
        } else {
            int i = downloadProgress.percentage;
            long j = downloadProgress.totalBytes;
            if (i != (j > 0 ? (int) ((downloadProgress.bytesDownloaded * 100) / j) : 0)) {
                compositeEncoder.n(2, downloadProgress.percentage, serialDescriptor);
            }
        }
        if (compositeEncoder.E(serialDescriptor) || downloadProgress.failed) {
            compositeEncoder.s(serialDescriptor, 3, downloadProgress.failed);
        }
        if (!compositeEncoder.E(serialDescriptor) && downloadProgress.errorMessage == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 4, StringSerializer.a, downloadProgress.errorMessage);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBytesDownloaded() {
        return this.bytesDownloaded;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getFailed() {
        return this.failed;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadProgress)) {
            return false;
        }
        DownloadProgress downloadProgress = (DownloadProgress) obj;
        return this.bytesDownloaded == downloadProgress.bytesDownloaded && this.totalBytes == downloadProgress.totalBytes && this.percentage == downloadProgress.percentage && this.failed == downloadProgress.failed && Intrinsics.a(this.errorMessage, downloadProgress.errorMessage);
    }

    public final int hashCode() {
        int iC = l.c(l.a(this.percentage, l.b(Long.hashCode(this.bytesDownloaded) * 31, 31, this.totalBytes), 31), 31, this.failed);
        String str = this.errorMessage;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        long j = this.bytesDownloaded;
        long j2 = this.totalBytes;
        int i = this.percentage;
        boolean z = this.failed;
        String str = this.errorMessage;
        StringBuilder sbI = wa.i(j, "DownloadProgress(bytesDownloaded=", ", totalBytes=");
        sbI.append(j2);
        sbI.append(", percentage=");
        sbI.append(i);
        sbI.append(", failed=");
        sbI.append(z);
        sbI.append(", errorMessage=");
        sbI.append(str);
        sbI.append(")");
        return sbI.toString();
    }

    public DownloadProgress(long j, long j2, int i, boolean z, @Nullable String str) {
        this.bytesDownloaded = j;
        this.totalBytes = j2;
        this.percentage = i;
        this.failed = z;
        this.errorMessage = str;
    }

    public /* synthetic */ DownloadProgress(long j, long j2, int i, boolean z, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, (i2 & 4) != 0 ? j2 > 0 ? (int) ((100 * j) / j2) : 0 : i, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : str);
    }
}
