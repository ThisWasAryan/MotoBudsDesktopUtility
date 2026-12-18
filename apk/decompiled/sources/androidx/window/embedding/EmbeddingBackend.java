package androidx.window.embedding;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/window/embedding/EmbeddingBackend;", "", "Companion", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@RestrictTo
public interface EmbeddingBackend {
    public static final Companion a = Companion.a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/EmbeddingBackend$Companion;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
        public static final Function1 b = null;

        public static ExtensionEmbeddingBackend a(Context context) {
            context.getClass();
            ExtensionEmbeddingBackend extensionEmbeddingBackend = ExtensionEmbeddingBackend.h;
            if (ExtensionEmbeddingBackend.h == null) {
                ReentrantLock reentrantLock = ExtensionEmbeddingBackend.i;
                reentrantLock.lock();
                try {
                    if (ExtensionEmbeddingBackend.h == null) {
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        ExtensionEmbeddingBackend.h = new ExtensionEmbeddingBackend(applicationContext, ExtensionEmbeddingBackend.Companion.a(applicationContext));
                    }
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            ExtensionEmbeddingBackend extensionEmbeddingBackend2 = ExtensionEmbeddingBackend.h;
            extensionEmbeddingBackend2.getClass();
            return extensionEmbeddingBackend2;
        }
    }
}
