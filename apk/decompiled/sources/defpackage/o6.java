package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.motorola.motobuds.common.WindowStateManager;
import com.motorola.motobuds.databinding.FragmentFirmwareUpdateBinding;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment;
import com.motorola.motobuds.ui.window.ParkerPostureRepository;
import com.motorola.motobuds.ui.window.PostureState;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o6 implements OnApplyWindowInsetsListener, AccessibilityViewCommand {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ o6(int i, Object obj) {
        this.g = obj;
        this.f = i;
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean a(View view) {
        ((SideSheetBehavior) this.g).e(this.f);
        return true;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat g(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowStateManager.WindowState windowState;
        StateFlow stateFlow;
        FirmwareUpdateFragment firmwareUpdateFragment = (FirmwareUpdateFragment) this.g;
        String str = FirmwareUpdateFragment.C0;
        view.getClass();
        Insets insetsE = windowInsetsCompat.e(7);
        insetsE.getClass();
        ViewDataBinding viewDataBinding = firmwareUpdateFragment.l0;
        viewDataBinding.getClass();
        ConstraintLayout constraintLayout = ((FragmentFirmwareUpdateBinding) viewDataBinding).z;
        constraintLayout.getClass();
        int i = insetsE.d;
        Context contextD0 = firmwareUpdateFragment.d0();
        FragmentActivity fragmentActivityE = firmwareUpdateFragment.e();
        BaseActivity baseActivity = fragmentActivityE instanceof BaseActivity ? (BaseActivity) fragmentActivityE : null;
        if (baseActivity == null || (stateFlow = baseActivity.H().h) == null || (windowState = (WindowStateManager.WindowState) stateFlow.getValue()) == null) {
            windowState = (WindowStateManager.WindowState) ParkerPostureRepository.d.getValue();
        }
        PostureState postureStateA = PostureState.Companion.a(contextD0, windowState);
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        layoutParams.getClass();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = postureStateA.c() ? 0 : this.f + i;
        constraintLayout.setLayoutParams(layoutParams2);
        return windowInsetsCompat;
    }
}
