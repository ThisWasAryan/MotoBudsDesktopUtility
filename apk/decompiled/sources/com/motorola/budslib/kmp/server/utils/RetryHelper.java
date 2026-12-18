package com.motorola.budslib.kmp.server.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.proxy.BudsProxy$retryHelper$1;
import com.motorola.budslib.kmp.server.constant.BudsPacket;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/budslib/kmp/server/utils/RetryHelper;", "", "Companion", "RetryCallback", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class RetryHelper {
    public final CoroutineScope a;
    public final BudsProxy$retryHelper$1 b;
    public Job c;
    public int d = 65535;
    public int e;
    public boolean f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/motorola/budslib/kmp/server/utils/RetryHelper$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "MAX_RETRIES", "I", "", "MAX_RETRY_DELAY_MS", "J", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/server/utils/RetryHelper$RetryCallback;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public interface RetryCallback {
    }

    public RetryHelper(CoroutineScope coroutineScope, BudsProxy$retryHelper$1 budsProxy$retryHelper$1) {
        this.a = coroutineScope;
        this.b = budsProxy$retryHelper$1;
    }

    public final void a(int i) {
        Job job = this.c;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        this.e = 0;
        this.d = i;
        this.f = false;
        this.c = BuildersKt.c(this.a, null, null, new RetryHelper$retry$1(this, null), 3);
    }

    public final void b(int i) {
        if (i != this.d || this.f) {
            return;
        }
        Map map = BudsPacket.PDU.g;
        BudsLogger.a("RetryHelper", "sendResponse received operation [" + BudsPacket.PDU.Companion.a(i) + "]");
        this.f = true;
        Job job = this.c;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        BudsLogger.a("BudsProxy", "onSuccess operation [" + BudsPacket.PDU.Companion.a(this.d) + "]");
    }
}
