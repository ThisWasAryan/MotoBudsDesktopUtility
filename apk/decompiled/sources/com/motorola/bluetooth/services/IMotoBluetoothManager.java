package com.motorola.bluetooth.services;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.motorola.bluetooth.services.compat.BroadcastMetadataCompat;
import com.motorola.motobuds.audioshare.AudioShareClient$mCallback$1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface IMotoBluetoothManager extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class _Parcel {
    }

    void A2(String str, int i, byte[] bArr, byte[] bArr2);

    int D3();

    void I0(AudioShareClient$mCallback$1 audioShareClient$mCallback$1);

    void O1();

    void T4();

    boolean Y0();

    BroadcastMetadataCompat h2();

    void p(String str, byte[] bArr);

    void s1(AudioShareClient$mCallback$1 audioShareClient$mCallback$1);

    boolean x5();

    void z2();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Default implements IMotoBluetoothManager {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
        public final BroadcastMetadataCompat h2() {
            return null;
        }

        @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
        public final boolean x5() {
            return false;
        }

        @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
        public final void O1() {
        }

        @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
        public final void I0(AudioShareClient$mCallback$1 audioShareClient$mCallback$1) {
        }

        @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
        public final void s1(AudioShareClient$mCallback$1 audioShareClient$mCallback$1) {
        }

        @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
        public final void p(String str, byte[] bArr) {
        }

        @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
        public final void A2(String str, int i, byte[] bArr, byte[] bArr2) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements IMotoBluetoothManager {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements IMotoBluetoothManager {
            public IBinder k;

            @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
            public final void A2(String str, int i, byte[] bArr, byte[] bArr2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.bluetooth.services.IMotoBluetoothManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeByteArray(bArr2);
                    this.k.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
            public final void I0(AudioShareClient$mCallback$1 audioShareClient$mCallback$1) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.bluetooth.services.IMotoBluetoothManager");
                    parcelObtain.writeStrongInterface(audioShareClient$mCallback$1);
                    this.k.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
            public final void O1() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.bluetooth.services.IMotoBluetoothManager");
                    this.k.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.k;
            }

            @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
            public final BroadcastMetadataCompat h2() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.bluetooth.services.IMotoBluetoothManager");
                    this.k.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? BroadcastMetadataCompat.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
            public final void p(String str, byte[] bArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.bluetooth.services.IMotoBluetoothManager");
                    parcelObtain.writeString(str);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(0);
                    this.k.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
            public final void s1(AudioShareClient$mCallback$1 audioShareClient$mCallback$1) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.bluetooth.services.IMotoBluetoothManager");
                    parcelObtain.writeStrongInterface(audioShareClient$mCallback$1);
                    this.k.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.motorola.bluetooth.services.IMotoBluetoothManager
            public final boolean x5() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.bluetooth.services.IMotoBluetoothManager");
                    this.k.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static IMotoBluetoothManager c(IBinder iBinder) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.motorola.bluetooth.services.IMotoBluetoothManager");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMotoBluetoothManager)) {
                return (IMotoBluetoothManager) iInterfaceQueryLocalInterface;
            }
            Proxy proxy = new Proxy();
            proxy.k = iBinder;
            return proxy;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.motorola.bluetooth.services.IMotoBluetoothManager");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.motorola.bluetooth.services.IMotoBluetoothManager");
                return true;
            }
            IAudioSharingCallback iAudioSharingCallback = null;
            IAudioSharingCallback iAudioSharingCallback2 = null;
            switch (i) {
                case 1:
                    int iD3 = D3();
                    parcel2.writeNoException();
                    parcel2.writeInt(iD3);
                    return true;
                case 2:
                    boolean zY0 = Y0();
                    parcel2.writeNoException();
                    parcel2.writeInt(zY0 ? 1 : 0);
                    return true;
                case 3:
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.motorola.bluetooth.services.IAudioSharingCallback");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAudioSharingCallback)) {
                            IAudioSharingCallback.Stub.Proxy proxy = new IAudioSharingCallback.Stub.Proxy();
                            proxy.k = strongBinder;
                            iAudioSharingCallback = proxy;
                        } else {
                            iAudioSharingCallback = (IAudioSharingCallback) iInterfaceQueryLocalInterface;
                        }
                    }
                    I0((AudioShareClient$mCallback$1) iAudioSharingCallback);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.motorola.bluetooth.services.IAudioSharingCallback");
                        if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof IAudioSharingCallback)) {
                            IAudioSharingCallback.Stub.Proxy proxy2 = new IAudioSharingCallback.Stub.Proxy();
                            proxy2.k = strongBinder2;
                            iAudioSharingCallback2 = proxy2;
                        } else {
                            iAudioSharingCallback2 = (IAudioSharingCallback) iInterfaceQueryLocalInterface2;
                        }
                    }
                    s1((AudioShareClient$mCallback$1) iAudioSharingCallback2);
                    parcel2.writeNoException();
                    return true;
                case 5:
                    String string = parcel.readString();
                    byte[] bArrCreateByteArray = parcel.createByteArray();
                    parcel.readInt();
                    p(string, bArrCreateByteArray);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    O1();
                    parcel2.writeNoException();
                    return true;
                case 7:
                    boolean zX5 = x5();
                    parcel2.writeNoException();
                    parcel2.writeInt(zX5 ? 1 : 0);
                    return true;
                case 8:
                    parcel.createByteArray();
                    z2();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.readInt();
                    T4();
                    parcel2.writeNoException();
                    return true;
                case 10:
                    A2(parcel.readString(), parcel.readInt(), parcel.createByteArray(), parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    BroadcastMetadataCompat broadcastMetadataCompatH2 = h2();
                    parcel2.writeNoException();
                    if (broadcastMetadataCompatH2 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    broadcastMetadataCompatH2.writeToParcel(parcel2, 1);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
