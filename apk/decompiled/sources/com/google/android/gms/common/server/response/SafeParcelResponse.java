package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import defpackage.j;
import defpackage.y5;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
@KeepForSdk
@SafeParcelable.Class
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new zaq();
    public final int f;
    public final Parcel g;
    public final int h;
    public final zan i;
    public final String j;
    public int k;
    public int l;

    public SafeParcelResponse(int i, Parcel parcel, zan zanVar) {
        this.f = i;
        Preconditions.f(parcel);
        this.g = parcel;
        this.h = 2;
        this.i = zanVar;
        this.j = zanVar == null ? null : zanVar.h;
        this.k = 2;
    }

    public static void j(StringBuilder sb, Map map, Parcel parcel) {
        BigInteger bigInteger;
        Parcel parcelObtain;
        BigInteger[] bigIntegerArr;
        long[] jArrCreateLongArray;
        float[] fArrCreateFloatArray;
        double[] dArrCreateDoubleArray;
        BigDecimal[] bigDecimalArr;
        boolean[] zArrCreateBooleanArray;
        String[] strArrCreateStringArray;
        Parcel[] parcelArr;
        BigInteger bigInteger2;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).l, entry);
        }
        sb.append('{');
        int iP = SafeParcelReader.p(parcel);
        boolean z = false;
        while (parcel.dataPosition() < iP) {
            int i = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get((char) i);
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                StringToIntConverter stringToIntConverter = field.p;
                String str2 = field.n;
                int i2 = field.i;
                if (stringToIntConverter != null) {
                    switch (i2) {
                        case 0:
                            m(sb, field, FastJsonResponse.f(field, Integer.valueOf(SafeParcelReader.l(parcel, i))));
                            break;
                        case 1:
                            int iN = SafeParcelReader.n(parcel, i);
                            int iDataPosition = parcel.dataPosition();
                            if (iN == 0) {
                                bigInteger2 = null;
                            } else {
                                byte[] bArrCreateByteArray = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition + iN);
                                bigInteger2 = new BigInteger(bArrCreateByteArray);
                            }
                            m(sb, field, FastJsonResponse.f(field, bigInteger2));
                            break;
                        case 2:
                            m(sb, field, FastJsonResponse.f(field, Long.valueOf(SafeParcelReader.m(parcel, i))));
                            break;
                        case 3:
                            SafeParcelReader.q(parcel, i, 4);
                            m(sb, field, FastJsonResponse.f(field, Float.valueOf(parcel.readFloat())));
                            break;
                        case 4:
                            SafeParcelReader.q(parcel, i, 8);
                            m(sb, field, FastJsonResponse.f(field, Double.valueOf(parcel.readDouble())));
                            break;
                        case 5:
                            m(sb, field, FastJsonResponse.f(field, SafeParcelReader.a(parcel, i)));
                            break;
                        case 6:
                            m(sb, field, FastJsonResponse.f(field, Boolean.valueOf(SafeParcelReader.j(parcel, i))));
                            break;
                        case 7:
                            m(sb, field, FastJsonResponse.f(field, SafeParcelReader.f(parcel, i)));
                            break;
                        case 8:
                        case 9:
                            m(sb, field, FastJsonResponse.f(field, SafeParcelReader.c(parcel, i)));
                            break;
                        case 10:
                            Bundle bundleB = SafeParcelReader.b(parcel, i);
                            HashMap map2 = new HashMap();
                            for (String str3 : bundleB.keySet()) {
                                String string = bundleB.getString(str3);
                                Preconditions.f(string);
                                map2.put(str3, string);
                            }
                            m(sb, field, FastJsonResponse.f(field, map2));
                            break;
                        case 11:
                            j.x("Method does not accept concrete type.");
                            return;
                        default:
                            StringBuilder sb2 = new StringBuilder(36);
                            sb2.append("Unknown field out type = ");
                            sb2.append(i2);
                            throw new IllegalArgumentException(sb2.toString());
                    }
                } else if (field.j) {
                    sb.append("[");
                    switch (i2) {
                        case 0:
                            int[] iArrD = SafeParcelReader.d(parcel, i);
                            int length = iArrD.length;
                            for (int i3 = 0; i3 < length; i3++) {
                                if (i3 != 0) {
                                    sb.append(",");
                                }
                                sb.append(iArrD[i3]);
                            }
                            break;
                        case 1:
                            int iN2 = SafeParcelReader.n(parcel, i);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iN2 == 0) {
                                bigIntegerArr = null;
                            } else {
                                int i4 = parcel.readInt();
                                bigIntegerArr = new BigInteger[i4];
                                for (int i5 = 0; i5 < i4; i5++) {
                                    bigIntegerArr[i5] = new BigInteger(parcel.createByteArray());
                                }
                                parcel.setDataPosition(iDataPosition2 + iN2);
                            }
                            int length2 = bigIntegerArr.length;
                            for (int i6 = 0; i6 < length2; i6++) {
                                if (i6 != 0) {
                                    sb.append(",");
                                }
                                sb.append(bigIntegerArr[i6]);
                            }
                            break;
                        case 2:
                            int iN3 = SafeParcelReader.n(parcel, i);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iN3 == 0) {
                                jArrCreateLongArray = null;
                            } else {
                                jArrCreateLongArray = parcel.createLongArray();
                                parcel.setDataPosition(iDataPosition3 + iN3);
                            }
                            int length3 = jArrCreateLongArray.length;
                            for (int i7 = 0; i7 < length3; i7++) {
                                if (i7 != 0) {
                                    sb.append(",");
                                }
                                sb.append(jArrCreateLongArray[i7]);
                            }
                            break;
                        case 3:
                            int iN4 = SafeParcelReader.n(parcel, i);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iN4 == 0) {
                                fArrCreateFloatArray = null;
                            } else {
                                fArrCreateFloatArray = parcel.createFloatArray();
                                parcel.setDataPosition(iDataPosition4 + iN4);
                            }
                            int length4 = fArrCreateFloatArray.length;
                            for (int i8 = 0; i8 < length4; i8++) {
                                if (i8 != 0) {
                                    sb.append(",");
                                }
                                sb.append(fArrCreateFloatArray[i8]);
                            }
                            break;
                        case 4:
                            int iN5 = SafeParcelReader.n(parcel, i);
                            int iDataPosition5 = parcel.dataPosition();
                            if (iN5 == 0) {
                                dArrCreateDoubleArray = null;
                            } else {
                                dArrCreateDoubleArray = parcel.createDoubleArray();
                                parcel.setDataPosition(iDataPosition5 + iN5);
                            }
                            int length5 = dArrCreateDoubleArray.length;
                            for (int i9 = 0; i9 < length5; i9++) {
                                if (i9 != 0) {
                                    sb.append(",");
                                }
                                sb.append(dArrCreateDoubleArray[i9]);
                            }
                            break;
                        case 5:
                            int iN6 = SafeParcelReader.n(parcel, i);
                            int iDataPosition6 = parcel.dataPosition();
                            if (iN6 == 0) {
                                bigDecimalArr = null;
                            } else {
                                int i10 = parcel.readInt();
                                bigDecimalArr = new BigDecimal[i10];
                                for (int i11 = 0; i11 < i10; i11++) {
                                    bigDecimalArr[i11] = new BigDecimal(new BigInteger(parcel.createByteArray()), parcel.readInt());
                                }
                                parcel.setDataPosition(iDataPosition6 + iN6);
                            }
                            int length6 = bigDecimalArr.length;
                            for (int i12 = 0; i12 < length6; i12++) {
                                if (i12 != 0) {
                                    sb.append(",");
                                }
                                sb.append(bigDecimalArr[i12]);
                            }
                            break;
                        case 6:
                            int iN7 = SafeParcelReader.n(parcel, i);
                            int iDataPosition7 = parcel.dataPosition();
                            if (iN7 == 0) {
                                zArrCreateBooleanArray = null;
                            } else {
                                zArrCreateBooleanArray = parcel.createBooleanArray();
                                parcel.setDataPosition(iDataPosition7 + iN7);
                            }
                            int length7 = zArrCreateBooleanArray.length;
                            for (int i13 = 0; i13 < length7; i13++) {
                                if (i13 != 0) {
                                    sb.append(",");
                                }
                                sb.append(zArrCreateBooleanArray[i13]);
                            }
                            break;
                        case 7:
                            int iN8 = SafeParcelReader.n(parcel, i);
                            int iDataPosition8 = parcel.dataPosition();
                            if (iN8 == 0) {
                                strArrCreateStringArray = null;
                            } else {
                                strArrCreateStringArray = parcel.createStringArray();
                                parcel.setDataPosition(iDataPosition8 + iN8);
                            }
                            int length8 = strArrCreateStringArray.length;
                            for (int i14 = 0; i14 < length8; i14++) {
                                if (i14 != 0) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(strArrCreateStringArray[i14]);
                                sb.append("\"");
                            }
                            break;
                        case 8:
                        case 9:
                        case 10:
                            y5.s("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                            return;
                        case 11:
                            int iN9 = SafeParcelReader.n(parcel, i);
                            int iDataPosition9 = parcel.dataPosition();
                            if (iN9 == 0) {
                                parcelArr = null;
                            } else {
                                int i15 = parcel.readInt();
                                Parcel[] parcelArr2 = new Parcel[i15];
                                for (int i16 = 0; i16 < i15; i16++) {
                                    int i17 = parcel.readInt();
                                    if (i17 != 0) {
                                        int iDataPosition10 = parcel.dataPosition();
                                        Parcel parcelObtain2 = Parcel.obtain();
                                        parcelObtain2.appendFrom(parcel, iDataPosition10, i17);
                                        parcelArr2[i16] = parcelObtain2;
                                        parcel.setDataPosition(iDataPosition10 + i17);
                                    } else {
                                        parcelArr2[i16] = null;
                                    }
                                }
                                parcel.setDataPosition(iDataPosition9 + iN9);
                                parcelArr = parcelArr2;
                            }
                            int length9 = parcelArr.length;
                            for (int i18 = 0; i18 < length9; i18++) {
                                if (i18 > 0) {
                                    sb.append(",");
                                }
                                parcelArr[i18].setDataPosition(0);
                                Preconditions.f(str2);
                                Preconditions.f(field.o);
                                Map map3 = (Map) field.o.g.get(str2);
                                Preconditions.f(map3);
                                j(sb, map3, parcelArr[i18]);
                            }
                            break;
                        default:
                            j.m("Unknown field type out.");
                            return;
                    }
                    sb.append("]");
                } else {
                    switch (i2) {
                        case 0:
                            sb.append(SafeParcelReader.l(parcel, i));
                            break;
                        case 1:
                            int iN10 = SafeParcelReader.n(parcel, i);
                            int iDataPosition11 = parcel.dataPosition();
                            if (iN10 == 0) {
                                bigInteger = null;
                            } else {
                                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition11 + iN10);
                                bigInteger = new BigInteger(bArrCreateByteArray2);
                            }
                            sb.append(bigInteger);
                            break;
                        case 2:
                            sb.append(SafeParcelReader.m(parcel, i));
                            break;
                        case 3:
                            SafeParcelReader.q(parcel, i, 4);
                            sb.append(parcel.readFloat());
                            break;
                        case 4:
                            SafeParcelReader.q(parcel, i, 8);
                            sb.append(parcel.readDouble());
                            break;
                        case 5:
                            sb.append(SafeParcelReader.a(parcel, i));
                            break;
                        case 6:
                            sb.append(SafeParcelReader.j(parcel, i));
                            break;
                        case 7:
                            String strF = SafeParcelReader.f(parcel, i);
                            sb.append("\"");
                            sb.append(JsonUtils.a(strF));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] bArrC = SafeParcelReader.c(parcel, i);
                            sb.append("\"");
                            sb.append(bArrC == null ? null : Base64.encodeToString(bArrC, 0));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] bArrC2 = SafeParcelReader.c(parcel, i);
                            sb.append("\"");
                            sb.append(bArrC2 == null ? null : Base64.encodeToString(bArrC2, 10));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle bundleB2 = SafeParcelReader.b(parcel, i);
                            Set<String> setKeySet = bundleB2.keySet();
                            sb.append("{");
                            boolean z2 = true;
                            for (String str4 : setKeySet) {
                                if (!z2) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str4);
                                sb.append("\":\"");
                                sb.append(JsonUtils.a(bundleB2.getString(str4)));
                                sb.append("\"");
                                z2 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            int iN11 = SafeParcelReader.n(parcel, i);
                            int iDataPosition12 = parcel.dataPosition();
                            if (iN11 == 0) {
                                parcelObtain = null;
                            } else {
                                parcelObtain = Parcel.obtain();
                                parcelObtain.appendFrom(parcel, iDataPosition12, iN11);
                                parcel.setDataPosition(iDataPosition12 + iN11);
                            }
                            parcelObtain.setDataPosition(0);
                            Preconditions.f(str2);
                            Preconditions.f(field.o);
                            Map map4 = (Map) field.o.g.get(str2);
                            Preconditions.f(map4);
                            j(sb, map4, parcelObtain);
                            break;
                        default:
                            j.m("Unknown field type out");
                            return;
                    }
                }
                z = true;
            }
        }
        if (parcel.dataPosition() == iP) {
            sb.append('}');
            return;
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("Overread allowed size end=");
        sb3.append(iP);
        throw new SafeParcelReader.ParseException(sb3.toString(), parcel);
    }

    public static final void l(StringBuilder sb, int i, Object obj) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                Preconditions.f(obj);
                sb.append(JsonUtils.a(obj.toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                byte[] bArr = (byte[]) obj;
                sb.append(bArr != null ? Base64.encodeToString(bArr, 0) : null);
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                byte[] bArr2 = (byte[]) obj;
                sb.append(bArr2 != null ? Base64.encodeToString(bArr2, 10) : null);
                sb.append("\"");
                return;
            case 10:
                Preconditions.f(obj);
                MapUtils.a(sb, (HashMap) obj);
                return;
            case 11:
                j.x("Method does not accept concrete type.");
                return;
            default:
                StringBuilder sb2 = new StringBuilder(26);
                sb2.append("Unknown type = ");
                sb2.append(i);
                throw new IllegalArgumentException(sb2.toString());
        }
    }

    public static final void m(StringBuilder sb, FastJsonResponse.Field field, Object obj) {
        boolean z = field.h;
        int i = field.g;
        if (!z) {
            l(sb, i, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 != 0) {
                sb.append(",");
            }
            l(sb, i, arrayList.get(i2));
        }
        sb.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map a() {
        zan zanVar = this.i;
        if (zanVar == null) {
            return null;
        }
        String str = this.j;
        Preconditions.f(str);
        return (Map) zanVar.g.get(str);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final Object c() {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean e() {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final Parcel h() {
        int i = this.k;
        Parcel parcel = this.g;
        if (i != 0) {
            if (i != 1) {
                return parcel;
            }
            SafeParcelWriter.h(parcel, this.l);
            this.k = 2;
            return parcel;
        }
        int iG = SafeParcelWriter.g(parcel, 20293);
        this.l = iG;
        SafeParcelWriter.h(parcel, iG);
        this.k = 2;
        return parcel;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        zan zanVar = this.i;
        Preconditions.g(zanVar, "Cannot convert to JSON on client side.");
        Parcel parcelH = h();
        parcelH.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        String str = this.j;
        Preconditions.f(str);
        Map map = (Map) zanVar.g.get(str);
        Preconditions.f(map);
        j(sb, map, parcelH);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iG = SafeParcelWriter.g(parcel, 20293);
        SafeParcelWriter.i(parcel, 1, 4);
        parcel.writeInt(this.f);
        Parcel parcelH = h();
        if (parcelH != null) {
            int iG2 = SafeParcelWriter.g(parcel, 2);
            parcel.appendFrom(parcelH, 0, parcelH.dataSize());
            SafeParcelWriter.h(parcel, iG2);
        }
        SafeParcelWriter.c(parcel, 3, this.h != 0 ? this.i : null, i);
        SafeParcelWriter.h(parcel, iG);
    }
}
