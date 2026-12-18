package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.g;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\b\u0081\b\u0018\u0000 \f2\u00020\u0001:\u0002\r\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/motorola/metrics/models/BlackListedVersion;", "", "", "metricsVersion", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "tags", "Ljava/util/List;", "c", "()Ljava/util/List;", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class BlackListedVersion {

    @NotNull
    private final String metricsVersion;

    @NotNull
    private final List<String> tags;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.a(LazyThreadSafetyMode.f, new g(10))};

    public /* synthetic */ BlackListedVersion(int i, String str, List list) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.a(i, 3, BlackListedVersion$$serializer.INSTANCE.getB());
            throw null;
        }
        this.metricsVersion = str;
        this.tags = list;
    }

    public static final /* synthetic */ void d(BlackListedVersion blackListedVersion, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        compositeEncoder.t(serialDescriptor, 0, blackListedVersion.metricsVersion);
        compositeEncoder.y(serialDescriptor, 1, (SerializationStrategy) lazyArr[1].getValue(), blackListedVersion.tags);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMetricsVersion() {
        return this.metricsVersion;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getTags() {
        return this.tags;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlackListedVersion)) {
            return false;
        }
        BlackListedVersion blackListedVersion = (BlackListedVersion) obj;
        return Intrinsics.a(this.metricsVersion, blackListedVersion.metricsVersion) && Intrinsics.a(this.tags, blackListedVersion.tags);
    }

    public final int hashCode() {
        return this.tags.hashCode() + (this.metricsVersion.hashCode() * 31);
    }

    public final String toString() {
        return "BlackListedVersion(metricsVersion=" + this.metricsVersion + ", tags=" + this.tags + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/BlackListedVersion$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/BlackListedVersion;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<BlackListedVersion> serializer() {
            return BlackListedVersion$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }
}
