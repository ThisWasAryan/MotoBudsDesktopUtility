package defpackage;

import androidx.work.impl.background.systemalarm.DelayMetCommandHandler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f5 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ DelayMetCommandHandler g;

    public /* synthetic */ f5(DelayMetCommandHandler delayMetCommandHandler, int i) {
        this.f = i;
        this.g = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        DelayMetCommandHandler delayMetCommandHandler = this.g;
        switch (i) {
            case 0:
                DelayMetCommandHandler.b(delayMetCommandHandler);
                break;
            default:
                DelayMetCommandHandler.c(delayMetCommandHandler);
                break;
        }
    }
}
