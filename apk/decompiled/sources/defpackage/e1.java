package defpackage;

import androidx.arch.core.executor.ArchTaskExecutor;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e1 implements Executor {
    public final /* synthetic */ int f;

    public /* synthetic */ e1(int i) {
        this.f = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f) {
            case 0:
                runnable.run();
                break;
            case 1:
                ArchTaskExecutor.a().a.b.execute(runnable);
                break;
            default:
                String str = BudsDetailedInfoActivity.t0;
                runnable.run();
                break;
        }
    }
}
