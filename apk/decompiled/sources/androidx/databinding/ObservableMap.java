package androidx.databinding;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface ObservableMap<K, V> extends Map<K, V> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class OnMapChangedCallback<T extends ObservableMap<K, V>, K, V> {
        public abstract void a(ObservableMap observableMap);
    }

    void n1(OnMapChangedCallback onMapChangedCallback);

    void t1(OnMapChangedCallback onMapChangedCallback);
}
