package com.motorola.metrics.models;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.p9;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/OperatingSystem;", "", "Companion", "Android", "AndroidCN", "iOS", "iOSCN", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final class OperatingSystem {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperatingSystem[] $VALUES;

    @NotNull
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;
    public static final OperatingSystem Android;
    public static final OperatingSystem AndroidCN;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final OperatingSystem iOS;
    public static final OperatingSystem iOSCN;

    static {
        OperatingSystem operatingSystem = new OperatingSystem("Android", 0);
        Android = operatingSystem;
        OperatingSystem operatingSystem2 = new OperatingSystem("AndroidCN", 1);
        AndroidCN = operatingSystem2;
        OperatingSystem operatingSystem3 = new OperatingSystem("iOS", 2);
        iOS = operatingSystem3;
        OperatingSystem operatingSystem4 = new OperatingSystem("iOSCN", 3);
        iOSCN = operatingSystem4;
        OperatingSystem[] operatingSystemArr = {operatingSystem, operatingSystem2, operatingSystem3, operatingSystem4};
        $VALUES = operatingSystemArr;
        $ENTRIES = EnumEntriesKt.a(operatingSystemArr);
        INSTANCE = new Companion(0);
        $cachedSerializer$delegate = LazyKt.a(LazyThreadSafetyMode.f, new p9(9));
    }

    public static OperatingSystem valueOf(String str) {
        return (OperatingSystem) Enum.valueOf(OperatingSystem.class, str);
    }

    public static OperatingSystem[] values() {
        return (OperatingSystem[]) $VALUES.clone();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/motorola/metrics/models/OperatingSystem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/metrics/models/OperatingSystem;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @NotNull
        public final KSerializer<OperatingSystem> serializer() {
            return (KSerializer) OperatingSystem.$cachedSerializer$delegate.getValue();
        }

        private Companion() {
        }
    }
}
