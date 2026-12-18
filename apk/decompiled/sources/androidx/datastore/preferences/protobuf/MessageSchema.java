package androidx.datastore.preferences.protobuf;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.l;
import defpackage.yb;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class MessageSchema<T> implements Schema<T> {
    public static final int[] p = new int[0];
    public static final Unsafe q = UnsafeUtil.k();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final MessageLite e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final NewInstanceSchema k;
    public final ListFieldSchema l;
    public final UnknownFieldSchema m;
    public final ExtensionSchema n;
    public final MapFieldSchema o;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.MessageSchema$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.s.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.n.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.v.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.w.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.u.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.l.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.t.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.j.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.k.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.x.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.y.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.p.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public MessageSchema(int[] iArr, Object[] objArr, int i, int i2, MessageLite messageLite, int[] iArr2, int i3, int i4, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = messageLite instanceof GeneratedMessageLite;
        this.f = extensionSchema != null && extensionSchema.e(messageLite);
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = newInstanceSchema;
        this.l = listFieldSchema;
        this.m = unknownFieldSchema;
        this.n = extensionSchema;
        this.e = messageLite;
        this.o = mapFieldSchema;
    }

    public static long A(long j, Object obj) {
        return ((Long) UnsafeUtil.c.m(j, obj)).longValue();
    }

    public static java.lang.reflect.Field C(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbS = l.s("Field ", str, " for ");
            sbS.append(cls.getName());
            sbS.append(" not found. Known fields are ");
            sbS.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbS.toString());
        }
    }

    public static int H(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void K(int i, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.m(i, (String) obj);
        } else {
            writer.x(i, (ByteString) obj);
        }
    }

    public static boolean q(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).r();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x025f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0265  */
    /* JADX WARN: Code duplicated, block: B:125:0x027d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0280  */
    /* JADX WARN: Code duplicated, block: B:163:0x0325  */
    /* JADX WARN: Code duplicated, block: B:179:0x0373  */
    /* JADX WARN: Code duplicated, block: B:182:0x0380  */
    public static MessageSchema x(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int iObjectFieldOffset3;
        int i21;
        java.lang.reflect.Field fieldC;
        char cCharAt9;
        int i22;
        int i23;
        int i24;
        Object obj;
        java.lang.reflect.Field fieldC2;
        int i25;
        Object obj2;
        java.lang.reflect.Field fieldC3;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        String str = rawMessageInfo.b;
        int length = str.length();
        int i30 = 55296;
        if (str.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i = i31 + 1;
                if (str.charAt(i31) < 55296) {
                    break;
                }
                i31 = i;
            }
        } else {
            i = 1;
        }
        int i32 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i33 = iCharAt2 & 8191;
            int i34 = 13;
            while (true) {
                i29 = i32 + 1;
                cCharAt13 = str.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i29;
            }
            iCharAt2 = i33 | (cCharAt13 << i34);
            i32 = i29;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = p;
            i4 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt3 = str.charAt(i32);
            if (iCharAt3 >= 55296) {
                int i36 = iCharAt3 & 8191;
                int i37 = 13;
                while (true) {
                    i15 = i35 + 1;
                    cCharAt8 = str.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i15;
                }
                iCharAt3 = i36 | (cCharAt8 << i37);
                i35 = i15;
            }
            int i38 = i35 + 1;
            int iCharAt4 = str.charAt(i35);
            if (iCharAt4 >= 55296) {
                int i39 = iCharAt4 & 8191;
                int i40 = 13;
                while (true) {
                    i14 = i38 + 1;
                    cCharAt7 = str.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i14;
                }
                iCharAt4 = i39 | (cCharAt7 << i40);
                i38 = i14;
            }
            int i41 = i38 + 1;
            int iCharAt5 = str.charAt(i38);
            if (iCharAt5 >= 55296) {
                int i42 = iCharAt5 & 8191;
                int i43 = 13;
                while (true) {
                    i13 = i41 + 1;
                    cCharAt6 = str.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i13;
                }
                iCharAt5 = i42 | (cCharAt6 << i43);
                i41 = i13;
            }
            int i44 = i41 + 1;
            int iCharAt6 = str.charAt(i41);
            if (iCharAt6 >= 55296) {
                int i45 = iCharAt6 & 8191;
                int i46 = 13;
                while (true) {
                    i12 = i44 + 1;
                    cCharAt5 = str.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i12;
                }
                iCharAt6 = i45 | (cCharAt5 << i46);
                i44 = i12;
            }
            int i47 = i44 + 1;
            iCharAt = str.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i11 = i47 + 1;
                    cCharAt4 = str.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i11;
                }
                iCharAt = i48 | (cCharAt4 << i49);
                i47 = i11;
            }
            int i50 = i47 + 1;
            int iCharAt7 = str.charAt(i47);
            if (iCharAt7 >= 55296) {
                int i51 = iCharAt7 & 8191;
                int i52 = 13;
                while (true) {
                    i10 = i50 + 1;
                    cCharAt3 = str.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i10;
                }
                iCharAt7 = i51 | (cCharAt3 << i52);
                i50 = i10;
            }
            int i53 = i50 + 1;
            int iCharAt8 = str.charAt(i50);
            if (iCharAt8 >= 55296) {
                int i54 = iCharAt8 & 8191;
                int i55 = 13;
                while (true) {
                    i9 = i53 + 1;
                    cCharAt2 = str.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i9;
                }
                iCharAt8 = i54 | (cCharAt2 << i55);
                i53 = i9;
            }
            int i56 = i53 + 1;
            int iCharAt9 = str.charAt(i53);
            if (iCharAt9 >= 55296) {
                int i57 = iCharAt9 & 8191;
                int i58 = 13;
                while (true) {
                    i8 = i56 + 1;
                    cCharAt = str.charAt(i56);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i58;
                    i58 += 13;
                    i56 = i8;
                }
                iCharAt9 = i57 | (cCharAt << i58);
                i56 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i59 = (iCharAt3 * 2) + iCharAt4;
            int i60 = iCharAt7;
            i2 = iCharAt5;
            i3 = i60;
            i4 = iCharAt3;
            i32 = i56;
            iArr = iArr2;
            i5 = iCharAt6;
            i6 = i59;
            i7 = iCharAt9;
        }
        Unsafe unsafe = q;
        Object[] objArr = rawMessageInfo.c;
        Class<?> cls = rawMessageInfo.a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i61 = i7 + i3;
        int i62 = i61;
        int i63 = i7;
        int i64 = 0;
        int i65 = 0;
        while (i32 < length) {
            int i66 = i32 + 1;
            int iCharAt10 = str.charAt(i32);
            if (iCharAt10 >= i30) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i28 = i68 + 1;
                    cCharAt12 = str.charAt(i68);
                    i16 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt12 & 8191) << i69;
                    i69 += 13;
                    i68 = i28;
                    length = i16;
                }
                iCharAt10 = i67 | (cCharAt12 << i69);
                i17 = i28;
            } else {
                i16 = length;
                i17 = i66;
            }
            int i70 = i17 + 1;
            int iCharAt11 = str.charAt(i17);
            Object[] objArr3 = objArr;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i71 = iCharAt11 & 8191;
                int i72 = 13;
                while (true) {
                    i27 = i70 + 1;
                    cCharAt11 = str.charAt(i70);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i71 |= (cCharAt11 & 8191) << i72;
                    i72 += 13;
                    i70 = i27;
                    c = 55296;
                }
                iCharAt11 = i71 | (cCharAt11 << i72);
                i70 = i27;
            }
            int i73 = iCharAt11 & 255;
            int i74 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i64] = i65;
                i64++;
            }
            ProtoSyntax protoSyntax = ProtoSyntax.f;
            int i75 = i4;
            int[] iArr4 = iArr3;
            if (i73 >= 51) {
                int i76 = i70 + 1;
                int iCharAt12 = str.charAt(i70);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = 13;
                    while (true) {
                        i26 = i76 + 1;
                        cCharAt10 = str.charAt(i76);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i77 |= (cCharAt10 & 8191) << i78;
                        i78 += 13;
                        i76 = i26;
                        c2 = 55296;
                    }
                    iCharAt12 = i77 | (cCharAt10 << i78);
                    i76 = i26;
                }
                int i79 = i73 - 51;
                int i80 = iCharAt12;
                if (i79 == 9 || i79 == 17) {
                    i23 = i6 + 1;
                    objArr2[((i65 / 3) * 2) + 1] = objArr3[i6];
                } else {
                    if (i79 == 12 && (rawMessageInfo.c().equals(protoSyntax) || (iCharAt11 & 2048) != 0)) {
                        i23 = i6 + 1;
                        objArr2[((i65 / 3) * 2) + 1] = objArr3[i6];
                    }
                    i24 = i80 * 2;
                    obj = objArr3[i24];
                    if (obj instanceof java.lang.reflect.Field) {
                        fieldC2 = (java.lang.reflect.Field) obj;
                    } else {
                        fieldC2 = C(cls, (String) obj);
                        objArr3[i24] = fieldC2;
                    }
                    int i81 = i76;
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldC2);
                    i25 = i24 + 1;
                    obj2 = objArr3[i25];
                    if (obj2 instanceof java.lang.reflect.Field) {
                        fieldC3 = (java.lang.reflect.Field) obj2;
                    } else {
                        fieldC3 = C(cls, (String) obj2);
                        objArr3[i25] = fieldC3;
                    }
                    i18 = i6;
                    i20 = 0;
                    cls = cls;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldC3);
                    i21 = iObjectFieldOffset4;
                    i19 = i81;
                }
                i6 = i23;
                i24 = i80 * 2;
                obj = objArr3[i24];
                if (obj instanceof java.lang.reflect.Field) {
                    fieldC2 = (java.lang.reflect.Field) obj;
                } else {
                    fieldC2 = C(cls, (String) obj);
                    objArr3[i24] = fieldC2;
                }
                int i82 = i76;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldC2);
                i25 = i24 + 1;
                obj2 = objArr3[i25];
                if (obj2 instanceof java.lang.reflect.Field) {
                    fieldC3 = (java.lang.reflect.Field) obj2;
                } else {
                    fieldC3 = C(cls, (String) obj2);
                    objArr3[i25] = fieldC3;
                }
                i18 = i6;
                i20 = 0;
                cls = cls;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldC3);
                i21 = iObjectFieldOffset5;
                i19 = i82;
            } else {
                int i83 = i6 + 1;
                java.lang.reflect.Field fieldC4 = C(cls, (String) objArr3[i6]);
                if (i73 == 9 || i73 == 17) {
                    objArr2[((i65 / 3) * 2) + 1] = fieldC4.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        i22 = i6 + 2;
                        objArr2[((i65 / 3) * 2) + 1] = objArr3[i83];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        if (rawMessageInfo.c() == protoSyntax || (iCharAt11 & 2048) != 0) {
                            i22 = i6 + 2;
                            objArr2[((i65 / 3) * 2) + 1] = objArr3[i83];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldC4);
                        if ((iCharAt11 & 4096) != 0 || i73 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i19 = i70;
                            i20 = 0;
                        } else {
                            int i84 = i70 + 1;
                            int iCharAt13 = str.charAt(i70);
                            if (iCharAt13 >= 55296) {
                                int i85 = iCharAt13 & 8191;
                                int i86 = 13;
                                while (true) {
                                    i19 = i84 + 1;
                                    cCharAt9 = str.charAt(i84);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i85 |= (cCharAt9 & 8191) << i86;
                                    i86 += 13;
                                    i84 = i19;
                                }
                                iCharAt13 = i85 | (cCharAt9 << i86);
                            } else {
                                i19 = i84;
                            }
                            int i87 = (iCharAt13 / 32) + (i75 * 2);
                            Object obj3 = objArr3[i87];
                            if (obj3 instanceof java.lang.reflect.Field) {
                                fieldC = (java.lang.reflect.Field) obj3;
                            } else {
                                fieldC = C(cls, (String) obj3);
                                objArr3[i87] = fieldC;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldC);
                            i20 = iCharAt13 % 32;
                        }
                        if (i73 >= 18 && i73 <= 49) {
                            iArr[i62] = iObjectFieldOffset;
                            i62++;
                        }
                        iObjectFieldOffset3 = iObjectFieldOffset2;
                        i21 = iObjectFieldOffset;
                    } else {
                        if (i73 == 50) {
                            int i88 = i63 + 1;
                            iArr[i63] = i65;
                            int i89 = (i65 / 3) * 2;
                            int i90 = i6 + 2;
                            objArr2[i89] = objArr3[i83];
                            if ((iCharAt11 & 2048) != 0) {
                                i18 = i6 + 3;
                                objArr2[i89 + 1] = objArr3[i90];
                            } else {
                                i18 = i90;
                            }
                            i63 = i88;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldC4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i19 = i70;
                            i20 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i19 = i70;
                            i20 = 0;
                        }
                        if (i73 >= 18) {
                            iArr[i62] = iObjectFieldOffset;
                            i62++;
                        }
                        iObjectFieldOffset3 = iObjectFieldOffset2;
                        i21 = iObjectFieldOffset;
                    }
                    i18 = i22;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldC4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i19 = i70;
                        i20 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i19 = i70;
                        i20 = 0;
                    }
                    if (i73 >= 18) {
                        iArr[i62] = iObjectFieldOffset;
                        i62++;
                    }
                    iObjectFieldOffset3 = iObjectFieldOffset2;
                    i21 = iObjectFieldOffset;
                }
                i18 = i83;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldC4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i19 = i70;
                    i20 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i19 = i70;
                    i20 = 0;
                }
                if (i73 >= 18) {
                    iArr[i62] = iObjectFieldOffset;
                    i62++;
                }
                iObjectFieldOffset3 = iObjectFieldOffset2;
                i21 = iObjectFieldOffset;
            }
            int i91 = i65 + 1;
            iArr4[i65] = i74;
            int i92 = i65 + 2;
            String str2 = str;
            iArr4[i91] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i73 << 20) | i21;
            i65 += 3;
            iArr4[i92] = (i20 << 20) | iObjectFieldOffset3;
            cls = cls;
            objArr = objArr3;
            i6 = i18;
            str = str2;
            length = i16;
            i4 = i75;
            i32 = i19;
            iArr3 = iArr4;
            i30 = 55296;
        }
        return new MessageSchema(iArr3, objArr2, i2, i5, rawMessageInfo.a, iArr, i7, i61, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    public static long y(int i) {
        return i & 1048575;
    }

    public static int z(long j, Object obj) {
        return ((Integer) UnsafeUtil.c.m(j, obj)).intValue();
    }

    public final void B(int i, Reader reader, Object obj) {
        if ((536870912 & i) != 0) {
            UnsafeUtil.r(i & 1048575, obj, reader.O());
        } else if (this.g) {
            UnsafeUtil.r(i & 1048575, obj, reader.A());
        } else {
            UnsafeUtil.r(i & 1048575, obj, reader.E());
        }
    }

    public final void D(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        UnsafeUtil.p((1 << (i2 >>> 20)) | UnsafeUtil.c.j(j, obj), j, obj);
    }

    public final void E(int i, int i2, Object obj) {
        UnsafeUtil.p(i, this.a[i2 + 2] & 1048575, obj);
    }

    public final void F(Object obj, int i, MessageLite messageLite) {
        q.putObject(obj, I(i) & 1048575, messageLite);
        D(i, obj);
    }

    public final void G(Object obj, int i, int i2, MessageLite messageLite) {
        q.putObject(obj, I(i2) & 1048575, messageLite);
        E(i, i2, obj);
    }

    public final int I(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final void J(Object obj, Writer writer) {
        Map.Entry entry;
        Iterator it;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        MessageSchema<T> messageSchema = this;
        boolean z3 = messageSchema.f;
        ExtensionSchema extensionSchema = messageSchema.n;
        if (z3) {
            FieldSet fieldSetC = extensionSchema.c(obj);
            if (fieldSetC.a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itI = fieldSetC.i();
                entry = (Map.Entry) itI.next();
                it = itI;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = messageSchema.a;
        int length = iArr.length;
        Unsafe unsafe = q;
        int i6 = 0;
        int i7 = 1048575;
        int i8 = 0;
        while (i6 < length) {
            int I = messageSchema.I(i6);
            int i9 = iArr[i6];
            int iH = H(I);
            Map.Entry entry2 = entry;
            if (iH <= 17) {
                int i10 = iArr[i6 + 2];
                z = true;
                int i11 = i10 & 1048575;
                if (i11 != i7) {
                    i8 = i11 == 1048575 ? 0 : unsafe.getInt(obj, i11);
                    i7 = i11;
                }
                int i12 = 1 << (i10 >>> 20);
                int i13 = i8;
                i3 = i12;
                i2 = i7;
                i = i13;
            } else {
                int i14 = i7;
                z = true;
                i = i8;
                i2 = i14;
                i3 = 0;
            }
            while (true) {
                i4 = i2;
                if (entry2 != null && extensionSchema.a(entry2) <= i9) {
                    extensionSchema.j(writer, entry2);
                    entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                    i2 = i4;
                }
            }
            int i15 = I & 1048575;
            Iterator it2 = it;
            int[] iArr2 = iArr;
            long j = i15;
            switch (iH) {
                case 0:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.u(UnsafeUtil.c.h(j, obj), i9);
                    }
                    break;
                case 1:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.E(i9, UnsafeUtil.c.i(j, obj));
                    }
                    messageSchema = this;
                    break;
                case 2:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.J(unsafe.getLong(obj, j), i9);
                    }
                    messageSchema = this;
                    break;
                case 3:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.h(unsafe.getLong(obj, j), i9);
                    }
                    messageSchema = this;
                    break;
                case 4:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.t(i9, unsafe.getInt(obj, j));
                    }
                    messageSchema = this;
                    break;
                case 5:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.n(unsafe.getLong(obj, j), i9);
                    }
                    messageSchema = this;
                    break;
                case 6:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.d(i9, unsafe.getInt(obj, j));
                    }
                    messageSchema = this;
                    break;
                case 7:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.q(i9, UnsafeUtil.c.e(j, obj));
                    }
                    messageSchema = this;
                    break;
                case 8:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        K(i9, unsafe.getObject(obj, j), writer);
                    }
                    messageSchema = this;
                    break;
                case 9:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.z(i9, unsafe.getObject(obj, j), messageSchema.n(i6));
                    }
                    break;
                case 10:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.x(i9, (ByteString) unsafe.getObject(obj, j));
                    }
                    messageSchema = this;
                    break;
                case 11:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.b(i9, unsafe.getInt(obj, j));
                    }
                    messageSchema = this;
                    break;
                case 12:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.H(i9, unsafe.getInt(obj, j));
                    }
                    messageSchema = this;
                    break;
                case 13:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.r(i9, unsafe.getInt(obj, j));
                    }
                    messageSchema = this;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.D(unsafe.getLong(obj, j), i9);
                    }
                    messageSchema = this;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.N(i9, unsafe.getInt(obj, j));
                    }
                    messageSchema = this;
                    break;
                case 16:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.e(unsafe.getLong(obj, j), i9);
                    }
                    messageSchema = this;
                    break;
                case 17:
                    i5 = i4;
                    if (messageSchema.p(obj, i6, i5, i, i3)) {
                        writer.P(i9, unsafe.getObject(obj, j), messageSchema.n(i6));
                    }
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    SchemaUtil.o(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    SchemaUtil.r(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case 20:
                    SchemaUtil.t(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    SchemaUtil.z(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    SchemaUtil.s(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    SchemaUtil.q(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case 24:
                    SchemaUtil.p(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case 25:
                    SchemaUtil.n(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case 26:
                    int i16 = iArr2[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = SchemaUtil.a;
                    if (list != null && !list.isEmpty()) {
                        writer.k(i16, list);
                    }
                    i5 = i4;
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    int i17 = iArr2[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    Schema schemaN = messageSchema.n(i6);
                    Class cls2 = SchemaUtil.a;
                    if (list2 != null && !list2.isEmpty()) {
                        writer.j(i17, list2, schemaN);
                    }
                    i5 = i4;
                    break;
                case 28:
                    int i18 = iArr2[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = SchemaUtil.a;
                    if (list3 != null && !list3.isEmpty()) {
                        writer.O(i18, list3);
                    }
                    i5 = i4;
                    break;
                case 29:
                    z2 = false;
                    SchemaUtil.y(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case 30:
                    z2 = false;
                    int i19 = iArr2[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    Class cls4 = SchemaUtil.a;
                    if (list4 != null && !list4.isEmpty()) {
                        writer.K(i19, list4, false);
                    }
                    i5 = i4;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    z2 = false;
                    SchemaUtil.u(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case 32:
                    z2 = false;
                    SchemaUtil.v(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case 33:
                    z2 = false;
                    SchemaUtil.w(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case 34:
                    z2 = false;
                    SchemaUtil.x(iArr2[i6], (List) unsafe.getObject(obj, j), writer, false);
                    i5 = i4;
                    break;
                case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                    SchemaUtil.o(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    SchemaUtil.r(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    SchemaUtil.t(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case 38:
                    SchemaUtil.z(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.s(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    SchemaUtil.q(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    SchemaUtil.p(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case 42:
                    SchemaUtil.n(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case 43:
                    SchemaUtil.y(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    boolean z4 = z;
                    int i20 = iArr2[i6];
                    List list5 = (List) unsafe.getObject(obj, j);
                    Class cls5 = SchemaUtil.a;
                    if (list5 != null && !list5.isEmpty()) {
                        writer.K(i20, list5, z4);
                    }
                    i5 = i4;
                    break;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    SchemaUtil.u(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case 46:
                    SchemaUtil.v(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case 47:
                    SchemaUtil.w(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case WindowInsetsSides.e /* 48 */:
                    SchemaUtil.x(iArr2[i6], (List) unsafe.getObject(obj, j), writer, z);
                    i5 = i4;
                    break;
                case 49:
                    int i21 = iArr2[i6];
                    List list6 = (List) unsafe.getObject(obj, j);
                    Schema schemaN2 = messageSchema.n(i6);
                    Class cls6 = SchemaUtil.a;
                    if (list6 != null && !list6.isEmpty()) {
                        writer.l(i21, list6, schemaN2);
                    }
                    i5 = i4;
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j);
                    if (object != null) {
                        Object objM = messageSchema.m(i6);
                        MapFieldSchema mapFieldSchema = messageSchema.o;
                        writer.M(i9, mapFieldSchema.c(objM), mapFieldSchema.h(object));
                    }
                    i5 = i4;
                    break;
                case 51:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.u(((Double) UnsafeUtil.c.m(j, obj)).doubleValue(), i9);
                    }
                    i5 = i4;
                    break;
                case 52:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.E(i9, ((Float) UnsafeUtil.c.m(j, obj)).floatValue());
                    }
                    i5 = i4;
                    break;
                case 53:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.J(A(j, obj), i9);
                    }
                    i5 = i4;
                    break;
                case 54:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.h(A(j, obj), i9);
                    }
                    i5 = i4;
                    break;
                case 55:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.t(i9, z(j, obj));
                    }
                    i5 = i4;
                    break;
                case 56:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.n(A(j, obj), i9);
                    }
                    i5 = i4;
                    break;
                case 57:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.d(i9, z(j, obj));
                    }
                    i5 = i4;
                    break;
                case 58:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.q(i9, ((Boolean) UnsafeUtil.c.m(j, obj)).booleanValue());
                    }
                    i5 = i4;
                    break;
                case 59:
                    if (messageSchema.r(i9, i6, obj)) {
                        K(i9, unsafe.getObject(obj, j), writer);
                    }
                    i5 = i4;
                    break;
                case 60:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.z(i9, unsafe.getObject(obj, j), messageSchema.n(i6));
                    }
                    i5 = i4;
                    break;
                case 61:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.x(i9, (ByteString) unsafe.getObject(obj, j));
                    }
                    i5 = i4;
                    break;
                case 62:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.b(i9, z(j, obj));
                    }
                    i5 = i4;
                    break;
                case 63:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.H(i9, z(j, obj));
                    }
                    i5 = i4;
                    break;
                case 64:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.r(i9, z(j, obj));
                    }
                    i5 = i4;
                    break;
                case 65:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.D(A(j, obj), i9);
                    }
                    i5 = i4;
                    break;
                case 66:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.N(i9, z(j, obj));
                    }
                    i5 = i4;
                    break;
                case 67:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.e(A(j, obj), i9);
                    }
                    i5 = i4;
                    break;
                case 68:
                    if (messageSchema.r(i9, i6, obj)) {
                        writer.P(i9, unsafe.getObject(obj, j), messageSchema.n(i6));
                    }
                    i5 = i4;
                    break;
                default:
                    i5 = i4;
                    break;
            }
            i6 += 3;
            i8 = i;
            it = it2;
            iArr = iArr2;
            i7 = i5;
            entry = entry2;
        }
        Iterator it3 = it;
        while (entry != null) {
            extensionSchema.j(writer, entry);
            entry = it3.hasNext() ? (Map.Entry) it3.next() : null;
        }
        UnknownFieldSchema unknownFieldSchema = messageSchema.m;
        unknownFieldSchema.r(unknownFieldSchema.g(obj), writer);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // androidx.datastore.preferences.protobuf.Schema
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!q(obj)) {
            j.x(e3.h(obj, "Mutating immutable message: "));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                Object obj4 = obj;
                Class cls = SchemaUtil.a;
                UnknownFieldSchema unknownFieldSchema = this.m;
                unknownFieldSchema.o(obj4, unknownFieldSchema.k(unknownFieldSchema.g(obj4), unknownFieldSchema.g(obj2)));
                if (this.f) {
                    SchemaUtil.k(this.n, obj4, obj2);
                    return;
                }
                return;
            }
            int I = I(i);
            long j = 1048575 & I;
            int i2 = iArr[i];
            switch (H(I)) {
                case 0:
                    if (!o(i, obj2)) {
                        obj3 = obj;
                    } else {
                        UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.c;
                        obj3 = obj;
                        memoryAccessor.r(obj3, j, memoryAccessor.h(j, obj2));
                        D(i, obj3);
                    }
                    break;
                case 1:
                    if (o(i, obj2)) {
                        UnsafeUtil.MemoryAccessor memoryAccessor2 = UnsafeUtil.c;
                        memoryAccessor2.s(obj, j, memoryAccessor2.i(j, obj2));
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (o(i, obj2)) {
                        UnsafeUtil.q(obj, j, UnsafeUtil.c.l(j, obj2));
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (o(i, obj2)) {
                        UnsafeUtil.q(obj, j, UnsafeUtil.c.l(j, obj2));
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (o(i, obj2)) {
                        UnsafeUtil.p(UnsafeUtil.c.j(j, obj2), j, obj);
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (o(i, obj2)) {
                        UnsafeUtil.q(obj, j, UnsafeUtil.c.l(j, obj2));
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (o(i, obj2)) {
                        UnsafeUtil.p(UnsafeUtil.c.j(j, obj2), j, obj);
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (o(i, obj2)) {
                        UnsafeUtil.MemoryAccessor memoryAccessor3 = UnsafeUtil.c;
                        memoryAccessor3.o(obj, j, memoryAccessor3.e(j, obj2));
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (o(i, obj2)) {
                        UnsafeUtil.r(j, obj, UnsafeUtil.c.m(j, obj2));
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    t(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (o(i, obj2)) {
                        UnsafeUtil.r(j, obj, UnsafeUtil.c.m(j, obj2));
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (o(i, obj2)) {
                        UnsafeUtil.p(UnsafeUtil.c.j(j, obj2), j, obj);
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (o(i, obj2)) {
                        UnsafeUtil.p(UnsafeUtil.c.j(j, obj2), j, obj);
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (o(i, obj2)) {
                        UnsafeUtil.p(UnsafeUtil.c.j(j, obj2), j, obj);
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    if (o(i, obj2)) {
                        UnsafeUtil.q(obj, j, UnsafeUtil.c.l(j, obj2));
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    if (o(i, obj2)) {
                        UnsafeUtil.p(UnsafeUtil.c.j(j, obj2), j, obj);
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (o(i, obj2)) {
                        UnsafeUtil.q(obj, j, UnsafeUtil.c.l(j, obj2));
                        D(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    t(obj, i, obj2);
                    obj3 = obj;
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                case 20:
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                case 24:
                case 25:
                case 26:
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                case 28:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case 34:
                case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                case 38:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                case 42:
                case 43:
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                case 46:
                case 47:
                case WindowInsetsSides.e /* 48 */:
                case 49:
                    this.l.b(j, obj, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls2 = SchemaUtil.a;
                    UnsafeUtil.MemoryAccessor memoryAccessor4 = UnsafeUtil.c;
                    UnsafeUtil.r(j, obj, this.o.a(memoryAccessor4.m(j, obj), memoryAccessor4.m(j, obj2)));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (r(i2, i, obj2)) {
                        UnsafeUtil.r(j, obj, UnsafeUtil.c.m(j, obj2));
                        E(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    u(obj, i, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (r(i2, i, obj2)) {
                        UnsafeUtil.r(j, obj, UnsafeUtil.c.m(j, obj2));
                        E(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    u(obj, i, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 24181. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // androidx.datastore.preferences.protobuf.Schema
    public final void b(java.lang.Object r20, androidx.datastore.preferences.protobuf.Reader r21, androidx.datastore.preferences.protobuf.ExtensionRegistryLite r22) {
        /*
            Method dump skipped, instruction units count: 2418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.b(java.lang.Object, androidx.datastore.preferences.protobuf.Reader, androidx.datastore.preferences.protobuf.ExtensionRegistryLite):void");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.Schema
    public final void c(Object obj) {
        if (q(obj)) {
            if (obj instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                generatedMessageLite.k(Integer.MAX_VALUE);
                generatedMessageLite.memoizedHashCode = 0;
                generatedMessageLite.s();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int I = I(i);
                long j = 1048575 & I;
                int iH = H(I);
                if (iH != 9) {
                    if (iH != 60 && iH != 68) {
                        switch (iH) {
                            case 17:
                                if (o(i, obj)) {
                                    n(i).c(q.getObject(obj, j));
                                }
                                break;
                            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                            case 20:
                            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                            case 24:
                            case 25:
                            case 26:
                            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                            case 28:
                            case 29:
                            case 30:
                            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                            case 32:
                            case 33:
                            case 34:
                            case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                            case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                            case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                            case 38:
                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                            case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                            case 42:
                            case 43:
                            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                            case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                            case 46:
                            case 47:
                            case WindowInsetsSides.e /* 48 */:
                            case 49:
                                this.l.c(j, obj);
                                break;
                            case 50:
                                Unsafe unsafe = q;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    unsafe.putObject(obj, j, this.o.b(object));
                                }
                                break;
                        }
                    } else if (r(iArr[i], i, obj)) {
                        n(i).c(q.getObject(obj, j));
                    }
                } else if (o(i, obj)) {
                    n(i).c(q.getObject(obj, j));
                }
            }
            this.m.j(obj);
            if (this.f) {
                this.n.f(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0359  */
    @Override // androidx.datastore.preferences.protobuf.Schema
    public final int d(AbstractMessageLite abstractMessageLite) {
        int i;
        int iX;
        int iX2;
        int iX3;
        int iZ;
        int iX4;
        int iZ2;
        int iX5;
        int iX6;
        int iX7;
        int iJ;
        int iY;
        int iX8;
        int iT;
        int iS;
        int iX9;
        int iJ2;
        int iC;
        int iX10;
        int size;
        int i2;
        int iX11;
        int iX12;
        int size2;
        int iX13;
        int iY2;
        int iJ3;
        int iX14;
        int iX15;
        int iZ3;
        int iX16;
        int iZ4;
        int iX17;
        MessageSchema<T> messageSchema = this;
        AbstractMessageLite abstractMessageLite2 = abstractMessageLite;
        Unsafe unsafe = q;
        int i3 = 0;
        int i4 = 0;
        int iS2 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = messageSchema.a;
            if (i3 >= iArr.length) {
                UnknownFieldSchema unknownFieldSchema = messageSchema.m;
                int iH = iS2 + unknownFieldSchema.h(unknownFieldSchema.g(abstractMessageLite2));
                if (!messageSchema.f) {
                    return iH;
                }
                SmallSortedMap.AnonymousClass1 anonymousClass1 = messageSchema.n.c(abstractMessageLite2).a;
                int size3 = anonymousClass1.f.size();
                int iD = 0;
                for (int i6 = 0; i6 < size3; i6++) {
                    Map.Entry entryC = anonymousClass1.c(i6);
                    iD += FieldSet.d((FieldSet.FieldDescriptorLite) entryC.getKey(), entryC.getValue());
                }
                for (Map.Entry entry : anonymousClass1.d()) {
                    iD += FieldSet.d((FieldSet.FieldDescriptorLite) entry.getKey(), entry.getValue());
                }
                return iH + iD;
            }
            int I = messageSchema.I(i3);
            int iH2 = H(I);
            int i7 = iArr[i3];
            int i8 = iArr[i3 + 2];
            int i9 = i8 & 1048575;
            if (iH2 <= 17) {
                if (i9 != i5) {
                    i4 = i9 == 1048575 ? 0 : unsafe.getInt(abstractMessageLite2, i9);
                    i5 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j = I & 1048575;
            if (iH2 >= FieldType.j.f) {
                int i10 = FieldType.k.f;
            }
            switch (iH2) {
                case 0:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        iX = CodedOutputStream.X(i7);
                        iX17 = iX + 8;
                        iS2 += iX17;
                    }
                    break;
                case 1:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        iX2 = CodedOutputStream.X(i7);
                        iX6 = iX2 + 4;
                        iS2 += iX6;
                    }
                    messageSchema = this;
                    abstractMessageLite2 = abstractMessageLite;
                    break;
                case 2:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        long j2 = unsafe.getLong(abstractMessageLite2, j);
                        iX3 = CodedOutputStream.X(i7);
                        iZ = CodedOutputStream.Z(j2);
                        iS2 += iZ + iX3;
                    }
                    messageSchema = this;
                    break;
                case 3:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        long j3 = unsafe.getLong(abstractMessageLite2, j);
                        iX3 = CodedOutputStream.X(i7);
                        iZ = CodedOutputStream.Z(j3);
                        iS2 += iZ + iX3;
                    }
                    messageSchema = this;
                    break;
                case 4:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        int i11 = unsafe.getInt(abstractMessageLite2, j);
                        iX4 = CodedOutputStream.X(i7);
                        iZ2 = CodedOutputStream.Z(i11);
                        iS = iZ2 + iX4;
                        iS2 += iS;
                    }
                    messageSchema = this;
                    break;
                case 5:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        iX5 = CodedOutputStream.X(i7);
                        iX6 = iX5 + 8;
                        iS2 += iX6;
                    }
                    messageSchema = this;
                    abstractMessageLite2 = abstractMessageLite;
                    break;
                case 6:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        iX2 = CodedOutputStream.X(i7);
                        iX6 = iX2 + 4;
                        iS2 += iX6;
                    }
                    messageSchema = this;
                    abstractMessageLite2 = abstractMessageLite;
                    break;
                case 7:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        iX6 = CodedOutputStream.X(i7) + 1;
                        iS2 += iX6;
                    }
                    messageSchema = this;
                    abstractMessageLite2 = abstractMessageLite;
                    break;
                case 8:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        Object object = unsafe.getObject(abstractMessageLite2, j);
                        iS2 = (object instanceof ByteString ? CodedOutputStream.S(i7, (ByteString) object) : CodedOutputStream.W((String) object) + CodedOutputStream.X(i7)) + iS2;
                    }
                    messageSchema = this;
                    break;
                case 9:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        Object object2 = unsafe.getObject(abstractMessageLite2, j);
                        Schema schemaN = messageSchema.n(i3);
                        Class cls = SchemaUtil.a;
                        if (object2 instanceof LazyFieldLite) {
                            iX8 = CodedOutputStream.X(i7);
                            iT = CodedOutputStream.T((LazyFieldLite) object2);
                            iC = iT + iX8;
                            iS2 += iC;
                        } else {
                            iX7 = CodedOutputStream.X(i7);
                            iJ = ((AbstractMessageLite) ((MessageLite) object2)).j(schemaN);
                            iY = CodedOutputStream.Y(iJ);
                            iC = iY + iJ + iX7;
                            iS2 += iC;
                        }
                    }
                    break;
                case 10:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        iS = CodedOutputStream.S(i7, (ByteString) unsafe.getObject(abstractMessageLite2, j));
                        iS2 += iS;
                    }
                    messageSchema = this;
                    break;
                case 11:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        int i12 = unsafe.getInt(abstractMessageLite2, j);
                        iX4 = CodedOutputStream.X(i7);
                        iZ2 = CodedOutputStream.Y(i12);
                        iS = iZ2 + iX4;
                        iS2 += iS;
                    }
                    messageSchema = this;
                    break;
                case 12:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        int i13 = unsafe.getInt(abstractMessageLite2, j);
                        iX4 = CodedOutputStream.X(i7);
                        iZ2 = CodedOutputStream.Z(i13);
                        iS = iZ2 + iX4;
                        iS2 += iS;
                    }
                    messageSchema = this;
                    break;
                case 13:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        iX2 = CodedOutputStream.X(i7);
                        iX6 = iX2 + 4;
                        iS2 += iX6;
                    }
                    messageSchema = this;
                    abstractMessageLite2 = abstractMessageLite;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        iX5 = CodedOutputStream.X(i7);
                        iX6 = iX5 + 8;
                        iS2 += iX6;
                    }
                    messageSchema = this;
                    abstractMessageLite2 = abstractMessageLite;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        int i14 = unsafe.getInt(abstractMessageLite2, j);
                        iX4 = CodedOutputStream.X(i7);
                        iZ2 = CodedOutputStream.U(i14);
                        iS = iZ2 + iX4;
                        iS2 += iS;
                    }
                    messageSchema = this;
                    break;
                case 16:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        long j4 = unsafe.getLong(abstractMessageLite2, j);
                        iX3 = CodedOutputStream.X(i7);
                        iZ = CodedOutputStream.V(j4);
                        iS2 += iZ + iX3;
                    }
                    messageSchema = this;
                    break;
                case 17:
                    if (messageSchema.p(abstractMessageLite2, i3, i5, i4, i)) {
                        MessageLite messageLite = (MessageLite) unsafe.getObject(abstractMessageLite2, j);
                        Schema schemaN2 = messageSchema.n(i3);
                        iX9 = CodedOutputStream.X(i7) * 2;
                        iJ2 = ((AbstractMessageLite) messageLite).j(schemaN2);
                        iX17 = iJ2 + iX9;
                        iS2 += iX17;
                    }
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    iC = SchemaUtil.c(i7, (List) unsafe.getObject(abstractMessageLite2, j));
                    iS2 += iC;
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    iC = SchemaUtil.b(i7, (List) unsafe.getObject(abstractMessageLite2, j));
                    iS2 += iC;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls2 = SchemaUtil.a;
                    if (list.size() == 0) {
                        iX10 = 0;
                    } else {
                        iX10 = (CodedOutputStream.X(i7) * list.size()) + SchemaUtil.e(list);
                    }
                    iS2 += iX10;
                    break;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    List list2 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls3 = SchemaUtil.a;
                    size = list2.size();
                    if (size == 0) {
                        iX10 = 0;
                    } else {
                        i2 = SchemaUtil.i(list2);
                        iX11 = CodedOutputStream.X(i7);
                        iX10 = (iX11 * size) + i2;
                    }
                    iS2 += iX10;
                    break;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    List list3 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls4 = SchemaUtil.a;
                    size = list3.size();
                    if (size == 0) {
                        iX10 = 0;
                    } else {
                        i2 = SchemaUtil.d(list3);
                        iX11 = CodedOutputStream.X(i7);
                        iX10 = (iX11 * size) + i2;
                    }
                    iS2 += iX10;
                    break;
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    iC = SchemaUtil.c(i7, (List) unsafe.getObject(abstractMessageLite2, j));
                    iS2 += iC;
                    break;
                case 24:
                    iC = SchemaUtil.b(i7, (List) unsafe.getObject(abstractMessageLite2, j));
                    iS2 += iC;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls5 = SchemaUtil.a;
                    int size4 = list4.size();
                    iS2 += size4 == 0 ? 0 : (CodedOutputStream.X(i7) + 1) * size4;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls6 = SchemaUtil.a;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iX10 = 0;
                    } else {
                        iX10 = CodedOutputStream.X(i7) * size5;
                        if (list5 instanceof LazyStringList) {
                            LazyStringList lazyStringList = (LazyStringList) list5;
                            for (int i15 = 0; i15 < size5; i15++) {
                                Object objA1 = lazyStringList.A1(i15);
                                if (objA1 instanceof ByteString) {
                                    int size6 = ((ByteString) objA1).size();
                                    iX10 = CodedOutputStream.Y(size6) + size6 + iX10;
                                } else {
                                    iX10 = CodedOutputStream.W((String) objA1) + iX10;
                                }
                            }
                        } else {
                            for (int i16 = 0; i16 < size5; i16++) {
                                Object obj = list5.get(i16);
                                if (obj instanceof ByteString) {
                                    int size7 = ((ByteString) obj).size();
                                    iX10 = CodedOutputStream.Y(size7) + size7 + iX10;
                                } else {
                                    iX10 = CodedOutputStream.W((String) obj) + iX10;
                                }
                            }
                        }
                    }
                    iS2 += iX10;
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Schema schemaN3 = messageSchema.n(i3);
                    Class cls7 = SchemaUtil.a;
                    int size8 = list6.size();
                    if (size8 == 0) {
                        iX12 = 0;
                    } else {
                        iX12 = CodedOutputStream.X(i7) * size8;
                        for (int i17 = 0; i17 < size8; i17++) {
                            Object obj2 = list6.get(i17);
                            if (obj2 instanceof LazyFieldLite) {
                                iX12 = CodedOutputStream.T((LazyFieldLite) obj2) + iX12;
                            } else {
                                int iJ4 = ((AbstractMessageLite) ((MessageLite) obj2)).j(schemaN3);
                                iX12 = CodedOutputStream.Y(iJ4) + iJ4 + iX12;
                            }
                        }
                    }
                    iS2 += iX12;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls8 = SchemaUtil.a;
                    int size9 = list7.size();
                    if (size9 == 0) {
                        iX10 = 0;
                    } else {
                        iX10 = CodedOutputStream.X(i7) * size9;
                        for (int i18 = 0; i18 < list7.size(); i18++) {
                            int size10 = ((ByteString) list7.get(i18)).size();
                            iX10 += CodedOutputStream.Y(size10) + size10;
                        }
                    }
                    iS2 += iX10;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls9 = SchemaUtil.a;
                    size = list8.size();
                    if (size == 0) {
                        iX10 = 0;
                    } else {
                        i2 = SchemaUtil.h(list8);
                        iX11 = CodedOutputStream.X(i7);
                        iX10 = (iX11 * size) + i2;
                    }
                    iS2 += iX10;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls10 = SchemaUtil.a;
                    size = list9.size();
                    if (size == 0) {
                        iX10 = 0;
                    } else {
                        i2 = SchemaUtil.a(list9);
                        iX11 = CodedOutputStream.X(i7);
                        iX10 = (iX11 * size) + i2;
                    }
                    iS2 += iX10;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iC = SchemaUtil.b(i7, (List) unsafe.getObject(abstractMessageLite2, j));
                    iS2 += iC;
                    break;
                case 32:
                    iC = SchemaUtil.c(i7, (List) unsafe.getObject(abstractMessageLite2, j));
                    iS2 += iC;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls11 = SchemaUtil.a;
                    size = list10.size();
                    if (size == 0) {
                        iX10 = 0;
                    } else {
                        i2 = SchemaUtil.f(list10);
                        iX11 = CodedOutputStream.X(i7);
                        iX10 = (iX11 * size) + i2;
                    }
                    iS2 += iX10;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls12 = SchemaUtil.a;
                    size = list11.size();
                    if (size == 0) {
                        iX10 = 0;
                    } else {
                        i2 = SchemaUtil.g(list11);
                        iX11 = CodedOutputStream.X(i7);
                        iX10 = (iX11 * size) + i2;
                    }
                    iS2 += iX10;
                    break;
                case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                    List list12 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls13 = SchemaUtil.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    List list13 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls14 = SchemaUtil.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    size2 = SchemaUtil.e((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case 38:
                    size2 = SchemaUtil.i((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    size2 = SchemaUtil.d((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    List list14 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls15 = SchemaUtil.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    List list15 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls16 = SchemaUtil.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls17 = SchemaUtil.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case 43:
                    size2 = SchemaUtil.h((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    size2 = SchemaUtil.a((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    List list17 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls18 = SchemaUtil.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Class cls19 = SchemaUtil.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case 47:
                    size2 = SchemaUtil.f((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case WindowInsetsSides.e /* 48 */:
                    size2 = SchemaUtil.g((List) unsafe.getObject(abstractMessageLite2, j));
                    if (size2 > 0) {
                        iX13 = CodedOutputStream.X(i7);
                        iY2 = CodedOutputStream.Y(size2);
                        iS2 += iY2 + iX13 + size2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractMessageLite2, j);
                    Schema schemaN4 = messageSchema.n(i3);
                    Class cls20 = SchemaUtil.a;
                    int size11 = list19.size();
                    if (size11 == 0) {
                        iJ3 = 0;
                    } else {
                        iJ3 = 0;
                        for (int i19 = 0; i19 < size11; i19++) {
                            iJ3 += ((AbstractMessageLite) ((MessageLite) list19.get(i19))).j(schemaN4) + (CodedOutputStream.X(i7) * 2);
                        }
                    }
                    iS2 += iJ3;
                    break;
                case 50:
                    iC = messageSchema.o.f(unsafe.getObject(abstractMessageLite2, j), i7, messageSchema.m(i3));
                    iS2 += iC;
                    break;
                case 51:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        iX = CodedOutputStream.X(i7);
                        iX17 = iX + 8;
                        iS2 += iX17;
                    }
                    break;
                case 52:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        iX14 = CodedOutputStream.X(i7);
                        iX17 = iX14 + 4;
                        iS2 += iX17;
                    }
                    break;
                case 53:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        long jA = A(j, abstractMessageLite2);
                        iX15 = CodedOutputStream.X(i7);
                        iZ3 = CodedOutputStream.Z(jA);
                        iS2 += iZ3 + iX15;
                    }
                    break;
                case 54:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        long jA2 = A(j, abstractMessageLite2);
                        iX15 = CodedOutputStream.X(i7);
                        iZ3 = CodedOutputStream.Z(jA2);
                        iS2 += iZ3 + iX15;
                    }
                    break;
                case 55:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        int iZ5 = z(j, abstractMessageLite2);
                        iX16 = CodedOutputStream.X(i7);
                        iZ4 = CodedOutputStream.Z(iZ5);
                        iX17 = iZ4 + iX16;
                        iS2 += iX17;
                    }
                    break;
                case 56:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        iX = CodedOutputStream.X(i7);
                        iX17 = iX + 8;
                        iS2 += iX17;
                    }
                    break;
                case 57:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        iX14 = CodedOutputStream.X(i7);
                        iX17 = iX14 + 4;
                        iS2 += iX17;
                    }
                    break;
                case 58:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        iX17 = CodedOutputStream.X(i7) + 1;
                        iS2 += iX17;
                    }
                    break;
                case 59:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        Object object3 = unsafe.getObject(abstractMessageLite2, j);
                        iS2 = (object3 instanceof ByteString ? CodedOutputStream.S(i7, (ByteString) object3) : CodedOutputStream.W((String) object3) + CodedOutputStream.X(i7)) + iS2;
                    }
                    break;
                case 60:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        Object object4 = unsafe.getObject(abstractMessageLite2, j);
                        Schema schemaN5 = messageSchema.n(i3);
                        Class cls21 = SchemaUtil.a;
                        if (object4 instanceof LazyFieldLite) {
                            iX8 = CodedOutputStream.X(i7);
                            iT = CodedOutputStream.T((LazyFieldLite) object4);
                            iC = iT + iX8;
                            iS2 += iC;
                        } else {
                            iX7 = CodedOutputStream.X(i7);
                            iJ = ((AbstractMessageLite) ((MessageLite) object4)).j(schemaN5);
                            iY = CodedOutputStream.Y(iJ);
                            iC = iY + iJ + iX7;
                            iS2 += iC;
                        }
                    }
                    break;
                case 61:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        iX17 = CodedOutputStream.S(i7, (ByteString) unsafe.getObject(abstractMessageLite2, j));
                        iS2 += iX17;
                    }
                    break;
                case 62:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        int iZ6 = z(j, abstractMessageLite2);
                        iX16 = CodedOutputStream.X(i7);
                        iZ4 = CodedOutputStream.Y(iZ6);
                        iX17 = iZ4 + iX16;
                        iS2 += iX17;
                    }
                    break;
                case 63:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        int iZ7 = z(j, abstractMessageLite2);
                        iX16 = CodedOutputStream.X(i7);
                        iZ4 = CodedOutputStream.Z(iZ7);
                        iX17 = iZ4 + iX16;
                        iS2 += iX17;
                    }
                    break;
                case 64:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        iX14 = CodedOutputStream.X(i7);
                        iX17 = iX14 + 4;
                        iS2 += iX17;
                    }
                    break;
                case 65:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        iX = CodedOutputStream.X(i7);
                        iX17 = iX + 8;
                        iS2 += iX17;
                    }
                    break;
                case 66:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        int iZ8 = z(j, abstractMessageLite2);
                        iX16 = CodedOutputStream.X(i7);
                        iZ4 = CodedOutputStream.U(iZ8);
                        iX17 = iZ4 + iX16;
                        iS2 += iX17;
                    }
                    break;
                case 67:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        long jA3 = A(j, abstractMessageLite2);
                        iX15 = CodedOutputStream.X(i7);
                        iZ3 = CodedOutputStream.V(jA3);
                        iS2 += iZ3 + iX15;
                    }
                    break;
                case 68:
                    if (messageSchema.r(i7, i3, abstractMessageLite2)) {
                        MessageLite messageLite2 = (MessageLite) unsafe.getObject(abstractMessageLite2, j);
                        Schema schemaN6 = messageSchema.n(i3);
                        iX9 = CodedOutputStream.X(i7) * 2;
                        iJ2 = ((AbstractMessageLite) messageLite2).j(schemaN6);
                        iX17 = iJ2 + iX9;
                        iS2 += iX17;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final boolean e(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.i) {
            int i6 = this.h[i5];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int I = I(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = q.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                int i11 = i4;
                i = i3;
                i2 = i11;
            }
            if ((268435456 & I) == 0 || p(obj, i6, i, i2, i10)) {
                int iH = H(I);
                if (iH == 9 || iH == 17) {
                    if (!p(obj, i6, i, i2, i10)) {
                        continue;
                    } else if (!n(i6).e(UnsafeUtil.c.m(I & 1048575, obj))) {
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                } else {
                    if (iH != 27) {
                        if (iH == 60 || iH == 68) {
                            if (!r(i7, i6, obj)) {
                                continue;
                            } else if (!n(i6).e(UnsafeUtil.c.m(I & 1048575, obj))) {
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        } else if (iH != 49) {
                            if (iH != 50) {
                                continue;
                            } else {
                                Object objM = UnsafeUtil.c.m(I & 1048575, obj);
                                MapFieldSchema mapFieldSchema = this.o;
                                MapFieldLite mapFieldLiteH = mapFieldSchema.h(objM);
                                if (!mapFieldLiteH.isEmpty() && mapFieldSchema.c(m(i6)).b.f == WireFormat.JavaType.MESSAGE) {
                                    Schema schemaA = null;
                                    for (Object obj2 : mapFieldLiteH.values()) {
                                        if (schemaA == null) {
                                            schemaA = Protobuf.c.a(obj2.getClass());
                                        }
                                        if (!schemaA.e(obj2)) {
                                        }
                                    }
                                }
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) UnsafeUtil.c.m(I & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        Schema schemaN = n(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (schemaN.e(list.get(i12))) {
                            }
                        }
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                }
            }
        }
        return !this.f || this.n.c(obj).g();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e4 A[PHI: r3
  0x00e4: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:84:0x0219, B:42:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.Schema
    public final int f(GeneratedMessageLite generatedMessageLite) {
        int i;
        int iB;
        int i2;
        int iJ;
        int i3;
        int[] iArr = this.a;
        int length = iArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int I = I(i5);
            int i6 = iArr[i5];
            long j = 1048575 & I;
            int i7 = 1237;
            int iHashCode = 37;
            switch (H(I)) {
                case 0:
                    i = i4 * 53;
                    iB = Internal.b(Double.doubleToLongBits(UnsafeUtil.c.h(j, generatedMessageLite)));
                    i4 = iB + i;
                    break;
                case 1:
                    i = i4 * 53;
                    iB = Float.floatToIntBits(UnsafeUtil.c.i(j, generatedMessageLite));
                    i4 = iB + i;
                    break;
                case 2:
                    i = i4 * 53;
                    iB = Internal.b(UnsafeUtil.c.l(j, generatedMessageLite));
                    i4 = iB + i;
                    break;
                case 3:
                    i = i4 * 53;
                    iB = Internal.b(UnsafeUtil.c.l(j, generatedMessageLite));
                    i4 = iB + i;
                    break;
                case 4:
                    i2 = i4 * 53;
                    iJ = UnsafeUtil.c.j(j, generatedMessageLite);
                    i4 = i2 + iJ;
                    break;
                case 5:
                    i = i4 * 53;
                    iB = Internal.b(UnsafeUtil.c.l(j, generatedMessageLite));
                    i4 = iB + i;
                    break;
                case 6:
                    i2 = i4 * 53;
                    iJ = UnsafeUtil.c.j(j, generatedMessageLite);
                    i4 = i2 + iJ;
                    break;
                case 7:
                    i3 = i4 * 53;
                    boolean zE = UnsafeUtil.c.e(j, generatedMessageLite);
                    Charset charset = Internal.a;
                    if (zE) {
                        i7 = 1231;
                    }
                    i4 = i7 + i3;
                    break;
                case 8:
                    i = i4 * 53;
                    iB = ((String) UnsafeUtil.c.m(j, generatedMessageLite)).hashCode();
                    i4 = iB + i;
                    break;
                case 9:
                    Object objM = UnsafeUtil.c.m(j, generatedMessageLite);
                    if (objM != null) {
                        iHashCode = objM.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i = i4 * 53;
                    iB = UnsafeUtil.c.m(j, generatedMessageLite).hashCode();
                    i4 = iB + i;
                    break;
                case 11:
                    i2 = i4 * 53;
                    iJ = UnsafeUtil.c.j(j, generatedMessageLite);
                    i4 = i2 + iJ;
                    break;
                case 12:
                    i2 = i4 * 53;
                    iJ = UnsafeUtil.c.j(j, generatedMessageLite);
                    i4 = i2 + iJ;
                    break;
                case 13:
                    i2 = i4 * 53;
                    iJ = UnsafeUtil.c.j(j, generatedMessageLite);
                    i4 = i2 + iJ;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    i = i4 * 53;
                    iB = Internal.b(UnsafeUtil.c.l(j, generatedMessageLite));
                    i4 = iB + i;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    i2 = i4 * 53;
                    iJ = UnsafeUtil.c.j(j, generatedMessageLite);
                    i4 = i2 + iJ;
                    break;
                case 16:
                    i = i4 * 53;
                    iB = Internal.b(UnsafeUtil.c.l(j, generatedMessageLite));
                    i4 = iB + i;
                    break;
                case 17:
                    Object objM2 = UnsafeUtil.c.m(j, generatedMessageLite);
                    if (objM2 != null) {
                        iHashCode = objM2.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                case 20:
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                case 24:
                case 25:
                case 26:
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                case 28:
                case 29:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 32:
                case 33:
                case 34:
                case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                case 38:
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                case 42:
                case 43:
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                case 46:
                case 47:
                case WindowInsetsSides.e /* 48 */:
                case 49:
                    i = i4 * 53;
                    iB = UnsafeUtil.c.m(j, generatedMessageLite).hashCode();
                    i4 = iB + i;
                    break;
                case 50:
                    i = i4 * 53;
                    iB = UnsafeUtil.c.m(j, generatedMessageLite).hashCode();
                    i4 = iB + i;
                    break;
                case 51:
                    if (r(i6, i5, generatedMessageLite)) {
                        i = i4 * 53;
                        iB = Internal.b(Double.doubleToLongBits(((Double) UnsafeUtil.c.m(j, generatedMessageLite)).doubleValue()));
                        i4 = iB + i;
                    }
                    break;
                case 52:
                    if (r(i6, i5, generatedMessageLite)) {
                        i = i4 * 53;
                        iB = Float.floatToIntBits(((Float) UnsafeUtil.c.m(j, generatedMessageLite)).floatValue());
                        i4 = iB + i;
                    }
                    break;
                case 53:
                    if (r(i6, i5, generatedMessageLite)) {
                        i = i4 * 53;
                        iB = Internal.b(A(j, generatedMessageLite));
                        i4 = iB + i;
                    }
                    break;
                case 54:
                    if (r(i6, i5, generatedMessageLite)) {
                        i = i4 * 53;
                        iB = Internal.b(A(j, generatedMessageLite));
                        i4 = iB + i;
                    }
                    break;
                case 55:
                    if (r(i6, i5, generatedMessageLite)) {
                        i2 = i4 * 53;
                        iJ = z(j, generatedMessageLite);
                        i4 = i2 + iJ;
                    }
                    break;
                case 56:
                    if (r(i6, i5, generatedMessageLite)) {
                        i = i4 * 53;
                        iB = Internal.b(A(j, generatedMessageLite));
                        i4 = iB + i;
                    }
                    break;
                case 57:
                    if (r(i6, i5, generatedMessageLite)) {
                        i2 = i4 * 53;
                        iJ = z(j, generatedMessageLite);
                        i4 = i2 + iJ;
                    }
                    break;
                case 58:
                    if (r(i6, i5, generatedMessageLite)) {
                        i3 = i4 * 53;
                        boolean zBooleanValue = ((Boolean) UnsafeUtil.c.m(j, generatedMessageLite)).booleanValue();
                        Charset charset2 = Internal.a;
                        if (zBooleanValue) {
                            i7 = 1231;
                        }
                        i4 = i7 + i3;
                    }
                    break;
                case 59:
                    if (r(i6, i5, generatedMessageLite)) {
                        i = i4 * 53;
                        iB = ((String) UnsafeUtil.c.m(j, generatedMessageLite)).hashCode();
                        i4 = iB + i;
                    }
                    break;
                case 60:
                    if (r(i6, i5, generatedMessageLite)) {
                        i = i4 * 53;
                        iB = UnsafeUtil.c.m(j, generatedMessageLite).hashCode();
                        i4 = iB + i;
                    }
                    break;
                case 61:
                    if (r(i6, i5, generatedMessageLite)) {
                        i = i4 * 53;
                        iB = UnsafeUtil.c.m(j, generatedMessageLite).hashCode();
                        i4 = iB + i;
                    }
                    break;
                case 62:
                    if (r(i6, i5, generatedMessageLite)) {
                        i2 = i4 * 53;
                        iJ = z(j, generatedMessageLite);
                        i4 = i2 + iJ;
                    }
                    break;
                case 63:
                    if (r(i6, i5, generatedMessageLite)) {
                        i2 = i4 * 53;
                        iJ = z(j, generatedMessageLite);
                        i4 = i2 + iJ;
                    }
                    break;
                case 64:
                    if (r(i6, i5, generatedMessageLite)) {
                        i2 = i4 * 53;
                        iJ = z(j, generatedMessageLite);
                        i4 = i2 + iJ;
                    }
                    break;
                case 65:
                    if (r(i6, i5, generatedMessageLite)) {
                        i = i4 * 53;
                        iB = Internal.b(A(j, generatedMessageLite));
                        i4 = iB + i;
                    }
                    break;
                case 66:
                    if (r(i6, i5, generatedMessageLite)) {
                        i2 = i4 * 53;
                        iJ = z(j, generatedMessageLite);
                        i4 = i2 + iJ;
                    }
                    break;
                case 67:
                    if (r(i6, i5, generatedMessageLite)) {
                        i = i4 * 53;
                        iB = Internal.b(A(j, generatedMessageLite));
                        i4 = iB + i;
                    }
                    break;
                case 68:
                    if (r(i6, i5, generatedMessageLite)) {
                        i = i4 * 53;
                        iB = UnsafeUtil.c.m(j, generatedMessageLite).hashCode();
                        i4 = iB + i;
                    }
                    break;
            }
        }
        int iHashCode2 = this.m.g(generatedMessageLite).hashCode() + (i4 * 53);
        return this.f ? (iHashCode2 * 53) + this.n.c(generatedMessageLite).a.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    @Override // androidx.datastore.preferences.protobuf.Schema
    public final void g(Object obj, Writer writer) {
        Iterator it;
        Map.Entry entry;
        if (writer.i() != Writer.FieldOrder.g) {
            J(obj, writer);
            return;
        }
        ExtensionSchema extensionSchema = this.n;
        int[] iArr = this.a;
        UnknownFieldSchema unknownFieldSchema = this.m;
        unknownFieldSchema.r(unknownFieldSchema.g(obj), writer);
        if (this.f) {
            FieldSet fieldSetC = extensionSchema.c(obj);
            if (fieldSetC.a.isEmpty()) {
                it = null;
                entry = null;
            } else {
                SmallSortedMap.AnonymousClass1 anonymousClass1 = fieldSetC.a;
                if (anonymousClass1.isEmpty()) {
                    it = Collections.emptyIterator();
                } else {
                    boolean z = fieldSetC.c;
                    SmallSortedMap.DescendingEntrySet descendingEntrySet = anonymousClass1.k;
                    if (z) {
                        if (descendingEntrySet == null) {
                            anonymousClass1.k = new SmallSortedMap.DescendingEntrySet();
                        }
                        it = new LazyField.LazyIterator(anonymousClass1.k.iterator());
                    } else {
                        if (descendingEntrySet == null) {
                            anonymousClass1.k = new SmallSortedMap.DescendingEntrySet();
                        }
                        it = anonymousClass1.k.iterator();
                    }
                }
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int I = I(length);
            int i = iArr[length];
            while (entry != null && extensionSchema.a(entry) > i) {
                extensionSchema.j(writer, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            switch (H(I)) {
                case 0:
                    if (o(length, obj)) {
                        writer.u(UnsafeUtil.c.h(I & 1048575, obj), i);
                    }
                    break;
                case 1:
                    if (o(length, obj)) {
                        writer.E(i, UnsafeUtil.c.i(I & 1048575, obj));
                    }
                    break;
                case 2:
                    if (o(length, obj)) {
                        writer.J(UnsafeUtil.c.l(I & 1048575, obj), i);
                    }
                    break;
                case 3:
                    if (o(length, obj)) {
                        writer.h(UnsafeUtil.c.l(I & 1048575, obj), i);
                    }
                    break;
                case 4:
                    if (o(length, obj)) {
                        writer.t(i, UnsafeUtil.c.j(I & 1048575, obj));
                    }
                    break;
                case 5:
                    if (o(length, obj)) {
                        writer.n(UnsafeUtil.c.l(I & 1048575, obj), i);
                    }
                    break;
                case 6:
                    if (o(length, obj)) {
                        writer.d(i, UnsafeUtil.c.j(I & 1048575, obj));
                    }
                    break;
                case 7:
                    if (o(length, obj)) {
                        writer.q(i, UnsafeUtil.c.e(I & 1048575, obj));
                    }
                    break;
                case 8:
                    if (o(length, obj)) {
                        K(i, UnsafeUtil.c.m(I & 1048575, obj), writer);
                    }
                    break;
                case 9:
                    if (o(length, obj)) {
                        writer.z(i, UnsafeUtil.c.m(I & 1048575, obj), n(length));
                    }
                    break;
                case 10:
                    if (o(length, obj)) {
                        writer.x(i, (ByteString) UnsafeUtil.c.m(I & 1048575, obj));
                    }
                    break;
                case 11:
                    if (o(length, obj)) {
                        writer.b(i, UnsafeUtil.c.j(I & 1048575, obj));
                    }
                    break;
                case 12:
                    if (o(length, obj)) {
                        writer.H(i, UnsafeUtil.c.j(I & 1048575, obj));
                    }
                    break;
                case 13:
                    if (o(length, obj)) {
                        writer.r(i, UnsafeUtil.c.j(I & 1048575, obj));
                    }
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    if (o(length, obj)) {
                        writer.D(UnsafeUtil.c.l(I & 1048575, obj), i);
                    }
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    if (o(length, obj)) {
                        writer.N(i, UnsafeUtil.c.j(I & 1048575, obj));
                    }
                    break;
                case 16:
                    if (o(length, obj)) {
                        writer.e(UnsafeUtil.c.l(I & 1048575, obj), i);
                    }
                    break;
                case 17:
                    if (o(length, obj)) {
                        writer.P(i, UnsafeUtil.c.m(I & 1048575, obj), n(length));
                    }
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    SchemaUtil.o(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    SchemaUtil.r(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case 20:
                    SchemaUtil.t(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    SchemaUtil.z(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    SchemaUtil.s(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    SchemaUtil.q(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case 24:
                    SchemaUtil.p(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case 25:
                    SchemaUtil.n(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case 26:
                    int i2 = iArr[length];
                    List list = (List) UnsafeUtil.c.m(I & 1048575, obj);
                    Class cls = SchemaUtil.a;
                    if (list != null && !list.isEmpty()) {
                        writer.k(i2, list);
                    }
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    int i3 = iArr[length];
                    List list2 = (List) UnsafeUtil.c.m(I & 1048575, obj);
                    Schema schemaN = n(length);
                    Class cls2 = SchemaUtil.a;
                    if (list2 != null && !list2.isEmpty()) {
                        writer.j(i3, list2, schemaN);
                    }
                    break;
                case 28:
                    int i4 = iArr[length];
                    List list3 = (List) UnsafeUtil.c.m(I & 1048575, obj);
                    Class cls3 = SchemaUtil.a;
                    if (list3 != null && !list3.isEmpty()) {
                        writer.O(i4, list3);
                    }
                    break;
                case 29:
                    SchemaUtil.y(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case 30:
                    int i5 = iArr[length];
                    List list4 = (List) UnsafeUtil.c.m(I & 1048575, obj);
                    Class cls4 = SchemaUtil.a;
                    if (list4 != null && !list4.isEmpty()) {
                        writer.K(i5, list4, false);
                    }
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    SchemaUtil.u(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case 32:
                    SchemaUtil.v(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case 33:
                    SchemaUtil.w(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case 34:
                    SchemaUtil.x(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, false);
                    break;
                case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                    SchemaUtil.o(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    SchemaUtil.r(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    SchemaUtil.t(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case 38:
                    SchemaUtil.z(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    SchemaUtil.s(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    SchemaUtil.q(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    SchemaUtil.p(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case 42:
                    SchemaUtil.n(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case 43:
                    SchemaUtil.y(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    int i6 = iArr[length];
                    List list5 = (List) UnsafeUtil.c.m(I & 1048575, obj);
                    Class cls5 = SchemaUtil.a;
                    if (list5 != null && !list5.isEmpty()) {
                        writer.K(i6, list5, true);
                    }
                    break;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    SchemaUtil.u(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case 46:
                    SchemaUtil.v(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case 47:
                    SchemaUtil.w(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case WindowInsetsSides.e /* 48 */:
                    SchemaUtil.x(iArr[length], (List) UnsafeUtil.c.m(I & 1048575, obj), writer, true);
                    break;
                case 49:
                    int i7 = iArr[length];
                    List list6 = (List) UnsafeUtil.c.m(I & 1048575, obj);
                    Schema schemaN2 = n(length);
                    Class cls6 = SchemaUtil.a;
                    if (list6 != null && !list6.isEmpty()) {
                        writer.l(i7, list6, schemaN2);
                    }
                    break;
                case 50:
                    Object objM = UnsafeUtil.c.m(I & 1048575, obj);
                    MapFieldSchema mapFieldSchema = this.o;
                    if (objM != null) {
                        writer.M(i, mapFieldSchema.c(m(length)), mapFieldSchema.h(objM));
                    }
                    break;
                case 51:
                    if (r(i, length, obj)) {
                        writer.u(((Double) UnsafeUtil.c.m(I & 1048575, obj)).doubleValue(), i);
                    }
                    break;
                case 52:
                    if (r(i, length, obj)) {
                        writer.E(i, ((Float) UnsafeUtil.c.m(I & 1048575, obj)).floatValue());
                    }
                    break;
                case 53:
                    if (r(i, length, obj)) {
                        writer.J(A(I & 1048575, obj), i);
                    }
                    break;
                case 54:
                    if (r(i, length, obj)) {
                        writer.h(A(I & 1048575, obj), i);
                    }
                    break;
                case 55:
                    if (r(i, length, obj)) {
                        writer.t(i, z(I & 1048575, obj));
                    }
                    break;
                case 56:
                    if (r(i, length, obj)) {
                        writer.n(A(I & 1048575, obj), i);
                    }
                    break;
                case 57:
                    if (r(i, length, obj)) {
                        writer.d(i, z(I & 1048575, obj));
                    }
                    break;
                case 58:
                    if (r(i, length, obj)) {
                        writer.q(i, ((Boolean) UnsafeUtil.c.m(I & 1048575, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (r(i, length, obj)) {
                        K(i, UnsafeUtil.c.m(I & 1048575, obj), writer);
                    }
                    break;
                case 60:
                    if (r(i, length, obj)) {
                        writer.z(i, UnsafeUtil.c.m(I & 1048575, obj), n(length));
                    }
                    break;
                case 61:
                    if (r(i, length, obj)) {
                        writer.x(i, (ByteString) UnsafeUtil.c.m(I & 1048575, obj));
                    }
                    break;
                case 62:
                    if (r(i, length, obj)) {
                        writer.b(i, z(I & 1048575, obj));
                    }
                    break;
                case 63:
                    if (r(i, length, obj)) {
                        writer.H(i, z(I & 1048575, obj));
                    }
                    break;
                case 64:
                    if (r(i, length, obj)) {
                        writer.r(i, z(I & 1048575, obj));
                    }
                    break;
                case 65:
                    if (r(i, length, obj)) {
                        writer.D(A(I & 1048575, obj), i);
                    }
                    break;
                case 66:
                    if (r(i, length, obj)) {
                        writer.N(i, z(I & 1048575, obj));
                    }
                    break;
                case 67:
                    if (r(i, length, obj)) {
                        writer.e(A(I & 1048575, obj), i);
                    }
                    break;
                case 68:
                    if (r(i, length, obj)) {
                        writer.P(i, UnsafeUtil.c.m(I & 1048575, obj), n(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            extensionSchema.j(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.Schema
    public final boolean h(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zL = true;
            if (i < length) {
                int I = I(i);
                long j = I & 1048575;
                switch (H(I)) {
                    case 0:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor = UnsafeUtil.c;
                            if (Double.doubleToLongBits(memoryAccessor.h(j, generatedMessageLite)) != Double.doubleToLongBits(memoryAccessor.h(j, generatedMessageLite2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor2 = UnsafeUtil.c;
                            if (Float.floatToIntBits(memoryAccessor2.i(j, generatedMessageLite)) != Float.floatToIntBits(memoryAccessor2.i(j, generatedMessageLite2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor3 = UnsafeUtil.c;
                            if (memoryAccessor3.l(j, generatedMessageLite) != memoryAccessor3.l(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 3:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor4 = UnsafeUtil.c;
                            if (memoryAccessor4.l(j, generatedMessageLite) != memoryAccessor4.l(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 4:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor5 = UnsafeUtil.c;
                            if (memoryAccessor5.j(j, generatedMessageLite) != memoryAccessor5.j(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 5:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor6 = UnsafeUtil.c;
                            if (memoryAccessor6.l(j, generatedMessageLite) != memoryAccessor6.l(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 6:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor7 = UnsafeUtil.c;
                            if (memoryAccessor7.j(j, generatedMessageLite) != memoryAccessor7.j(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 7:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor8 = UnsafeUtil.c;
                            if (memoryAccessor8.e(j, generatedMessageLite) != memoryAccessor8.e(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor9 = UnsafeUtil.c;
                            if (!SchemaUtil.l(memoryAccessor9.m(j, generatedMessageLite), memoryAccessor9.m(j, generatedMessageLite2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 9:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor10 = UnsafeUtil.c;
                            if (!SchemaUtil.l(memoryAccessor10.m(j, generatedMessageLite), memoryAccessor10.m(j, generatedMessageLite2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 10:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor11 = UnsafeUtil.c;
                            if (!SchemaUtil.l(memoryAccessor11.m(j, generatedMessageLite), memoryAccessor11.m(j, generatedMessageLite2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 11:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor12 = UnsafeUtil.c;
                            if (memoryAccessor12.j(j, generatedMessageLite) != memoryAccessor12.j(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 12:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor13 = UnsafeUtil.c;
                            if (memoryAccessor13.j(j, generatedMessageLite) != memoryAccessor13.j(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 13:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor14 = UnsafeUtil.c;
                            if (memoryAccessor14.j(j, generatedMessageLite) != memoryAccessor14.j(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor15 = UnsafeUtil.c;
                            if (memoryAccessor15.l(j, generatedMessageLite) != memoryAccessor15.l(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor16 = UnsafeUtil.c;
                            if (memoryAccessor16.j(j, generatedMessageLite) != memoryAccessor16.j(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 16:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor17 = UnsafeUtil.c;
                            if (memoryAccessor17.l(j, generatedMessageLite) != memoryAccessor17.l(j, generatedMessageLite2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 17:
                        if (!j(generatedMessageLite, generatedMessageLite2, i)) {
                            zL = false;
                        } else {
                            UnsafeUtil.MemoryAccessor memoryAccessor18 = UnsafeUtil.c;
                            if (!SchemaUtil.l(memoryAccessor18.m(j, generatedMessageLite), memoryAccessor18.m(j, generatedMessageLite2))) {
                                zL = false;
                            }
                        }
                        break;
                    case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    case 20:
                    case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    case 24:
                    case 25:
                    case 26:
                    case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    case 28:
                    case 29:
                    case 30:
                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    case 32:
                    case 33:
                    case 34:
                    case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                    case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    case 38:
                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    case 42:
                    case 43:
                    case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    case 46:
                    case 47:
                    case WindowInsetsSides.e /* 48 */:
                    case 49:
                        UnsafeUtil.MemoryAccessor memoryAccessor19 = UnsafeUtil.c;
                        zL = SchemaUtil.l(memoryAccessor19.m(j, generatedMessageLite), memoryAccessor19.m(j, generatedMessageLite2));
                        break;
                    case 50:
                        UnsafeUtil.MemoryAccessor memoryAccessor20 = UnsafeUtil.c;
                        zL = SchemaUtil.l(memoryAccessor20.m(j, generatedMessageLite), memoryAccessor20.m(j, generatedMessageLite2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j2 = iArr[i + 2] & 1048575;
                        UnsafeUtil.MemoryAccessor memoryAccessor21 = UnsafeUtil.c;
                        if (memoryAccessor21.j(j2, generatedMessageLite) != memoryAccessor21.j(j2, generatedMessageLite2) || !SchemaUtil.l(memoryAccessor21.m(j, generatedMessageLite), memoryAccessor21.m(j, generatedMessageLite2))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i += 3;
                }
            } else {
                UnknownFieldSchema unknownFieldSchema = this.m;
                if (unknownFieldSchema.g(generatedMessageLite).equals(unknownFieldSchema.g(generatedMessageLite2))) {
                    if (!this.f) {
                        return true;
                    }
                    ExtensionSchema extensionSchema = this.n;
                    return extensionSchema.c(generatedMessageLite).equals(extensionSchema.c(generatedMessageLite2));
                }
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final Object i() {
        return this.k.a(this.e);
    }

    public final boolean j(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2, int i) {
        return o(i, generatedMessageLite) == o(i, generatedMessageLite2);
    }

    public final Object k(Object obj, int i, Object obj2, UnknownFieldSchema unknownFieldSchema, Object obj3) {
        Internal.EnumVerifier enumVerifierL;
        int i2 = this.a[i];
        Object objM = UnsafeUtil.c.m(I(i) & 1048575, obj);
        if (objM == null || (enumVerifierL = l(i)) == null) {
            return obj2;
        }
        MapFieldSchema mapFieldSchema = this.o;
        MapFieldLite mapFieldLiteE = mapFieldSchema.e(objM);
        MapEntryLite.Metadata metadataC = mapFieldSchema.c(m(i));
        Iterator it = mapFieldLiteE.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!enumVerifierL.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = unknownFieldSchema.f(obj3);
                }
                ByteString.CodedBuilder codedBuilder = new ByteString.CodedBuilder(MapEntryLite.a(metadataC, entry.getKey(), entry.getValue()));
                CodedOutputStream codedOutputStream = codedBuilder.a;
                try {
                    MapEntryLite.b(codedOutputStream, metadataC, entry.getKey(), entry.getValue());
                    CodedOutputStream.ArrayEncoder arrayEncoder = (CodedOutputStream.ArrayEncoder) codedOutputStream;
                    if (arrayEncoder.e - arrayEncoder.f != 0) {
                        j.m("Did not write as much data as expected.");
                        return null;
                    }
                    unknownFieldSchema.d(obj2, i2, new ByteString.LiteralByteString(codedBuilder.b));
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    public final Internal.EnumVerifier l(int i) {
        return (Internal.EnumVerifier) this.b[((i / 3) * 2) + 1];
    }

    public final Object m(int i) {
        return this.b[(i / 3) * 2];
    }

    public final Schema n(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        Schema schema = (Schema) objArr[i2];
        if (schema != null) {
            return schema;
        }
        Schema schemaA = Protobuf.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = schemaA;
        return schemaA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 A[RETURN] */
    public final boolean o(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & UnsafeUtil.c.j(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int I = I(i);
        long j2 = I & 1048575;
        switch (H(I)) {
            case 0:
                if (Double.doubleToRawLongBits(UnsafeUtil.c.h(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(UnsafeUtil.c.i(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (UnsafeUtil.c.l(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (UnsafeUtil.c.l(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (UnsafeUtil.c.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (UnsafeUtil.c.l(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (UnsafeUtil.c.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return UnsafeUtil.c.e(j2, obj);
            case 8:
                Object objM = UnsafeUtil.c.m(j2, obj);
                if (objM instanceof String) {
                    return !((String) objM).isEmpty();
                }
                if (objM instanceof ByteString) {
                    return !ByteString.g.equals(objM);
                }
                yb.g();
                return false;
            case 9:
                if (UnsafeUtil.c.m(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !ByteString.g.equals(UnsafeUtil.c.m(j2, obj));
            case 11:
                if (UnsafeUtil.c.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (UnsafeUtil.c.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (UnsafeUtil.c.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                if (UnsafeUtil.c.l(j2, obj) != 0) {
                    return true;
                }
                return false;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                if (UnsafeUtil.c.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (UnsafeUtil.c.l(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (UnsafeUtil.c.m(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                yb.g();
                return false;
        }
    }

    public final boolean p(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return o(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean r(int i, int i2, Object obj) {
        return UnsafeUtil.c.j((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final void s(Object obj, int i, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) {
        long jI = I(i) & 1048575;
        Object objM = UnsafeUtil.c.m(jI, obj);
        MapFieldSchema mapFieldSchema = this.o;
        if (objM == null) {
            objM = mapFieldSchema.d();
            UnsafeUtil.r(jI, obj, objM);
        } else if (mapFieldSchema.g(objM)) {
            MapFieldLite mapFieldLiteD = mapFieldSchema.d();
            mapFieldSchema.a(mapFieldLiteD, objM);
            UnsafeUtil.r(jI, obj, mapFieldLiteD);
            objM = mapFieldLiteD;
        }
        reader.s(mapFieldSchema.e(objM), mapFieldSchema.c(obj2), extensionRegistryLite);
    }

    public final void t(Object obj, int i, Object obj2) {
        if (o(i, obj2)) {
            long jI = I(i) & 1048575;
            Unsafe unsafe = q;
            Object object = unsafe.getObject(obj2, jI);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
            }
            Schema schemaN = n(i);
            if (!o(i, obj)) {
                if (q(object)) {
                    Object objI = schemaN.i();
                    schemaN.a(objI, object);
                    unsafe.putObject(obj, jI, objI);
                } else {
                    unsafe.putObject(obj, jI, object);
                }
                D(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jI);
            if (!q(object2)) {
                Object objI2 = schemaN.i();
                schemaN.a(objI2, object2);
                unsafe.putObject(obj, jI, objI2);
                object2 = objI2;
            }
            schemaN.a(object2, object);
        }
    }

    public final void u(Object obj, int i, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (r(i2, i, obj2)) {
            long jI = I(i) & 1048575;
            Unsafe unsafe = q;
            Object object = unsafe.getObject(obj2, jI);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            Schema schemaN = n(i);
            if (!r(i2, i, obj)) {
                if (q(object)) {
                    Object objI = schemaN.i();
                    schemaN.a(objI, object);
                    unsafe.putObject(obj, jI, objI);
                } else {
                    unsafe.putObject(obj, jI, object);
                }
                E(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jI);
            if (!q(object2)) {
                Object objI2 = schemaN.i();
                schemaN.a(objI2, object2);
                unsafe.putObject(obj, jI, objI2);
                object2 = objI2;
            }
            schemaN.a(object2, object);
        }
    }

    public final Object v(int i, Object obj) {
        Schema schemaN = n(i);
        long jI = I(i) & 1048575;
        if (!o(i, obj)) {
            return schemaN.i();
        }
        Object object = q.getObject(obj, jI);
        if (q(object)) {
            return object;
        }
        Object objI = schemaN.i();
        if (object != null) {
            schemaN.a(objI, object);
        }
        return objI;
    }

    public final Object w(int i, int i2, Object obj) {
        Schema schemaN = n(i2);
        if (!r(i, i2, obj)) {
            return schemaN.i();
        }
        Object object = q.getObject(obj, I(i2) & 1048575);
        if (q(object)) {
            return object;
        }
        Object objI = schemaN.i();
        if (object != null) {
            schemaN.a(objI, object);
        }
        return objI;
    }
}
