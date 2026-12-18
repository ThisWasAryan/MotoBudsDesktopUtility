package defpackage;

import android.os.CancellationSignal;
import androidx.appfunctions.AppFunctionService;
import androidx.appfunctions.ExtensionsAppFunctionService;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c1 implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Job b;

    public /* synthetic */ c1(Job job, int i) {
        this.a = i;
        this.b = job;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        int i = this.a;
        Job job = this.b;
        switch (i) {
            case 0:
                int i2 = AppFunctionService.g;
                ((JobSupport) job).i(null);
                break;
            default:
                ExtensionsAppFunctionService.Companion companion = ExtensionsAppFunctionService.Companion;
                ((JobSupport) job).i(null);
                break;
        }
    }
}
