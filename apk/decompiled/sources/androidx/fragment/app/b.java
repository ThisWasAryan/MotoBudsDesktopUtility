package androidx.fragment.app;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ Fragment f;

    public /* synthetic */ b(Fragment fragment) {
        this.f = fragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Fragment fragment = this.f;
        FragmentViewLifecycleOwner fragmentViewLifecycleOwner = fragment.Z;
        fragmentViewLifecycleOwner.k.a(fragment.i);
        fragment.i = null;
    }
}
