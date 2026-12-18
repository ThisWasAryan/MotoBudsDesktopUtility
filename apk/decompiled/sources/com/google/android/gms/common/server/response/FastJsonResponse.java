package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.util.Base64;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import defpackage.j;
import defpackage.l;
import defpackage.y5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ShowFirstParty
@KeepForSdk
public abstract class FastJsonResponse {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @VisibleForTesting
    @SafeParcelable.Class
    @ShowFirstParty
    @KeepForSdk
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final zaj CREATOR = new zaj();
        public final int f;
        public final int g;
        public final boolean h;
        public final int i;
        public final boolean j;
        public final String k;
        public final int l;
        public final Class m;
        public final String n;
        public zan o;
        public final StringToIntConverter p;

        public Field(int i, int i2, boolean z, int i3, boolean z2, String str, int i4, String str2, com.google.android.gms.common.server.converter.zaa zaaVar) {
            this.f = i;
            this.g = i2;
            this.h = z;
            this.i = i3;
            this.j = z2;
            this.k = str;
            this.l = i4;
            if (str2 == null) {
                this.m = null;
                this.n = null;
            } else {
                this.m = SafeParcelResponse.class;
                this.n = str2;
            }
            if (zaaVar == null) {
                this.p = null;
                return;
            }
            StringToIntConverter stringToIntConverter = zaaVar.g;
            if (stringToIntConverter != null) {
                this.p = stringToIntConverter;
            } else {
                j.m("There was no converter wrapped in this ConverterWrapper.");
                throw null;
            }
        }

        public final String toString() {
            Objects.ToStringHelper toStringHelper = new Objects.ToStringHelper(this);
            toStringHelper.a(Integer.valueOf(this.f), "versionCode");
            toStringHelper.a(Integer.valueOf(this.g), "typeIn");
            toStringHelper.a(Boolean.valueOf(this.h), "typeInArray");
            toStringHelper.a(Integer.valueOf(this.i), "typeOut");
            toStringHelper.a(Boolean.valueOf(this.j), "typeOutArray");
            toStringHelper.a(this.k, "outputFieldName");
            toStringHelper.a(Integer.valueOf(this.l), "safeParcelFieldId");
            String str = this.n;
            if (str == null) {
                str = null;
            }
            toStringHelper.a(str, "concreteTypeName");
            Class cls = this.m;
            if (cls != null) {
                toStringHelper.a(cls.getCanonicalName(), "concreteType.class");
            }
            if (this.p != null) {
                toStringHelper.a(StringToIntConverter.class.getCanonicalName(), "converterName");
            }
            return toStringHelper.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int iG = SafeParcelWriter.g(parcel, 20293);
            SafeParcelWriter.i(parcel, 1, 4);
            parcel.writeInt(this.f);
            SafeParcelWriter.i(parcel, 2, 4);
            parcel.writeInt(this.g);
            SafeParcelWriter.i(parcel, 3, 4);
            parcel.writeInt(this.h ? 1 : 0);
            SafeParcelWriter.i(parcel, 4, 4);
            parcel.writeInt(this.i);
            SafeParcelWriter.i(parcel, 5, 4);
            parcel.writeInt(this.j ? 1 : 0);
            SafeParcelWriter.d(parcel, 6, this.k);
            SafeParcelWriter.i(parcel, 7, 4);
            parcel.writeInt(this.l);
            String str = this.n;
            if (str == null) {
                str = null;
            }
            SafeParcelWriter.d(parcel, 8, str);
            StringToIntConverter stringToIntConverter = this.p;
            SafeParcelWriter.c(parcel, 9, stringToIntConverter != null ? new com.google.android.gms.common.server.converter.zaa(stringToIntConverter) : null, i);
            SafeParcelWriter.h(parcel, iG);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @ShowFirstParty
    public interface FieldConverter<I, O> {
    }

    public static final Object f(Field field, Object obj) {
        StringToIntConverter stringToIntConverter = field.p;
        return (stringToIntConverter != null && (obj = (String) stringToIntConverter.h.get(((Integer) obj).intValue())) == null && stringToIntConverter.g.containsKey("gms_unknown")) ? "gms_unknown" : obj;
    }

    public static final void g(StringBuilder sb, Field field, Object obj) {
        int i = field.g;
        if (i == 11) {
            Class cls = field.m;
            Preconditions.f(cls);
            sb.append(((FastJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(JsonUtils.a((String) obj));
            sb.append("\"");
        }
    }

    public abstract Map a();

    public final Object b(Field field) {
        String str = field.k;
        if (field.m == null) {
            return c();
        }
        if (!(c() == null)) {
            j.m(l.j("Concrete field shouldn't be value object: ", str));
            return null;
        }
        try {
            char upperCase = Character.toUpperCase(str.charAt(0));
            String strSubstring = str.substring(1);
            StringBuilder sb = new StringBuilder(strSubstring.length() + 4);
            sb.append("get");
            sb.append(upperCase);
            sb.append(strSubstring);
            return getClass().getMethod(sb.toString(), null).invoke(this, null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public abstract Object c();

    public final boolean d(Field field) {
        if (field.i != 11) {
            return e();
        }
        if (field.j) {
            y5.s("Concrete type arrays not supported");
            return false;
        }
        y5.s("Concrete types not supported");
        return false;
    }

    public abstract boolean e();

    public String toString() {
        Map mapA = a();
        StringBuilder sb = new StringBuilder(100);
        for (String str : mapA.keySet()) {
            Field field = (Field) mapA.get(str);
            if (d(field)) {
                Object objF = f(field, b(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (objF != null) {
                    switch (field.i) {
                        case 8:
                            sb.append("\"");
                            sb.append(Base64.encodeToString((byte[]) objF, 0));
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            sb.append(Base64.encodeToString((byte[]) objF, 10));
                            sb.append("\"");
                            break;
                        case 10:
                            MapUtils.a(sb, (HashMap) objF);
                            break;
                        default:
                            if (field.h) {
                                ArrayList arrayList = (ArrayList) objF;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    if (i > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i);
                                    if (obj != null) {
                                        g(sb, field, obj);
                                    }
                                }
                                sb.append("]");
                            } else {
                                g(sb, field, objF);
                            }
                            break;
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }
}
