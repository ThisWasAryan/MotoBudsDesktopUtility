package androidx.databinding;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ObservableField<T> extends BaseObservableField implements Serializable {
    public Object g;

    public ObservableField(Object obj) {
        this.g = obj;
    }

    public final Object d() {
        return this.g;
    }

    public final void e(Object obj) throws Throwable {
        if (obj != this.g) {
            this.g = obj;
            synchronized (this) {
                try {
                    PropertyChangeRegistry propertyChangeRegistry = this.f;
                    if (propertyChangeRegistry == null) {
                        return;
                    }
                    propertyChangeRegistry.c(this, 0, null);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
