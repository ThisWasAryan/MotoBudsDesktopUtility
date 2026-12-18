package defpackage;

import com.google.firebase.installations.FirebaseInstallations;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g6 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ FirebaseInstallations g;

    public /* synthetic */ g6(FirebaseInstallations firebaseInstallations, int i) {
        this.f = i;
        this.g = firebaseInstallations;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        FirebaseInstallations firebaseInstallations = this.g;
        switch (i) {
            case 0:
                Object obj = FirebaseInstallations.m;
                firebaseInstallations.b();
                break;
            default:
                Object obj2 = FirebaseInstallations.m;
                firebaseInstallations.b();
                break;
        }
    }
}
