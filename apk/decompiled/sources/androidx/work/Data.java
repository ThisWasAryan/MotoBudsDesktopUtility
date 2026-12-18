package androidx.work;

import androidx.annotation.RestrictTo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.TypeConverter;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import defpackage.y5;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/work/Data;", "", "Builder", "Companion", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Data {
    public static final Companion b = new Companion();
    public static final Data c = new Builder().a();
    public final HashMap a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/Data$Builder;", "", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Builder {
        public final LinkedHashMap a = new LinkedHashMap();

        public final Data a() {
            Data data = new Data(this.a);
            Data.b.toByteArrayInternalV1(data);
            return data;
        }

        public final void b(Object obj, String str) {
            Object[] objArr;
            str.getClass();
            if (obj == null) {
                obj = null;
            } else {
                ClassReference classReferenceA = Reflection.a(obj.getClass());
                if (!(classReferenceA.equals(Reflection.a(Boolean.TYPE)) ? true : classReferenceA.equals(Reflection.a(Byte.TYPE)) ? true : classReferenceA.equals(Reflection.a(Integer.TYPE)) ? true : classReferenceA.equals(Reflection.a(Long.TYPE)) ? true : classReferenceA.equals(Reflection.a(Float.TYPE)) ? true : classReferenceA.equals(Reflection.a(Double.TYPE)) ? true : classReferenceA.equals(Reflection.a(String.class)) ? true : classReferenceA.equals(Reflection.a(Boolean[].class)) ? true : classReferenceA.equals(Reflection.a(Byte[].class)) ? true : classReferenceA.equals(Reflection.a(Integer[].class)) ? true : classReferenceA.equals(Reflection.a(Long[].class)) ? true : classReferenceA.equals(Reflection.a(Float[].class)) ? true : classReferenceA.equals(Reflection.a(Double[].class)) ? true : classReferenceA.equals(Reflection.a(String[].class)))) {
                    int i = 0;
                    if (classReferenceA.equals(Reflection.a(boolean[].class))) {
                        boolean[] zArr = (boolean[]) obj;
                        String str2 = Data_Kt.a;
                        int length = zArr.length;
                        objArr = new Boolean[length];
                        while (i < length) {
                            objArr[i] = Boolean.valueOf(zArr[i]);
                            i++;
                        }
                    } else if (classReferenceA.equals(Reflection.a(byte[].class))) {
                        byte[] bArr = (byte[]) obj;
                        String str3 = Data_Kt.a;
                        int length2 = bArr.length;
                        objArr = new Byte[length2];
                        while (i < length2) {
                            objArr[i] = Byte.valueOf(bArr[i]);
                            i++;
                        }
                    } else if (classReferenceA.equals(Reflection.a(int[].class))) {
                        int[] iArr = (int[]) obj;
                        String str4 = Data_Kt.a;
                        int length3 = iArr.length;
                        objArr = new Integer[length3];
                        while (i < length3) {
                            objArr[i] = Integer.valueOf(iArr[i]);
                            i++;
                        }
                    } else if (classReferenceA.equals(Reflection.a(long[].class))) {
                        long[] jArr = (long[]) obj;
                        String str5 = Data_Kt.a;
                        int length4 = jArr.length;
                        objArr = new Long[length4];
                        while (i < length4) {
                            objArr[i] = Long.valueOf(jArr[i]);
                            i++;
                        }
                    } else if (classReferenceA.equals(Reflection.a(float[].class))) {
                        float[] fArr = (float[]) obj;
                        String str6 = Data_Kt.a;
                        int length5 = fArr.length;
                        objArr = new Float[length5];
                        while (i < length5) {
                            objArr[i] = Float.valueOf(fArr[i]);
                            i++;
                        }
                    } else {
                        if (!classReferenceA.equals(Reflection.a(double[].class))) {
                            j.p("Key ", str, " has invalid type ", classReferenceA);
                            return;
                        }
                        double[] dArr = (double[]) obj;
                        String str7 = Data_Kt.a;
                        int length6 = dArr.length;
                        objArr = new Double[length6];
                        while (i < length6) {
                            objArr[i] = Double.valueOf(dArr[i]);
                            i++;
                        }
                    }
                    obj = objArr;
                }
            }
            this.a.put(str, obj);
        }

        public final void c(HashMap map) {
            map.getClass();
            for (Map.Entry entry : map.entrySet()) {
                b(entry.getValue(), (String) entry.getKey());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u0014\u0010\u001e\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u0014\u0010 \u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0018R\u0014\u0010!\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0018R\u0014\u0010\"\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u0018R\u0014\u0010#\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u0018R\u0014\u0010$\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u0018R\u0014\u0010%\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u0018R\u0014\u0010&\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u0018¨\u0006'"}, d2 = {"Landroidx/work/Data$Companion;", "", "Landroidx/work/Data;", "data", "", "toByteArrayInternalV1", "(Landroidx/work/Data;)[B", "bytes", "fromByteArray", "([B)Landroidx/work/Data;", "EMPTY", "Landroidx/work/Data;", "", "MAX_DATA_BYTES", "I", "", "NULL_STRING_V1", "Ljava/lang/String;", "", "STREAM_MAGIC", "S", "STREAM_VERSION", "", "TYPE_BOOLEAN", "B", "TYPE_BOOLEAN_ARRAY", "TYPE_BYTE", "TYPE_BYTE_ARRAY", "TYPE_DOUBLE", "TYPE_DOUBLE_ARRAY", "TYPE_FLOAT", "TYPE_FLOAT_ARRAY", "TYPE_INTEGER", "TYPE_INTEGER_ARRAY", "TYPE_LONG", "TYPE_LONG_ARRAY", "TYPE_NULL", "TYPE_STRING", "TYPE_STRING_ARRAY", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Serializable, java.lang.Double[]] */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Float[]] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Long[]] */
        /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Integer[]] */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Byte[]] */
        /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Boolean[]] */
        /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
        public static final Serializable a(DataInputStream dataInputStream, byte b) throws IOException {
            if (b == 0) {
                return null;
            }
            if (b == 1) {
                return Boolean.valueOf(dataInputStream.readBoolean());
            }
            if (b == 2) {
                return Byte.valueOf(dataInputStream.readByte());
            }
            if (b == 3) {
                return Integer.valueOf(dataInputStream.readInt());
            }
            if (b == 4) {
                return Long.valueOf(dataInputStream.readLong());
            }
            if (b == 5) {
                return Float.valueOf(dataInputStream.readFloat());
            }
            if (b == 6) {
                return Double.valueOf(dataInputStream.readDouble());
            }
            if (b == 7) {
                return dataInputStream.readUTF();
            }
            int i = 0;
            if (b == 8) {
                int i2 = dataInputStream.readInt();
                ?? r0 = new Boolean[i2];
                while (i < i2) {
                    r0[i] = Boolean.valueOf(dataInputStream.readBoolean());
                    i++;
                }
                return r0;
            }
            if (b == 9) {
                int i3 = dataInputStream.readInt();
                ?? r1 = new Byte[i3];
                while (i < i3) {
                    r1[i] = Byte.valueOf(dataInputStream.readByte());
                    i++;
                }
                return r1;
            }
            if (b == 10) {
                int i4 = dataInputStream.readInt();
                ?? r2 = new Integer[i4];
                while (i < i4) {
                    r2[i] = Integer.valueOf(dataInputStream.readInt());
                    i++;
                }
                return r2;
            }
            if (b == 11) {
                int i5 = dataInputStream.readInt();
                ?? r3 = new Long[i5];
                while (i < i5) {
                    r3[i] = Long.valueOf(dataInputStream.readLong());
                    i++;
                }
                return r3;
            }
            if (b == 12) {
                int i6 = dataInputStream.readInt();
                ?? r4 = new Float[i6];
                while (i < i6) {
                    r4[i] = Float.valueOf(dataInputStream.readFloat());
                    i++;
                }
                return r4;
            }
            if (b == 13) {
                int i7 = dataInputStream.readInt();
                ?? r5 = new Double[i7];
                while (i < i7) {
                    r5[i] = Double.valueOf(dataInputStream.readDouble());
                    i++;
                }
                return r5;
            }
            if (b != 14) {
                j.m(wa.e(b, "Unsupported type "));
                return null;
            }
            int i8 = dataInputStream.readInt();
            ?? r6 = new String[i8];
            while (i < i8) {
                String utf = dataInputStream.readUTF();
                if (Intrinsics.a(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                    utf = null;
                }
                r6[i] = utf;
                i++;
            }
            return r6;
        }

        public static final void b(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
            int i;
            if (obj == null) {
                dataOutputStream.writeByte(0);
            } else if (obj instanceof Boolean) {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                dataOutputStream.writeByte(2);
                dataOutputStream.writeByte(((Number) obj).byteValue());
            } else if (obj instanceof Integer) {
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                dataOutputStream.writeByte(4);
                dataOutputStream.writeLong(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                dataOutputStream.writeByte(5);
                dataOutputStream.writeFloat(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                dataOutputStream.writeByte(6);
                dataOutputStream.writeDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                dataOutputStream.writeByte(7);
                dataOutputStream.writeUTF((String) obj);
            } else {
                if (!(obj instanceof Object[])) {
                    y5.r(Reflection.a(obj.getClass()).j(), "Unsupported value type ");
                    return;
                }
                Object[] objArr = (Object[]) obj;
                ClassReference classReferenceA = Reflection.a(objArr.getClass());
                if (classReferenceA.equals(Reflection.a(Boolean[].class))) {
                    i = 8;
                } else if (classReferenceA.equals(Reflection.a(Byte[].class))) {
                    i = 9;
                } else if (classReferenceA.equals(Reflection.a(Integer[].class))) {
                    i = 10;
                } else if (classReferenceA.equals(Reflection.a(Long[].class))) {
                    i = 11;
                } else if (classReferenceA.equals(Reflection.a(Float[].class))) {
                    i = 12;
                } else if (classReferenceA.equals(Reflection.a(Double[].class))) {
                    i = 13;
                } else {
                    if (!classReferenceA.equals(Reflection.a(String[].class))) {
                        y5.r(Reflection.a(objArr.getClass()).c(), "Unsupported value type ");
                        return;
                    }
                    i = 14;
                }
                dataOutputStream.writeByte(i);
                dataOutputStream.writeInt(objArr.length);
                for (Object obj2 : objArr) {
                    if (i == 8) {
                        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                        dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                    } else if (i == 9) {
                        Byte b = obj2 instanceof Byte ? (Byte) obj2 : null;
                        dataOutputStream.writeByte(b != null ? b.byteValue() : (byte) 0);
                    } else if (i == 10) {
                        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                        dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                    } else if (i == 11) {
                        Long l = obj2 instanceof Long ? (Long) obj2 : null;
                        dataOutputStream.writeLong(l != null ? l.longValue() : 0L);
                    } else if (i == 12) {
                        Float f = obj2 instanceof Float ? (Float) obj2 : null;
                        dataOutputStream.writeFloat(f != null ? f.floatValue() : 0.0f);
                    } else if (i == 13) {
                        Double d = obj2 instanceof Double ? (Double) obj2 : null;
                        dataOutputStream.writeDouble(d != null ? d.doubleValue() : 0.0d);
                    } else if (i == 14) {
                        String str2 = obj2 instanceof String ? (String) obj2 : null;
                        if (str2 == null) {
                            str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                        }
                        dataOutputStream.writeUTF(str2);
                    }
                }
            }
            dataOutputStream.writeUTF(str);
        }

        @JvmStatic
        @TypeConverter
        @NotNull
        public final Data fromByteArray(@NotNull byte[] bytes) {
            bytes.getClass();
            if (bytes.length > 10240) {
                j.m("Data cannot occupy more than 10240 bytes when serialized");
                return null;
            }
            if (bytes.length == 0) {
                return Data.c;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                byte[] bArr = new byte[2];
                byteArrayInputStream.read(bArr);
                int i = 0;
                boolean z = bArr[0] == -84 && bArr[1] == -19;
                byteArrayInputStream.reset();
                if (z) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        int i2 = objectInputStream.readInt();
                        while (i < i2) {
                            String utf = objectInputStream.readUTF();
                            utf.getClass();
                            linkedHashMap.put(utf, objectInputStream.readObject());
                            i++;
                        }
                        objectInputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.a(objectInputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        short s = dataInputStream.readShort();
                        if (s == -21521) {
                            short s2 = dataInputStream.readShort();
                            if (s2 != 1) {
                                h9.g(wa.e(s2, "Unsupported version number: "));
                            }
                        } else {
                            h9.g(wa.e(s, "Magic number doesn't match: "));
                        }
                        int i3 = dataInputStream.readInt();
                        while (i < i3) {
                            Serializable serializableA = a(dataInputStream, dataInputStream.readByte());
                            String utf2 = dataInputStream.readUTF();
                            utf2.getClass();
                            linkedHashMap.put(utf2, serializableA);
                            i++;
                        }
                        dataInputStream.close();
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.a(dataInputStream, th3);
                            throw th4;
                        }
                    }
                }
            } catch (IOException e) {
                Logger.e().d(Data_Kt.a, "Error in Data#fromByteArray: ", e);
            } catch (ClassNotFoundException e2) {
                Logger.e().d(Data_Kt.a, "Error in Data#fromByteArray: ", e2);
            }
            return new Data(linkedHashMap);
        }

        @JvmStatic
        @NotNull
        @TypeConverter
        @RestrictTo
        public final byte[] toByteArrayInternalV1(@NotNull Data data) {
            data.getClass();
            HashMap map = data.a;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeShort(-21521);
                    dataOutputStream.writeShort(1);
                    dataOutputStream.writeInt(map.size());
                    for (Map.Entry entry : map.entrySet()) {
                        b(dataOutputStream, (String) entry.getKey(), entry.getValue());
                    }
                    dataOutputStream.flush();
                    if (dataOutputStream.size() > 10240) {
                        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    dataOutputStream.close();
                    byteArray.getClass();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.a(dataOutputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e) {
                Logger.e().d(Data_Kt.a, "Error in Data#toByteArray: ", e);
                return new byte[0];
            }
        }
    }

    public Data(Data data) {
        data.getClass();
        this.a = new HashMap(data.a);
    }

    @JvmStatic
    @TypeConverter
    @NotNull
    public static final Data fromByteArray(@NotNull byte[] bArr) {
        return b.fromByteArray(bArr);
    }

    @JvmStatic
    @NotNull
    @TypeConverter
    @RestrictTo
    public static final byte[] toByteArrayInternalV1(@NotNull Data data) {
        return b.toByteArrayInternalV1(data);
    }

    public final boolean a(String str) {
        Object obj = this.a.get(str);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && Data.class.equals(obj.getClass())) {
                HashMap map = ((Data) obj).a;
                HashMap map2 = this.a;
                Set<String> setKeySet = map2.keySet();
                if (Intrinsics.a(setKeySet, map.keySet())) {
                    for (String str : setKeySet) {
                        Object obj2 = map2.get(str);
                        Object obj3 = map.get(str);
                        if (obj2 == null || obj3 == null) {
                            zEquals = obj2 == obj3;
                        } else if (obj2 instanceof Object[]) {
                            Object[] objArr = (Object[]) obj2;
                            if (obj3 instanceof Object[]) {
                                zEquals = ArraysKt.j(objArr, (Object[]) obj3);
                            } else {
                                zEquals = obj2.equals(obj3);
                            }
                        } else {
                            zEquals = obj2.equals(obj3);
                        }
                        if (!zEquals) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final String toString() {
        return l.p(new StringBuilder("Data {"), CollectionsKt.D(this.a.entrySet(), null, null, null, Data$toString$1$content$1.g, 31), "}");
    }

    public Data(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        this.a = new HashMap(linkedHashMap);
    }
}
