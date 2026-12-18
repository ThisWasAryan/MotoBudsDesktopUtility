package com.moto.smartconnect.plugin;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.moto.smartconnect.plugin.bean.ChannelInfo;
import com.moto.smartconnect.plugin.bean.LocalDeviceInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface ISmartConnectIotApi extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Default implements ISmartConnectIotApi {
        @Override // com.moto.smartconnect.plugin.ISmartConnectIotApi
        public final void E3() {
            throw null;
        }

        @Override // com.moto.smartconnect.plugin.ISmartConnectIotApi
        public final void F5() {
            throw null;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        @Override // com.moto.smartconnect.plugin.ISmartConnectIotApi
        public final int e() {
            return 0;
        }

        @Override // com.moto.smartconnect.plugin.ISmartConnectIotApi
        public final void o5() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class _Parcel {
        public static void a(Parcel parcel, Parcelable parcelable) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, 1);
            }
        }
    }

    int B3();

    void E3();

    LocalDeviceInfo F0();

    void F5();

    void R4();

    long W();

    boolean a();

    void d3();

    int e();

    ISmartConnectIotRemoteAIApi j3();

    void l2();

    ChannelInfo m();

    void o5();

    List x0();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements ISmartConnectIotApi {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements ISmartConnectIotApi {
            @Override // com.moto.smartconnect.plugin.ISmartConnectIotApi
            public final void E3() {
                throw null;
            }

            @Override // com.moto.smartconnect.plugin.ISmartConnectIotApi
            public final void F5() {
                throw null;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return null;
            }

            @Override // com.moto.smartconnect.plugin.ISmartConnectIotApi
            public final int e() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.moto.smartconnect.plugin.ISmartConnectIotApi");
                    throw null;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.moto.smartconnect.plugin.ISmartConnectIotApi
            public final void o5() {
                throw null;
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            IInterface iInterfaceQueryLocalInterface;
            IInterface iInterfaceQueryLocalInterface2;
            IInterface iInterfaceQueryLocalInterface3;
            IInterface iInterfaceQueryLocalInterface4;
            IInterface iInterfaceQueryLocalInterface5;
            IInterface iInterfaceQueryLocalInterface6;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.moto.smartconnect.plugin.ISmartConnectIotApi");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.moto.smartconnect.plugin.ISmartConnectIotApi");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.readString();
                    parcel.readInt();
                    boolean zA = a();
                    parcel2.writeNoException();
                    parcel2.writeInt(zA ? 1 : 0);
                    return true;
                case 2:
                    List listX0 = x0();
                    parcel2.writeNoException();
                    if (listX0 == null) {
                        parcel2.writeInt(-1);
                        return true;
                    }
                    int size = listX0.size();
                    parcel2.writeInt(size);
                    for (int i3 = 0; i3 < size; i3++) {
                        _Parcel.a(parcel2, (Parcelable) listX0.get(i3));
                    }
                    return true;
                case 3:
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder != null && (iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.moto.smartconnect.plugin.IDeviceListener")) != null && (iInterfaceQueryLocalInterface instanceof IDeviceListener)) {
                    }
                    F5();
                    throw null;
                case 4:
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null && (iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.moto.smartconnect.plugin.IDeviceListener")) != null && (iInterfaceQueryLocalInterface2 instanceof IDeviceListener)) {
                    }
                    R4();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.readString();
                    ChannelInfo channelInfoM = m();
                    parcel2.writeNoException();
                    _Parcel.a(parcel2, channelInfoM);
                    return true;
                case 6:
                    IBinder strongBinder3 = parcel.readStrongBinder();
                    if (strongBinder3 != null && (iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.moto.smartconnect.plugin.IChannelInfoListener")) != null && (iInterfaceQueryLocalInterface3 instanceof IChannelInfoListener)) {
                    }
                    E3();
                    throw null;
                case 7:
                    IBinder strongBinder4 = parcel.readStrongBinder();
                    if (strongBinder4 != null && (iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.moto.smartconnect.plugin.IChannelInfoListener")) != null && (iInterfaceQueryLocalInterface4 instanceof IChannelInfoListener)) {
                    }
                    d3();
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.readInt();
                    parcel.readInt();
                    parcel.readString();
                    parcel.readString();
                    long jW = W();
                    parcel2.writeNoException();
                    parcel2.writeLong(jW);
                    return true;
                case 9:
                    parcel.readInt();
                    IBinder strongBinder5 = parcel.readStrongBinder();
                    if (strongBinder5 != null && (iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.moto.smartconnect.plugin.IRecvMsgListener")) != null && (iInterfaceQueryLocalInterface5 instanceof IRecvMsgListener)) {
                    }
                    o5();
                    throw null;
                case 10:
                    parcel.readInt();
                    IBinder strongBinder6 = parcel.readStrongBinder();
                    if (strongBinder6 != null && (iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.moto.smartconnect.plugin.IRecvMsgListener")) != null && (iInterfaceQueryLocalInterface6 instanceof IRecvMsgListener)) {
                    }
                    l2();
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.readString();
                    parcel.readInt();
                    parcel.readString();
                    int iB3 = B3();
                    parcel2.writeNoException();
                    parcel2.writeInt(iB3);
                    return true;
                case 12:
                    LocalDeviceInfo localDeviceInfoF0 = F0();
                    parcel2.writeNoException();
                    _Parcel.a(parcel2, localDeviceInfoF0);
                    return true;
                case 13:
                    int iE = e();
                    parcel2.writeNoException();
                    parcel2.writeInt(iE);
                    return true;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    ISmartConnectIotRemoteAIApi iSmartConnectIotRemoteAIApiJ3 = j3();
                    parcel2.writeNoException();
                    parcel2.writeStrongInterface(iSmartConnectIotRemoteAIApiJ3);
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
