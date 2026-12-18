package com.motorola.budslib.kmp.proxy;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.server.constant.BudsPacket;
import com.motorola.budslib.kmp.server.utils.RetryHelper;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/budslib/kmp/proxy/BudsProxy$retryHelper$1", "Lcom/motorola/budslib/kmp/server/utils/RetryHelper$RetryCallback;", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsProxy$retryHelper$1 implements RetryHelper.RetryCallback {
    public final /* synthetic */ BudsProxy a;

    public BudsProxy$retryHelper$1(BudsProxy budsProxy) {
        this.a = budsProxy;
    }

    public final void a(int i, int i2) {
        Map map = BudsPacket.PDU.g;
        BudsLogger.a("BudsProxy", "onTimeout operation [" + BudsPacket.PDU.Companion.a(i2) + "]");
        if (i < 3) {
            BudsProxy budsProxy = this.a;
            if (i2 == 1) {
                budsProxy.q(1, null);
            } else {
                BuildersKt.c(budsProxy.b, budsProxy.x, null, new BudsProxy$sendInitCommands$1(budsProxy, null), 2);
            }
        }
    }
}
