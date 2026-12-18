package kotlinx.coroutines.debug.internal;

import android.annotation.SuppressLint;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.lang.instrument.ClassFileTransformer;
import kotlin.Metadata;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/debug/internal/AgentPremain;", "", "DebugProbesTransformer", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SuppressLint({"all"})
@IgnoreJRERequirement
public final class AgentPremain {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/debug/internal/AgentPremain$DebugProbesTransformer;", "Ljava/lang/instrument/ClassFileTransformer;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class DebugProbesTransformer implements ClassFileTransformer {
    }

    static {
        try {
            String property = System.getProperty("kotlinx.coroutines.debug.enable.creation.stack.trace");
            (property != null ? Boolean.valueOf(Boolean.parseBoolean(property)) : null).getClass();
        } catch (Throwable unused) {
            ConcurrentWeakMap concurrentWeakMap = DebugProbesImpl.a;
        }
    }
}
