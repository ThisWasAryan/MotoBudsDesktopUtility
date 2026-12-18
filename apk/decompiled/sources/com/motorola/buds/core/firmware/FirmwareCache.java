package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareCache;", "", "Companion", "$serializer", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class FirmwareCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public final String a;
    public final String b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareCache$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/buds/core/firmware/FirmwareCache;", "serializer", "()Lkotlinx/serialization/KSerializer;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<FirmwareCache> serializer() {
            return FirmwareCache$$serializer.a;
        }
    }

    public /* synthetic */ FirmwareCache(String str, int i, String str2) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.a(i, 3, FirmwareCache$$serializer.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FirmwareCache)) {
            return false;
        }
        FirmwareCache firmwareCache = (FirmwareCache) obj;
        return Intrinsics.a(this.a, firmwareCache.a) && Intrinsics.a(this.b, firmwareCache.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return e3.m("FirmwareCache(binPath=", this.a, ", upgradeJSONPath=", this.b, ")");
    }

    public FirmwareCache(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
