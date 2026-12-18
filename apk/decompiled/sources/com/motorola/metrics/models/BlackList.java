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
import kotlinx.serialization.internal.BooleanSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0081\b\u0018\u0000 \r2\u00020\u0001:\u0002\u000e\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/motorola/metrics/models/BlackList;", "", "", "isProjectBlacklisted", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "", "Lcom/motorola/metrics/models/BlackListedVersion;", "blacklistedVersions", "Ljava/util/List;", "b", "()Ljava/util/List;", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class BlackList {

    @Nullable
    private final List<BlackListedVersion> blacklistedVersions;

    @Nullable
    private final Boolean isProjectBlacklisted;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.a(LazyThreadSafetyMode.f, new g(9))};

    public /* synthetic */ BlackList(int i, Boolean bool, List list) {
        if ((i & 1) == 0) {
            this.isProjectBlacklisted = null;
        } else {
            this.isProjectBlacklisted = bool;
        }
        if ((i & 2) == 0) {
            this.blacklistedVersions = null;
        } else {
            this.blacklistedVersions = list;
        }
    }

    public static final /* synthetic */ void d(BlackList blackList, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (compositeEncoder.E(serialDescriptor) || blackList.isProjectBlacklisted != null) {
            compositeEncoder.l(serialDescriptor, 0, BooleanSerializer.a, blackList.isProjectBlacklisted);
        }
        if (!compositeEncoder.E(serialDescriptor) && blackList.blacklistedVersions == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 1, (SerializationStrategy) lazyArr[1].getValue(), blackList.blacklistedVersions);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getBlacklistedVersions() {
        return this.blacklistedVersions;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getIsProjectBlacklisted() {
        return this.isProjectBlacklisted;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlackList)) {
            return false;
        }
        BlackList blackList = (BlackList) obj;
        return Intrinsics.a(this.isProjectBlacklisted, blackList.isProjectBlacklisted) && Intrinsics.a(this.blacklistedVersions, blackList.blacklistedVersions);
    }

    public final int hashCode() {
        Boolean bool = this.isProjectBlacklisted;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<BlackListedVersion> list = this.blacklistedVersions;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "BlackList(isProjectBlacklisted=" + this.isProjectBlacklisted + ", blacklistedVersions=" + this.blacklistedVersions + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/BlackList$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/BlackList;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<BlackList> serializer() {
            return BlackList$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public BlackList() {
        this.isProjectBlacklisted = null;
        this.blacklistedVersions = null;
    }
}
