package androidx.preference;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.ViewTreeOnBackPressedDispatcherOwner;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.preference.PreferenceHeaderFragmentCompat;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;
import defpackage.h9;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/preference/PreferenceHeaderFragmentCompat;", "Landroidx/fragment/app/Fragment;", "Landroidx/preference/PreferenceFragmentCompat$OnPreferenceStartFragmentCallback;", "<init>", "()V", "InnerOnBackPressedCallback", "preference_release"}, k = 1, mv = {1, 6, 0}, xi = WindowInsetsSides.e)
public abstract class PreferenceHeaderFragmentCompat extends Fragment implements PreferenceFragmentCompat.OnPreferenceStartFragmentCallback {
    public OnBackPressedCallback h0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/preference/PreferenceHeaderFragmentCompat$InnerOnBackPressedCallback;", "Landroidx/activity/OnBackPressedCallback;", "Landroidx/slidingpanelayout/widget/SlidingPaneLayout$PanelSlideListener;", "preference_release"}, k = 1, mv = {1, 6, 0}, xi = WindowInsetsSides.e)
    public static final class InnerOnBackPressedCallback extends OnBackPressedCallback implements SlidingPaneLayout.PanelSlideListener {
        public final PreferenceHeaderFragmentCompat d;

        public InnerOnBackPressedCallback(PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat) {
            super(true);
            this.d = preferenceHeaderFragmentCompat;
            ((SlidingPaneLayout) preferenceHeaderFragmentCompat.f0()).s.add(this);
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void a(View view) {
            view.getClass();
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void b(View view) {
            view.getClass();
            i(true);
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void c(View view) {
            view.getClass();
            i(false);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public final void e() {
            ((SlidingPaneLayout) this.d.f0()).a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(Context context) {
        context.getClass();
        super.J(context);
        FragmentTransaction fragmentTransactionD = v().d();
        fragmentTransactionD.k(this);
        fragmentTransactionD.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        SlidingPaneLayout slidingPaneLayout = new SlidingPaneLayout(layoutInflater.getContext());
        slidingPaneLayout.setId(com.motorola.motobuds.R.id.preferences_sliding_pane_layout);
        FragmentContainerView fragmentContainerView = new FragmentContainerView(layoutInflater.getContext());
        fragmentContainerView.setId(com.motorola.motobuds.R.id.preferences_header);
        SlidingPaneLayout.LayoutParams layoutParams = new SlidingPaneLayout.LayoutParams(w().getDimensionPixelSize(com.motorola.motobuds.R.dimen.preferences_header_width));
        layoutParams.a = w().getInteger(com.motorola.motobuds.R.integer.preferences_header_pane_weight);
        slidingPaneLayout.addView(fragmentContainerView, layoutParams);
        FragmentContainerView fragmentContainerView2 = new FragmentContainerView(layoutInflater.getContext());
        fragmentContainerView2.setId(com.motorola.motobuds.R.id.preferences_detail);
        SlidingPaneLayout.LayoutParams layoutParams2 = new SlidingPaneLayout.LayoutParams(w().getDimensionPixelSize(com.motorola.motobuds.R.dimen.preferences_detail_width));
        layoutParams2.a = w().getInteger(com.motorola.motobuds.R.integer.preferences_detail_pane_weight);
        slidingPaneLayout.addView(fragmentContainerView2, layoutParams2);
        if (r().G(com.motorola.motobuds.R.id.preferences_header) == null) {
            PreferenceFragmentCompat preferenceFragmentCompatM0 = m0();
            FragmentManager fragmentManagerR = r();
            fragmentManagerR.getClass();
            FragmentTransaction fragmentTransactionD = fragmentManagerR.d();
            fragmentTransactionD.p = true;
            fragmentTransactionD.f(com.motorola.motobuds.R.id.preferences_header, preferenceFragmentCompatM0, null, 1);
            fragmentTransactionD.d();
        }
        slidingPaneLayout.setLockMode(3);
        return slidingPaneLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void X(View view, Bundle bundle) {
        OnBackPressedDispatcher h;
        view.getClass();
        this.h0 = new InnerOnBackPressedCallback(this);
        SlidingPaneLayout slidingPaneLayout = (SlidingPaneLayout) f0();
        WeakHashMap weakHashMap = ViewCompat.a;
        if (!slidingPaneLayout.isLaidOut() || slidingPaneLayout.isLayoutRequested()) {
            slidingPaneLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.preference.PreferenceHeaderFragmentCompat$onViewCreated$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    view2.getClass();
                    view2.removeOnLayoutChangeListener(this);
                    PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat = this.a;
                    OnBackPressedCallback onBackPressedCallback = preferenceHeaderFragmentCompat.h0;
                    onBackPressedCallback.getClass();
                    onBackPressedCallback.i(((SlidingPaneLayout) preferenceHeaderFragmentCompat.f0()).j && ((SlidingPaneLayout) preferenceHeaderFragmentCompat.f0()).d());
                }
            });
        } else {
            OnBackPressedCallback onBackPressedCallback = this.h0;
            onBackPressedCallback.getClass();
            onBackPressedCallback.i(((SlidingPaneLayout) f0()).j && ((SlidingPaneLayout) f0()).d());
        }
        r().n.add(new FragmentManager.OnBackStackChangedListener() { // from class: hb
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat = this.a;
                OnBackPressedCallback onBackPressedCallback2 = preferenceHeaderFragmentCompat.h0;
                onBackPressedCallback2.getClass();
                FragmentManager fragmentManagerR = preferenceHeaderFragmentCompat.r();
                onBackPressedCallback2.i(fragmentManagerR.d.size() + (fragmentManagerR.h != null ? 1 : 0) == 0);
            }
        });
        OnBackPressedDispatcherOwner onBackPressedDispatcherOwnerA = ViewTreeOnBackPressedDispatcherOwner.a(view);
        if (onBackPressedDispatcherOwnerA == null || (h = onBackPressedDispatcherOwnerA.getH()) == null) {
            return;
        }
        LifecycleOwner lifecycleOwnerA = A();
        OnBackPressedCallback onBackPressedCallback2 = this.h0;
        onBackPressedCallback2.getClass();
        h.a(lifecycleOwnerA, onBackPressedCallback2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y(Bundle bundle) {
        this.M = true;
        if (bundle == null) {
            Fragment fragmentG = r().G(com.motorola.motobuds.R.id.preferences_header);
            if (fragmentG == null) {
                h9.l("null cannot be cast to non-null type androidx.preference.PreferenceFragmentCompat");
            } else {
                ((PreferenceFragmentCompat) fragmentG).i0.getClass();
                throw null;
            }
        }
    }

    public abstract PreferenceFragmentCompat m0();
}
