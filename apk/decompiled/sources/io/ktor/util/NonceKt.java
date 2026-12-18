package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class NonceKt {
    public static final Logger a = LoggerFactory.b("io.ktor.util.random");
    public static final List b = kotlin.collections.CollectionsKt.H("NativePRNGNonBlocking", "WINDOWS-PRNG", "DRBG");
    public static final int c = a(30000, "reseed-period");
    public static final int d = a(64, "nonce.buffer-size");
    public static final int e = a(256, "reseed-bytes");
    public static final int f = a(4, "insecure-factor");
    public static final BufferedChannel g = ChannelKt.a(a(128, "nonce.channel-size"), 6, null);
    public static final Job h;

    static {
        CoroutineName coroutineName = new CoroutineName("nonce-generator");
        DefaultScheduler defaultScheduler = Dispatchers.a;
        NonCancellable nonCancellable = NonCancellable.g;
        defaultScheduler.getClass();
        h = BuildersKt.b(GlobalScope.f, CoroutineContext.Element.DefaultImpls.c(defaultScheduler, nonCancellable).G(coroutineName), CoroutineStart.g, new NonceKt$nonceGeneratorJob$1(2, null));
    }

    public static final int a(int i, String str) {
        String property = System.getProperty("io.ktor.random.secure.".concat(str), null);
        if (property != null) {
            try {
                return Integer.parseInt(property);
            } catch (NumberFormatException unused) {
                a.i(e3.m("Invalid integer '", property, "' for property io.ktor.random.secure.", str, ", falling back to default"));
            }
        }
        return i;
    }
}
