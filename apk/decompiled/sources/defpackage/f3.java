package defpackage;

import android.bluetooth.BluetoothDevice;
import android.companion.CompanionDeviceManager;
import android.content.Intent;
import android.util.Log;
import android.view.MenuItem;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.appcompat.widget.PopupMenu;
import com.motorola.motobuds.MotoBudBindCompanionService;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.odf.ODFLogger;
import com.motorola.motobuds.odf.ODFManager;
import com.motorola.motobuds.ui.activity.AboutAppActivity;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.fragment.BudsDetailFragmentDirections;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f3 implements ActivityResultCallback, PopupMenu.OnMenuItemClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ BudsDetailedInfoActivity g;

    public /* synthetic */ f3(BudsDetailedInfoActivity budsDetailedInfoActivity, int i) {
        this.f = i;
        this.g = budsDetailedInfoActivity;
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void c(Object obj) {
        int i = this.f;
        BudsDetailedInfoActivity budsDetailedInfoActivity = this.g;
        ActivityResult activityResult = (ActivityResult) obj;
        switch (i) {
            case 0:
                String str = BudsDetailedInfoActivity.t0;
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "Associate: CDM result: " + activityResult);
                if (activityResult.f != -1) {
                    budsDetailedInfoActivity.V();
                } else {
                    Intent intent = activityResult.g;
                    if (intent == null) {
                        budsDetailedInfoActivity.V();
                    } else {
                        String str2 = budsDetailedInfoActivity.T;
                        try {
                            Set set = Utils.a;
                            BluetoothDevice bluetoothDeviceE = Utils.e(intent, "android.companion.extra.DEVICE");
                            if (bluetoothDeviceE != null) {
                                if (bluetoothDeviceE.getAddress() != null) {
                                    String address = bluetoothDeviceE.getAddress();
                                    address.getClass();
                                    str2 = address;
                                }
                                boolean z2 = Logger.a;
                                Log.d(Logger.Companion.a(), "Associate: startObservingDevicePresence: " + str2);
                                budsDetailedInfoActivity.Q().U(true);
                                ((CompanionDeviceManager) budsDetailedInfoActivity.g0.getValue()).startObservingDevicePresence(str2);
                                try {
                                    Log.d(str, "startCDMService: ");
                                    budsDetailedInfoActivity.startService(new Intent(budsDetailedInfoActivity, (Class<?>) MotoBudBindCompanionService.class));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    Log.e(str, "error in startCDMService: " + Unit.a);
                                }
                                if (budsDetailedInfoActivity.k0) {
                                    budsDetailedInfoActivity.k0 = false;
                                    budsDetailedInfoActivity.W();
                                }
                            } else {
                                Log.e(str, "No Bluetooth device found in intent. Finishing activity.");
                            }
                        } catch (Exception e2) {
                            boolean z3 = Logger.a;
                            Log.e(Logger.Companion.a(), "Associate: Exception: " + e2);
                        }
                    }
                }
                break;
            default:
                String str3 = BudsDetailedInfoActivity.t0;
                if (activityResult.f != -1) {
                    Log.d(str3, "IoT Service Permission denied.");
                    budsDetailedInfoActivity.Q().W(false);
                } else {
                    Log.d(str3, "IoT Service Permission granted.");
                    budsDetailedInfoActivity.Q().W(true);
                }
                break;
        }
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String str = BudsDetailedInfoActivity.t0;
        int itemId = menuItem.getItemId();
        BudsDetailedInfoActivity budsDetailedInfoActivity = this.g;
        if (itemId == R.id.feedback) {
            boolean z = Logger.a;
            Log.d(Logger.Companion.a(), "feedback clicked");
            ODFManager oDFManager = budsDetailedInfoActivity.a0;
            if (oDFManager == null) {
                Intrinsics.f("mODFManager");
                throw null;
            }
            Intent intentA = oDFManager.a();
            if (intentA == null) {
                return true;
            }
            budsDetailedInfoActivity.startActivity(intentA);
            ODFLogger oDFLogger = budsDetailedInfoActivity.Z;
            if (oDFLogger != null) {
                oDFLogger.a();
                return true;
            }
            Intrinsics.f("mODFLogger");
            throw null;
        }
        if (itemId == R.id.b2g) {
            budsDetailedInfoActivity.R().d(BudsDetailFragmentDirections.Companion.a(budsDetailedInfoActivity.T));
            return true;
        }
        if (itemId == R.id.about) {
            boolean z2 = Logger.a;
            Log.d(Logger.Companion.a(), "about clicked");
            Intent intent = new Intent(budsDetailedInfoActivity, (Class<?>) AboutAppActivity.class);
            if (!intent.hasExtra("macAddress")) {
                intent.putExtra("macAddress", budsDetailedInfoActivity.T);
                intent.putExtra("extra_model", (String) budsDetailedInfoActivity.Q().n1.g);
            }
            budsDetailedInfoActivity.startActivity(intent);
            return true;
        }
        if (itemId == R.id.remove) {
            BudsActivityViewModel.u(budsDetailedInfoActivity.O(), BudsActivityViewModel.DialogType.h);
            return true;
        }
        if (itemId != R.id.fmd) {
            return false;
        }
        String address = budsDetailedInfoActivity.Q().B().getAddress();
        address.getClass();
        budsDetailedInfoActivity.R().d(BudsDetailFragmentDirections.Companion.c(address));
        return true;
    }
}
