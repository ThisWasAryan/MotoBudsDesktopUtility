package defpackage;

import android.content.Context;
import androidx.profileinstaller.ProfileInstaller;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jb implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Context g;

    public /* synthetic */ jb(Context context, int i) {
        this.f = i;
        this.g = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Context context = this.g;
        switch (i) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new jb(context, 1));
                break;
            default:
                ProfileInstaller.b(context, new e1(0), ProfileInstaller.a, false);
                break;
        }
    }
}
