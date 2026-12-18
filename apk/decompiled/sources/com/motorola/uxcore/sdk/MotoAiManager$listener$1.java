package com.motorola.uxcore.sdk;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/uxcore/sdk/MotoAiManager$listener$1", "Lcom/motorola/uxcore/sdk/MotoAiServiceClient$MotoAiServiceListener;", "moto_ai_sdk-8.02.0090_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class MotoAiManager$listener$1 implements MotoAiServiceClient.MotoAiServiceListener {
    public final /* synthetic */ MotoAiManager a;

    public MotoAiManager$listener$1(MotoAiManager motoAiManager) {
        this.a = motoAiManager;
    }

    public final void a(long j, String str) {
        str.getClass();
        Log.d("AI_M_M", "updateServiceStatus. requestId: " + j + ", message: " + str);
        MotoAiManager motoAiManager = this.a;
        motoAiManager.g = false;
        motoAiManager.a(j, str);
    }
}
