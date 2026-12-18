package com.motorola.bluetooth.services;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.motorola.bluetooth.services.compat.BroadcastMetadataCompat;
import com.motorola.motobuds.audioshare.AudioShareClient;
import com.motorola.motobuds.audioshare.AudioShareClient$mCallback$1;
import defpackage.m1;
import defpackage.o1;
import defpackage.p1;
import defpackage.t;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface IAudioSharingCallback extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Default implements IAudioSharingCallback {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class _Parcel {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements IAudioSharingCallback {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements IAudioSharingCallback {
            public IBinder k;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.k;
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.motorola.bluetooth.services.IAudioSharingCallback");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.motorola.bluetooth.services.IAudioSharingCallback");
                return true;
            }
            byte b = 0;
            switch (i) {
                case 1:
                    int i3 = parcel.readInt();
                    int i4 = parcel.readInt();
                    AudioShareClient audioShareClient = ((AudioShareClient$mCallback$1) this).k;
                    AudioShareClient.a(audioShareClient, new o1(audioShareClient, i3, i4));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    AudioShareClient audioShareClient2 = ((AudioShareClient$mCallback$1) this).k;
                    AudioShareClient.a(audioShareClient2, new m1(audioShareClient2, parcel.readInt(), 2, b));
                    parcel2.writeNoException();
                    return true;
                case 3:
                    int i5 = parcel.readInt();
                    int i6 = parcel.readInt();
                    AudioShareClient audioShareClient3 = ((AudioShareClient$mCallback$1) this).k;
                    AudioShareClient.a(audioShareClient3, new m1(audioShareClient3, i5, i6));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    AudioShareClient audioShareClient4 = ((AudioShareClient$mCallback$1) this).k;
                    AudioShareClient.a(audioShareClient4, new m1(audioShareClient4, parcel.readInt(), 4, b));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    int i7 = parcel.readInt();
                    int i8 = parcel.readInt();
                    AudioShareClient audioShareClient5 = ((AudioShareClient$mCallback$1) this).k;
                    AudioShareClient.a(audioShareClient5, new t(audioShareClient5, i7, i8));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    int i9 = parcel.readInt();
                    int i10 = parcel.readInt();
                    AudioShareClient audioShareClient6 = ((AudioShareClient$mCallback$1) this).k;
                    AudioShareClient.a(audioShareClient6, new t(audioShareClient6, i9, i10));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    int i11 = parcel.readInt();
                    int i12 = parcel.readInt();
                    AudioShareClient audioShareClient7 = ((AudioShareClient$mCallback$1) this).k;
                    AudioShareClient.a(audioShareClient7, new t(audioShareClient7, i11, i12));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    int i13 = parcel.readInt();
                    int i14 = parcel.readInt();
                    AudioShareClient audioShareClient8 = ((AudioShareClient$mCallback$1) this).k;
                    AudioShareClient.a(audioShareClient8, new t(audioShareClient8, i13, i14));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    int i15 = parcel.readInt();
                    BroadcastMetadataCompat broadcastMetadataCompatCreateFromParcel = parcel.readInt() != 0 ? BroadcastMetadataCompat.CREATOR.createFromParcel(parcel) : null;
                    AudioShareClient audioShareClient9 = ((AudioShareClient$mCallback$1) this).k;
                    AudioShareClient.a(audioShareClient9, new p1(i15, b, audioShareClient9, broadcastMetadataCompatCreateFromParcel));
                    parcel2.writeNoException();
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
