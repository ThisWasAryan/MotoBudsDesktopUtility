package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.motorola.motobuds.ui.fragment.FirmwareUpdateFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m6 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ FirmwareUpdateFragment g;

    public /* synthetic */ m6(FirmwareUpdateFragment firmwareUpdateFragment, int i) {
        this.f = i;
        this.g = firmwareUpdateFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        Unit unit = Unit.a;
        FirmwareUpdateFragment firmwareUpdateFragment = this.g;
        switch (i) {
            case 0:
                String str = FirmwareUpdateFragment.C0;
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", firmwareUpdateFragment.d0().getPackageName(), null));
                firmwareUpdateFragment.l0(intent);
                firmwareUpdateFragment.o0().o();
                break;
            case 1:
                String str2 = FirmwareUpdateFragment.C0;
                firmwareUpdateFragment.n0();
                break;
            default:
                String str3 = FirmwareUpdateFragment.C0;
                firmwareUpdateFragment.n0();
                break;
        }
        return unit;
    }
}
