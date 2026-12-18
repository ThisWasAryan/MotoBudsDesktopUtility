package com.motorola.otalib.cdsservice.responsedataobjects;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.platform.OTALogger;
import defpackage.l;
import defpackage.t3;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB{\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eB\u008d\u0001\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\r\u0010\u001bR\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR$\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR$\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR$\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001d¨\u0006!"}, d2 = {"Lcom/motorola/otalib/cdsservice/responsedataobjects/ContentResources;", "", "", "proceed", "", "wifiUrl", "", "wifiHeaders", "cellularUrl", "cellularHeaders", "adminApnUrl", "adminApnHeaders", "trackingId", "<init>", "(ZLjava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "", "seen0", "mProceed", "mWifiUrl", "mWifiHeaders", "mCellularUrl", "mCellularHeaders", "mAdminApnUrl", "mAdminApnHeaders", "mTrackingId", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IZLjava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Z", "Ljava/lang/String;", "Ljava/util/Map;", "Companion", "$serializer", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@Serializable
public final class ContentResources {

    @JvmField
    @NotNull
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private Map<String, String> mAdminApnHeaders;

    @Nullable
    private String mAdminApnUrl;

    @Nullable
    private Map<String, String> mCellularHeaders;

    @Nullable
    private String mCellularUrl;
    private boolean mProceed;

    @Nullable
    private String mTrackingId;

    @Nullable
    private Map<String, String> mWifiHeaders;

    @Nullable
    private String mWifiUrl;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/otalib/cdsservice/responsedataobjects/ContentResources$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/otalib/cdsservice/responsedataobjects/ContentResources;", "serializer", "()Lkotlinx/serialization/KSerializer;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<ContentResources> serializer() {
            return ContentResources$$serializer.a;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f;
        $childSerializers = new Lazy[]{null, null, LazyKt.a(lazyThreadSafetyMode, new t3(14)), null, LazyKt.a(lazyThreadSafetyMode, new t3(15)), null, LazyKt.a(lazyThreadSafetyMode, new t3(16)), null};
    }

    public /* synthetic */ ContentResources(int i, boolean z, String str, Map map, String str2, Map map2, String str3, Map map3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        this.mProceed = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.mWifiUrl = null;
        } else {
            this.mWifiUrl = str;
        }
        if ((i & 4) == 0) {
            this.mWifiHeaders = null;
        } else {
            this.mWifiHeaders = map;
        }
        if ((i & 8) == 0) {
            this.mCellularUrl = null;
        } else {
            this.mCellularUrl = str2;
        }
        if ((i & 16) == 0) {
            this.mCellularHeaders = null;
        } else {
            this.mCellularHeaders = map2;
        }
        if ((i & 32) == 0) {
            this.mAdminApnUrl = null;
        } else {
            this.mAdminApnUrl = str3;
        }
        if ((i & 64) == 0) {
            this.mAdminApnHeaders = null;
        } else {
            this.mAdminApnHeaders = map3;
        }
        if ((i & 128) == 0) {
            this.mTrackingId = null;
        } else {
            this.mTrackingId = str4;
        }
    }

    public static final /* synthetic */ void f(ContentResources contentResources, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (compositeEncoder.E(serialDescriptor) || contentResources.mProceed) {
            compositeEncoder.s(serialDescriptor, 0, contentResources.mProceed);
        }
        if (compositeEncoder.E(serialDescriptor) || contentResources.mWifiUrl != null) {
            compositeEncoder.l(serialDescriptor, 1, StringSerializer.a, contentResources.mWifiUrl);
        }
        if (compositeEncoder.E(serialDescriptor) || contentResources.mWifiHeaders != null) {
            compositeEncoder.l(serialDescriptor, 2, (SerializationStrategy) lazyArr[2].getValue(), contentResources.mWifiHeaders);
        }
        if (compositeEncoder.E(serialDescriptor) || contentResources.mCellularUrl != null) {
            compositeEncoder.l(serialDescriptor, 3, StringSerializer.a, contentResources.mCellularUrl);
        }
        if (compositeEncoder.E(serialDescriptor) || contentResources.mCellularHeaders != null) {
            compositeEncoder.l(serialDescriptor, 4, (SerializationStrategy) lazyArr[4].getValue(), contentResources.mCellularHeaders);
        }
        if (compositeEncoder.E(serialDescriptor) || contentResources.mAdminApnUrl != null) {
            compositeEncoder.l(serialDescriptor, 5, StringSerializer.a, contentResources.mAdminApnUrl);
        }
        if (compositeEncoder.E(serialDescriptor) || contentResources.mAdminApnHeaders != null) {
            compositeEncoder.l(serialDescriptor, 6, (SerializationStrategy) lazyArr[6].getValue(), contentResources.mAdminApnHeaders);
        }
        if (!compositeEncoder.E(serialDescriptor) && contentResources.mTrackingId == null) {
            return;
        }
        compositeEncoder.l(serialDescriptor, 7, StringSerializer.a, contentResources.mTrackingId);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMCellularUrl() {
        return this.mCellularUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getMProceed() {
        return this.mProceed;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMTrackingId() {
        return this.mTrackingId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMWifiUrl() {
        return this.mWifiUrl;
    }

    public ContentResources(boolean z, @Nullable String str, @Nullable Map<String, String> map, @Nullable String str2, @Nullable Map<String, String> map2, @Nullable String str3, @Nullable Map<String, String> map3, @Nullable String str4) {
        OTALogger.f(com.motorola.otalib.cdsservice.utils.OTALogger.b("ContentResources"), l.j("Initializing ContentResources for trackingId: ", str4));
        this.mProceed = z;
        this.mWifiUrl = str;
        this.mWifiHeaders = map;
        this.mCellularUrl = str2;
        this.mCellularHeaders = map2;
        this.mAdminApnUrl = str3;
        this.mAdminApnHeaders = map3;
        this.mTrackingId = str4;
    }
}
