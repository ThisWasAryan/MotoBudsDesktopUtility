package defpackage;

import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareStateCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i6 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ FirmwareDevice g;
    public final /* synthetic */ int h;

    public /* synthetic */ i6(FirmwareDevice firmwareDevice, int i, int i2) {
        this.f = i2;
        this.g = firmwareDevice;
        this.h = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        int i2 = this.h;
        FirmwareDevice firmwareDevice = this.g;
        FirmwareStateCallback firmwareStateCallback = (FirmwareStateCallback) obj;
        switch (i) {
            case 0:
                firmwareStateCallback.getClass();
                firmwareStateCallback.a(firmwareDevice, i2);
                break;
            default:
                firmwareStateCallback.getClass();
                firmwareStateCallback.h(firmwareDevice, i2);
                break;
        }
        return unit;
    }
}
