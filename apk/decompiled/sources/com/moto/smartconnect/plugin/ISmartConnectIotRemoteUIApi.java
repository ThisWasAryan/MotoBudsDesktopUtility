package com.moto.smartconnect.plugin;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface ISmartConnectIotRemoteUIApi extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Default implements ISmartConnectIotRemoteUIApi {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class _Parcel {
    }

    List E5();

    boolean P1();

    boolean U1();

    boolean i3();

    boolean r2();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements ISmartConnectIotRemoteUIApi {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements ISmartConnectIotRemoteUIApi {
            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return null;
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            IInterface iInterfaceQueryLocalInterface;
            IInterface iInterfaceQueryLocalInterface2;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.moto.smartconnect.plugin.ISmartConnectIotRemoteUIApi");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.moto.smartconnect.plugin.ISmartConnectIotRemoteUIApi");
                return true;
            }
            if (i == 1) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null && (iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.moto.smartconnect.plugin.ISmartConnectIotUIApi")) != null && (iInterfaceQueryLocalInterface instanceof ISmartConnectIotUIApi)) {
                }
                boolean zI3 = i3();
                parcel2.writeNoException();
                parcel2.writeInt(zI3 ? 1 : 0);
                return true;
            }
            if (i == 2) {
                List<String> listE5 = E5();
                parcel2.writeNoException();
                parcel2.writeStringList(listE5);
                return true;
            }
            if (i == 3) {
                parcel.readString();
                parcel.readInt();
                parcel.readInt();
                parcel.readInt();
                parcel.readStrongBinder();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null && (iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.moto.smartconnect.plugin.ISurfacePackageListener")) != null && (iInterfaceQueryLocalInterface2 instanceof ISurfacePackageListener)) {
                }
                boolean zU1 = U1();
                parcel2.writeNoException();
                parcel2.writeInt(zU1 ? 1 : 0);
                return true;
            }
            if (i == 4) {
                parcel.readString();
                boolean zR2 = r2();
                parcel2.writeNoException();
                parcel2.writeInt(zR2 ? 1 : 0);
                return true;
            }
            if (i != 5) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.readString();
            boolean zP1 = P1();
            parcel2.writeNoException();
            parcel2.writeInt(zP1 ? 1 : 0);
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
