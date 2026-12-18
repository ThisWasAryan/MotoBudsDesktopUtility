package androidx.transition;

import android.util.Property;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class PathProperty<T> extends Property<T, Float> {
    public float a;

    @Override // android.util.Property
    public final Float get(Object obj) {
        return Float.valueOf(this.a);
    }

    @Override // android.util.Property
    public final void set(Object obj, Float f) {
        this.a = f.floatValue();
        throw null;
    }
}
