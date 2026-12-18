package defpackage;

import androidx.activity.ComponentActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g4 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ ComponentActivity g;

    public /* synthetic */ g4(ComponentActivity componentActivity, int i) {
        this.f = i;
        this.g = componentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        ComponentActivity componentActivity = this.g;
        switch (i) {
            case 0:
                int i2 = ComponentActivity.y;
                componentActivity.invalidateOptionsMenu();
                return;
            default:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!Intrinsics.a(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e2) {
                    if (!Intrinsics.a(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
        }
    }
}
