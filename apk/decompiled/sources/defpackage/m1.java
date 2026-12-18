package defpackage;

import com.motorola.motobuds.audioshare.AudioShareClient;
import com.motorola.motobuds.audioshare.AudioShareClient$connection$1;
import com.motorola.motobuds.audioshare.AudioShareClient$mCallback$1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m1 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ AudioShareClient g;

    public /* synthetic */ m1(AudioShareClient$connection$1 audioShareClient$connection$1, AudioShareClient audioShareClient) {
        this.f = 1;
        this.g = audioShareClient;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        AudioShareClient audioShareClient = this.g;
        switch (i) {
            case 0:
                audioShareClient.b();
                break;
            case 1:
                AudioShareClient.Listener listener = audioShareClient.a;
                if (listener != null) {
                    listener.f(audioShareClient.d());
                }
                break;
            case 2:
                int i2 = AudioShareClient$mCallback$1.l;
                AudioShareClient.Listener listener2 = audioShareClient.a;
                if (listener2 != null) {
                    listener2.c();
                }
                break;
            case 3:
                int i3 = AudioShareClient$mCallback$1.l;
                AudioShareClient.Listener listener3 = audioShareClient.a;
                if (listener3 != null) {
                    listener3.e();
                }
                break;
            default:
                int i4 = AudioShareClient$mCallback$1.l;
                AudioShareClient.Listener listener4 = audioShareClient.a;
                if (listener4 != null) {
                    listener4.i();
                }
                break;
        }
    }

    public /* synthetic */ m1(AudioShareClient audioShareClient) {
        this.f = 0;
        this.g = audioShareClient;
    }

    public /* synthetic */ m1(AudioShareClient audioShareClient, int i, int i2) {
        this.f = 3;
        this.g = audioShareClient;
    }

    public /* synthetic */ m1(AudioShareClient audioShareClient, int i, int i2, byte b) {
        this.f = i2;
        this.g = audioShareClient;
    }
}
