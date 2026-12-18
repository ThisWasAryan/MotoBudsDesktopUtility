package io.ktor.util.debug;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.v5;
import java.lang.management.ManagementFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/debug/IntellijIdeaDebugDetector;", "", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class IntellijIdeaDebugDetector {
    public static final Lazy a = LazyKt.b(new v5(20));

    public static final boolean a() {
        try {
            return StringsKt.m(ManagementFactory.getRuntimeMXBean().getInputArguments().toString(), "jdwp", false);
        } catch (Throwable unused) {
            return false;
        }
    }
}
