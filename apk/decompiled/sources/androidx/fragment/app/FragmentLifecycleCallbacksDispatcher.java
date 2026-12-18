package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/fragment/app/FragmentLifecycleCallbacksDispatcher;", "", "FragmentLifecycleCallbacksHolder", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class FragmentLifecycleCallbacksDispatcher {
    public final FragmentManager a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder;", "", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class FragmentLifecycleCallbacksHolder {
        public final FragmentManager.FragmentLifecycleCallbacks a;

        public FragmentLifecycleCallbacksHolder(FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks) {
            this.a = fragmentLifecycleCallbacks;
        }
    }

    public FragmentLifecycleCallbacksDispatcher(FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    public final void a(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = this.a.y;
        if (fragment2 != null) {
            fragment2.v().o.a(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = fragmentLifecycleCallbacksHolder.a;
            }
        }
    }

    public final void b(Fragment fragment, boolean z) {
        fragment.getClass();
        FragmentManager fragmentManager = this.a;
        AppCompatActivity appCompatActivity = fragmentManager.w.g;
        Fragment fragment2 = fragmentManager.y;
        if (fragment2 != null) {
            fragment2.v().o.b(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = fragmentLifecycleCallbacksHolder.a;
            }
        }
    }

    public final void c(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = this.a.y;
        if (fragment2 != null) {
            fragment2.v().o.c(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = fragmentLifecycleCallbacksHolder.a;
            }
        }
    }

    public final void d(Fragment fragment, boolean z) {
        fragment.getClass();
        FragmentManager fragmentManager = this.a;
        Fragment fragment2 = fragmentManager.y;
        if (fragment2 != null) {
            fragment2.v().o.d(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                fragmentLifecycleCallbacksHolder.a.a(fragmentManager, fragment);
            }
        }
    }

    public final void e(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = this.a.y;
        if (fragment2 != null) {
            fragment2.v().o.e(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = fragmentLifecycleCallbacksHolder.a;
            }
        }
    }

    public final void f(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = this.a.y;
        if (fragment2 != null) {
            fragment2.v().o.f(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = fragmentLifecycleCallbacksHolder.a;
            }
        }
    }

    public final void g(Fragment fragment, boolean z) {
        fragment.getClass();
        FragmentManager fragmentManager = this.a;
        AppCompatActivity appCompatActivity = fragmentManager.w.g;
        Fragment fragment2 = fragmentManager.y;
        if (fragment2 != null) {
            fragment2.v().o.g(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = fragmentLifecycleCallbacksHolder.a;
            }
        }
    }

    public final void h(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = this.a.y;
        if (fragment2 != null) {
            fragment2.v().o.h(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = fragmentLifecycleCallbacksHolder.a;
            }
        }
    }

    public final void i(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = this.a.y;
        if (fragment2 != null) {
            fragment2.v().o.i(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = fragmentLifecycleCallbacksHolder.a;
            }
        }
    }

    public final void j(Fragment fragment, Bundle bundle, boolean z) {
        fragment.getClass();
        Fragment fragment2 = this.a.y;
        if (fragment2 != null) {
            fragment2.v().o.j(fragment, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = fragmentLifecycleCallbacksHolder.a;
            }
        }
    }

    public final void k(Fragment fragment, boolean z) {
        fragment.getClass();
        FragmentManager fragmentManager = this.a;
        Fragment fragment2 = fragmentManager.y;
        if (fragment2 != null) {
            fragment2.v().o.k(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                fragmentLifecycleCallbacksHolder.a.b(fragmentManager, fragment);
            }
        }
    }

    public final void l(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = this.a.y;
        if (fragment2 != null) {
            fragment2.v().o.l(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = fragmentLifecycleCallbacksHolder.a;
            }
        }
    }

    public final void m(Fragment fragment, View view, Bundle bundle, boolean z) {
        fragment.getClass();
        view.getClass();
        FragmentManager fragmentManager = this.a;
        Fragment fragment2 = fragmentManager.y;
        if (fragment2 != null) {
            fragment2.v().o.m(fragment, view, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                fragmentLifecycleCallbacksHolder.a.c(fragmentManager, fragment, view);
            }
        }
    }

    public final void n(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = this.a.y;
        if (fragment2 != null) {
            fragment2.v().o.n(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.b) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = fragmentLifecycleCallbacksHolder.a;
            }
        }
    }
}
