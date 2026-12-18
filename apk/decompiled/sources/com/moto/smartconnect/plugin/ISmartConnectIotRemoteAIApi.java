package com.moto.smartconnect.plugin;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface ISmartConnectIotRemoteAIApi extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Default implements ISmartConnectIotRemoteAIApi {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }
    }

    void K2();

    void O4();

    String m3();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements ISmartConnectIotRemoteAIApi {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements ISmartConnectIotRemoteAIApi {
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
                parcel.enforceInterface("com.moto.smartconnect.plugin.ISmartConnectIotRemoteAIApi");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.moto.smartconnect.plugin.ISmartConnectIotRemoteAIApi");
                return true;
            }
            if (i == 1) {
                String strM3 = m3();
                parcel2.writeNoException();
                parcel2.writeString(strM3);
                return true;
            }
            if (i == 2) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null && (iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.moto.smartconnect.plugin.IAiCapabilityChangedCallback")) != null && (iInterfaceQueryLocalInterface instanceof IAiCapabilityChangedCallback)) {
                }
                K2();
                parcel2.writeNoException();
                return true;
            }
            if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.readLong();
            parcel.readInt();
            parcel.readString();
            parcel.readString();
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null && (iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.moto.smartconnect.plugin.IResultCallback")) != null && (iInterfaceQueryLocalInterface2 instanceof IResultCallback)) {
            }
            O4();
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
