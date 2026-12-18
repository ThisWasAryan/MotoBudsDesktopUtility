package com.motorola.mobiledesktop.core;

import android.bluetooth.BluetoothDevice;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public interface IMotoDesktopManager extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Default implements IMotoDesktopManager {
        @Override // com.motorola.mobiledesktop.core.IMotoDesktopManager
        public final boolean F4(BluetoothDevice bluetoothDevice) {
            return false;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        @Override // com.motorola.mobiledesktop.core.IMotoDesktopManager
        public final boolean o2(BluetoothDevice bluetoothDevice) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class _Parcel {
        public static Object a(Parcel parcel) {
            Parcelable.Creator creator = BluetoothDevice.CREATOR;
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    void A();

    void A0();

    int A1();

    void A3();

    void A4();

    void A5();

    void B();

    void B0();

    void B1();

    void B2();

    void B4();

    void B5();

    boolean C();

    void C0();

    void C1();

    void C3();

    void C4();

    void C5();

    void D();

    void D0();

    int[] D2();

    void D4();

    void E();

    void E0();

    int E2();

    void E4();

    void F();

    boolean F1();

    boolean F2();

    void F3();

    boolean F4(BluetoothDevice bluetoothDevice);

    int G0();

    void G1();

    void G2();

    void G3();

    void G4();

    void G5();

    void H0();

    void H2();

    void H3();

    int H4();

    boolean H5();

    void I();

    void I1();

    void I2();

    boolean I3();

    void I4();

    boolean I5();

    void J();

    void J0();

    void J1();

    void J2();

    void J3();

    boolean J4();

    void K0();

    void K1();

    void K4();

    void L0();

    void L1();

    void L3();

    boolean L4();

    void M();

    int M0();

    void M1();

    void M3();

    void N();

    void N0();

    void N1();

    void N2();

    void N3();

    void N4();

    void O();

    int O2();

    void P0();

    void P2();

    void P3();

    void P4();

    int Q();

    void Q2();

    void R();

    void R0();

    void R1();

    void R2();

    void R3();

    void S();

    void S3();

    void S4();

    void T();

    boolean T0();

    void T1();

    boolean T3();

    void U();

    boolean U2();

    void U3();

    void U4();

    boolean V0();

    void V1();

    int V2();

    void V4();

    boolean W0();

    boolean W2();

    void W3();

    void W4();

    void X();

    void X0();

    void X1();

    void X3();

    void X4();

    void Y1();

    boolean Y3();

    void Y4();

    void Z();

    void Z2();

    void Z3();

    void Z4();

    void a0();

    void a1();

    void a2();

    void a3();

    void a4();

    void a5();

    void b0();

    void b1();

    void b3();

    void b4();

    void b5();

    void c0();

    void c1();

    String c2();

    boolean c3();

    boolean c4();

    void c5();

    void d0();

    void d1();

    void d2();

    int d4();

    int e();

    void e1();

    void e2();

    int e3();

    boolean e4();

    int e5();

    void f0();

    void f1();

    void f2();

    boolean f3();

    void f4();

    void f5();

    void g0();

    void g1();

    int g3();

    void g5();

    void getIntent();

    int h();

    void h4();

    void h5();

    void i1();

    void i2();

    void i4();

    void i5();

    void j();

    void j0();

    void j1();

    void j4();

    void j5();

    void k();

    void k0();

    void k1();

    int k2();

    void k3();

    void k4();

    int k5();

    void l();

    void l1();

    void l3();

    void l4();

    void l5();

    void m0();

    void m2();

    void n1();

    int n2();

    void n3();

    void n4();

    void n5();

    void o();

    void o0();

    boolean o2(BluetoothDevice bluetoothDevice);

    boolean o3();

    void o4();

    void p1();

    boolean p2();

    int p3();

    void p5();

    void q();

    void q3();

    void q4();

    void r();

    boolean r0();

    long r1();

    void r3();

    void r5();

    boolean s();

    float s0();

    void s2();

    void s3();

    void s4();

    void s5();

    void t();

    void t0();

    void t1();

    void t2();

    void t3();

    long t4();

    void t5();

    void u();

    void u1();

    void u2();

    void u3();

    void u4();

    void u5();

    void v();

    void v0();

    void v1();

    void v2();

    void v3();

    void v4();

    int v5();

    void w();

    void w0();

    void w1();

    void w2();

    void w3();

    void w4();

    void w5();

    void x();

    void x1();

    void x2();

    void x4();

    void y();

    void y0();

    boolean y1();

    void y2();

    void y5();

    void z0();

    void z1();

    void z3();

    boolean z4();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends Binder implements IMotoDesktopManager {

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public static class Proxy implements IMotoDesktopManager {
            public IBinder k;

            @Override // com.motorola.mobiledesktop.core.IMotoDesktopManager
            public final boolean F4(BluetoothDevice bluetoothDevice) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.mobiledesktop.core.IMotoDesktopManager");
                    parcelObtain.writeInt(1);
                    bluetoothDevice.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeInt(1);
                    this.k.transact(92, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.k;
            }

            @Override // com.motorola.mobiledesktop.core.IMotoDesktopManager
            public final boolean o2(BluetoothDevice bluetoothDevice) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.motorola.mobiledesktop.core.IMotoDesktopManager");
                    parcelObtain.writeInt(1);
                    bluetoothDevice.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeInt(0);
                    this.k.transact(90, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static IMotoDesktopManager c(IBinder iBinder) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.motorola.mobiledesktop.core.IMotoDesktopManager");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMotoDesktopManager)) {
                return (IMotoDesktopManager) iInterfaceQueryLocalInterface;
            }
            Proxy proxy = new Proxy();
            proxy.k = iBinder;
            return proxy;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.motorola.mobiledesktop.core.IMotoDesktopManager");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.motorola.mobiledesktop.core.IMotoDesktopManager");
                return true;
            }
            switch (i) {
                case 1:
                    int iE2 = E2();
                    parcel2.writeNoException();
                    parcel2.writeInt(iE2);
                    return true;
                case 2:
                    u();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    A0();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    n4();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    v4();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    u3();
                    parcel2.writeNoException();
                    return true;
                case 7:
                    j4();
                    parcel2.writeNoException();
                    return true;
                case 8:
                    F3();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    C3();
                    parcel2.writeNoException();
                    return true;
                case 10:
                    X4();
                    parcel2.writeNoException();
                    return true;
                case 11:
                    e1();
                    parcel2.writeNoException();
                    return true;
                case 12:
                    q4();
                    parcel2.writeNoException();
                    return true;
                case 13:
                    c0();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    K1();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    w2();
                    parcel2.writeNoException();
                    return true;
                case 16:
                    i5();
                    parcel2.writeNoException();
                    return true;
                case 17:
                    W4();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    A();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    boolean zT3 = T3();
                    parcel2.writeNoException();
                    parcel2.writeInt(zT3 ? 1 : 0);
                    return true;
                case 20:
                    int iH4 = H4();
                    parcel2.writeNoException();
                    parcel2.writeInt(iH4);
                    return true;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    i1();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    int iG0 = G0();
                    parcel2.writeNoException();
                    parcel2.writeInt(iG0);
                    return true;
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    o();
                    parcel2.writeNoException();
                    return true;
                case 24:
                    J();
                    parcel2.writeNoException();
                    return true;
                case 25:
                    W3();
                    parcel2.writeNoException();
                    return true;
                case 26:
                    Z3();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    int[] iArrD2 = D2();
                    parcel2.writeNoException();
                    parcel2.writeIntArray(iArrD2);
                    return true;
                case 28:
                    i2();
                    parcel2.writeNoException();
                    return true;
                case 29:
                    w3();
                    parcel2.writeNoException();
                    return true;
                case 30:
                    int iE = e();
                    parcel2.writeNoException();
                    parcel2.writeInt(iE);
                    return true;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    a1();
                    parcel2.writeNoException();
                    return true;
                case 32:
                    f1();
                    parcel2.writeNoException();
                    return true;
                case 33:
                    x();
                    parcel2.writeNoException();
                    return true;
                case 34:
                    J3();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                    S4();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    boolean zC3 = c3();
                    parcel2.writeNoException();
                    parcel2.writeInt(zC3 ? 1 : 0);
                    return true;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    f5();
                    parcel2.writeNoException();
                    return true;
                case 38:
                    t3();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    I4();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    k3();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    B4();
                    parcel2.writeNoException();
                    return true;
                case 42:
                    I2();
                    parcel2.writeNoException();
                    return true;
                case 43:
                    B0();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    w5();
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    M3();
                    parcel2.writeNoException();
                    return true;
                case 46:
                    o4();
                    parcel2.writeNoException();
                    return true;
                case 47:
                    c5();
                    parcel2.writeNoException();
                    return true;
                case WindowInsetsSides.e /* 48 */:
                    U3();
                    parcel2.writeNoException();
                    return true;
                case 49:
                    r();
                    parcel2.writeNoException();
                    return true;
                case 50:
                    p1();
                    parcel2.writeNoException();
                    return true;
                case 51:
                    U4();
                    parcel2.writeNoException();
                    return true;
                case 52:
                    N1();
                    parcel2.writeNoException();
                    return true;
                case 53:
                    boolean zS = s();
                    parcel2.writeNoException();
                    parcel2.writeInt(zS ? 1 : 0);
                    return true;
                case 54:
                    t();
                    parcel2.writeNoException();
                    return true;
                case 55:
                    x1();
                    parcel2.writeNoException();
                    return true;
                case 56:
                    boolean zI5 = I5();
                    parcel2.writeNoException();
                    parcel2.writeInt(zI5 ? 1 : 0);
                    return true;
                case 57:
                    t1();
                    parcel2.writeNoException();
                    return true;
                case 58:
                    int iG3 = g3();
                    parcel2.writeNoException();
                    parcel2.writeInt(iG3);
                    return true;
                case 59:
                    B5();
                    parcel2.writeNoException();
                    return true;
                case 60:
                    R1();
                    parcel2.writeNoException();
                    return true;
                case 61:
                    long jT4 = t4();
                    parcel2.writeNoException();
                    parcel2.writeLong(jT4);
                    return true;
                case 62:
                    long jR1 = r1();
                    parcel2.writeNoException();
                    parcel2.writeLong(jR1);
                    return true;
                case 63:
                    k4();
                    parcel2.writeNoException();
                    return true;
                case 64:
                    f4();
                    parcel2.writeNoException();
                    return true;
                case 65:
                    X1();
                    parcel2.writeNoException();
                    return true;
                case 66:
                    f0();
                    parcel2.writeNoException();
                    return true;
                case 67:
                    n1();
                    parcel2.writeNoException();
                    return true;
                case 68:
                    G2();
                    parcel2.writeNoException();
                    return true;
                case 69:
                    g5();
                    parcel2.writeNoException();
                    return true;
                case 70:
                    b5();
                    parcel2.writeNoException();
                    return true;
                case 71:
                    J0();
                    parcel2.writeNoException();
                    return true;
                case 72:
                    j();
                    parcel2.writeNoException();
                    return true;
                case 73:
                    N4();
                    parcel2.writeNoException();
                    return true;
                case 74:
                    u1();
                    parcel2.writeNoException();
                    return true;
                case 75:
                    v1();
                    parcel2.writeNoException();
                    return true;
                case 76:
                    a0();
                    parcel2.writeNoException();
                    return true;
                case 77:
                    S();
                    parcel2.writeNoException();
                    return true;
                case 78:
                    A4();
                    parcel2.writeNoException();
                    return true;
                case 79:
                    boolean zZ4 = z4();
                    parcel2.writeNoException();
                    parcel2.writeInt(zZ4 ? 1 : 0);
                    return true;
                case 80:
                    Z();
                    parcel2.writeNoException();
                    return true;
                case 81:
                    I();
                    parcel2.writeNoException();
                    return true;
                case 82:
                    X();
                    parcel2.writeNoException();
                    return true;
                case 83:
                    r5();
                    parcel2.writeNoException();
                    return true;
                case 84:
                    int iV5 = v5();
                    parcel2.writeNoException();
                    parcel2.writeInt(iV5);
                    return true;
                case 85:
                    String strC2 = c2();
                    parcel2.writeNoException();
                    parcel2.writeString(strC2);
                    return true;
                case 86:
                    G3();
                    parcel2.writeNoException();
                    return true;
                case 87:
                    E4();
                    parcel2.writeNoException();
                    return true;
                case 88:
                    H0();
                    parcel2.writeNoException();
                    return true;
                case 89:
                    Parcelable.Creator creator = BluetoothDevice.CREATOR;
                    boolean zI3 = I3();
                    parcel2.writeNoException();
                    parcel2.writeInt(zI3 ? 1 : 0);
                    return true;
                case 90:
                    Parcelable.Creator creator2 = BluetoothDevice.CREATOR;
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) _Parcel.a(parcel);
                    parcel.readInt();
                    boolean zO2 = o2(bluetoothDevice);
                    parcel2.writeNoException();
                    parcel2.writeInt(zO2 ? 1 : 0);
                    return true;
                case 91:
                    Parcelable.Creator creator3 = BluetoothDevice.CREATOR;
                    boolean zW0 = W0();
                    parcel2.writeNoException();
                    parcel2.writeInt(zW0 ? 1 : 0);
                    return true;
                case 92:
                    Parcelable.Creator creator4 = BluetoothDevice.CREATOR;
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) _Parcel.a(parcel);
                    parcel.readInt();
                    boolean zF4 = F4(bluetoothDevice2);
                    parcel2.writeNoException();
                    parcel2.writeInt(zF4 ? 1 : 0);
                    return true;
                case 93:
                    l4();
                    parcel2.writeNoException();
                    return true;
                case 94:
                    boolean zY3 = Y3();
                    parcel2.writeNoException();
                    parcel2.writeInt(zY3 ? 1 : 0);
                    return true;
                case 95:
                    int iP3 = p3();
                    parcel2.writeNoException();
                    parcel2.writeInt(iP3);
                    return true;
                case 96:
                    c1();
                    parcel2.writeNoException();
                    return true;
                case 97:
                    U();
                    parcel2.writeNoException();
                    return true;
                case 98:
                    b1();
                    parcel2.writeNoException();
                    return true;
                case 99:
                    D();
                    parcel2.writeNoException();
                    return true;
                case 100:
                    C0();
                    parcel2.writeNoException();
                    return true;
                case 101:
                    s3();
                    parcel2.writeNoException();
                    return true;
                case 102:
                    L0();
                    parcel2.writeNoException();
                    return true;
                case 103:
                    B1();
                    parcel2.writeNoException();
                    return true;
                case 104:
                    m2();
                    parcel2.writeNoException();
                    return true;
                case 105:
                    y0();
                    parcel2.writeNoException();
                    return true;
                case 106:
                    Z4();
                    parcel2.writeNoException();
                    return true;
                case 107:
                    d2();
                    parcel2.writeNoException();
                    return true;
                case 108:
                    parcel.readString();
                    H3();
                    parcel2.writeNoException();
                    return true;
                case 109:
                    V1();
                    parcel2.writeNoException();
                    return true;
                case 110:
                    int iH = h();
                    parcel2.writeNoException();
                    parcel2.writeInt(iH);
                    return true;
                case 111:
                    y();
                    parcel2.writeNoException();
                    return true;
                case 112:
                    boolean zH5 = H5();
                    parcel2.writeNoException();
                    parcel2.writeInt(zH5 ? 1 : 0);
                    return true;
                case 113:
                    boolean zF1 = F1();
                    parcel2.writeNoException();
                    parcel2.writeInt(zF1 ? 1 : 0);
                    return true;
                case 114:
                    boolean zP2 = p2();
                    parcel2.writeNoException();
                    parcel2.writeInt(zP2 ? 1 : 0);
                    return true;
                case 115:
                    a4();
                    parcel2.writeNoException();
                    return true;
                case 116:
                    A3();
                    parcel2.writeNoException();
                    return true;
                case 117:
                    T1();
                    parcel2.writeNoException();
                    return true;
                case 118:
                    boolean zC = C();
                    parcel2.writeNoException();
                    parcel2.writeInt(zC ? 1 : 0);
                    return true;
                case 119:
                    Y4();
                    parcel2.writeNoException();
                    return true;
                case 120:
                    w0();
                    parcel2.writeNoException();
                    return true;
                case 121:
                    int iK5 = k5();
                    parcel2.writeNoException();
                    parcel2.writeInt(iK5);
                    return true;
                case 122:
                    y5();
                    parcel2.writeNoException();
                    return true;
                case 123:
                    int iA1 = A1();
                    parcel2.writeNoException();
                    parcel2.writeInt(iA1);
                    return true;
                case 124:
                    g0();
                    parcel2.writeNoException();
                    return true;
                case 125:
                    a5();
                    parcel2.writeNoException();
                    return true;
                case 126:
                    g1();
                    parcel2.writeNoException();
                    return true;
                case 127:
                    p5();
                    parcel2.writeNoException();
                    return true;
                case 128:
                    parcel.readString();
                    z3();
                    parcel2.writeNoException();
                    return true;
                case 129:
                    v3();
                    parcel2.writeNoException();
                    return true;
                case 130:
                    C4();
                    parcel2.writeNoException();
                    return true;
                case 131:
                    v2();
                    parcel2.writeNoException();
                    return true;
                case 132:
                    t2();
                    parcel2.writeNoException();
                    return true;
                case 133:
                    E0();
                    parcel2.writeNoException();
                    return true;
                case 134:
                    J2();
                    parcel2.writeNoException();
                    return true;
                case 135:
                    Z2();
                    parcel2.writeNoException();
                    return true;
                case 136:
                    getIntent();
                    parcel2.writeNoException();
                    return true;
                case 137:
                    Q2();
                    parcel2.writeNoException();
                    return true;
                case 138:
                    N0();
                    parcel2.writeNoException();
                    return true;
                case 139:
                    P3();
                    parcel2.writeNoException();
                    return true;
                case 140:
                    R();
                    parcel2.writeNoException();
                    return true;
                case 141:
                    w();
                    parcel2.writeNoException();
                    return true;
                case 142:
                    boolean zT0 = T0();
                    parcel2.writeNoException();
                    parcel2.writeInt(zT0 ? 1 : 0);
                    return true;
                case 143:
                    h5();
                    parcel2.writeNoException();
                    return true;
                case 144:
                    j0();
                    parcel2.writeNoException();
                    return true;
                case 145:
                    int iK2 = k2();
                    parcel2.writeNoException();
                    parcel2.writeInt(iK2);
                    return true;
                case 146:
                    boolean zO3 = o3();
                    parcel2.writeNoException();
                    parcel2.writeInt(zO3 ? 1 : 0);
                    return true;
                case 147:
                    int iN2 = n2();
                    parcel2.writeNoException();
                    parcel2.writeInt(iN2);
                    return true;
                case 148:
                    v();
                    parcel2.writeNoException();
                    return true;
                case 149:
                    boolean zR0 = r0();
                    parcel2.writeNoException();
                    parcel2.writeInt(zR0 ? 1 : 0);
                    return true;
                case 150:
                    int iE5 = e5();
                    parcel2.writeNoException();
                    parcel2.writeInt(iE5);
                    return true;
                case 151:
                    K0();
                    parcel2.writeNoException();
                    return true;
                case 152:
                    boolean zJ4 = J4();
                    parcel2.writeNoException();
                    parcel2.writeInt(zJ4 ? 1 : 0);
                    return true;
                case 153:
                    int iQ = Q();
                    parcel2.writeNoException();
                    parcel2.writeInt(iQ);
                    return true;
                case 154:
                    m0();
                    parcel2.writeNoException();
                    return true;
                case 155:
                    boolean zW2 = W2();
                    parcel2.writeNoException();
                    parcel2.writeInt(zW2 ? 1 : 0);
                    return true;
                case 156:
                    R2();
                    parcel2.writeNoException();
                    return true;
                case 157:
                    d1();
                    parcel2.writeNoException();
                    return true;
                case 158:
                    M();
                    parcel2.writeNoException();
                    return true;
                case 159:
                    l();
                    parcel2.writeNoException();
                    return true;
                case 160:
                    l3();
                    parcel2.writeNoException();
                    return true;
                case 161:
                    t0();
                    parcel2.writeNoException();
                    return true;
                case 162:
                    N3();
                    parcel2.writeNoException();
                    return true;
                case 163:
                    b4();
                    parcel2.writeNoException();
                    return true;
                case 164:
                    v0();
                    parcel2.writeNoException();
                    return true;
                case 165:
                    n5();
                    parcel2.writeNoException();
                    return true;
                case 166:
                    Y1();
                    parcel2.writeNoException();
                    return true;
                case 167:
                    q();
                    parcel2.writeNoException();
                    return true;
                case 168:
                    P0();
                    parcel2.writeNoException();
                    return true;
                case 169:
                    N();
                    parcel2.writeNoException();
                    return true;
                case 170:
                    P2();
                    parcel2.writeNoException();
                    return true;
                case 171:
                    t5();
                    parcel2.writeNoException();
                    return true;
                case 172:
                    j1();
                    parcel2.writeNoException();
                    return true;
                case 173:
                    J1();
                    parcel2.writeNoException();
                    return true;
                case 174:
                    G5();
                    parcel2.writeNoException();
                    return true;
                case 175:
                    int iD4 = d4();
                    parcel2.writeNoException();
                    parcel2.writeInt(iD4);
                    return true;
                case 176:
                    float fS0 = s0();
                    parcel2.writeNoException();
                    parcel2.writeFloat(fS0);
                    return true;
                case 177:
                    N2();
                    parcel2.writeNoException();
                    return true;
                case 178:
                    d0();
                    parcel2.writeNoException();
                    return true;
                case 179:
                    int iO2 = O2();
                    parcel2.writeNoException();
                    parcel2.writeInt(iO2);
                    return true;
                case 180:
                    G1();
                    parcel2.writeNoException();
                    return true;
                case 181:
                    C5();
                    parcel2.writeNoException();
                    return true;
                case 182:
                    int iV2 = V2();
                    parcel2.writeNoException();
                    parcel2.writeInt(iV2);
                    return true;
                case 183:
                    L1();
                    parcel2.writeNoException();
                    return true;
                case 184:
                    D4();
                    parcel2.writeNoException();
                    return true;
                case 185:
                    V4();
                    parcel2.writeNoException();
                    return true;
                case 186:
                    h4();
                    parcel2.writeNoException();
                    return true;
                case 187:
                    X0();
                    parcel2.writeNoException();
                    return true;
                case 188:
                    E();
                    parcel2.writeNoException();
                    return true;
                case 189:
                    s2();
                    parcel2.writeNoException();
                    return true;
                case 190:
                    boolean zC4 = c4();
                    parcel2.writeNoException();
                    parcel2.writeInt(zC4 ? 1 : 0);
                    return true;
                case 191:
                    R0();
                    parcel2.writeNoException();
                    return true;
                case 192:
                    S3();
                    parcel2.writeNoException();
                    return true;
                case 193:
                    u4();
                    parcel2.writeNoException();
                    return true;
                case 194:
                    z1();
                    parcel2.writeNoException();
                    return true;
                case 195:
                    C1();
                    parcel2.writeNoException();
                    return true;
                case 196:
                    H2();
                    parcel2.writeNoException();
                    return true;
                case 197:
                    z0();
                    parcel2.writeNoException();
                    return true;
                case 198:
                    y2();
                    parcel2.writeNoException();
                    return true;
                case 199:
                    o0();
                    parcel2.writeNoException();
                    return true;
                case 200:
                    n3();
                    parcel2.writeNoException();
                    return true;
                case 201:
                    u2();
                    parcel2.writeNoException();
                    return true;
                case 202:
                    I1();
                    parcel2.writeNoException();
                    return true;
                case 203:
                    X3();
                    parcel2.writeNoException();
                    return true;
                case 204:
                    q3();
                    parcel2.writeNoException();
                    return true;
                case 205:
                    b3();
                    parcel2.writeNoException();
                    return true;
                case 206:
                    B();
                    parcel2.writeNoException();
                    return true;
                case 207:
                    M1();
                    parcel2.writeNoException();
                    return true;
                case 208:
                    L3();
                    parcel2.writeNoException();
                    return true;
                case 209:
                    e2();
                    parcel2.writeNoException();
                    return true;
                case 210:
                    s5();
                    parcel2.writeNoException();
                    return true;
                case 211:
                    a3();
                    parcel2.writeNoException();
                    return true;
                case 212:
                    R3();
                    parcel2.writeNoException();
                    return true;
                case 213:
                    x2();
                    parcel2.writeNoException();
                    return true;
                case 214:
                    k();
                    parcel2.writeNoException();
                    return true;
                case 215:
                    boolean zF3 = f3();
                    parcel2.writeNoException();
                    parcel2.writeInt(zF3 ? 1 : 0);
                    return true;
                case 216:
                    w1();
                    parcel2.writeNoException();
                    return true;
                case 217:
                    l1();
                    parcel2.writeNoException();
                    return true;
                case 218:
                    boolean zY1 = y1();
                    parcel2.writeNoException();
                    parcel2.writeInt(zY1 ? 1 : 0);
                    return true;
                case 219:
                    int iE3 = e3();
                    parcel2.writeNoException();
                    parcel2.writeInt(iE3);
                    return true;
                case 220:
                    B2();
                    parcel2.writeNoException();
                    return true;
                case 221:
                    b0();
                    parcel2.writeNoException();
                    return true;
                case 222:
                    T();
                    parcel2.writeNoException();
                    return true;
                case 223:
                    D0();
                    parcel2.writeNoException();
                    return true;
                case 224:
                    u5();
                    parcel2.writeNoException();
                    return true;
                case 225:
                    O();
                    parcel2.writeNoException();
                    return true;
                case 226:
                    boolean zE4 = e4();
                    parcel2.writeNoException();
                    parcel2.writeInt(zE4 ? 1 : 0);
                    return true;
                case 227:
                    K4();
                    parcel2.writeNoException();
                    return true;
                case 228:
                    r3();
                    parcel2.writeNoException();
                    return true;
                case 229:
                    boolean zU2 = U2();
                    parcel2.writeNoException();
                    parcel2.writeInt(zU2 ? 1 : 0);
                    return true;
                case 230:
                    k0();
                    parcel2.writeNoException();
                    return true;
                case 231:
                    x4();
                    parcel2.writeNoException();
                    return true;
                case 232:
                    k1();
                    parcel2.writeNoException();
                    return true;
                case 233:
                    j5();
                    parcel2.writeNoException();
                    return true;
                case 234:
                    f2();
                    parcel2.writeNoException();
                    return true;
                case 235:
                    s4();
                    parcel2.writeNoException();
                    return true;
                case 236:
                    P4();
                    parcel2.writeNoException();
                    return true;
                case 237:
                    l5();
                    parcel2.writeNoException();
                    return true;
                case 238:
                    a2();
                    parcel2.writeNoException();
                    return true;
                case 239:
                    G4();
                    parcel2.writeNoException();
                    return true;
                case 240:
                    F();
                    parcel2.writeNoException();
                    return true;
                case 241:
                    w4();
                    parcel2.writeNoException();
                    return true;
                case 242:
                    i4();
                    parcel2.writeNoException();
                    return true;
                case 243:
                    A5();
                    parcel2.writeNoException();
                    return true;
                case 244:
                    Parcelable.Creator creator5 = BluetoothDevice.CREATOR;
                    boolean zF2 = F2();
                    parcel2.writeNoException();
                    parcel2.writeInt(zF2 ? 1 : 0);
                    return true;
                case 245:
                    parcel.createTypedArrayList(BluetoothDevice.CREATOR);
                    boolean zL4 = L4();
                    parcel2.writeNoException();
                    parcel2.writeInt(zL4 ? 1 : 0);
                    return true;
                case 246:
                    parcel.createTypedArrayList(BluetoothDevice.CREATOR);
                    boolean zV0 = V0();
                    parcel2.writeNoException();
                    parcel2.writeInt(zV0 ? 1 : 0);
                    return true;
                case 247:
                    Parcelable.Creator creator6 = BluetoothDevice.CREATOR;
                    int iM0 = M0();
                    parcel2.writeNoException();
                    parcel2.writeInt(iM0);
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
