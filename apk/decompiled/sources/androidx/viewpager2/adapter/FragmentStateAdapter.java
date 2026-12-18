package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.collection.ArraySet;
import androidx.collection.IndexBasedArrayIterator;
import androidx.collection.LongSparseArray;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.lenovo.quantum.sdk.windows.NamedPipeClient;
import com.motorola.motobuds.ui.fragment.GestureControlsFragment;
import defpackage.e3;
import defpackage.j;
import defpackage.yb;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentStateAdapter extends RecyclerView.Adapter<FragmentViewHolder> implements StatefulAdapter {
    public final Lifecycle c;
    public final FragmentManager d;
    public FragmentMaxLifecycleEnforcer h;
    public final LongSparseArray e = new LongSparseArray((Object) null);
    public final LongSparseArray f = new LongSparseArray((Object) null);
    public final LongSparseArray g = new LongSparseArray((Object) null);
    public boolean i = false;
    public boolean j = false;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void b() {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void c(int i, int i2, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void d(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void e(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void f(int i, int i2) {
            a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class FragmentMaxLifecycleEnforcer {
        public ViewPager2.OnPageChangeCallback a;
        public RecyclerView.AdapterDataObserver b;
        public LifecycleEventObserver c;
        public ViewPager2 d;
        public long e = -1;

        public FragmentMaxLifecycleEnforcer() {
        }

        public static ViewPager2 a(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            j.k(parent, "Expected ViewPager2 instance. Got: ");
            return null;
        }

        public final void b(boolean z) {
            int currentItem;
            Fragment fragment;
            FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
            LongSparseArray longSparseArray = fragmentStateAdapter.e;
            FragmentManager fragmentManager = fragmentStateAdapter.d;
            if (fragmentManager.U() || this.d.getScrollState() != 0 || longSparseArray.h() || fragmentStateAdapter.e() == 0 || (currentItem = this.d.getCurrentItem()) >= fragmentStateAdapter.e()) {
                return;
            }
            long j = currentItem;
            if ((j != this.e || z) && (fragment = (Fragment) longSparseArray.c(j)) != null && fragment.D()) {
                this.e = j;
                FragmentTransaction fragmentTransactionD = fragmentManager.d();
                Fragment fragment2 = null;
                for (int i = 0; i < longSparseArray.l(); i++) {
                    long jI = longSparseArray.i(i);
                    Fragment fragment3 = (Fragment) longSparseArray.m(i);
                    if (fragment3.D()) {
                        if (jI != this.e) {
                            fragmentTransactionD.j(fragment3, Lifecycle.State.i);
                        } else {
                            fragment2 = fragment3;
                        }
                        fragment3.i0(jI == this.e);
                    }
                }
                if (fragment2 != null) {
                    fragmentTransactionD.j(fragment2, Lifecycle.State.j);
                }
                if (fragmentTransactionD.g()) {
                    return;
                }
                fragmentTransactionD.e();
            }
        }
    }

    public FragmentStateAdapter(FragmentManager fragmentManager, Lifecycle lifecycle) {
        this.d = fragmentManager;
        this.c = lifecycle;
        u(true);
    }

    public static void w(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            j.m("Design assumption violated.");
            return;
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public final Long A(int i) {
        int i2 = 0;
        Long lValueOf = null;
        while (true) {
            LongSparseArray longSparseArray = this.g;
            if (i2 >= longSparseArray.l()) {
                return lValueOf;
            }
            if (((Integer) longSparseArray.m(i2)).intValue() == i) {
                if (lValueOf != null) {
                    j.m("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                    return null;
                }
                lValueOf = Long.valueOf(longSparseArray.i(i2));
            }
            i2++;
        }
    }

    public final void B(final FragmentViewHolder fragmentViewHolder) {
        final Fragment fragment = (Fragment) this.e.c(fragmentViewHolder.e);
        if (fragment == null) {
            j.m("Design assumption violated.");
            return;
        }
        final FrameLayout frameLayout = (FrameLayout) fragmentViewHolder.a;
        View view = fragment.O;
        if (!fragment.D() && view != null) {
            j.m("Design assumption violated.");
            return;
        }
        boolean zD = fragment.D();
        FragmentManager fragmentManager = this.d;
        if (zD && view == null) {
            fragmentManager.c0(new FragmentManager.FragmentLifecycleCallbacks(this) { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.3
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void c(FragmentManager fragmentManager2, Fragment fragment2, View view2) {
                    if (fragment2 == fragment) {
                        fragmentManager2.s0(this);
                        FragmentStateAdapter.w(view2, frameLayout);
                    }
                }
            });
            return;
        }
        if (fragment.D() && view.getParent() != null) {
            if (view.getParent() != frameLayout) {
                w(view, frameLayout);
                return;
            }
            return;
        }
        if (fragment.D()) {
            w(view, frameLayout);
            return;
        }
        if (fragmentManager.U()) {
            if (fragmentManager.J) {
                return;
            }
            this.c.a(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void i(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
                    if (fragmentStateAdapter.d.U()) {
                        return;
                    }
                    lifecycleOwner.getK().c(this);
                    FragmentViewHolder fragmentViewHolder2 = fragmentViewHolder;
                    FrameLayout frameLayout2 = (FrameLayout) fragmentViewHolder2.a;
                    WeakHashMap weakHashMap = ViewCompat.a;
                    if (frameLayout2.isAttachedToWindow()) {
                        fragmentStateAdapter.B(fragmentViewHolder2);
                    }
                }
            });
            return;
        }
        fragmentManager.c0(new FragmentManager.FragmentLifecycleCallbacks(this) { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.3
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void c(FragmentManager fragmentManager2, Fragment fragment2, View view2) {
                if (fragment2 == fragment) {
                    fragmentManager2.s0(this);
                    FragmentStateAdapter.w(view2, frameLayout);
                }
            }
        });
        FragmentTransaction fragmentTransactionD = fragmentManager.d();
        fragmentTransactionD.f(0, fragment, "f" + fragmentViewHolder.e, 1);
        fragmentTransactionD.j(fragment, Lifecycle.State.i);
        fragmentTransactionD.e();
        this.h.b(false);
    }

    public final void C(long j) {
        ViewParent parent;
        LongSparseArray longSparseArray = this.e;
        Fragment fragment = (Fragment) longSparseArray.c(j);
        if (fragment == null) {
            return;
        }
        View view = fragment.O;
        if (view != null && (parent = view.getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean zX = x(j);
        LongSparseArray longSparseArray2 = this.f;
        if (!zX) {
            longSparseArray2.k(j);
        }
        if (!fragment.D()) {
            longSparseArray.k(j);
            return;
        }
        FragmentManager fragmentManager = this.d;
        if (fragmentManager.U()) {
            this.j = true;
            return;
        }
        if (fragment.D() && x(j)) {
            longSparseArray2.j(j, fragmentManager.j0(fragment));
        }
        FragmentTransaction fragmentTransactionD = fragmentManager.d();
        fragmentTransactionD.h(fragment);
        fragmentTransactionD.e();
        longSparseArray.k(j);
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    public final Bundle a() {
        LongSparseArray longSparseArray = this.e;
        int iL = longSparseArray.l();
        LongSparseArray longSparseArray2 = this.f;
        Bundle bundle = new Bundle(longSparseArray2.l() + iL);
        for (int i = 0; i < longSparseArray.l(); i++) {
            long jI = longSparseArray.i(i);
            Fragment fragment = (Fragment) longSparseArray.c(jI);
            if (fragment != null && fragment.D()) {
                String strF = e3.f(jI, "f#");
                FragmentManager fragmentManager = this.d;
                fragmentManager.getClass();
                if (fragment.z != fragmentManager) {
                    fragmentManager.r0(new IllegalStateException(e3.k("Fragment ", fragment, " is not currently in the FragmentManager")));
                    throw null;
                }
                bundle.putString(strF, fragment.k);
            }
        }
        for (int i2 = 0; i2 < longSparseArray2.l(); i2++) {
            long jI2 = longSparseArray2.i(i2);
            if (x(jI2)) {
                bundle.putParcelable(e3.f(jI2, "s#"), (Parcelable) longSparseArray2.c(jI2));
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    public final void b(Parcelable parcelable) {
        LongSparseArray longSparseArray = this.f;
        if (longSparseArray.h()) {
            LongSparseArray longSparseArray2 = this.e;
            if (longSparseArray2.h()) {
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(getClass().getClassLoader());
                }
                for (String str : bundle.keySet()) {
                    if (str.startsWith("f#") && str.length() > 2) {
                        longSparseArray2.j(Long.parseLong(str.substring(2)), this.d.K(str, bundle));
                    } else {
                        if (!str.startsWith("s#") || str.length() <= 2) {
                            j.x("Unexpected key in savedState: ".concat(str));
                            return;
                        }
                        long j = Long.parseLong(str.substring(2));
                        Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                        if (x(j)) {
                            longSparseArray.j(j, savedState);
                        }
                    }
                }
                if (longSparseArray2.h()) {
                    return;
                }
                this.j = true;
                this.i = true;
                z();
                final Handler handler = new Handler(Looper.getMainLooper());
                final Runnable runnable = new Runnable() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
                        fragmentStateAdapter.i = false;
                        fragmentStateAdapter.z();
                    }
                };
                this.c.a(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.5
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void i(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            handler.removeCallbacks(runnable);
                            lifecycleOwner.getK().c(this);
                        }
                    }
                });
                handler.postDelayed(runnable, NamedPipeClient.JOB_ID_TIMEOUT);
                return;
            }
        }
        j.m("Expected the adapter to be 'fresh' while restoring state.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long f(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void m(RecyclerView recyclerView) {
        if (this.h != null) {
            yb.g();
            return;
        }
        final FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.h = fragmentMaxLifecycleEnforcer;
        ViewPager2 viewPager2A = FragmentMaxLifecycleEnforcer.a(recyclerView);
        fragmentMaxLifecycleEnforcer.d = viewPager2A;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = new ViewPager2.OnPageChangeCallback() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void a(int i) {
                FragmentMaxLifecycleEnforcer.this.b(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void c(int i) {
                FragmentMaxLifecycleEnforcer.this.b(false);
            }
        };
        fragmentMaxLifecycleEnforcer.a = onPageChangeCallback;
        viewPager2A.b(onPageChangeCallback);
        DataSetChangeObserver dataSetChangeObserver = new DataSetChangeObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.2
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void a() {
                FragmentMaxLifecycleEnforcer.this.b(true);
            }
        };
        fragmentMaxLifecycleEnforcer.b = dataSetChangeObserver;
        t(dataSetChangeObserver);
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void i(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                FragmentMaxLifecycleEnforcer.this.b(false);
            }
        };
        fragmentMaxLifecycleEnforcer.c = lifecycleEventObserver;
        this.c.a(lifecycleEventObserver);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void n(RecyclerView.ViewHolder viewHolder, int i) {
        Bundle bundle;
        final FragmentViewHolder fragmentViewHolder = (FragmentViewHolder) viewHolder;
        long j = fragmentViewHolder.e;
        final FrameLayout frameLayout = (FrameLayout) fragmentViewHolder.a;
        int id = frameLayout.getId();
        Long lA = A(id);
        LongSparseArray longSparseArray = this.g;
        if (lA != null && lA.longValue() != j) {
            C(lA.longValue());
            longSparseArray.k(lA.longValue());
        }
        longSparseArray.j(j, Integer.valueOf(id));
        long j2 = i;
        LongSparseArray longSparseArray2 = this.e;
        if (longSparseArray2.f(j2) < 0) {
            GestureControlsFragment gestureControlsFragmentY = y(i);
            Fragment.SavedState savedState = (Fragment.SavedState) this.f.c(j2);
            if (gestureControlsFragmentY.z != null) {
                j.m("Fragment already added");
                return;
            }
            if (savedState == null || (bundle = savedState.f) == null) {
                bundle = null;
            }
            gestureControlsFragmentY.g = bundle;
            longSparseArray2.j(j2, gestureControlsFragmentY);
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        if (frameLayout.isAttachedToWindow()) {
            if (frameLayout.getParent() != null) {
                j.m("Design assumption violated.");
                return;
            }
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.1
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    FrameLayout frameLayout2 = frameLayout;
                    if (frameLayout2.getParent() != null) {
                        frameLayout2.removeOnLayoutChangeListener(this);
                        FragmentStateAdapter.this.B(fragmentViewHolder);
                    }
                }
            });
        }
        z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder o(ViewGroup viewGroup, int i) {
        int i2 = FragmentViewHolder.t;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WeakHashMap weakHashMap = ViewCompat.a;
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new FragmentViewHolder(frameLayout);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void p(RecyclerView recyclerView) {
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = this.h;
        fragmentMaxLifecycleEnforcer.getClass();
        FragmentMaxLifecycleEnforcer.a(recyclerView).f(fragmentMaxLifecycleEnforcer.a);
        FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
        fragmentStateAdapter.v(fragmentMaxLifecycleEnforcer.b);
        fragmentStateAdapter.c.c(fragmentMaxLifecycleEnforcer.c);
        fragmentMaxLifecycleEnforcer.d = null;
        this.h = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ boolean q(RecyclerView.ViewHolder viewHolder) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void r(RecyclerView.ViewHolder viewHolder) {
        B((FragmentViewHolder) viewHolder);
        z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void s(RecyclerView.ViewHolder viewHolder) {
        Long lA = A(((FrameLayout) ((FragmentViewHolder) viewHolder).a).getId());
        if (lA != null) {
            C(lA.longValue());
            this.g.k(lA.longValue());
        }
    }

    public final boolean x(long j) {
        return j >= 0 && j < ((long) e());
    }

    public abstract GestureControlsFragment y(int i);

    public final void z() {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2;
        Fragment fragment;
        View view;
        if (!this.j || this.d.U()) {
            return;
        }
        ArraySet arraySet = new ArraySet(0);
        int i = 0;
        while (true) {
            longSparseArray = this.e;
            int iL = longSparseArray.l();
            longSparseArray2 = this.g;
            if (i >= iL) {
                break;
            }
            long jI = longSparseArray.i(i);
            if (!x(jI)) {
                arraySet.add(Long.valueOf(jI));
                longSparseArray2.k(jI);
            }
            i++;
        }
        if (!this.i) {
            this.j = false;
            for (int i2 = 0; i2 < longSparseArray.l(); i2++) {
                long jI2 = longSparseArray.i(i2);
                if (longSparseArray2.f(jI2) < 0 && ((fragment = (Fragment) longSparseArray.c(jI2)) == null || (view = fragment.O) == null || view.getParent() == null)) {
                    arraySet.add(Long.valueOf(jI2));
                }
            }
        }
        Iterator it = arraySet.iterator();
        while (true) {
            IndexBasedArrayIterator indexBasedArrayIterator = (IndexBasedArrayIterator) it;
            if (!indexBasedArrayIterator.hasNext()) {
                return;
            } else {
                C(((Long) indexBasedArrayIterator.next()).longValue());
            }
        }
    }
}
