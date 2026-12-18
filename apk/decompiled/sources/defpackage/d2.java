package defpackage;

import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.data.SlidingDialogDetails;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.ui.fragment.GestureControlsFragment;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import io.ktor.http.CodecsKt;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d2 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    public /* synthetic */ d2(boolean z, AudioSharerFragment audioSharerFragment) {
        this.f = 0;
        this.g = z;
        this.h = audioSharerFragment;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        AdaptiveAlertDialog adaptiveAlertDialog;
        AdaptiveAlertDialog adaptiveAlertDialog2;
        String str;
        switch (this.f) {
            case 0:
                boolean z = this.g;
                AudioSharerFragment audioSharerFragment = (AudioSharerFragment) this.h;
                Boolean bool = (Boolean) obj;
                int i = AudioSharerFragment.x0;
                if (z) {
                    if (audioSharerFragment.v0().n) {
                        adaptiveAlertDialog = audioSharerFragment.u0;
                        if (adaptiveAlertDialog != null) {
                            adaptiveAlertDialog.a();
                        }
                        adaptiveAlertDialog2 = audioSharerFragment.u0;
                        if (adaptiveAlertDialog2 != null) {
                            adaptiveAlertDialog2.b();
                        }
                        audioSharerFragment.u0 = null;
                        audioSharerFragment.v0().n = true;
                        String str2 = (String) audioSharerFragment.w0().n1.g;
                        String str3 = (String) audioSharerFragment.w0().p1.g;
                        String strX = audioSharerFragment.x(R.string.as_sharer_title);
                        strX.getClass();
                        String strX2 = audioSharerFragment.x(R.string.as_sharer_description);
                        strX2.getClass();
                        SlidingDialogDetails slidingDialogDetails = new SlidingDialogDetails(strX, strX2, Integer.valueOf(R.drawable.as_a_sharer), null, null, 56);
                        String strX3 = audioSharerFragment.x(R.string.as_receiver_title);
                        strX3.getClass();
                        String strX4 = audioSharerFragment.x(R.string.as_receiver_description_new);
                        strX4.getClass();
                        AssetManagerUtil.IMAGE image = AssetManagerUtil.IMAGE.BUDS_COMBINED;
                        ArrayList arrayListJ = CollectionsKt.j(slidingDialogDetails, new SlidingDialogDetails(strX3, strX4, null, str2, str3, 4));
                        AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(audioSharerFragment.d0());
                        q1 q1Var = new q1(audioSharerFragment, 3, arrayListJ);
                        builder.e = Integer.valueOf(R.layout.custom_dialog_view);
                        builder.f = q1Var;
                        builder.i = false;
                        builder.m = new c2(audioSharerFragment, 4);
                        audioSharerFragment.u0 = builder.a();
                    } else {
                        MotoBudsPreferencesManager motoBudsPreferencesManager = audioSharerFragment.t0;
                        if (motoBudsPreferencesManager == null) {
                            Intrinsics.f("motoBudsPreferencesManager");
                            throw null;
                        }
                        if (!motoBudsPreferencesManager.f().getBoolean("audio_share_tutorial_shown", false) && bool.booleanValue()) {
                            adaptiveAlertDialog = audioSharerFragment.u0;
                            if (adaptiveAlertDialog != null) {
                                adaptiveAlertDialog.a();
                            }
                            adaptiveAlertDialog2 = audioSharerFragment.u0;
                            if (adaptiveAlertDialog2 != null) {
                                adaptiveAlertDialog2.b();
                            }
                            audioSharerFragment.u0 = null;
                            audioSharerFragment.v0().n = true;
                            String str4 = (String) audioSharerFragment.w0().n1.g;
                            String str5 = (String) audioSharerFragment.w0().p1.g;
                            String strX5 = audioSharerFragment.x(R.string.as_sharer_title);
                            strX5.getClass();
                            String strX6 = audioSharerFragment.x(R.string.as_sharer_description);
                            strX6.getClass();
                            SlidingDialogDetails slidingDialogDetails2 = new SlidingDialogDetails(strX5, strX6, Integer.valueOf(R.drawable.as_a_sharer), null, null, 56);
                            String strX7 = audioSharerFragment.x(R.string.as_receiver_title);
                            strX7.getClass();
                            String strX8 = audioSharerFragment.x(R.string.as_receiver_description_new);
                            strX8.getClass();
                            AssetManagerUtil.IMAGE image2 = AssetManagerUtil.IMAGE.BUDS_COMBINED;
                            ArrayList arrayListJ2 = CollectionsKt.j(slidingDialogDetails2, new SlidingDialogDetails(strX7, strX8, null, str4, str5, 4));
                            AdaptiveAlertDialog.Builder builder2 = new AdaptiveAlertDialog.Builder(audioSharerFragment.d0());
                            q1 q1Var2 = new q1(audioSharerFragment, 3, arrayListJ2);
                            builder2.e = Integer.valueOf(R.layout.custom_dialog_view);
                            builder2.f = q1Var2;
                            builder2.i = false;
                            builder2.m = new c2(audioSharerFragment, 4);
                            audioSharerFragment.u0 = builder2.a();
                        }
                    }
                }
                return Unit.a;
            case 1:
                StringBuilder sb = (StringBuilder) this.h;
                boolean z2 = this.g;
                Byte b = (Byte) obj;
                byte bByteValue = b.byteValue();
                if (CodecsKt.a.contains(b) || CodecsKt.f.contains(b)) {
                    sb.append((char) bByteValue);
                } else if (z2 && bByteValue == 32) {
                    sb.append('+');
                } else {
                    sb.append(CodecsKt.g(bByteValue));
                }
                return Unit.a;
            default:
                GestureControlsFragment gestureControlsFragment = (GestureControlsFragment) this.h;
                gestureControlsFragment.y0().s(gestureControlsFragment.w0, gestureControlsFragment.v0(), Boolean.valueOf(this.g));
                gestureControlsFragment.w0().z(gestureControlsFragment.d0());
                BudsDetailedInfoViewModel budsDetailedInfoViewModelW0 = gestureControlsFragment.w0();
                String address = budsDetailedInfoViewModelW0.B().getAddress();
                if (address != null && (str = (String) budsDetailedInfoViewModelW0.n1.g) != null) {
                    budsDetailedInfoViewModelW0.i.a(str, address);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ d2(int i, Object obj, boolean z) {
        this.f = i;
        this.h = obj;
        this.g = z;
    }
}
