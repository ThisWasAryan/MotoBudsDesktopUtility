package com.motorola.motobuds.ui.activity;

import android.bluetooth.BluetoothManager;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.activity.result.ActivityResultRegistry$register$2;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.databinding.ActivityBluetoothOffBinding;
import com.motorola.motobuds.ui.activity.BaseActivity;
import com.motorola.motobuds.ui.activity.BluetoothOffActivity;
import dagger.hilt.android.AndroidEntryPoint;
import defpackage.c;
import defpackage.o2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/activity/BluetoothOffActivity;", "Lcom/motorola/motobuds/ui/activity/BaseActivity;", "<init>", "()V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@AndroidEntryPoint
public final class BluetoothOffActivity extends Hilt_BluetoothOffActivity {
    public static final String U;
    public ActivityBluetoothOffBinding S;
    public final c T = new c(7, this);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/ui/activity/BluetoothOffActivity$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        U = Logger.Companion.a();
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity
    public final void K(Function1 function1) {
        super.K(this.T);
    }

    @Override // com.motorola.motobuds.ui.activity.Hilt_BluetoothOffActivity, com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding viewDataBindingC = DataBindingUtil.c(this, R.layout.activity_bluetooth_off);
        viewDataBindingC.getClass();
        ActivityBluetoothOffBinding activityBluetoothOffBinding = (ActivityBluetoothOffBinding) viewDataBindingC;
        this.S = activityBluetoothOffBinding;
        final int i = 0;
        activityBluetoothOffBinding.z.setOnClickListener(new View.OnClickListener(this) { // from class: n2
            public final /* synthetic */ BluetoothOffActivity g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Exception {
                int i2 = i;
                BluetoothOffActivity bluetoothOffActivity = this.g;
                switch (i2) {
                    case 0:
                        String str = BluetoothOffActivity.U;
                        bluetoothOffActivity.finishAffinity();
                        break;
                    default:
                        String str2 = BluetoothOffActivity.U;
                        if (ContextCompat.a(bluetoothOffActivity, "android.permission.BLUETOOTH_CONNECT") == 0 && !((BluetoothManager) bluetoothOffActivity.G.getValue()).getAdapter().isEnabled()) {
                            Log.d(BaseActivity.N, "requestBluetoothEnable: ");
                            Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
                            ActivityResultRegistry$register$2 activityResultRegistry$register$2 = bluetoothOffActivity.K;
                            if (activityResultRegistry$register$2 != null) {
                                activityResultRegistry$register$2.a(intent);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        ActivityBluetoothOffBinding activityBluetoothOffBinding2 = this.S;
        if (activityBluetoothOffBinding2 == null) {
            Intrinsics.f("mBinding");
            throw null;
        }
        final int i2 = 1;
        activityBluetoothOffBinding2.A.setOnClickListener(new View.OnClickListener(this) { // from class: n2
            public final /* synthetic */ BluetoothOffActivity g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Exception {
                int i3 = i2;
                BluetoothOffActivity bluetoothOffActivity = this.g;
                switch (i3) {
                    case 0:
                        String str = BluetoothOffActivity.U;
                        bluetoothOffActivity.finishAffinity();
                        break;
                    default:
                        String str2 = BluetoothOffActivity.U;
                        if (ContextCompat.a(bluetoothOffActivity, "android.permission.BLUETOOTH_CONNECT") == 0 && !((BluetoothManager) bluetoothOffActivity.G.getValue()).getAdapter().isEnabled()) {
                            Log.d(BaseActivity.N, "requestBluetoothEnable: ");
                            Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
                            ActivityResultRegistry$register$2 activityResultRegistry$register$2 = bluetoothOffActivity.K;
                            if (activityResultRegistry$register$2 != null) {
                                activityResultRegistry$register$2.a(intent);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        ActivityBluetoothOffBinding activityBluetoothOffBinding3 = this.S;
        if (activityBluetoothOffBinding3 != null) {
            activityBluetoothOffBinding3.j.setOnApplyWindowInsetsListener(new o2(this, i));
        } else {
            Intrinsics.f("mBinding");
            throw null;
        }
    }

    @Override // com.motorola.motobuds.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        F();
    }
}
