package com.motorola.motobuds.audioshare;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.hilt.work.HiltWorker;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.motorola.bluetooth.services.compat.BroadcastMetadataCompat;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltWorker
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/motorola/motobuds/audioshare/AudioShareCleanupWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AudioShareCleanupWorker extends CoroutineWorker {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/motobuds/audioshare/AudioShareCleanupWorker$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "BIND_TIMEOUT_MS", "J", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @AssistedInject
    public AudioShareCleanupWorker(@Assisted @NotNull Context context, @Assisted @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    public static final void c(CancellableContinuationImpl cancellableContinuationImpl, ListenableWorker.Result result) {
        if (cancellableContinuationImpl.v()) {
            cancellableContinuationImpl.p(result, AudioShareCleanupWorker$doWork$2$resumeSafe$1.f);
        }
    }

    @Override // androidx.work.CoroutineWorker
    public final Object b(Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
        cancellableContinuationImpl.r();
        Context context = this.a;
        context.getClass();
        final AudioShareClient audioShareClientA = AudioShareClient.n.a(context);
        if (audioShareClientA.d != null) {
            Log.d("AudioShareCleanupWorker", "Service already connected");
            try {
                if (audioShareClientA.d()) {
                    Log.w("AudioShareCleanupWorker", "Stopping AudioShare (already connected)");
                    audioShareClientA.h("AudioShareCleanupWorker");
                }
                c(cancellableContinuationImpl, ListenableWorker.Result.a());
            } catch (Exception unused) {
                c(cancellableContinuationImpl, new ListenableWorker.Result.Failure());
            }
        } else {
            Log.d("AudioShareCleanupWorker", "Service not connected, binding");
            audioShareClientA.g(new AudioShareClient.Listener() { // from class: com.motorola.motobuds.audioshare.AudioShareCleanupWorker$doWork$2$listener$1
                @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
                public final void f(boolean z) {
                    e3.A("Service connected via callback, AudioShare=", "AudioShareCleanupWorker", z);
                    CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                    BuildersKt.c(CoroutineScopeKt.a(cancellableContinuationImpl2.j), null, null, new AudioShareCleanupWorker$doWork$2$listener$1$isAudioSharingRunning$1(z, audioShareClientA, cancellableContinuationImpl2, null), 3);
                }

                @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
                public final void c() {
                }

                @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
                public final void e() {
                }

                @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
                public final void i() {
                }

                @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
                public final void h(int i) {
                }

                @Override // com.motorola.motobuds.audioshare.AudioShareClient.Listener
                public final void b(int i, BroadcastMetadataCompat broadcastMetadataCompat) {
                }
            });
            audioShareClientA.b();
            BuildersKt.c(CoroutineScopeKt.a(cancellableContinuationImpl.j), null, null, new AudioShareCleanupWorker$doWork$2$1(cancellableContinuationImpl, audioShareClientA, null), 3);
            cancellableContinuationImpl.t(new Function1<Throwable, Unit>() { // from class: com.motorola.motobuds.audioshare.AudioShareCleanupWorker$doWork$2$2
                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj) {
                    Log.w("AudioShareCleanupWorker", "Worker cancelled");
                    AudioShareClient audioShareClient = audioShareClientA;
                    audioShareClient.g(null);
                    audioShareClient.i();
                    return Unit.a;
                }
            });
        }
        Object objQ = cancellableContinuationImpl.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        return objQ;
    }
}
