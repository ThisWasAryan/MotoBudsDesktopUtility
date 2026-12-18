package androidx.databinding;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface ObservableList<T> extends List<T> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class OnListChangedCallback<T extends ObservableList> {
        public abstract void a(ObservableList observableList);

        public abstract void e(ObservableList observableList);

        public abstract void f(ObservableList observableList);

        public abstract void g(ObservableList observableList);

        public abstract void h(ObservableList observableList);
    }

    void F(OnListChangedCallback onListChangedCallback);

    void i1(OnListChangedCallback onListChangedCallback);
}
