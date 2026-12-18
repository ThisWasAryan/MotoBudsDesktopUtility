package androidx.compose.ui.platform;

import android.view.Choreographer;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"androidx/compose/ui/platform/AndroidUiDispatcher$dispatchCallback$1", "Landroid/view/Choreographer$FrameCallback;", "Ljava/lang/Runnable;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidUiDispatcher$dispatchCallback$1 implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ AndroidUiDispatcher f;

    public AndroidUiDispatcher$dispatchCallback$1(AndroidUiDispatcher androidUiDispatcher) {
        this.f = androidUiDispatcher;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f.i.removeCallbacks(this);
        AndroidUiDispatcher.T0(this.f);
        AndroidUiDispatcher androidUiDispatcher = this.f;
        synchronized (androidUiDispatcher.j) {
            if (androidUiDispatcher.o) {
                androidUiDispatcher.o = false;
                ArrayList arrayList = androidUiDispatcher.l;
                androidUiDispatcher.l = androidUiDispatcher.m;
                androidUiDispatcher.m = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        AndroidUiDispatcher.T0(this.f);
        AndroidUiDispatcher androidUiDispatcher = this.f;
        synchronized (androidUiDispatcher.j) {
            if (androidUiDispatcher.l.isEmpty()) {
                androidUiDispatcher.h.removeFrameCallback(this);
                androidUiDispatcher.o = false;
            }
        }
    }
}
