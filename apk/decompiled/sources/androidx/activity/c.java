package androidx.activity;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ c(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                ComponentActivity.ReportFullyDrawnExecutorImpl reportFullyDrawnExecutorImpl = (ComponentActivity.ReportFullyDrawnExecutorImpl) obj;
                Runnable runnable = reportFullyDrawnExecutorImpl.g;
                if (runnable != null) {
                    runnable.run();
                    reportFullyDrawnExecutorImpl.g = null;
                    return;
                }
                return;
            default:
                FullyDrawnReporter fullyDrawnReporter = (FullyDrawnReporter) obj;
                synchronized (fullyDrawnReporter.c) {
                    fullyDrawnReporter.e = false;
                    if (fullyDrawnReporter.d == 0 && !fullyDrawnReporter.f) {
                        ((ComponentActivity$fullyDrawnReporter$2.AnonymousClass1) fullyDrawnReporter.b).invoke();
                        fullyDrawnReporter.a();
                    }
                    break;
                }
                return;
        }
    }
}
