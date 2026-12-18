package com.google.android.appfunctions.schema.internal.dependencies;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.h9;
import defpackage.l;
import defpackage.wa;
import defpackage.yb;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zzch implements zzcs {
    public static final int[] g = new int[0];
    public static final Unsafe h = zzdk.n();
    public final int[] a;
    public final Object[] b;
    public final zzce c;
    public final boolean d;
    public final zzdc e;
    public final zzaj f;

    public zzch(int[] iArr, Object[] objArr, zzce zzceVar, zzdc zzdcVar, zzaj zzajVar) {
        this.a = iArr;
        this.b = objArr;
        boolean z = false;
        if (zzajVar != null && zzajVar.a(zzceVar)) {
            z = true;
        }
        this.d = z;
        this.e = zzdcVar;
        this.f = zzajVar;
        this.c = zzceVar;
    }

    public static int g(int i) {
        return (i >>> 20) & 255;
    }

    public static int h(long j, Object obj) {
        return ((Integer) zzdk.l(j, obj)).intValue();
    }

    public static long i(long j, Object obj) {
        return ((Long) zzdk.l(j, obj)).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0246  */
    /* JADX WARN: Code duplicated, block: B:126:0x024c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0264  */
    /* JADX WARN: Code duplicated, block: B:130:0x0267  */
    /* JADX WARN: Code duplicated, block: B:184:0x037d  */
    public static zzch n(zzcb zzcbVar, zzdc zzdcVar, zzaj zzajVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        int i12;
        int i13;
        char cCharAt5;
        int i14;
        char cCharAt6;
        int i15;
        int i16;
        int i17;
        Object[] objArr;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        char c;
        int i21;
        int i22;
        int i23;
        int i24;
        Field fieldO;
        char cCharAt7;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldO2;
        int i31;
        Object obj2;
        Field fieldO3;
        int i32;
        char cCharAt8;
        int i33;
        int i34;
        char cCharAt9;
        int i35;
        char cCharAt10;
        int i36;
        char cCharAt11;
        if (!(zzcbVar instanceof zzcq)) {
            throw null;
        }
        zzcq zzcqVar = (zzcq) zzcbVar;
        String str = zzcqVar.b;
        int length = str.length();
        char c2 = 55296;
        if (str.charAt(0) >= 55296) {
            int i37 = 1;
            while (true) {
                i = i37 + 1;
                if (str.charAt(i37) < 55296) {
                    break;
                }
                i37 = i;
            }
        } else {
            i = 1;
        }
        int i38 = i + 1;
        int iCharAt = str.charAt(i);
        if (iCharAt >= 55296) {
            int i39 = iCharAt & 8191;
            int i40 = 13;
            while (true) {
                i36 = i38 + 1;
                cCharAt11 = str.charAt(i38);
                if (cCharAt11 < 55296) {
                    break;
                }
                i39 |= (cCharAt11 & 8191) << i40;
                i40 += 13;
                i38 = i36;
            }
            iCharAt = i39 | (cCharAt11 << i40);
            i38 = i36;
        }
        if (iCharAt == 0) {
            i6 = 0;
            i5 = 0;
            i4 = 0;
            i3 = 0;
            iArr = g;
            i2 = 0;
        } else {
            int i41 = i38 + 1;
            int iCharAt2 = str.charAt(i38);
            if (iCharAt2 >= 55296) {
                int i42 = iCharAt2 & 8191;
                int i43 = 13;
                while (true) {
                    i14 = i41 + 1;
                    cCharAt6 = str.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i14;
                }
                iCharAt2 = i42 | (cCharAt6 << i43);
                i41 = i14;
            }
            int i44 = i41 + 1;
            int iCharAt3 = str.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i13 = i44 + 1;
                    cCharAt5 = str.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i13;
                }
                iCharAt3 = i45 | (cCharAt5 << i46);
                i44 = i13;
            }
            int i47 = i44 + 1;
            if (str.charAt(i44) >= 55296) {
                while (true) {
                    i12 = i47 + 1;
                    if (str.charAt(i47) < 55296) {
                        break;
                    }
                    i47 = i12;
                }
                i47 = i12;
            }
            int i48 = i47 + 1;
            if (str.charAt(i47) >= 55296) {
                while (true) {
                    i11 = i48 + 1;
                    if (str.charAt(i48) < 55296) {
                        break;
                    }
                    i48 = i11;
                }
                i48 = i11;
            }
            int i49 = i48 + 1;
            int iCharAt4 = str.charAt(i48);
            if (iCharAt4 >= 55296) {
                int i50 = iCharAt4 & 8191;
                int i51 = 13;
                while (true) {
                    i10 = i49 + 1;
                    cCharAt4 = str.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i10;
                }
                iCharAt4 = i50 | (cCharAt4 << i51);
                i49 = i10;
            }
            int i52 = i49 + 1;
            int iCharAt5 = str.charAt(i49);
            if (iCharAt5 >= 55296) {
                int i53 = iCharAt5 & 8191;
                int i54 = 13;
                while (true) {
                    i9 = i52 + 1;
                    cCharAt3 = str.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i9;
                }
                iCharAt5 = i53 | (cCharAt3 << i54);
                i52 = i9;
            }
            int i55 = i52 + 1;
            int iCharAt6 = str.charAt(i52);
            if (iCharAt6 >= 55296) {
                int i56 = iCharAt6 & 8191;
                int i57 = 13;
                while (true) {
                    i8 = i55 + 1;
                    cCharAt2 = str.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i8;
                }
                iCharAt6 = i56 | (cCharAt2 << i57);
                i55 = i8;
            }
            int i58 = i55 + 1;
            int iCharAt7 = str.charAt(i55);
            if (iCharAt7 >= 55296) {
                int i59 = iCharAt7 & 8191;
                int i60 = 13;
                while (true) {
                    i7 = i58 + 1;
                    cCharAt = str.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i7;
                }
                iCharAt7 = i59 | (cCharAt << i60);
                i58 = i7;
            }
            int i61 = iCharAt7 + iCharAt5 + iCharAt6;
            int i62 = iCharAt2 + iCharAt2 + iCharAt3;
            i2 = iCharAt2;
            i38 = i58;
            i3 = iCharAt7;
            i4 = i62;
            i5 = iCharAt5;
            i6 = iCharAt4;
            iArr = new int[i61];
        }
        Unsafe unsafe = h;
        Object[] objArr2 = zzcqVar.c;
        Class<?> cls = zzcqVar.a.getClass();
        int i63 = i5 + i3;
        int i64 = i6 + i6;
        int[] iArr2 = new int[i6 * 3];
        Object[] objArr3 = new Object[i64];
        int i65 = 0;
        int i66 = 0;
        while (i38 < length) {
            int i67 = i38 + 1;
            int iCharAt8 = str.charAt(i38);
            if (iCharAt8 >= c2) {
                int i68 = iCharAt8 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i35 = i69 + 1;
                    cCharAt10 = str.charAt(i69);
                    if (cCharAt10 < c2) {
                        break;
                    }
                    i68 |= (cCharAt10 & 8191) << i70;
                    i70 += 13;
                    i69 = i35;
                }
                iCharAt8 = i68 | (cCharAt10 << i70);
                i15 = i35;
            } else {
                i15 = i67;
            }
            int i71 = i15 + 1;
            int iCharAt9 = str.charAt(i15);
            if (iCharAt9 >= c2) {
                int i72 = iCharAt9 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i34 = i73 + 1;
                    cCharAt9 = str.charAt(i73);
                    i16 = length;
                    if (cCharAt9 < 55296) {
                        break;
                    }
                    i72 |= (cCharAt9 & 8191) << i74;
                    i74 += 13;
                    i73 = i34;
                    length = i16;
                }
                iCharAt9 = i72 | (cCharAt9 << i74);
                i17 = i34;
            } else {
                i16 = length;
                i17 = i71;
            }
            if ((iCharAt9 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            int i75 = iCharAt9 & 255;
            int i76 = iCharAt8;
            int i77 = iCharAt9 & 2048;
            if (i75 >= 51) {
                int i78 = i17 + 1;
                int iCharAt10 = str.charAt(i17);
                if (iCharAt10 >= 55296) {
                    int i79 = iCharAt10 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i32 = i80 + 1;
                        cCharAt8 = str.charAt(i80);
                        i33 = i79;
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i79 = i33 | ((cCharAt8 & 8191) << i81);
                        i81 += 13;
                        i80 = i32;
                    }
                    iCharAt10 = i33 | (cCharAt8 << i81);
                    i27 = i32;
                } else {
                    i27 = i78;
                }
                int i82 = iCharAt10;
                int i83 = i75 - 51;
                int i84 = i27;
                if (i83 == 9 || i83 == 17) {
                    i28 = i4 + 1;
                    int i85 = i66 / 3;
                    objArr3[i85 + i85 + 1] = objArr2[i4];
                } else {
                    if (i83 != 12) {
                        i29 = i77;
                    } else if (zzcqVar.f() == 1 || i77 != 0) {
                        i28 = i4 + 1;
                        int i86 = i66 / 3;
                        objArr3[i86 + i86 + 1] = objArr2[i4];
                    } else {
                        i29 = 0;
                    }
                    i30 = i82 + i82;
                    obj = objArr2[i30];
                    int i87 = i29;
                    if (obj instanceof Field) {
                        fieldO2 = (Field) obj;
                    } else {
                        fieldO2 = o(cls, (String) obj);
                        objArr2[i30] = fieldO2;
                    }
                    int i88 = i2;
                    objArr = objArr3;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO2);
                    i31 = i30 + 1;
                    obj2 = objArr2[i31];
                    if (obj2 instanceof Field) {
                        fieldO3 = (Field) obj2;
                    } else {
                        fieldO3 = o(cls, (String) obj2);
                        objArr2[i31] = fieldO3;
                    }
                    i18 = i88;
                    i20 = i87;
                    str = str;
                    i19 = i4;
                    i23 = 0;
                    c = 55296;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                    i24 = iObjectFieldOffset3;
                    i21 = i84;
                }
                i4 = i28;
                i29 = i77;
                i30 = i82 + i82;
                obj = objArr2[i30];
                int i89 = i29;
                if (obj instanceof Field) {
                    fieldO2 = (Field) obj;
                } else {
                    fieldO2 = o(cls, (String) obj);
                    objArr2[i30] = fieldO2;
                }
                int i810 = i2;
                objArr = objArr3;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldO2);
                i31 = i30 + 1;
                obj2 = objArr2[i31];
                if (obj2 instanceof Field) {
                    fieldO3 = (Field) obj2;
                } else {
                    fieldO3 = o(cls, (String) obj2);
                    objArr2[i31] = fieldO3;
                }
                i18 = i810;
                i20 = i89;
                str = str;
                i19 = i4;
                i23 = 0;
                c = 55296;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                i24 = iObjectFieldOffset4;
                i21 = i84;
            } else {
                int i90 = i2;
                objArr = objArr3;
                int i91 = i4 + 1;
                Field fieldO4 = o(cls, (String) objArr2[i4]);
                i18 = i90;
                if (i75 == 9 || i75 == 17) {
                    i19 = i91;
                    int i92 = i66 / 3;
                    objArr[i92 + i92 + 1] = fieldO4.getType();
                } else {
                    if (i75 != 27) {
                        if (i75 == 49) {
                            i26 = i4 + 2;
                            i25 = 1;
                        } else {
                            if (i75 == 12 || i75 == 30 || i75 == 44) {
                                i19 = i91;
                                if (zzcqVar.f() == 1 || i77 != 0) {
                                    i26 = i4 + 2;
                                    int i93 = i66 / 3;
                                    objArr[i93 + i93 + 1] = objArr2[i19];
                                    i19 = i26;
                                }
                            } else if (i75 == 50) {
                                int i94 = i4 + 2;
                                int i95 = i3 + 1;
                                iArr[i3] = i66;
                                int i96 = i66 / 3;
                                int i97 = i96 + i96;
                                objArr[i97] = objArr2[i91];
                                if (i77 != 0) {
                                    objArr[i97 + 1] = objArr2[i94];
                                    i20 = i77;
                                    i3 = i95;
                                    i19 = i4 + 3;
                                } else {
                                    i3 = i95;
                                    i19 = i94;
                                }
                            } else {
                                i19 = i91;
                            }
                            i20 = 0;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt9 & 4096) != 0 || i75 > 17) {
                            c = 55296;
                            i21 = i17;
                            i22 = 0;
                        } else {
                            int i98 = i17 + 1;
                            int iCharAt11 = str.charAt(i17);
                            if (iCharAt11 >= 55296) {
                                int i99 = iCharAt11 & 8191;
                                int i100 = 13;
                                while (true) {
                                    i21 = i98 + 1;
                                    cCharAt7 = str.charAt(i98);
                                    if (cCharAt7 < 55296) {
                                        break;
                                    }
                                    i99 |= (cCharAt7 & 8191) << i100;
                                    i100 += 13;
                                    i98 = i21;
                                }
                                iCharAt11 = i99 | (cCharAt7 << i100);
                            } else {
                                i21 = i98;
                            }
                            int i101 = (iCharAt11 / 32) + i18 + i18;
                            Object obj3 = objArr2[i101];
                            if (obj3 instanceof Field) {
                                fieldO = (Field) obj3;
                            } else {
                                fieldO = o(cls, (String) obj3);
                                objArr2[i101] = fieldO;
                            }
                            i22 = iCharAt11 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO);
                            c = 55296;
                        }
                        if (i75 >= 18 && i75 <= 49) {
                            iArr[i63] = iObjectFieldOffset;
                            i63++;
                        }
                        i23 = i22;
                        i24 = iObjectFieldOffset;
                    } else {
                        i25 = 1;
                        i26 = i4 + 2;
                    }
                    int i102 = i66 / 3;
                    objArr[i102 + i102 + i25] = objArr2[i91];
                    i19 = i26;
                }
                i20 = i77;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt9 & 4096) != 0) {
                    c = 55296;
                    i21 = i17;
                    i22 = 0;
                } else {
                    c = 55296;
                    i21 = i17;
                    i22 = 0;
                }
                if (i75 >= 18) {
                    iArr[i63] = iObjectFieldOffset;
                    i63++;
                }
                i23 = i22;
                i24 = iObjectFieldOffset;
            }
            int i103 = i66 + 1;
            iArr2[i66] = i76;
            int i104 = i66 + 2;
            int i105 = i23;
            iArr2[i103] = ((iCharAt9 & 512) != 0 ? 536870912 : 0) | ((iCharAt9 & 256) != 0 ? 268435456 : 0) | (i20 != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | i24;
            i66 += 3;
            iArr2[i104] = (i105 << 20) | iObjectFieldOffset2;
            str = str;
            i38 = i21;
            length = i16;
            i2 = i18;
            i4 = i19;
            c2 = c;
            objArr3 = objArr;
        }
        return new zzch(iArr2, objArr3, zzcqVar.a, zzdcVar, zzajVar);
    }

    public static Field o(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            wa.o(sb, "Field ", str, " for ", name);
            h9.o(l.p(sb, " not found. Known fields are ", string), e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:195:0x050d  */
    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcs
    public final int a(zzc zzcVar) {
        int i;
        int iB;
        int iC;
        int iC2;
        int i2;
        int iE;
        int iB2;
        int size;
        int iF;
        int iB3;
        int iB4;
        int iB5;
        int iE2;
        int iB6;
        int iC3;
        zzch zzchVar = this;
        zzc zzcVar2 = zzcVar;
        Unsafe unsafe = h;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int iA = 0;
        while (true) {
            int[] iArr = zzchVar.a;
            if (i5 >= iArr.length) {
                zzdc zzdcVar = zzchVar.e;
                int iF2 = iA + zzdcVar.f(zzdcVar.a(zzcVar2));
                if (!zzchVar.d) {
                    return iF2;
                }
                zzcu zzcuVar = zzchVar.f.b(zzcVar2).a;
                int i7 = zzcuVar.g;
                int iD = 0;
                for (int i8 = 0; i8 < i7; i8++) {
                    zzcv zzcvVar = (zzcv) zzcuVar.b(i8);
                    iD += zzan.d((zzam) zzcvVar.f, zzcvVar.g);
                }
                for (Map.Entry entry : zzcuVar.c()) {
                    iD += zzan.d((zzam) entry.getKey(), entry.getValue());
                }
                return iF2 + iD;
            }
            int iF3 = zzchVar.f(i5);
            int iG = g(iF3);
            int i9 = iArr[i5];
            int i10 = iArr[i5 + 2];
            int i11 = i10 & i3;
            if (iG <= 17) {
                if (i11 != i4) {
                    i6 = i11 == i3 ? 0 : unsafe.getInt(zzcVar2, i11);
                    i4 = i11;
                }
                i = 1 << (i10 >>> 20);
            } else {
                i = 0;
            }
            int i12 = iF3 & i3;
            if (iG >= zzao.g.f) {
                zzao.h.getClass();
            }
            long j = i12;
            switch (iG) {
                case 0:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        iA = wa.a(i9 << 3, 8, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 1:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        iA = wa.a(i9 << 3, 4, iA);
                    }
                    zzchVar = this;
                    zzcVar2 = zzcVar;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 2:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        long j2 = unsafe.getLong(zzcVar2, j);
                        iB = zzac.b(i9 << 3);
                        iC = zzac.c(j2);
                        iA += iC + iB;
                    }
                    zzchVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 3:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        long j3 = unsafe.getLong(zzcVar2, j);
                        iB = zzac.b(i9 << 3);
                        iC = zzac.c(j3);
                        iA += iC + iB;
                    }
                    zzchVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 4:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        long j4 = unsafe.getInt(zzcVar2, j);
                        iB = zzac.b(i9 << 3);
                        iC = zzac.c(j4);
                        iA += iC + iB;
                    }
                    zzchVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 5:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        iA = wa.a(i9 << 3, 8, iA);
                    }
                    zzchVar = this;
                    zzcVar2 = zzcVar;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 6:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        iA = wa.a(i9 << 3, 4, iA);
                    }
                    zzchVar = this;
                    zzcVar2 = zzcVar;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 7:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        iA = wa.a(i9 << 3, 1, iA);
                    }
                    zzchVar = this;
                    zzcVar2 = zzcVar;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 8:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        int i13 = i9 << 3;
                        Object object = unsafe.getObject(zzcVar2, j);
                        if (object instanceof zzt) {
                            int iB7 = zzac.b(i13);
                            int iC4 = ((zzt) object).c();
                            iA = wa.b(iC4, iC4, iB7, iA);
                        } else {
                            int iB8 = zzac.b(i13);
                            int iA2 = zzdq.a((String) object);
                            iA = wa.b(iA2, iA2, iB8, iA);
                        }
                    }
                    zzchVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 9:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        iC2 = zzct.c(i9, unsafe.getObject(zzcVar2, j), zzchVar.p(i5));
                        iA += iC2;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 10:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        zzt zztVar = (zzt) unsafe.getObject(zzcVar2, j);
                        int iB9 = zzac.b(i9 << 3);
                        int iC5 = zztVar.c();
                        iA = wa.b(iC5, iC5, iB9, iA);
                    }
                    zzchVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 11:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        iA = wa.a(unsafe.getInt(zzcVar2, j), zzac.b(i9 << 3), iA);
                    }
                    zzchVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 12:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        long j5 = unsafe.getInt(zzcVar2, j);
                        iB = zzac.b(i9 << 3);
                        iC = zzac.c(j5);
                        iA += iC + iB;
                    }
                    zzchVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 13:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        iA = wa.a(i9 << 3, 4, iA);
                    }
                    zzchVar = this;
                    zzcVar2 = zzcVar;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        iA = wa.a(i9 << 3, 8, iA);
                    }
                    zzchVar = this;
                    zzcVar2 = zzcVar;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        int i14 = unsafe.getInt(zzcVar2, j);
                        iA = wa.a((i14 >> 31) ^ (i14 + i14), zzac.b(i9 << 3), iA);
                    }
                    zzchVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 16:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        long j6 = unsafe.getLong(zzcVar2, j);
                        iB = zzac.b(i9 << 3);
                        iC = zzac.c((j6 >> 63) ^ (j6 + j6));
                        iA += iC + iB;
                    }
                    zzchVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 17:
                    if (zzchVar.k(zzcVar2, i5, i4, i6, i)) {
                        zzce zzceVar = (zzce) unsafe.getObject(zzcVar2, j);
                        zzcs zzcsVarP = zzchVar.p(i5);
                        Class cls = zzct.a;
                        int iB10 = zzac.b(i9 << 3);
                        i2 = iB10 + iB10;
                        iE = ((zzc) zzceVar).e(zzcsVarP);
                        iA += iE + i2;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    iC2 = zzct.b(i9, (List) unsafe.getObject(zzcVar2, j));
                    iA += iC2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    iC2 = zzct.a(i9, (List) unsafe.getObject(zzcVar2, j));
                    iA += iC2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(zzcVar2, j);
                    Class cls2 = zzct.a;
                    if (list.size() == 0) {
                        iB2 = 0;
                    } else {
                        iB2 = (zzac.b(i9 << 3) * list.size()) + zzct.e(list);
                    }
                    iA += iB2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    List list2 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls3 = zzct.a;
                    size = list2.size();
                    if (size == 0) {
                        iB4 = 0;
                    } else {
                        iF = zzct.f(list2);
                        iB3 = zzac.b(i9 << 3);
                        iB4 = (iB3 * size) + iF;
                    }
                    iA += iB4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    List list3 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls4 = zzct.a;
                    size = list3.size();
                    if (size == 0) {
                        iB4 = 0;
                    } else {
                        iF = zzct.i(list3);
                        iB3 = zzac.b(i9 << 3);
                        iB4 = (iB3 * size) + iF;
                    }
                    iA += iB4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    iC2 = zzct.b(i9, (List) unsafe.getObject(zzcVar2, j));
                    iA += iC2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 24:
                    iC2 = zzct.a(i9, (List) unsafe.getObject(zzcVar2, j));
                    iA += iC2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls5 = zzct.a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iB2 = 0;
                    } else {
                        iB2 = (zzac.b(i9 << 3) + 1) * size2;
                    }
                    iA += iB2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls6 = zzct.a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iB4 = 0;
                    } else {
                        iB4 = zzac.b(i9 << 3) * size3;
                        if (list5 instanceof zzbq) {
                            zzbq zzbqVar = (zzbq) list5;
                            for (int i15 = 0; i15 < size3; i15++) {
                                Object objF = zzbqVar.f();
                                if (objF instanceof zzt) {
                                    int iC6 = ((zzt) objF).c();
                                    iB4 = wa.a(iC6, iC6, iB4);
                                } else {
                                    int iA3 = zzdq.a((String) objF);
                                    iB4 = wa.a(iA3, iA3, iB4);
                                }
                            }
                        } else {
                            for (int i16 = 0; i16 < size3; i16++) {
                                Object obj = list5.get(i16);
                                if (obj instanceof zzt) {
                                    int iC7 = ((zzt) obj).c();
                                    iB4 = wa.a(iC7, iC7, iB4);
                                } else {
                                    int iA4 = zzdq.a((String) obj);
                                    iB4 = wa.a(iA4, iA4, iB4);
                                }
                            }
                        }
                    }
                    iA += iB4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(zzcVar2, j);
                    zzcs zzcsVarP2 = zzchVar.p(i5);
                    Class cls7 = zzct.a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iB5 = 0;
                    } else {
                        iB5 = zzac.b(i9 << 3) * size4;
                        for (int i17 = 0; i17 < size4; i17++) {
                            Object obj2 = list6.get(i17);
                            if (obj2 instanceof zzbp) {
                                int iA5 = ((zzbp) obj2).a();
                                iB5 = wa.a(iA5, iA5, iB5);
                            } else {
                                int iE3 = ((zzc) obj2).e(zzcsVarP2);
                                iB5 = wa.a(iE3, iE3, iB5);
                            }
                        }
                    }
                    iA += iB5;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls8 = zzct.a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iB4 = 0;
                    } else {
                        iB4 = zzac.b(i9 << 3) * size5;
                        for (int i18 = 0; i18 < list7.size(); i18++) {
                            int iC8 = ((zzt) list7.get(i18)).c();
                            iB4 = wa.a(iC8, iC8, iB4);
                        }
                    }
                    iA += iB4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls9 = zzct.a;
                    size = list8.size();
                    if (size == 0) {
                        iB4 = 0;
                    } else {
                        iF = zzct.j(list8);
                        iB3 = zzac.b(i9 << 3);
                        iB4 = (iB3 * size) + iF;
                    }
                    iA += iB4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls10 = zzct.a;
                    size = list9.size();
                    if (size == 0) {
                        iB4 = 0;
                    } else {
                        iF = zzct.h(list9);
                        iB3 = zzac.b(i9 << 3);
                        iB4 = (iB3 * size) + iF;
                    }
                    iA += iB4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    iC2 = zzct.a(i9, (List) unsafe.getObject(zzcVar2, j));
                    iA += iC2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 32:
                    iC2 = zzct.b(i9, (List) unsafe.getObject(zzcVar2, j));
                    iA += iC2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls11 = zzct.a;
                    size = list10.size();
                    if (size == 0) {
                        iB4 = 0;
                    } else {
                        iF = zzct.k(list10);
                        iB3 = zzac.b(i9 << 3);
                        iB4 = (iB3 * size) + iF;
                    }
                    iA += iB4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls12 = zzct.a;
                    size = list11.size();
                    if (size == 0) {
                        iB4 = 0;
                    } else {
                        iF = zzct.g(list11);
                        iB3 = zzac.b(i9 << 3);
                        iB4 = (iB3 * size) + iF;
                    }
                    iA += iB4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                    List list12 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls13 = zzct.a;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        iA = wa.b(size6, zzac.b(i9 << 3), size6, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    List list13 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls14 = zzct.a;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        iA = wa.b(size7, zzac.b(i9 << 3), size7, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    int iE4 = zzct.e((List) unsafe.getObject(zzcVar2, j));
                    if (iE4 > 0) {
                        iA = wa.b(iE4, zzac.b(i9 << 3), iE4, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 38:
                    int iF4 = zzct.f((List) unsafe.getObject(zzcVar2, j));
                    if (iF4 > 0) {
                        iA = wa.b(iF4, zzac.b(i9 << 3), iF4, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    int i19 = zzct.i((List) unsafe.getObject(zzcVar2, j));
                    if (i19 > 0) {
                        iA = wa.b(i19, zzac.b(i9 << 3), i19, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    List list14 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls15 = zzct.a;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        iA = wa.b(size8, zzac.b(i9 << 3), size8, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    List list15 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls16 = zzct.a;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        iA = wa.b(size9, zzac.b(i9 << 3), size9, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls17 = zzct.a;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        iA = wa.b(size10, zzac.b(i9 << 3), size10, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 43:
                    int iJ = zzct.j((List) unsafe.getObject(zzcVar2, j));
                    if (iJ > 0) {
                        iA = wa.b(iJ, zzac.b(i9 << 3), iJ, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    int iH = zzct.h((List) unsafe.getObject(zzcVar2, j));
                    if (iH > 0) {
                        iA = wa.b(iH, zzac.b(i9 << 3), iH, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    List list17 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls18 = zzct.a;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        iA = wa.b(size11, zzac.b(i9 << 3), size11, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(zzcVar2, j);
                    Class cls19 = zzct.a;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        iA = wa.b(size12, zzac.b(i9 << 3), size12, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 47:
                    int iK = zzct.k((List) unsafe.getObject(zzcVar2, j));
                    if (iK > 0) {
                        iA = wa.b(iK, zzac.b(i9 << 3), iK, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case WindowInsetsSides.e /* 48 */:
                    int iG2 = zzct.g((List) unsafe.getObject(zzcVar2, j));
                    if (iG2 > 0) {
                        iA = wa.b(iG2, zzac.b(i9 << 3), iG2, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(zzcVar2, j);
                    zzcs zzcsVarP3 = zzchVar.p(i5);
                    Class cls20 = zzct.a;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        iE2 = 0;
                    } else {
                        iE2 = 0;
                        for (int i20 = 0; i20 < size13; i20++) {
                            zzce zzceVar2 = (zzce) list19.get(i20);
                            int iB11 = zzac.b(i9 << 3);
                            iE2 += ((zzc) zzceVar2).e(zzcsVarP3) + iB11 + iB11;
                        }
                    }
                    iA += iE2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 50:
                    int i21 = i5 / 3;
                    zzby zzbyVar = (zzby) unsafe.getObject(zzcVar2, j);
                    if (zzbyVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzbyVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i5 += 3;
                    i3 = 1048575;
                case 51:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        iA = wa.a(i9 << 3, 8, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 52:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        iA = wa.a(i9 << 3, 4, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 53:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        long jI = i(j, zzcVar2);
                        iB6 = zzac.b(i9 << 3);
                        iC3 = zzac.c(jI);
                        iA += iC3 + iB6;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 54:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        long jI2 = i(j, zzcVar2);
                        iB6 = zzac.b(i9 << 3);
                        iC3 = zzac.c(jI2);
                        iA += iC3 + iB6;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 55:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        long jH = h(j, zzcVar2);
                        iB6 = zzac.b(i9 << 3);
                        iC3 = zzac.c(jH);
                        iA += iC3 + iB6;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 56:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        iA = wa.a(i9 << 3, 8, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 57:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        iA = wa.a(i9 << 3, 4, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 58:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        iA = wa.a(i9 << 3, 1, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 59:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        int i22 = i9 << 3;
                        Object object2 = unsafe.getObject(zzcVar2, j);
                        if (object2 instanceof zzt) {
                            int iB12 = zzac.b(i22);
                            int iC9 = ((zzt) object2).c();
                            iA = wa.b(iC9, iC9, iB12, iA);
                        } else {
                            int iB13 = zzac.b(i22);
                            int iA6 = zzdq.a((String) object2);
                            iA = wa.b(iA6, iA6, iB13, iA);
                        }
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 60:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        iC2 = zzct.c(i9, unsafe.getObject(zzcVar2, j), zzchVar.p(i5));
                        iA += iC2;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 61:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        zzt zztVar2 = (zzt) unsafe.getObject(zzcVar2, j);
                        int iB14 = zzac.b(i9 << 3);
                        int iC10 = zztVar2.c();
                        iA = wa.b(iC10, iC10, iB14, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 62:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        iA = wa.a(h(j, zzcVar2), zzac.b(i9 << 3), iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 63:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        long jH2 = h(j, zzcVar2);
                        iB6 = zzac.b(i9 << 3);
                        iC3 = zzac.c(jH2);
                        iA += iC3 + iB6;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 64:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        iA = wa.a(i9 << 3, 4, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 65:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        iA = wa.a(i9 << 3, 8, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 66:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        int iH2 = h(j, zzcVar2);
                        iA = wa.a((iH2 >> 31) ^ (iH2 + iH2), zzac.b(i9 << 3), iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 67:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        long jI3 = i(j, zzcVar2);
                        iB6 = zzac.b(i9 << 3);
                        iC3 = zzac.c((jI3 >> 63) ^ (jI3 + jI3));
                        iA += iC3 + iB6;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 68:
                    if (zzchVar.m(i9, i5, zzcVar2)) {
                        zzce zzceVar3 = (zzce) unsafe.getObject(zzcVar2, j);
                        zzcs zzcsVarP4 = zzchVar.p(i5);
                        Class cls21 = zzct.a;
                        int iB15 = zzac.b(i9 << 3);
                        i2 = iB15 + iB15;
                        iE = ((zzc) zzceVar3).e(zzcsVarP4);
                        iA += iE + i2;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                default:
                    i5 += 3;
                    i3 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f A[SYNTHETIC] */
    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcs
    public final void b(Object obj) {
        if (!(obj == null ? false : obj instanceof zzax ? ((zzax) obj).k() : true)) {
            return;
        }
        if (obj instanceof zzax) {
            zzax zzaxVar = (zzax) obj;
            zzaxVar.f(Integer.MAX_VALUE);
            zzaxVar.memoizedHashCode = 0;
            zzaxVar.l();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.e.b(obj);
                if (this.d) {
                    this.f.c(obj);
                    return;
                }
                return;
            }
            int iF = f(i);
            int i2 = 1048575 & iF;
            int iG = g(iF);
            long j = i2;
            if (iG != 9) {
                if (iG != 60 && iG != 68) {
                    switch (iG) {
                        case 17:
                            if (l(i, obj)) {
                                p(i).b(h.getObject(obj, j));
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
                            ((zzbh) zzdk.l(j, obj)).i();
                            break;
                        case 50:
                            Unsafe unsafe = h;
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((zzby) object).f = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (m(iArr[i], i, obj)) {
                    p(i).b(h.getObject(obj, j));
                }
            } else if (l(i, obj)) {
                p(i).b(h.getObject(obj, j));
            }
            i += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcs
    public final void c(Object obj, zzad zzadVar) {
        Map.Entry entry;
        int i;
        zzch zzchVar = this;
        zzac zzacVar = zzadVar.a;
        boolean z = zzchVar.d;
        zzaj zzajVar = zzchVar.f;
        if (z) {
            zzan zzanVarB = zzajVar.b(obj);
            if (zzanVarB.a.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzanVarB.b().next();
            }
        } else {
            entry = null;
        }
        Unsafe unsafe = h;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = zzchVar.a;
            if (i4 >= iArr.length) {
                if (entry != null) {
                    zzajVar.e(entry);
                    throw null;
                }
                zzdc zzdcVar = zzchVar.e;
                zzdcVar.c(zzdcVar.a(obj), zzadVar);
                return;
            }
            int iF = zzchVar.f(i4);
            int iG = g(iF);
            int i6 = iArr[i4];
            if (iG <= 17) {
                int i7 = iArr[i4 + 2];
                int i8 = i5;
                int i9 = i7 & i2;
                if (i9 != i3) {
                    i5 = i9 == i2 ? 0 : unsafe.getInt(obj, i9);
                    i3 = i9;
                } else {
                    i2 = i2;
                    i7 = i7;
                    i5 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i2 = i2;
                i = 0;
            }
            if (entry != null) {
                zzajVar.d(entry);
                if (i6 >= 0) {
                    zzajVar.e(entry);
                    throw null;
                }
            }
            long j = iF & i2;
            int i10 = i3;
            switch (iG) {
                case 0:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.g(zzdk.c.d(j, obj), i6);
                    }
                    i4 += 3;
                    i2 = i2;
                    break;
                case 1:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.f(i6, zzdk.c.c(j, obj));
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 2:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.d(unsafe.getLong(obj, j), i6);
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 3:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.i(unsafe.getLong(obj, j), i6);
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 4:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.j(i6, unsafe.getInt(obj, j));
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 5:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.k(unsafe.getLong(obj, j), i6);
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 6:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.l(i6, unsafe.getInt(obj, j));
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 7:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.m(i6, zzdk.c.b(j, obj));
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 8:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            zzacVar.k(i6, (String) object);
                        } else {
                            zzadVar.n(i6, (zzt) object);
                        }
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 9:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.r(i6, unsafe.getObject(obj, j), zzchVar.p(i4));
                    }
                    i4 += 3;
                    i2 = i2;
                    break;
                case 10:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.n(i6, (zzt) unsafe.getObject(obj, j));
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 11:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.o(i6, unsafe.getInt(obj, j));
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 12:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.h(i6, unsafe.getInt(obj, j));
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 13:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.c(i6, unsafe.getInt(obj, j));
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.e(unsafe.getLong(obj, j), i6);
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.p(i6, unsafe.getInt(obj, j));
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 16:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.q(unsafe.getLong(obj, j), i6);
                    }
                    zzchVar = this;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 17:
                    i3 = i10;
                    if (zzchVar.k(obj, i4, i3, i5, i)) {
                        zzadVar.s(i6, unsafe.getObject(obj, j), zzchVar.p(i4));
                    }
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                    int i11 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = zzct.a;
                    if (list != null && !list.isEmpty()) {
                        if (list instanceof zzae) {
                            zzae zzaeVar = (zzae) list;
                            for (int i12 = 0; i12 < zzaeVar.g; i12++) {
                                zzaeVar.c(i12);
                                zzacVar.i(Double.doubleToRawLongBits(zzaeVar.f[i12]), i11);
                            }
                        } else {
                            for (int i13 = 0; i13 < list.size(); i13++) {
                                zzacVar.i(Double.doubleToRawLongBits(((Double) list.get(i13)).doubleValue()), i11);
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                    int i14 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    Class cls2 = zzct.a;
                    if (list2 != null && !list2.isEmpty()) {
                        if (list2 instanceof zzap) {
                            zzap zzapVar = (zzap) list2;
                            for (int i15 = 0; i15 < zzapVar.g; i15++) {
                                zzapVar.c(i15);
                                zzacVar.g(i14, Float.floatToRawIntBits(zzapVar.f[i15]));
                            }
                        } else {
                            for (int i16 = 0; i16 < list2.size(); i16++) {
                                zzacVar.g(i14, Float.floatToRawIntBits(((Float) list2.get(i16)).floatValue()));
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 20:
                    int i17 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = zzct.a;
                    if (list3 != null && !list3.isEmpty()) {
                        if (list3 instanceof zzbt) {
                            zzbt zzbtVar = (zzbt) list3;
                            for (int i18 = 0; i18 < zzbtVar.g; i18++) {
                                zzacVar.h(zzbtVar.c(i18), i17);
                            }
                        } else {
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                zzacVar.h(((Long) list3.get(i19)).longValue(), i17);
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                    int i20 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    Class cls4 = zzct.a;
                    if (list4 != null && !list4.isEmpty()) {
                        if (list4 instanceof zzbt) {
                            zzbt zzbtVar2 = (zzbt) list4;
                            for (int i21 = 0; i21 < zzbtVar2.g; i21++) {
                                zzacVar.h(zzbtVar2.c(i21), i20);
                            }
                        } else {
                            for (int i22 = 0; i22 < list4.size(); i22++) {
                                zzacVar.h(((Long) list4.get(i22)).longValue(), i20);
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                    int i23 = iArr[i4];
                    List list5 = (List) unsafe.getObject(obj, j);
                    Class cls5 = zzct.a;
                    if (list5 != null && !list5.isEmpty()) {
                        if (list5 instanceof zzay) {
                            zzay zzayVar = (zzay) list5;
                            for (int i24 = 0; i24 < zzayVar.g; i24++) {
                                zzacVar.e(i23, zzayVar.c(i24));
                            }
                        } else {
                            for (int i25 = 0; i25 < list5.size(); i25++) {
                                zzacVar.e(i23, ((Integer) list5.get(i25)).intValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                    int i26 = iArr[i4];
                    List list6 = (List) unsafe.getObject(obj, j);
                    Class cls6 = zzct.a;
                    if (list6 != null && !list6.isEmpty()) {
                        if (list6 instanceof zzbt) {
                            zzbt zzbtVar3 = (zzbt) list6;
                            for (int i27 = 0; i27 < zzbtVar3.g; i27++) {
                                zzacVar.i(zzbtVar3.c(i27), i26);
                            }
                        } else {
                            for (int i28 = 0; i28 < list6.size(); i28++) {
                                zzacVar.i(((Long) list6.get(i28)).longValue(), i26);
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 24:
                    int i29 = iArr[i4];
                    List list7 = (List) unsafe.getObject(obj, j);
                    Class cls7 = zzct.a;
                    if (list7 != null && !list7.isEmpty()) {
                        if (list7 instanceof zzay) {
                            zzay zzayVar2 = (zzay) list7;
                            for (int i30 = 0; i30 < zzayVar2.g; i30++) {
                                zzacVar.g(i29, zzayVar2.c(i30));
                            }
                        } else {
                            for (int i31 = 0; i31 < list7.size(); i31++) {
                                zzacVar.g(i29, ((Integer) list7.get(i31)).intValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 25:
                    int i32 = iArr[i4];
                    List list8 = (List) unsafe.getObject(obj, j);
                    Class cls8 = zzct.a;
                    if (list8 != null && !list8.isEmpty()) {
                        if (list8 instanceof zzi) {
                            zzi zziVar = (zzi) list8;
                            for (int i33 = 0; i33 < zziVar.g; i33++) {
                                zziVar.c(i33);
                                zzacVar.j(i32, zziVar.f[i33]);
                            }
                        } else {
                            for (int i34 = 0; i34 < list8.size(); i34++) {
                                zzacVar.j(i32, ((Boolean) list8.get(i34)).booleanValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 26:
                    int i35 = iArr[i4];
                    List list9 = (List) unsafe.getObject(obj, j);
                    Class cls9 = zzct.a;
                    if (list9 != null && !list9.isEmpty()) {
                        zzadVar.a(i35, list9);
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                    int i36 = iArr[i4];
                    List list10 = (List) unsafe.getObject(obj, j);
                    zzcs zzcsVarP = zzchVar.p(i4);
                    Class cls10 = zzct.a;
                    if (list10 != null && !list10.isEmpty()) {
                        for (int i37 = 0; i37 < list10.size(); i37++) {
                            zzadVar.r(i36, list10.get(i37), zzcsVarP);
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 28:
                    int i38 = iArr[i4];
                    List list11 = (List) unsafe.getObject(obj, j);
                    Class cls11 = zzct.a;
                    if (list11 != null && !list11.isEmpty()) {
                        zzadVar.b(i38, list11);
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 29:
                    int i39 = iArr[i4];
                    List list12 = (List) unsafe.getObject(obj, j);
                    Class cls12 = zzct.a;
                    if (list12 != null && !list12.isEmpty()) {
                        if (list12 instanceof zzay) {
                            zzay zzayVar3 = (zzay) list12;
                            for (int i40 = 0; i40 < zzayVar3.g; i40++) {
                                zzacVar.f(i39, zzayVar3.c(i40));
                            }
                        } else {
                            for (int i41 = 0; i41 < list12.size(); i41++) {
                                zzacVar.f(i39, ((Integer) list12.get(i41)).intValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 30:
                    int i42 = iArr[i4];
                    List list13 = (List) unsafe.getObject(obj, j);
                    Class cls13 = zzct.a;
                    if (list13 != null && !list13.isEmpty()) {
                        if (list13 instanceof zzay) {
                            zzay zzayVar4 = (zzay) list13;
                            for (int i43 = 0; i43 < zzayVar4.g; i43++) {
                                zzacVar.e(i42, zzayVar4.c(i43));
                            }
                        } else {
                            for (int i44 = 0; i44 < list13.size(); i44++) {
                                zzacVar.e(i42, ((Integer) list13.get(i44)).intValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    int i45 = iArr[i4];
                    List list14 = (List) unsafe.getObject(obj, j);
                    Class cls14 = zzct.a;
                    if (list14 != null && !list14.isEmpty()) {
                        if (list14 instanceof zzay) {
                            zzay zzayVar5 = (zzay) list14;
                            for (int i46 = 0; i46 < zzayVar5.g; i46++) {
                                zzacVar.g(i45, zzayVar5.c(i46));
                            }
                        } else {
                            for (int i47 = 0; i47 < list14.size(); i47++) {
                                zzacVar.g(i45, ((Integer) list14.get(i47)).intValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 32:
                    int i48 = iArr[i4];
                    List list15 = (List) unsafe.getObject(obj, j);
                    Class cls15 = zzct.a;
                    if (list15 != null && !list15.isEmpty()) {
                        if (list15 instanceof zzbt) {
                            zzbt zzbtVar4 = (zzbt) list15;
                            for (int i49 = 0; i49 < zzbtVar4.g; i49++) {
                                zzacVar.i(zzbtVar4.c(i49), i48);
                            }
                        } else {
                            for (int i50 = 0; i50 < list15.size(); i50++) {
                                zzacVar.i(((Long) list15.get(i50)).longValue(), i48);
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 33:
                    int i51 = iArr[i4];
                    List list16 = (List) unsafe.getObject(obj, j);
                    Class cls16 = zzct.a;
                    if (list16 != null && !list16.isEmpty()) {
                        if (list16 instanceof zzay) {
                            zzay zzayVar6 = (zzay) list16;
                            for (int i52 = 0; i52 < zzayVar6.g; i52++) {
                                int iC = zzayVar6.c(i52);
                                zzacVar.f(i51, (iC >> 31) ^ (iC + iC));
                            }
                        } else {
                            for (int i53 = 0; i53 < list16.size(); i53++) {
                                int iIntValue = ((Integer) list16.get(i53)).intValue();
                                zzacVar.f(i51, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 34:
                    int i54 = iArr[i4];
                    List list17 = (List) unsafe.getObject(obj, j);
                    Class cls17 = zzct.a;
                    if (list17 != null && !list17.isEmpty()) {
                        if (list17 instanceof zzbt) {
                            zzbt zzbtVar5 = (zzbt) list17;
                            for (int i55 = 0; i55 < zzbtVar5.g; i55++) {
                                long jC = zzbtVar5.c(i55);
                                zzacVar.h((jC >> 63) ^ (jC + jC), i54);
                            }
                        } else {
                            for (int i56 = 0; i56 < list17.size(); i56++) {
                                long jLongValue = ((Long) list17.get(i56)).longValue();
                                zzacVar.h((jLongValue >> 63) ^ (jLongValue + jLongValue), i54);
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                    int i57 = iArr[i4];
                    List list18 = (List) unsafe.getObject(obj, j);
                    Class cls18 = zzct.a;
                    if (list18 != null && !list18.isEmpty()) {
                        if (list18 instanceof zzae) {
                            zzae zzaeVar2 = (zzae) list18;
                            zzacVar.d(i57, 2);
                            int i58 = 0;
                            for (int i59 = 0; i59 < zzaeVar2.g; i59++) {
                                zzaeVar2.c(i59);
                                double d = zzaeVar2.f[i59];
                                i58 += 8;
                            }
                            zzacVar.o(i58);
                            for (int i60 = 0; i60 < zzaeVar2.g; i60++) {
                                zzaeVar2.c(i60);
                                zzacVar.r(Double.doubleToRawLongBits(zzaeVar2.f[i60]));
                            }
                        } else {
                            zzacVar.d(i57, 2);
                            int i61 = 0;
                            for (int i62 = 0; i62 < list18.size(); i62++) {
                                ((Double) list18.get(i62)).getClass();
                                i61 += 8;
                            }
                            zzacVar.o(i61);
                            for (int i63 = 0; i63 < list18.size(); i63++) {
                                zzacVar.r(Double.doubleToRawLongBits(((Double) list18.get(i63)).doubleValue()));
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                    int i64 = iArr[i4];
                    List list19 = (List) unsafe.getObject(obj, j);
                    Class cls19 = zzct.a;
                    if (list19 != null && !list19.isEmpty()) {
                        if (list19 instanceof zzap) {
                            zzap zzapVar2 = (zzap) list19;
                            zzacVar.d(i64, 2);
                            int i65 = 0;
                            for (int i66 = 0; i66 < zzapVar2.g; i66++) {
                                zzapVar2.c(i66);
                                float f = zzapVar2.f[i66];
                                i65 += 4;
                            }
                            zzacVar.o(i65);
                            for (int i67 = 0; i67 < zzapVar2.g; i67++) {
                                zzapVar2.c(i67);
                                zzacVar.p(Float.floatToRawIntBits(zzapVar2.f[i67]));
                            }
                        } else {
                            zzacVar.d(i64, 2);
                            int i68 = 0;
                            for (int i69 = 0; i69 < list19.size(); i69++) {
                                ((Float) list19.get(i69)).getClass();
                                i68 += 4;
                            }
                            zzacVar.o(i68);
                            for (int i70 = 0; i70 < list19.size(); i70++) {
                                zzacVar.p(Float.floatToRawIntBits(((Float) list19.get(i70)).floatValue()));
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                    int i71 = iArr[i4];
                    List list20 = (List) unsafe.getObject(obj, j);
                    Class cls20 = zzct.a;
                    if (list20 != null && !list20.isEmpty()) {
                        if (list20 instanceof zzbt) {
                            zzbt zzbtVar6 = (zzbt) list20;
                            zzacVar.d(i71, 2);
                            int iC2 = 0;
                            for (int i72 = 0; i72 < zzbtVar6.g; i72++) {
                                iC2 += zzac.c(zzbtVar6.c(i72));
                            }
                            zzacVar.o(iC2);
                            for (int i73 = 0; i73 < zzbtVar6.g; i73++) {
                                zzacVar.q(zzbtVar6.c(i73));
                            }
                        } else {
                            zzacVar.d(i71, 2);
                            int iC3 = 0;
                            for (int i74 = 0; i74 < list20.size(); i74++) {
                                iC3 += zzac.c(((Long) list20.get(i74)).longValue());
                            }
                            zzacVar.o(iC3);
                            for (int i75 = 0; i75 < list20.size(); i75++) {
                                zzacVar.q(((Long) list20.get(i75)).longValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 38:
                    int i76 = iArr[i4];
                    List list21 = (List) unsafe.getObject(obj, j);
                    Class cls21 = zzct.a;
                    if (list21 != null && !list21.isEmpty()) {
                        if (list21 instanceof zzbt) {
                            zzbt zzbtVar7 = (zzbt) list21;
                            zzacVar.d(i76, 2);
                            int iC4 = 0;
                            for (int i77 = 0; i77 < zzbtVar7.g; i77++) {
                                iC4 += zzac.c(zzbtVar7.c(i77));
                            }
                            zzacVar.o(iC4);
                            for (int i78 = 0; i78 < zzbtVar7.g; i78++) {
                                zzacVar.q(zzbtVar7.c(i78));
                            }
                        } else {
                            zzacVar.d(i76, 2);
                            int iC5 = 0;
                            for (int i79 = 0; i79 < list21.size(); i79++) {
                                iC5 += zzac.c(((Long) list21.get(i79)).longValue());
                            }
                            zzacVar.o(iC5);
                            for (int i80 = 0; i80 < list21.size(); i80++) {
                                zzacVar.q(((Long) list21.get(i80)).longValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    int i81 = iArr[i4];
                    List list22 = (List) unsafe.getObject(obj, j);
                    Class cls22 = zzct.a;
                    if (list22 != null && !list22.isEmpty()) {
                        if (list22 instanceof zzay) {
                            zzay zzayVar7 = (zzay) list22;
                            zzacVar.d(i81, 2);
                            int iC6 = 0;
                            for (int i82 = 0; i82 < zzayVar7.g; i82++) {
                                iC6 += zzac.c(zzayVar7.c(i82));
                            }
                            zzacVar.o(iC6);
                            for (int i83 = 0; i83 < zzayVar7.g; i83++) {
                                zzacVar.n(zzayVar7.c(i83));
                            }
                        } else {
                            zzacVar.d(i81, 2);
                            int iC7 = 0;
                            for (int i84 = 0; i84 < list22.size(); i84++) {
                                iC7 += zzac.c(((Integer) list22.get(i84)).intValue());
                            }
                            zzacVar.o(iC7);
                            for (int i85 = 0; i85 < list22.size(); i85++) {
                                zzacVar.n(((Integer) list22.get(i85)).intValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                    int i86 = iArr[i4];
                    List list23 = (List) unsafe.getObject(obj, j);
                    Class cls23 = zzct.a;
                    if (list23 != null && !list23.isEmpty()) {
                        if (list23 instanceof zzbt) {
                            zzbt zzbtVar8 = (zzbt) list23;
                            zzacVar.d(i86, 2);
                            int i87 = 0;
                            for (int i88 = 0; i88 < zzbtVar8.g; i88++) {
                                zzbtVar8.c(i88);
                                i87 += 8;
                            }
                            zzacVar.o(i87);
                            for (int i89 = 0; i89 < zzbtVar8.g; i89++) {
                                zzacVar.r(zzbtVar8.c(i89));
                            }
                        } else {
                            zzacVar.d(i86, 2);
                            int i90 = 0;
                            for (int i91 = 0; i91 < list23.size(); i91++) {
                                ((Long) list23.get(i91)).getClass();
                                i90 += 8;
                            }
                            zzacVar.o(i90);
                            for (int i92 = 0; i92 < list23.size(); i92++) {
                                zzacVar.r(((Long) list23.get(i92)).longValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                    int i93 = iArr[i4];
                    List list24 = (List) unsafe.getObject(obj, j);
                    Class cls24 = zzct.a;
                    if (list24 != null && !list24.isEmpty()) {
                        if (list24 instanceof zzay) {
                            zzay zzayVar8 = (zzay) list24;
                            zzacVar.d(i93, 2);
                            int i94 = 0;
                            for (int i95 = 0; i95 < zzayVar8.g; i95++) {
                                zzayVar8.c(i95);
                                i94 += 4;
                            }
                            zzacVar.o(i94);
                            for (int i96 = 0; i96 < zzayVar8.g; i96++) {
                                zzacVar.p(zzayVar8.c(i96));
                            }
                        } else {
                            zzacVar.d(i93, 2);
                            int i97 = 0;
                            for (int i98 = 0; i98 < list24.size(); i98++) {
                                ((Integer) list24.get(i98)).getClass();
                                i97 += 4;
                            }
                            zzacVar.o(i97);
                            for (int i99 = 0; i99 < list24.size(); i99++) {
                                zzacVar.p(((Integer) list24.get(i99)).intValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 42:
                    int i100 = iArr[i4];
                    List list25 = (List) unsafe.getObject(obj, j);
                    Class cls25 = zzct.a;
                    if (list25 != null && !list25.isEmpty()) {
                        if (list25 instanceof zzi) {
                            zzi zziVar2 = (zzi) list25;
                            zzacVar.d(i100, 2);
                            int i101 = 0;
                            for (int i102 = 0; i102 < zziVar2.g; i102++) {
                                zziVar2.c(i102);
                                boolean z2 = zziVar2.f[i102];
                                i101++;
                            }
                            zzacVar.o(i101);
                            for (int i103 = 0; i103 < zziVar2.g; i103++) {
                                zziVar2.c(i103);
                                zzacVar.m(zziVar2.f[i103] ? (byte) 1 : (byte) 0);
                            }
                        } else {
                            zzacVar.d(i100, 2);
                            int i104 = 0;
                            for (int i105 = 0; i105 < list25.size(); i105++) {
                                ((Boolean) list25.get(i105)).getClass();
                                i104++;
                            }
                            zzacVar.o(i104);
                            for (int i106 = 0; i106 < list25.size(); i106++) {
                                zzacVar.m(((Boolean) list25.get(i106)).booleanValue() ? (byte) 1 : (byte) 0);
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 43:
                    int i107 = iArr[i4];
                    List list26 = (List) unsafe.getObject(obj, j);
                    Class cls26 = zzct.a;
                    if (list26 != null && !list26.isEmpty()) {
                        if (list26 instanceof zzay) {
                            zzay zzayVar9 = (zzay) list26;
                            zzacVar.d(i107, 2);
                            int iB = 0;
                            for (int i108 = 0; i108 < zzayVar9.g; i108++) {
                                iB += zzac.b(zzayVar9.c(i108));
                            }
                            zzacVar.o(iB);
                            for (int i109 = 0; i109 < zzayVar9.g; i109++) {
                                zzacVar.o(zzayVar9.c(i109));
                            }
                        } else {
                            zzacVar.d(i107, 2);
                            int iB2 = 0;
                            for (int i110 = 0; i110 < list26.size(); i110++) {
                                iB2 += zzac.b(((Integer) list26.get(i110)).intValue());
                            }
                            zzacVar.o(iB2);
                            for (int i111 = 0; i111 < list26.size(); i111++) {
                                zzacVar.o(((Integer) list26.get(i111)).intValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                    int i112 = iArr[i4];
                    List list27 = (List) unsafe.getObject(obj, j);
                    Class cls27 = zzct.a;
                    if (list27 != null && !list27.isEmpty()) {
                        if (list27 instanceof zzay) {
                            zzay zzayVar10 = (zzay) list27;
                            zzacVar.d(i112, 2);
                            int iC8 = 0;
                            for (int i113 = 0; i113 < zzayVar10.g; i113++) {
                                iC8 += zzac.c(zzayVar10.c(i113));
                            }
                            zzacVar.o(iC8);
                            for (int i114 = 0; i114 < zzayVar10.g; i114++) {
                                zzacVar.n(zzayVar10.c(i114));
                            }
                        } else {
                            zzacVar.d(i112, 2);
                            int iC9 = 0;
                            for (int i115 = 0; i115 < list27.size(); i115++) {
                                iC9 += zzac.c(((Integer) list27.get(i115)).intValue());
                            }
                            zzacVar.o(iC9);
                            for (int i116 = 0; i116 < list27.size(); i116++) {
                                zzacVar.n(((Integer) list27.get(i116)).intValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                    int i117 = iArr[i4];
                    List list28 = (List) unsafe.getObject(obj, j);
                    Class cls28 = zzct.a;
                    if (list28 != null && !list28.isEmpty()) {
                        if (list28 instanceof zzay) {
                            zzay zzayVar11 = (zzay) list28;
                            zzacVar.d(i117, 2);
                            int i118 = 0;
                            for (int i119 = 0; i119 < zzayVar11.g; i119++) {
                                zzayVar11.c(i119);
                                i118 += 4;
                            }
                            zzacVar.o(i118);
                            for (int i120 = 0; i120 < zzayVar11.g; i120++) {
                                zzacVar.p(zzayVar11.c(i120));
                            }
                        } else {
                            zzacVar.d(i117, 2);
                            int i121 = 0;
                            for (int i122 = 0; i122 < list28.size(); i122++) {
                                ((Integer) list28.get(i122)).getClass();
                                i121 += 4;
                            }
                            zzacVar.o(i121);
                            for (int i123 = 0; i123 < list28.size(); i123++) {
                                zzacVar.p(((Integer) list28.get(i123)).intValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 46:
                    int i124 = iArr[i4];
                    List list29 = (List) unsafe.getObject(obj, j);
                    Class cls29 = zzct.a;
                    if (list29 != null && !list29.isEmpty()) {
                        if (list29 instanceof zzbt) {
                            zzbt zzbtVar9 = (zzbt) list29;
                            zzacVar.d(i124, 2);
                            int i125 = 0;
                            for (int i126 = 0; i126 < zzbtVar9.g; i126++) {
                                zzbtVar9.c(i126);
                                i125 += 8;
                            }
                            zzacVar.o(i125);
                            for (int i127 = 0; i127 < zzbtVar9.g; i127++) {
                                zzacVar.r(zzbtVar9.c(i127));
                            }
                        } else {
                            zzacVar.d(i124, 2);
                            int i128 = 0;
                            for (int i129 = 0; i129 < list29.size(); i129++) {
                                ((Long) list29.get(i129)).getClass();
                                i128 += 8;
                            }
                            zzacVar.o(i128);
                            for (int i130 = 0; i130 < list29.size(); i130++) {
                                zzacVar.r(((Long) list29.get(i130)).longValue());
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 47:
                    int i131 = iArr[i4];
                    List list30 = (List) unsafe.getObject(obj, j);
                    Class cls30 = zzct.a;
                    if (list30 != null && !list30.isEmpty()) {
                        if (list30 instanceof zzay) {
                            zzay zzayVar12 = (zzay) list30;
                            zzacVar.d(i131, 2);
                            int iB3 = 0;
                            for (int i132 = 0; i132 < zzayVar12.g; i132++) {
                                int iC10 = zzayVar12.c(i132);
                                iB3 += zzac.b((iC10 >> 31) ^ (iC10 + iC10));
                            }
                            zzacVar.o(iB3);
                            for (int i133 = 0; i133 < zzayVar12.g; i133++) {
                                int iC11 = zzayVar12.c(i133);
                                zzacVar.o((iC11 >> 31) ^ (iC11 + iC11));
                            }
                        } else {
                            zzacVar.d(i131, 2);
                            int iB4 = 0;
                            for (int i134 = 0; i134 < list30.size(); i134++) {
                                int iIntValue2 = ((Integer) list30.get(i134)).intValue();
                                iB4 += zzac.b((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
                            }
                            zzacVar.o(iB4);
                            for (int i135 = 0; i135 < list30.size(); i135++) {
                                int iIntValue3 = ((Integer) list30.get(i135)).intValue();
                                zzacVar.o((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case WindowInsetsSides.e /* 48 */:
                    int i136 = iArr[i4];
                    List list31 = (List) unsafe.getObject(obj, j);
                    Class cls31 = zzct.a;
                    if (list31 != null && !list31.isEmpty()) {
                        if (list31 instanceof zzbt) {
                            zzbt zzbtVar10 = (zzbt) list31;
                            zzacVar.d(i136, 2);
                            int iC12 = 0;
                            for (int i137 = 0; i137 < zzbtVar10.g; i137++) {
                                long jC2 = zzbtVar10.c(i137);
                                iC12 += zzac.c((jC2 >> 63) ^ (jC2 + jC2));
                            }
                            zzacVar.o(iC12);
                            for (int i138 = 0; i138 < zzbtVar10.g; i138++) {
                                long jC3 = zzbtVar10.c(i138);
                                zzacVar.q((jC3 >> 63) ^ (jC3 + jC3));
                            }
                        } else {
                            zzacVar.d(i136, 2);
                            int iC13 = 0;
                            for (int i139 = 0; i139 < list31.size(); i139++) {
                                long jLongValue2 = ((Long) list31.get(i139)).longValue();
                                iC13 += zzac.c((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
                            }
                            zzacVar.o(iC13);
                            for (int i140 = 0; i140 < list31.size(); i140++) {
                                long jLongValue3 = ((Long) list31.get(i140)).longValue();
                                zzacVar.q((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                            }
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 49:
                    int i141 = iArr[i4];
                    List list32 = (List) unsafe.getObject(obj, j);
                    zzcs zzcsVarP2 = zzchVar.p(i4);
                    Class cls32 = zzct.a;
                    if (list32 != null && !list32.isEmpty()) {
                        for (int i142 = 0; i142 < list32.size(); i142++) {
                            zzadVar.s(i141, list32.get(i142), zzcsVarP2);
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        int i143 = i4 / 3;
                        throw null;
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 51:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.g(((Double) zzdk.l(j, obj)).doubleValue(), i6);
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 52:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.f(i6, ((Float) zzdk.l(j, obj)).floatValue());
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 53:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.d(i(j, obj), i6);
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 54:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.i(i(j, obj), i6);
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 55:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.j(i6, h(j, obj));
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 56:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.k(i(j, obj), i6);
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 57:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.l(i6, h(j, obj));
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 58:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.m(i6, ((Boolean) zzdk.l(j, obj)).booleanValue());
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 59:
                    if (zzchVar.m(i6, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof String) {
                            zzacVar.k(i6, (String) object2);
                        } else {
                            zzadVar.n(i6, (zzt) object2);
                        }
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 60:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.r(i6, unsafe.getObject(obj, j), zzchVar.p(i4));
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 61:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.n(i6, (zzt) unsafe.getObject(obj, j));
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 62:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.o(i6, h(j, obj));
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 63:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.h(i6, h(j, obj));
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 64:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.c(i6, h(j, obj));
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 65:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.e(i(j, obj), i6);
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 66:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.p(i6, h(j, obj));
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 67:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.q(i(j, obj), i6);
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                case 68:
                    if (zzchVar.m(i6, i4, obj)) {
                        zzadVar.s(i6, unsafe.getObject(obj, j), zzchVar.p(i4));
                    }
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
                default:
                    i3 = i10;
                    i4 += 3;
                    i2 = i2;
                    break;
            }
        }
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcs
    public final boolean d(zzax zzaxVar, zzax zzaxVar2) {
        boolean zD;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int iF = f(i);
                long j = iF & 1048575;
                switch (g(iF)) {
                    case 0:
                        if (j(zzaxVar, zzaxVar2, i)) {
                            zzdj zzdjVar = zzdk.c;
                            if (Double.doubleToLongBits(zzdjVar.d(j, zzaxVar)) == Double.doubleToLongBits(zzdjVar.d(j, zzaxVar2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 1:
                        if (j(zzaxVar, zzaxVar2, i)) {
                            zzdj zzdjVar2 = zzdk.c;
                            if (Float.floatToIntBits(zzdjVar2.c(j, zzaxVar)) == Float.floatToIntBits(zzdjVar2.c(j, zzaxVar2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 2:
                        if (j(zzaxVar, zzaxVar2, i) && zzdk.k(j, zzaxVar) == zzdk.k(j, zzaxVar2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(zzaxVar, zzaxVar2, i) && zzdk.k(j, zzaxVar) == zzdk.k(j, zzaxVar2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(zzaxVar, zzaxVar2, i) && zzdk.j(j, zzaxVar) == zzdk.j(j, zzaxVar2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(zzaxVar, zzaxVar2, i) && zzdk.k(j, zzaxVar) == zzdk.k(j, zzaxVar2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(zzaxVar, zzaxVar2, i) && zzdk.j(j, zzaxVar) == zzdk.j(j, zzaxVar2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (j(zzaxVar, zzaxVar2, i)) {
                            zzdj zzdjVar3 = zzdk.c;
                            if (zzdjVar3.b(j, zzaxVar) == zzdjVar3.b(j, zzaxVar2)) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 8:
                        if (j(zzaxVar, zzaxVar2, i) && zzct.d(zzdk.l(j, zzaxVar), zzdk.l(j, zzaxVar2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(zzaxVar, zzaxVar2, i) && zzct.d(zzdk.l(j, zzaxVar), zzdk.l(j, zzaxVar2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(zzaxVar, zzaxVar2, i) && zzct.d(zzdk.l(j, zzaxVar), zzdk.l(j, zzaxVar2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(zzaxVar, zzaxVar2, i) && zzdk.j(j, zzaxVar) == zzdk.j(j, zzaxVar2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(zzaxVar, zzaxVar2, i) && zzdk.j(j, zzaxVar) == zzdk.j(j, zzaxVar2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(zzaxVar, zzaxVar2, i) && zzdk.j(j, zzaxVar) == zzdk.j(j, zzaxVar2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                        if (j(zzaxVar, zzaxVar2, i) && zzdk.k(j, zzaxVar) == zzdk.k(j, zzaxVar2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                        if (j(zzaxVar, zzaxVar2, i) && zzdk.j(j, zzaxVar) == zzdk.j(j, zzaxVar2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(zzaxVar, zzaxVar2, i) && zzdk.k(j, zzaxVar) == zzdk.k(j, zzaxVar2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(zzaxVar, zzaxVar2, i) && zzct.d(zzdk.l(j, zzaxVar), zzdk.l(j, zzaxVar2))) {
                            continue;
                            i += 3;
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
                        zD = zzct.d(zzdk.l(j, zzaxVar), zzdk.l(j, zzaxVar2));
                        break;
                    case 50:
                        zD = zzct.d(zzdk.l(j, zzaxVar), zzdk.l(j, zzaxVar2));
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
                        if (zzdk.j(j2, zzaxVar) == zzdk.j(j2, zzaxVar2) && zzct.d(zzdk.l(j, zzaxVar), zzdk.l(j, zzaxVar2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        continue;
                        i += 3;
                        break;
                }
                if (zD) {
                    i += 3;
                }
            } else {
                zzdc zzdcVar = this.e;
                if (zzdcVar.a(zzaxVar).equals(zzdcVar.a(zzaxVar2))) {
                    if (!this.d) {
                        return true;
                    }
                    zzaj zzajVar = this.f;
                    return zzajVar.b(zzaxVar).equals(zzajVar.b(zzaxVar2));
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00db A[PHI: r1
  0x00db: PHI (r1v35 int) = (r1v11 int), (r1v36 int) binds: [B:86:0x01ea, B:44:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcs
    public final int e(zzax zzaxVar) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int iJ;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                this.e.a(zzaxVar).getClass();
                int i7 = 506991 + (i6 * 53);
                return this.d ? (i7 * 53) + this.f.b(zzaxVar).a.hashCode() : i7;
            }
            int iF = f(i5);
            int i8 = 1048575 & iF;
            int iG = g(iF);
            int i9 = iArr[i5];
            long j = i8;
            int i10 = 1237;
            int iHashCode = 37;
            switch (iG) {
                case 0:
                    i = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzdk.c.d(j, zzaxVar));
                    byte[] bArr = zzbi.a;
                    iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i + iJ;
                    break;
                case 1:
                    i2 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzdk.c.c(j, zzaxVar));
                    i6 = iFloatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    jDoubleToLongBits = zzdk.k(j, zzaxVar);
                    byte[] bArr2 = zzbi.a;
                    iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i + iJ;
                    break;
                case 3:
                    i = i6 * 53;
                    jDoubleToLongBits = zzdk.k(j, zzaxVar);
                    byte[] bArr3 = zzbi.a;
                    iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i + iJ;
                    break;
                case 4:
                    i = i6 * 53;
                    iJ = zzdk.j(j, zzaxVar);
                    i6 = i + iJ;
                    break;
                case 5:
                    i = i6 * 53;
                    jDoubleToLongBits = zzdk.k(j, zzaxVar);
                    byte[] bArr4 = zzbi.a;
                    iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i + iJ;
                    break;
                case 6:
                    i = i6 * 53;
                    iJ = zzdk.j(j, zzaxVar);
                    i6 = i + iJ;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean zB = zzdk.c.b(j, zzaxVar);
                    byte[] bArr5 = zzbi.a;
                    if (zB) {
                        i10 = 1231;
                    }
                    i6 = i10 + i3;
                    break;
                case 8:
                    i2 = i6 * 53;
                    iFloatToIntBits = ((String) zzdk.l(j, zzaxVar)).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object objL = zzdk.l(j, zzaxVar);
                    if (objL != null) {
                        iHashCode = objL.hashCode();
                    }
                    i6 = i4 + iHashCode;
                    break;
                case 10:
                    i2 = i6 * 53;
                    iFloatToIntBits = zzdk.l(j, zzaxVar).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 11:
                    i = i6 * 53;
                    iJ = zzdk.j(j, zzaxVar);
                    i6 = i + iJ;
                    break;
                case 12:
                    i = i6 * 53;
                    iJ = zzdk.j(j, zzaxVar);
                    i6 = i + iJ;
                    break;
                case 13:
                    i = i6 * 53;
                    iJ = zzdk.j(j, zzaxVar);
                    i6 = i + iJ;
                    break;
                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                    i = i6 * 53;
                    jDoubleToLongBits = zzdk.k(j, zzaxVar);
                    byte[] bArr6 = zzbi.a;
                    iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i + iJ;
                    break;
                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    i = i6 * 53;
                    iJ = zzdk.j(j, zzaxVar);
                    i6 = i + iJ;
                    break;
                case 16:
                    i = i6 * 53;
                    jDoubleToLongBits = zzdk.k(j, zzaxVar);
                    byte[] bArr7 = zzbi.a;
                    iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i6 = i + iJ;
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object objL2 = zzdk.l(j, zzaxVar);
                    if (objL2 != null) {
                        iHashCode = objL2.hashCode();
                    }
                    i6 = i4 + iHashCode;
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
                    i2 = i6 * 53;
                    iFloatToIntBits = zzdk.l(j, zzaxVar).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    iFloatToIntBits = zzdk.l(j, zzaxVar).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 51:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) zzdk.l(j, zzaxVar)).doubleValue());
                        byte[] bArr8 = zzbi.a;
                        iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i + iJ;
                    }
                    break;
                case 52:
                    if (m(i9, i5, zzaxVar)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) zzdk.l(j, zzaxVar)).floatValue());
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 53:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        jDoubleToLongBits = i(j, zzaxVar);
                        byte[] bArr9 = zzbi.a;
                        iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i + iJ;
                    }
                    break;
                case 54:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        jDoubleToLongBits = i(j, zzaxVar);
                        byte[] bArr10 = zzbi.a;
                        iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i + iJ;
                    }
                    break;
                case 55:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        iJ = h(j, zzaxVar);
                        i6 = i + iJ;
                    }
                    break;
                case 56:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        jDoubleToLongBits = i(j, zzaxVar);
                        byte[] bArr11 = zzbi.a;
                        iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i + iJ;
                    }
                    break;
                case 57:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        iJ = h(j, zzaxVar);
                        i6 = i + iJ;
                    }
                    break;
                case 58:
                    if (m(i9, i5, zzaxVar)) {
                        i3 = i6 * 53;
                        boolean zBooleanValue = ((Boolean) zzdk.l(j, zzaxVar)).booleanValue();
                        byte[] bArr12 = zzbi.a;
                        if (zBooleanValue) {
                            i10 = 1231;
                        }
                        i6 = i10 + i3;
                    }
                    break;
                case 59:
                    if (m(i9, i5, zzaxVar)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = ((String) zzdk.l(j, zzaxVar)).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 60:
                    if (m(i9, i5, zzaxVar)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = zzdk.l(j, zzaxVar).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 61:
                    if (m(i9, i5, zzaxVar)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = zzdk.l(j, zzaxVar).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 62:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        iJ = h(j, zzaxVar);
                        i6 = i + iJ;
                    }
                    break;
                case 63:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        iJ = h(j, zzaxVar);
                        i6 = i + iJ;
                    }
                    break;
                case 64:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        iJ = h(j, zzaxVar);
                        i6 = i + iJ;
                    }
                    break;
                case 65:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        jDoubleToLongBits = i(j, zzaxVar);
                        byte[] bArr13 = zzbi.a;
                        iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i + iJ;
                    }
                    break;
                case 66:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        iJ = h(j, zzaxVar);
                        i6 = i + iJ;
                    }
                    break;
                case 67:
                    if (m(i9, i5, zzaxVar)) {
                        i = i6 * 53;
                        jDoubleToLongBits = i(j, zzaxVar);
                        byte[] bArr14 = zzbi.a;
                        iJ = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i6 = i + iJ;
                    }
                    break;
                case 68:
                    if (m(i9, i5, zzaxVar)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = zzdk.l(j, zzaxVar).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
            }
            i5 += 3;
        }
    }

    public final int f(int i) {
        return this.a[i + 1];
    }

    public final boolean j(zzax zzaxVar, zzax zzaxVar2, int i) {
        return l(i, zzaxVar) == l(i, zzaxVar2);
    }

    public final boolean k(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return l(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[RETURN] */
    public final boolean l(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & zzdk.j(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iF = f(i);
        long j2 = iF & 1048575;
        switch (g(iF)) {
            case 0:
                if (Double.doubleToRawLongBits(zzdk.c.d(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(zzdk.c.c(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (zzdk.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (zzdk.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (zzdk.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (zzdk.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (zzdk.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return zzdk.c.b(j2, obj);
            case 8:
                Object objL = zzdk.l(j2, obj);
                if (objL instanceof String) {
                    if (((String) objL).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objL instanceof zzt)) {
                    yb.g();
                    return false;
                }
                if (zzt.g.equals(objL)) {
                    return false;
                }
                return true;
            case 9:
                if (zzdk.l(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (zzt.g.equals(zzdk.l(j2, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (zzdk.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (zzdk.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (zzdk.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                if (zzdk.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                if (zzdk.j(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (zzdk.k(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (zzdk.l(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                yb.g();
                return false;
        }
    }

    public final boolean m(int i, int i2, Object obj) {
        return zzdk.j((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final zzcs p(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        zzcs zzcsVar = (zzcs) objArr[i3];
        if (zzcsVar != null) {
            return zzcsVar;
        }
        zzcs zzcsVarA = zzco.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = zzcsVarA;
        return zzcsVarA;
    }
}
