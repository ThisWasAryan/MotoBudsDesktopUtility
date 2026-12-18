package defpackage;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareStateCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h6 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ FirmwareDevice g;

    public /* synthetic */ h6(FirmwareDevice firmwareDevice, int i) {
        this.f = i;
        this.g = firmwareDevice;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        FirmwareDevice firmwareDevice = this.g;
        FirmwareStateCallback firmwareStateCallback = (FirmwareStateCallback) obj;
        switch (i) {
            case 0:
                firmwareStateCallback.getClass();
                firmwareStateCallback.a(firmwareDevice, 602);
                break;
            case 1:
                firmwareStateCallback.getClass();
                firmwareStateCallback.g(firmwareDevice);
                break;
            case 2:
                firmwareStateCallback.getClass();
                firmwareStateCallback.e(firmwareDevice, null, false);
                break;
            case 3:
                firmwareStateCallback.getClass();
                firmwareStateCallback.c(firmwareDevice, false);
                break;
            case 4:
                firmwareStateCallback.getClass();
                firmwareStateCallback.h(firmwareDevice, 0);
                break;
            case 5:
                firmwareStateCallback.getClass();
                firmwareStateCallback.h(firmwareDevice, 0);
                break;
            case 6:
                firmwareStateCallback.getClass();
                firmwareStateCallback.g(firmwareDevice);
                break;
            case 7:
                firmwareStateCallback.getClass();
                firmwareStateCallback.c(firmwareDevice, true);
                break;
            case 8:
                firmwareStateCallback.getClass();
                firmwareStateCallback.e(firmwareDevice, null, false);
                break;
            case 9:
                firmwareStateCallback.getClass();
                firmwareStateCallback.c(firmwareDevice, false);
                break;
            case 10:
                firmwareStateCallback.getClass();
                firmwareStateCallback.d(firmwareDevice);
                break;
            case 11:
                firmwareStateCallback.getClass();
                firmwareStateCallback.f(firmwareDevice);
                break;
            case 12:
                firmwareStateCallback.getClass();
                firmwareStateCallback.e(firmwareDevice, null, false);
                break;
            case 13:
                firmwareStateCallback.getClass();
                firmwareStateCallback.c(firmwareDevice, false);
                break;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                firmwareStateCallback.b(firmwareDevice);
                break;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                firmwareStateCallback.a(firmwareDevice, -1);
                break;
            case 16:
                firmwareStateCallback.getClass();
                firmwareStateCallback.h(firmwareDevice, 100);
                break;
            case 17:
                firmwareStateCallback.getClass();
                firmwareStateCallback.i(firmwareDevice);
                break;
            default:
                firmwareStateCallback.getClass();
                firmwareStateCallback.f(firmwareDevice);
                break;
        }
        return unit;
    }
}
