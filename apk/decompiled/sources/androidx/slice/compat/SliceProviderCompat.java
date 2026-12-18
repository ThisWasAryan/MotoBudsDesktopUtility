package androidx.slice.compat;

import android.content.ContentProviderClient;
import android.os.Process;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.slice.SliceItemHolder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class SliceProviderCompat {

    /* JADX INFO: renamed from: androidx.slice.compat.SliceProviderCompat$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            Process.sendSignal(Process.myPid(), 3);
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.slice.compat.SliceProviderCompat$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 implements SliceItemHolder.HolderHandler {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ProviderHolder implements AutoCloseable {
        public final ContentProviderClient f;

        public ProviderHolder(ContentProviderClient contentProviderClient) {
            this.f = contentProviderClient;
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            this.f.close();
        }
    }
}
