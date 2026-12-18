package androidx.window.embedding;

import android.util.ArrayMap;
import androidx.annotation.VisibleForTesting;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.WindowSdkExtensions;
import androidx.window.WindowSdkExtensionsDecorator;
import androidx.window.embedding.ActivityWindowInfoCallbackController;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.extensions.embedding.EmbeddedActivityWindowInfo;
import androidx.window.reflection.Consumer2;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/ActivityWindowInfoCallbackController;", "", "CallbackWrapper", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@RequiresWindowSdkExtension
public class ActivityWindowInfoCallbackController {
    public final ReentrantLock a = new ReentrantLock();
    public final ArrayMap b = new ArrayMap();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ActivityWindowInfoCallbackController$CallbackWrapper;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @VisibleForTesting
    public final class CallbackWrapper {
        public final void a(androidx.window.extensions.embedding.EmbeddedActivityWindowInfo embeddedActivityWindowInfo) {
            embeddedActivityWindowInfo.getClass();
            embeddedActivityWindowInfo.getActivity().getClass();
            throw null;
        }
    }

    public ActivityWindowInfoCallbackController(ActivityEmbeddingComponent activityEmbeddingComponent) {
        WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
        WindowSdkExtensions.Companion.a().a(6);
        new Consumer2() { // from class: m
            @Override // androidx.window.reflection.Consumer2
            public final void accept(Object obj) {
                ActivityWindowInfoCallbackController activityWindowInfoCallbackController = this.f;
                EmbeddedActivityWindowInfo embeddedActivityWindowInfo = (EmbeddedActivityWindowInfo) obj;
                embeddedActivityWindowInfo.getClass();
                ReentrantLock reentrantLock = activityWindowInfoCallbackController.a;
                reentrantLock.lock();
                try {
                    Iterator it = activityWindowInfoCallbackController.b.values().iterator();
                    if (it.hasNext()) {
                        ((ActivityWindowInfoCallbackController.CallbackWrapper) it.next()).a(embeddedActivityWindowInfo);
                        throw null;
                    }
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
        };
    }
}
