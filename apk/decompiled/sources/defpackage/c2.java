package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.viewmodel.AudioShareViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c2 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ AudioSharerFragment g;

    public /* synthetic */ c2(AudioSharerFragment audioSharerFragment, int i) {
        this.f = i;
        this.g = audioSharerFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        AudioSharerFragment audioSharerFragment = this.g;
        switch (i) {
            case 0:
                AdaptiveAlertDialog adaptiveAlertDialog = audioSharerFragment.v0;
                if (adaptiveAlertDialog != null) {
                    adaptiveAlertDialog.b();
                }
                audioSharerFragment.v0 = null;
                return Unit.a;
            case 1:
                audioSharerFragment.v0 = null;
                return Unit.a;
            case 2:
                int i2 = AudioSharerFragment.x0;
                AdaptiveAlertDialog.Builder builder = new AdaptiveAlertDialog.Builder(audioSharerFragment.d0());
                String strX = audioSharerFragment.x(R.string.join_audio_title);
                strX.getClass();
                builder.b = strX;
                String strX2 = audioSharerFragment.x(R.string.audio_share_help_subtitle);
                strX2.getClass();
                builder.c = strX2;
                String strX3 = audioSharerFragment.x(R.string.got_it_text);
                strX3.getClass();
                c2 c2Var = new c2(audioSharerFragment, 3);
                builder.g = strX3;
                builder.k = c2Var;
                builder.a();
                return Unit.a;
            case 3:
                int i3 = AudioSharerFragment.x0;
                audioSharerFragment.o0().o();
                return Unit.a;
            default:
                audioSharerFragment.w0 = null;
                FragmentActivity fragmentActivityE = audioSharerFragment.e();
                if (fragmentActivityE == null || !fragmentActivityE.isChangingConfigurations()) {
                    MotoBudsPreferencesManager motoBudsPreferencesManager = audioSharerFragment.t0;
                    if (motoBudsPreferencesManager == null) {
                        Intrinsics.f("motoBudsPreferencesManager");
                        throw null;
                    }
                    motoBudsPreferencesManager.f().edit().putBoolean("audio_share_tutorial_shown", true).apply();
                    AudioShareViewModel audioShareViewModelV0 = audioSharerFragment.v0();
                    audioShareViewModelV0.n = false;
                    audioShareViewModelV0.o = 0;
                    audioShareViewModelV0.l.k(Boolean.FALSE);
                }
                audioSharerFragment.u0 = null;
                return Unit.a;
        }
    }
}
