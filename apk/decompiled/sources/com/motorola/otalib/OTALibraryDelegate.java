package com.motorola.otalib;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.main.PublicUtilityMethods;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/OTALibraryDelegate;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public interface OTALibraryDelegate {
    void a(PublicUtilityMethods.OtaState otaState);

    void b(String str, String str2, boolean z);

    void c(long j);
}
