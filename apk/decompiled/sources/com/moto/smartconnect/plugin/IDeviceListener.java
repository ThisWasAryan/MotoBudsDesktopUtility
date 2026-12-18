package com.moto.smartconnect.plugin;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.moto.smartconnect.plugin.bean.PluginRemoteClient;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface IDeviceListener extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Default implements IDeviceListener {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class _Parcel {
    }

    void M2();

    void O0();

    void Z1();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements IDeviceListener {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements IDeviceListener {
            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return null;
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.moto.smartconnect.plugin.IDeviceListener");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.moto.smartconnect.plugin.IDeviceListener");
                return true;
            }
            if (i == 1) {
                parcel.createTypedArrayList(PluginRemoteClient.CREATOR);
                Z1();
                throw null;
            }
            if (i == 2) {
                PluginRemoteClient pluginRemoteClientCreateFromParcel = parcel.readInt() != 0 ? PluginRemoteClient.CREATOR.createFromParcel(parcel) : null;
                O0();
                throw null;
            }
            if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            PluginRemoteClient pluginRemoteClientCreateFromParcel2 = parcel.readInt() != 0 ? PluginRemoteClient.CREATOR.createFromParcel(parcel) : null;
            M2();
            throw null;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
