package defpackage;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.AndroidComposeView;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ KeyEvent.Callback g;

    public /* synthetic */ m0(KeyEvent.Callback callback, int i) {
        this.f = i;
        this.g = callback;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.f;
        KeyEvent.Callback callback = this.g;
        switch (i) {
            case 0:
                Class cls = AndroidComposeView.C0;
                ((AndroidComposeView) callback).N();
                return;
            default:
                TransparentActivity transparentActivity = (TransparentActivity) callback;
                int i2 = TransparentActivity.d0;
                Rect rect = new Rect();
                transparentActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                int height = transparentActivity.getWindow().getDecorView().getRootView().getHeight();
                int i3 = height - rect.bottom;
                double d = i3;
                double d2 = ((double) height) * 0.15d;
                FrameLayout frameLayout = transparentActivity.T;
                if (d > d2) {
                    if (frameLayout != null) {
                        frameLayout.setTranslationY(-i3);
                        return;
                    } else {
                        Intrinsics.f("contentContainer");
                        throw null;
                    }
                }
                if (frameLayout != null) {
                    frameLayout.setTranslationY(0.0f);
                    return;
                } else {
                    Intrinsics.f("contentContainer");
                    throw null;
                }
        }
    }
}
