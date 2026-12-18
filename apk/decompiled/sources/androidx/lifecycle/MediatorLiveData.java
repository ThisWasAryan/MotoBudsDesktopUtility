package androidx.lifecycle;

import androidx.arch.core.internal.SafeIterableMap;
import defpackage.h9;
import defpackage.j;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MediatorLiveData<T> extends MutableLiveData<T> {
    public SafeIterableMap l = new SafeIterableMap();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Source<V> implements Observer<V> {
        public final LiveData f;
        public final Observer g;
        public int h = -1;

        public Source(LiveData liveData, Observer observer) {
            this.f = liveData;
            this.g = observer;
        }

        @Override // androidx.lifecycle.Observer
        public final void e(Object obj) {
            int i = this.h;
            int i2 = this.f.g;
            if (i != i2) {
                this.h = i2;
                this.g.e(obj);
            }
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void g() {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            Source source = (Source) ((Map.Entry) it.next()).getValue();
            source.f.f(source);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void h() {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            Source source = (Source) ((Map.Entry) it.next()).getValue();
            source.f.j(source);
        }
    }

    public final void l(LiveData liveData, Observer observer) {
        if (liveData == null) {
            h9.l("source cannot be null");
            return;
        }
        Source source = new Source(liveData, observer);
        Source source2 = (Source) this.l.c(liveData, source);
        if (source2 != null && source2.g != observer) {
            j.x("This source was already added with the different observer");
        } else if (source2 == null && this.c > 0) {
            liveData.f(source);
        }
    }
}
