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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\b\u0081\b\u0018\u0000 \u00102\u00020\u0001:\u0002\u0011\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/motorola/metrics/models/OptinConfigJson;", "", "", "optin", "Ljava/lang/String;", "getOptin", "()Ljava/lang/String;", "emailAddress", "getEmailAddress", "", "deviceTs", "J", "getDeviceTs", "()J", "IOTSerialNumber", "getIOTSerialNumber", "Companion", "$serializer", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class OptinConfigJson {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private final String IOTSerialNumber;
    private final long deviceTs;

    @NotNull
    private final String emailAddress;

    @NotNull
    private final String optin;

    public /* synthetic */ OptinConfigJson(int i, String str, String str2, long j, String str3) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.a(i, 15, OptinConfigJson$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.optin = str;
        this.emailAddress = str2;
        this.deviceTs = j;
        this.IOTSerialNumber = str3;
    }

    public static final /* synthetic */ void a(OptinConfigJson optinConfigJson, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.t(serialDescriptor, 0, optinConfigJson.optin);
        compositeEncoder.t(serialDescriptor, 1, optinConfigJson.emailAddress);
        compositeEncoder.D(serialDescriptor, 2, optinConfigJson.deviceTs);
        compositeEncoder.t(serialDescriptor, 3, optinConfigJson.IOTSerialNumber);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OptinConfigJson)) {
            return false;
        }
        OptinConfigJson optinConfigJson = (OptinConfigJson) obj;
        return Intrinsics.a(this.optin, optinConfigJson.optin) && Intrinsics.a(this.emailAddress, optinConfigJson.emailAddress) && this.deviceTs == optinConfigJson.deviceTs && Intrinsics.a(this.IOTSerialNumber, optinConfigJson.IOTSerialNumber);
    }

    public final int hashCode() {
        return this.IOTSerialNumber.hashCode() + l.b(l.e(this.emailAddress, this.optin.hashCode() * 31, 31), 31, this.deviceTs);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OptinConfigJson(optin=");
        sb.append(this.optin);
        sb.append(", emailAddress=");
        sb.append(this.emailAddress);
        sb.append(", deviceTs=");
        sb.append(this.deviceTs);
        sb.append(", IOTSerialNumber=");
        return l.o(sb, this.IOTSerialNumber, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/OptinConfigJson$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/OptinConfigJson;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<OptinConfigJson> serializer() {
            return OptinConfigJson$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }
}
