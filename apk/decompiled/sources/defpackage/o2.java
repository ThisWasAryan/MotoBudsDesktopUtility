package defpackage;

import android.view.View;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;
import com.motorola.motobuds.databinding.ActivityBluetoothOffBinding;
import com.motorola.motobuds.databinding.ActivityPairingBinding;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.activity.BluetoothOffActivity;
import com.motorola.motobuds.ui.activity.PairingActivity;
import com.motorola.motobuds.ui.activity.TutorialActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o2 implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseActivity b;

    public /* synthetic */ o2(BaseActivity baseActivity, int i) {
        this.a = i;
        this.b = baseActivity;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int i = this.a;
        BaseActivity baseActivity = this.b;
        switch (i) {
            case 0:
                BluetoothOffActivity bluetoothOffActivity = (BluetoothOffActivity) baseActivity;
                String str = BluetoothOffActivity.U;
                view.getClass();
                windowInsets.getClass();
                int i2 = windowInsets.getInsets(7).bottom;
                ActivityBluetoothOffBinding activityBluetoothOffBinding = bluetoothOffActivity.S;
                if (activityBluetoothOffBinding == null) {
                    Intrinsics.f("mBinding");
                    throw null;
                }
                View view2 = activityBluetoothOffBinding.j;
                int paddingLeft = view2.getPaddingLeft();
                ActivityBluetoothOffBinding activityBluetoothOffBinding2 = bluetoothOffActivity.S;
                if (activityBluetoothOffBinding2 != null) {
                    view2.setPadding(paddingLeft, 0, activityBluetoothOffBinding2.j.getPaddingRight(), i2);
                    return windowInsets;
                }
                Intrinsics.f("mBinding");
                throw null;
            case 1:
                PairingActivity pairingActivity = (PairingActivity) baseActivity;
                int i3 = PairingActivity.W;
                view.getClass();
                windowInsets.getClass();
                int i4 = windowInsets.getInsets(7).bottom;
                ActivityPairingBinding activityPairingBinding = pairingActivity.S;
                if (activityPairingBinding == null) {
                    Intrinsics.f("binding");
                    throw null;
                }
                View view3 = activityPairingBinding.j;
                int paddingLeft2 = view3.getPaddingLeft();
                ActivityPairingBinding activityPairingBinding2 = pairingActivity.S;
                if (activityPairingBinding2 != null) {
                    view3.setPadding(paddingLeft2, 0, activityPairingBinding2.j.getPaddingRight(), i4);
                    return windowInsets;
                }
                Intrinsics.f("binding");
                throw null;
            default:
                int i5 = TutorialActivity.V;
                view.getClass();
                windowInsets.getClass();
                ((TutorialActivity) baseActivity).N(WindowInsetsCompat.r(windowInsets, view));
                return windowInsets;
        }
    }
}
