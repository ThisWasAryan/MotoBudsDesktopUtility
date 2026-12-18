package com.motorola.motobuds;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.dfulib.sdk.OTAStatus;
import com.motorola.dfulib.sdk.OTATask;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/KmpOtaTaskAdapter;", "Lcom/motorola/dfulib/sdk/OTATask;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class KmpOtaTaskAdapter implements OTATask {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[OTAStatus.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OTAStatus oTAStatus = OTAStatus.f;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OTAStatus oTAStatus2 = OTAStatus.f;
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OTAStatus oTAStatus3 = OTAStatus.f;
                iArr[4] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OTAStatus oTAStatus4 = OTAStatus.f;
                iArr[5] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OTAStatus oTAStatus5 = OTAStatus.f;
                iArr[6] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OTAStatus oTAStatus6 = OTAStatus.f;
                iArr[7] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                OTAStatus oTAStatus7 = OTAStatus.f;
                iArr[8] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                OTAStatus oTAStatus8 = OTAStatus.f;
                iArr[10] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                OTAStatus oTAStatus9 = OTAStatus.f;
                iArr[9] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    @Override // com.motorola.dfulib.sdk.OTATask
    public final boolean a(boolean z) {
        throw null;
    }

    @Override // com.motorola.dfulib.sdk.OTATask
    public final void b() {
        throw null;
    }
}
