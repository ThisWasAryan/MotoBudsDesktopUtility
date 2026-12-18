package com.motorola.otalib.main.Downloader;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"shared-1.03.035_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ResetSMToGettingDescriptorExceptionHandlerKt {
    public static final DefaultScheduler a;
    public static final ContextScope b;

    static {
        DefaultScheduler defaultScheduler = Dispatchers.a;
        a = defaultScheduler;
        CompletableJob completableJobB = SupervisorKt.b();
        defaultScheduler.getClass();
        b = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultScheduler, completableJobB));
    }
}
