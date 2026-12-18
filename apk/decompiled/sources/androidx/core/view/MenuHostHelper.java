package androidx.core.view;

import androidx.core.view.MenuHostHelper;
import androidx.core.view.MenuProvider;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import defpackage.n9;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class MenuHostHelper {
    public final Runnable a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final HashMap c = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LifecycleContainer {
        public final Lifecycle a;
        public n9 b;

        public LifecycleContainer(Lifecycle lifecycle, n9 n9Var) {
            this.a = lifecycle;
            this.b = n9Var;
            lifecycle.a(n9Var);
        }
    }

    public MenuHostHelper(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [n9] */
    public final void a(final MenuProvider menuProvider, LifecycleOwner lifecycleOwner, final Lifecycle.State state) {
        LifecycleRegistry f = lifecycleOwner.getF();
        HashMap map = this.c;
        LifecycleContainer lifecycleContainer = (LifecycleContainer) map.remove(menuProvider);
        if (lifecycleContainer != null) {
            lifecycleContainer.a.c(lifecycleContainer.b);
            lifecycleContainer.b = null;
        }
        map.put(menuProvider, new LifecycleContainer(f, new LifecycleEventObserver() { // from class: n9
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void i(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                MenuHostHelper menuHostHelper = this.f;
                Runnable runnable = menuHostHelper.a;
                CopyOnWriteArrayList copyOnWriteArrayList = menuHostHelper.b;
                Lifecycle.Event.INSTANCE.getClass();
                Lifecycle.State state2 = state;
                Lifecycle.Event eventB = Lifecycle.Event.Companion.b(state2);
                MenuProvider menuProvider2 = menuProvider;
                if (event == eventB) {
                    copyOnWriteArrayList.add(menuProvider2);
                    runnable.run();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    menuHostHelper.b(menuProvider2);
                } else if (event == Lifecycle.Event.Companion.a(state2)) {
                    copyOnWriteArrayList.remove(menuProvider2);
                    runnable.run();
                }
            }
        }));
    }

    public final void b(MenuProvider menuProvider) {
        this.b.remove(menuProvider);
        LifecycleContainer lifecycleContainer = (LifecycleContainer) this.c.remove(menuProvider);
        if (lifecycleContainer != null) {
            lifecycleContainer.a.c(lifecycleContainer.b);
            lifecycleContainer.b = null;
        }
        this.a.run();
    }
}
