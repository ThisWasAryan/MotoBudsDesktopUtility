package com.moto.smartconnect.plugin;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.moto.smartconnect.plugin.bean.ChannelInfo;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface IChannelInfoListener extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Default implements IChannelInfoListener {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class _Parcel {
    }

    void C2();

    void Q3();

    void y4();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements IChannelInfoListener {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements IChannelInfoListener {
            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return null;
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.moto.smartconnect.plugin.IChannelInfoListener");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.moto.smartconnect.plugin.IChannelInfoListener");
                return true;
            }
            if (i == 1) {
                parcel.createTypedArrayList(ChannelInfo.CREATOR);
                y4();
                throw null;
            }
            if (i == 2) {
                ChannelInfo channelInfoCreateFromParcel = parcel.readInt() != 0 ? ChannelInfo.CREATOR.createFromParcel(parcel) : null;
                Q3();
                throw null;
            }
            if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            ChannelInfo channelInfoCreateFromParcel2 = parcel.readInt() != 0 ? ChannelInfo.CREATOR.createFromParcel(parcel) : null;
            C2();
            throw null;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
