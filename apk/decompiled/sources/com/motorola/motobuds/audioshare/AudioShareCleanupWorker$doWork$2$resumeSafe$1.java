package com.motorola.motobuds.audioshare;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.work.ListenableWorker;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class AudioShareCleanupWorker$doWork$2$resumeSafe$1 implements Function3<Throwable, ListenableWorker.Result, CoroutineContext, Unit> {
    public static final AudioShareCleanupWorker$doWork$2$resumeSafe$1 f = new AudioShareCleanupWorker$doWork$2$resumeSafe$1();

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        ((Throwable) obj).getClass();
        ((ListenableWorker.Result) obj2).getClass();
        ((CoroutineContext) obj3).getClass();
        return Unit.a;
    }
}
