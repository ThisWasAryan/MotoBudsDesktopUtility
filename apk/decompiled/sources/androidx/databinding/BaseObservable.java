package androidx.databinding;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class BaseObservable implements Observable {
    public transient PropertyChangeRegistry f;

    @Override // androidx.databinding.Observable
    public final void a(Observable.OnPropertyChangedCallback onPropertyChangedCallback) {
        synchronized (this) {
            try {
                if (this.f == null) {
                    this.f = new PropertyChangeRegistry();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f.a(onPropertyChangedCallback);
    }

    public final void c(int i) throws Throwable {
        synchronized (this) {
            try {
                PropertyChangeRegistry propertyChangeRegistry = this.f;
                if (propertyChangeRegistry == null) {
                    return;
                }
                propertyChangeRegistry.c(this, i, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.Observable
    public final void j(Observable.OnPropertyChangedCallback onPropertyChangedCallback) {
        synchronized (this) {
            try {
                PropertyChangeRegistry propertyChangeRegistry = this.f;
                if (propertyChangeRegistry == null) {
                    return;
                }
                propertyChangeRegistry.h(onPropertyChangedCallback);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
