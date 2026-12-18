package defpackage;

import com.motorola.motobuds.audioshare.MotoBudsAudioShareBLEScanner;
import com.motorola.motobuds.viewmodel.AudioShareViewModel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t9 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ MotoBudsAudioShareBLEScanner g;
    public final /* synthetic */ AudioShareViewModel h;

    public /* synthetic */ t9(MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner, AudioShareViewModel audioShareViewModel, int i) {
        this.f = i;
        this.g = motoBudsAudioShareBLEScanner;
        this.h = audioShareViewModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        AudioShareViewModel audioShareViewModel = this.h;
        MotoBudsAudioShareBLEScanner motoBudsAudioShareBLEScanner = this.g;
        switch (i) {
            case 0:
                motoBudsAudioShareBLEScanner.h.add(audioShareViewModel);
                break;
            default:
                motoBudsAudioShareBLEScanner.h.remove(audioShareViewModel);
                break;
        }
    }
}
