package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public interface IFragmentWrapper extends IInterface {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class Stub extends com.google.android.gms.internal.common.zzb implements IFragmentWrapper {
        public Stub() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        @Override // com.google.android.gms.internal.common.zzb
        public final boolean c(int i, Parcel parcel, Parcel parcel2) {
            boolean z;
            switch (i) {
                case 2:
                    ObjectWrapper objectWrapperB2 = b2();
                    parcel2.writeNoException();
                    zzc.c(parcel2, objectWrapperB2);
                    return true;
                case 3:
                    Bundle bundleB = b();
                    parcel2.writeNoException();
                    int i2 = zzc.a;
                    if (bundleB == null) {
                        parcel2.writeInt(0);
                    } else {
                        parcel2.writeInt(1);
                        bundleB.writeToParcel(parcel2, 1);
                    }
                    return true;
                case 4:
                    int i3 = i();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                case 5:
                    IFragmentWrapper iFragmentWrapperG4 = g4();
                    parcel2.writeNoException();
                    zzc.c(parcel2, iFragmentWrapperG4);
                    return true;
                case 6:
                    ObjectWrapper objectWrapperP = P();
                    parcel2.writeNoException();
                    zzc.c(parcel2, objectWrapperP);
                    return true;
                case 7:
                    boolean zM4 = M4();
                    parcel2.writeNoException();
                    int i4 = zzc.a;
                    parcel2.writeInt(zM4 ? 1 : 0);
                    return true;
                case 8:
                    String strP4 = p4();
                    parcel2.writeNoException();
                    parcel2.writeString(strP4);
                    return true;
                case 9:
                    IFragmentWrapper iFragmentWrapperQ1 = q1();
                    parcel2.writeNoException();
                    zzc.c(parcel2, iFragmentWrapperQ1);
                    return true;
                case 10:
                    int iF = f();
                    parcel2.writeNoException();
                    parcel2.writeInt(iF);
                    return true;
                case 11:
                    boolean zJ5 = J5();
                    parcel2.writeNoException();
                    int i5 = zzc.a;
                    parcel2.writeInt(zJ5 ? 1 : 0);
                    return true;
                case 12:
                    ObjectWrapper objectWrapperQ0 = q0();
                    parcel2.writeNoException();
                    zzc.c(parcel2, objectWrapperQ0);
                    return true;
                case 13:
                    boolean zH3 = h3();
                    parcel2.writeNoException();
                    int i6 = zzc.a;
                    parcel2.writeInt(zH3 ? 1 : 0);
                    return true;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    boolean zO3 = O3();
                    parcel2.writeNoException();
                    int i7 = zzc.a;
                    parcel2.writeInt(zO3 ? 1 : 0);
                    return true;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    boolean zM1 = m1();
                    parcel2.writeNoException();
                    int i8 = zzc.a;
                    parcel2.writeInt(zM1 ? 1 : 0);
                    return true;
                case 16:
                    boolean zJ2 = j2();
                    parcel2.writeNoException();
                    int i9 = zzc.a;
                    parcel2.writeInt(zJ2 ? 1 : 0);
                    return true;
                case 17:
                    boolean zK = K();
                    parcel2.writeNoException();
                    int i10 = zzc.a;
                    parcel2.writeInt(zK ? 1 : 0);
                    return true;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    boolean zH0 = h0();
                    parcel2.writeNoException();
                    int i11 = zzc.a;
                    parcel2.writeInt(zH0 ? 1 : 0);
                    return true;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    boolean zZ5 = z5();
                    parcel2.writeNoException();
                    int i12 = zzc.a;
                    parcel2.writeInt(zZ5 ? 1 : 0);
                    return true;
                case 20:
                    IObjectWrapper iObjectWrapperD = IObjectWrapper.Stub.d(parcel.readStrongBinder());
                    zzc.b(parcel);
                    X2(iObjectWrapperD);
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    int i13 = zzc.a;
                    z = parcel.readInt() != 0;
                    zzc.b(parcel);
                    n(z);
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    int i14 = zzc.a;
                    z = parcel.readInt() != 0;
                    zzc.b(parcel);
                    V(z);
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    int i15 = zzc.a;
                    z = parcel.readInt() != 0;
                    zzc.b(parcel);
                    u0(z);
                    parcel2.writeNoException();
                    return true;
                case 24:
                    int i16 = zzc.a;
                    z = parcel.readInt() != 0;
                    zzc.b(parcel);
                    Q4(z);
                    parcel2.writeNoException();
                    return true;
                case 25:
                    Intent intent = (Intent) zzc.a(parcel, Intent.CREATOR);
                    zzc.b(parcel);
                    h1(intent);
                    parcel2.writeNoException();
                    return true;
                case 26:
                    Intent intent2 = (Intent) zzc.a(parcel, Intent.CREATOR);
                    int i17 = parcel.readInt();
                    zzc.b(parcel);
                    o1(intent2, i17);
                    parcel2.writeNoException();
                    return true;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    IObjectWrapper iObjectWrapperD2 = IObjectWrapper.Stub.d(parcel.readStrongBinder());
                    zzc.b(parcel);
                    y3(iObjectWrapperD2);
                    parcel2.writeNoException();
                    return true;
                default:
                    return false;
            }
        }
    }

    boolean J5();

    boolean K();

    boolean M4();

    boolean O3();

    ObjectWrapper P();

    void Q4(boolean z);

    void V(boolean z);

    void X2(IObjectWrapper iObjectWrapper);

    Bundle b();

    ObjectWrapper b2();

    int f();

    IFragmentWrapper g4();

    boolean h0();

    void h1(Intent intent);

    boolean h3();

    int i();

    boolean j2();

    boolean m1();

    void n(boolean z);

    void o1(Intent intent, int i);

    String p4();

    ObjectWrapper q0();

    IFragmentWrapper q1();

    void u0(boolean z);

    void y3(IObjectWrapper iObjectWrapper);

    boolean z5();
}
