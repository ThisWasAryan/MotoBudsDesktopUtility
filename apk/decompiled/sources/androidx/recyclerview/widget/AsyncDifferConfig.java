package androidx.recyclerview.widget;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class AsyncDifferConfig<T> {
    public final Executor a;
    public final DiffUtil.ItemCallback b;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder<T> {
        public static final Object b = new Object();
        public static ExecutorService c;
        public Executor a;
    }

    public AsyncDifferConfig(Executor executor, DiffUtil.ItemCallback itemCallback) {
        this.a = executor;
        this.b = itemCallback;
    }
}
