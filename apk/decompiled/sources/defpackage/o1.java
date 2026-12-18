package defpackage;

import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.motorola.motobuds.audioshare.AudioShareClient;
import com.motorola.motobuds.audioshare.AudioShareClient$mCallback$1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o1 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    public /* synthetic */ o1(AudioShareClient audioShareClient, int i, int i2) {
        this.f = 0;
        this.h = audioShareClient;
        this.g = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        int i2 = this.g;
        Object obj = this.h;
        switch (i) {
            case 0:
                int i3 = AudioShareClient$mCallback$1.l;
                AudioShareClient.Listener listener = ((AudioShareClient) obj).a;
                if (listener != null) {
                    listener.h(i2);
                }
                break;
            case 1:
                ((ResourcesCompat.FontCallback) obj).b(i2);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                View view = (View) sideSheetBehavior.u.get();
                if (view != null) {
                    sideSheetBehavior.A(view, i2, false);
                }
                break;
        }
    }

    public /* synthetic */ o1(int i, int i2, Object obj) {
        this.f = i2;
        this.h = obj;
        this.g = i;
    }
}
