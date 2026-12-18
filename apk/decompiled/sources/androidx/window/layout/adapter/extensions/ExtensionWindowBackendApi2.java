package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.util.Consumer;
import androidx.window.core.ConsumerAdapter;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/layout/adapter/extensions/ExtensionWindowBackendApi2;", "Landroidx/window/layout/adapter/extensions/ExtensionWindowBackendApi1;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public class ExtensionWindowBackendApi2 extends ExtensionWindowBackendApi1 {
    public final ReentrantLock g;
    public final LinkedHashMap h;
    public final LinkedHashMap i;

    public ExtensionWindowBackendApi2(WindowLayoutComponent windowLayoutComponent, ConsumerAdapter consumerAdapter) {
        super(windowLayoutComponent, consumerAdapter);
        this.g = new ReentrantLock();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
    }

    @Override // androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi1, androidx.window.layout.adapter.WindowBackend
    public final void a(Consumer consumer) {
        LinkedHashMap linkedHashMap = this.h;
        LinkedHashMap linkedHashMap2 = this.i;
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        try {
            Context context = (Context) linkedHashMap2.get(consumer);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            MulticastConsumerApi2 multicastConsumerApi2 = (MulticastConsumerApi2) linkedHashMap.get(context);
            if (multicastConsumerApi2 == null) {
                reentrantLock.unlock();
                return;
            }
            ReentrantLock reentrantLock2 = multicastConsumerApi2.g;
            reentrantLock2.lock();
            try {
                multicastConsumerApi2.i.remove(consumer);
                reentrantLock2.unlock();
                linkedHashMap2.remove(consumer);
                if (multicastConsumerApi2.i.isEmpty()) {
                    linkedHashMap.remove(context);
                    this.a.removeWindowLayoutInfoListener(multicastConsumerApi2);
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock2.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi1, androidx.window.layout.adapter.WindowBackend
    public final void b(Context context, Executor executor, Consumer consumer) {
        Unit unit;
        LinkedHashMap linkedHashMap = this.h;
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        try {
            MulticastConsumerApi2 multicastConsumerApi2 = (MulticastConsumerApi2) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.i;
            if (multicastConsumerApi2 != null) {
                multicastConsumerApi2.a(consumer);
                linkedHashMap2.put(consumer, context);
                unit = Unit.a;
            } else {
                unit = null;
            }
            if (unit == null) {
                MulticastConsumerApi2 multicastConsumerApi3 = new MulticastConsumerApi2(context);
                linkedHashMap.put(context, multicastConsumerApi3);
                linkedHashMap2.put(consumer, context);
                multicastConsumerApi3.a(consumer);
                this.a.addWindowLayoutInfoListener(context, multicastConsumerApi3);
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
