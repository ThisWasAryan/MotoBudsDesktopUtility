package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y8 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ AtomicBoolean g;

    public /* synthetic */ y8(AtomicBoolean atomicBoolean, int i) {
        this.f = i;
        this.g = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        AtomicBoolean atomicBoolean = this.g;
        switch (i) {
            case 0:
                atomicBoolean.set(true);
                break;
            default:
                atomicBoolean.set(true);
                break;
        }
    }
}
