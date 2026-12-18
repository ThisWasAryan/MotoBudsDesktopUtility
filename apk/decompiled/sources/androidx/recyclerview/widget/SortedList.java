package androidx.recyclerview.widget;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class SortedList<T> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class BatchedCallback<T2> extends Callback<T2> {
        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void a(int i, int i2) {
            throw null;
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void b(int i, int i2) {
            throw null;
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void c(int i, int i2) {
            throw null;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            throw null;
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
        public final void d(int i, int i2, Object obj) {
            throw null;
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        public final void e() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Callback<T2> implements Comparator<T2>, ListUpdateCallback {
        public void d(int i, int i2, Object obj) {
            e();
            throw null;
        }

        public abstract void e();
    }
}
