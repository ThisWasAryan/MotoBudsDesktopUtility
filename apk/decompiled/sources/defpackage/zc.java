package defpackage;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MediatorLiveData;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.motorola.motobuds.adapters.GestureTutorialsPagerAdapter;
import com.motorola.motobuds.adapters.LongPressState;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.databinding.FragmentGestureTutorialBinding;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment;
import com.motorola.motobuds.viewmodel.TutorialState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zc implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ zc(Object obj, int i, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (i) {
            case 0:
                MediatorLiveData mediatorLiveData = (MediatorLiveData) obj3;
                Ref.BooleanRef booleanRef = (Ref.BooleanRef) obj2;
                Object objD = mediatorLiveData.d();
                if (booleanRef.f || ((objD == null && obj != null) || (objD != null && !objD.equals(obj)))) {
                    booleanRef.f = false;
                    mediatorLiveData.k(obj);
                }
                return unit;
            default:
                ViewPager viewPager = (ViewPager) obj3;
                TwsGestureTutorialFragment twsGestureTutorialFragment = (TwsGestureTutorialFragment) obj2;
                TutorialState tutorialState = (TutorialState) obj;
                String str = TwsGestureTutorialFragment.v0;
                if (tutorialState instanceof TutorialState.Initial) {
                    return unit;
                }
                if (tutorialState instanceof TutorialState.SingleTapStep) {
                    viewPager.setCurrentItem(0);
                    twsGestureTutorialFragment.w0(true, ((TutorialState.SingleTapStep) tutorialState).a);
                    return unit;
                }
                if (tutorialState instanceof TutorialState.DoubleTapStep) {
                    viewPager.setCurrentItem(0);
                    twsGestureTutorialFragment.w0(false, ((TutorialState.DoubleTapStep) tutorialState).a);
                    return unit;
                }
                if (tutorialState instanceof TutorialState.LongPressStep) {
                    viewPager.setCurrentItem(1);
                    TutorialState.LongPressStep longPressStep = (TutorialState.LongPressStep) tutorialState;
                    boolean z = longPressStep.a;
                    boolean z2 = longPressStep.b;
                    ViewDataBinding viewDataBinding = twsGestureTutorialFragment.l0;
                    viewDataBinding.getClass();
                    PagerAdapter adapter = ((FragmentGestureTutorialBinding) viewDataBinding).K.getAdapter();
                    GestureTutorialsPagerAdapter gestureTutorialsPagerAdapter = adapter instanceof GestureTutorialsPagerAdapter ? (GestureTutorialsPagerAdapter) adapter : null;
                    if (gestureTutorialsPagerAdapter == null) {
                        return unit;
                    }
                    LongPressState longPressState = new LongPressState();
                    longPressState.a = z;
                    longPressState.b = z2;
                    gestureTutorialsPagerAdapter.k(1, longPressState);
                    return unit;
                }
                if (!(tutorialState instanceof TutorialState.TutorialComplete)) {
                    y5.d();
                    return null;
                }
                ViewDataBinding viewDataBinding2 = twsGestureTutorialFragment.l0;
                viewDataBinding2.getClass();
                ((FragmentGestureTutorialBinding) viewDataBinding2).E.setVisibility(8);
                ViewDataBinding viewDataBinding3 = twsGestureTutorialFragment.l0;
                viewDataBinding3.getClass();
                ((FragmentGestureTutorialBinding) viewDataBinding3).D.setVisibility(0);
                MotoBudsPreferencesManager motoBudsPreferencesManager = twsGestureTutorialFragment.t0;
                if (motoBudsPreferencesManager == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                String address = twsGestureTutorialFragment.u0().B().getAddress();
                address.getClass();
                boolean zJ = motoBudsPreferencesManager.j(address);
                ViewDataBinding viewDataBinding4 = twsGestureTutorialFragment.l0;
                if (zJ) {
                    viewDataBinding4.getClass();
                    ((FragmentGestureTutorialBinding) viewDataBinding4).C.setVisibility(8);
                    ViewDataBinding viewDataBinding5 = twsGestureTutorialFragment.l0;
                    viewDataBinding5.getClass();
                    ((FragmentGestureTutorialBinding) viewDataBinding5).A.setVisibility(8);
                    ViewDataBinding viewDataBinding6 = twsGestureTutorialFragment.l0;
                    viewDataBinding6.getClass();
                    ((FragmentGestureTutorialBinding) viewDataBinding6).B.setVisibility(0);
                } else {
                    viewDataBinding4.getClass();
                    ((FragmentGestureTutorialBinding) viewDataBinding4).C.setVisibility(0);
                    ViewDataBinding viewDataBinding7 = twsGestureTutorialFragment.l0;
                    viewDataBinding7.getClass();
                    ((FragmentGestureTutorialBinding) viewDataBinding7).A.setVisibility(0);
                    ViewDataBinding viewDataBinding8 = twsGestureTutorialFragment.l0;
                    viewDataBinding8.getClass();
                    ((FragmentGestureTutorialBinding) viewDataBinding8).B.setVisibility(8);
                    ViewDataBinding viewDataBinding9 = twsGestureTutorialFragment.l0;
                    viewDataBinding9.getClass();
                    ((FragmentGestureTutorialBinding) viewDataBinding9).C.setOnClickListener(new ed(twsGestureTutorialFragment, 2));
                }
                twsGestureTutorialFragment.v0();
                return unit;
        }
    }
}
