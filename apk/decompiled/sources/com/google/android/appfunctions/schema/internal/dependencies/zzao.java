package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzao {
    public static final zzao g;
    public static final zzao h;
    public static final zzao[] i;
    public static final /* synthetic */ zzao[] j;
    public final int f;

    /* JADX INFO: Fake field, exist only in values array */
    zzao EF0;

    static {
        zzbl zzblVar = zzbl.j;
        zzao zzaoVar = new zzao("DOUBLE", 0, 0, 1, zzblVar);
        zzbl zzblVar2 = zzbl.i;
        zzao zzaoVar2 = new zzao("FLOAT", 1, 1, 1, zzblVar2);
        zzbl zzblVar3 = zzbl.h;
        zzao zzaoVar3 = new zzao("INT64", 2, 2, 1, zzblVar3);
        zzao zzaoVar4 = new zzao("UINT64", 3, 3, 1, zzblVar3);
        zzbl zzblVar4 = zzbl.g;
        zzao zzaoVar5 = new zzao("INT32", 4, 4, 1, zzblVar4);
        zzao zzaoVar6 = new zzao("FIXED64", 5, 5, 1, zzblVar3);
        zzao zzaoVar7 = new zzao("FIXED32", 6, 6, 1, zzblVar4);
        zzbl zzblVar5 = zzbl.k;
        zzao zzaoVar8 = new zzao("BOOL", 7, 7, 1, zzblVar5);
        zzbl zzblVar6 = zzbl.l;
        zzao zzaoVar9 = new zzao("STRING", 8, 8, 1, zzblVar6);
        zzbl zzblVar7 = zzbl.o;
        zzao zzaoVar10 = new zzao("MESSAGE", 9, 9, 1, zzblVar7);
        zzbl zzblVar8 = zzbl.m;
        zzao zzaoVar11 = new zzao("BYTES", 10, 10, 1, zzblVar8);
        zzao zzaoVar12 = new zzao("UINT32", 11, 11, 1, zzblVar4);
        zzbl zzblVar9 = zzbl.n;
        zzao zzaoVar13 = new zzao("ENUM", 12, 12, 1, zzblVar9);
        zzao zzaoVar14 = new zzao("SFIXED32", 13, 13, 1, zzblVar4);
        zzao zzaoVar15 = new zzao("SFIXED64", 14, 14, 1, zzblVar3);
        zzao zzaoVar16 = new zzao("SINT32", 15, 15, 1, zzblVar4);
        zzao zzaoVar17 = new zzao("SINT64", 16, 16, 1, zzblVar3);
        zzao zzaoVar18 = new zzao("GROUP", 17, 17, 1, zzblVar7);
        zzao zzaoVar19 = new zzao("DOUBLE_LIST", 18, 18, 2, zzblVar);
        zzao zzaoVar20 = new zzao("FLOAT_LIST", 19, 19, 2, zzblVar2);
        zzao zzaoVar21 = new zzao("INT64_LIST", 20, 20, 2, zzblVar3);
        zzao zzaoVar22 = new zzao("UINT64_LIST", 21, 21, 2, zzblVar3);
        zzao zzaoVar23 = new zzao("INT32_LIST", 22, 22, 2, zzblVar4);
        zzao zzaoVar24 = new zzao("FIXED64_LIST", 23, 23, 2, zzblVar3);
        zzao zzaoVar25 = new zzao("FIXED32_LIST", 24, 24, 2, zzblVar4);
        zzao zzaoVar26 = new zzao("BOOL_LIST", 25, 25, 2, zzblVar5);
        zzao zzaoVar27 = new zzao("STRING_LIST", 26, 26, 2, zzblVar6);
        zzao zzaoVar28 = new zzao("MESSAGE_LIST", 27, 27, 2, zzblVar7);
        zzao zzaoVar29 = new zzao("BYTES_LIST", 28, 28, 2, zzblVar8);
        zzao zzaoVar30 = new zzao("UINT32_LIST", 29, 29, 2, zzblVar4);
        zzao zzaoVar31 = new zzao("ENUM_LIST", 30, 30, 2, zzblVar9);
        zzao zzaoVar32 = new zzao("SFIXED32_LIST", 31, 31, 2, zzblVar4);
        zzao zzaoVar33 = new zzao("SFIXED64_LIST", 32, 32, 2, zzblVar3);
        zzao zzaoVar34 = new zzao("SINT32_LIST", 33, 33, 2, zzblVar4);
        zzao zzaoVar35 = new zzao("SINT64_LIST", 34, 34, 2, zzblVar3);
        zzao zzaoVar36 = new zzao("DOUBLE_LIST_PACKED", 35, 35, 3, zzblVar);
        g = zzaoVar36;
        zzao zzaoVar37 = new zzao("FLOAT_LIST_PACKED", 36, 36, 3, zzblVar2);
        zzao zzaoVar38 = new zzao("INT64_LIST_PACKED", 37, 37, 3, zzblVar3);
        zzao zzaoVar39 = new zzao("UINT64_LIST_PACKED", 38, 38, 3, zzblVar3);
        zzao zzaoVar40 = new zzao("INT32_LIST_PACKED", 39, 39, 3, zzblVar4);
        zzao zzaoVar41 = new zzao("FIXED64_LIST_PACKED", 40, 40, 3, zzblVar3);
        zzao zzaoVar42 = new zzao("FIXED32_LIST_PACKED", 41, 41, 3, zzblVar4);
        zzao zzaoVar43 = new zzao("BOOL_LIST_PACKED", 42, 42, 3, zzblVar5);
        zzao zzaoVar44 = new zzao("UINT32_LIST_PACKED", 43, 43, 3, zzblVar4);
        zzao zzaoVar45 = new zzao("ENUM_LIST_PACKED", 44, 44, 3, zzblVar9);
        zzao zzaoVar46 = new zzao("SFIXED32_LIST_PACKED", 45, 45, 3, zzblVar4);
        zzao zzaoVar47 = new zzao("SFIXED64_LIST_PACKED", 46, 46, 3, zzblVar3);
        zzao zzaoVar48 = new zzao("SINT32_LIST_PACKED", 47, 47, 3, zzblVar4);
        zzao zzaoVar49 = new zzao("SINT64_LIST_PACKED", 48, 48, 3, zzblVar3);
        h = zzaoVar49;
        j = new zzao[]{zzaoVar, zzaoVar2, zzaoVar3, zzaoVar4, zzaoVar5, zzaoVar6, zzaoVar7, zzaoVar8, zzaoVar9, zzaoVar10, zzaoVar11, zzaoVar12, zzaoVar13, zzaoVar14, zzaoVar15, zzaoVar16, zzaoVar17, zzaoVar18, zzaoVar19, zzaoVar20, zzaoVar21, zzaoVar22, zzaoVar23, zzaoVar24, zzaoVar25, zzaoVar26, zzaoVar27, zzaoVar28, zzaoVar29, zzaoVar30, zzaoVar31, zzaoVar32, zzaoVar33, zzaoVar34, zzaoVar35, zzaoVar36, zzaoVar37, zzaoVar38, zzaoVar39, zzaoVar40, zzaoVar41, zzaoVar42, zzaoVar43, zzaoVar44, zzaoVar45, zzaoVar46, zzaoVar47, zzaoVar48, zzaoVar49, new zzao("GROUP_LIST", 49, 49, 2, zzblVar7), new zzao("MAP", 50, 50, 4, zzbl.f)};
        zzao[] zzaoVarArrValues = values();
        i = new zzao[zzaoVarArrValues.length];
        for (zzao zzaoVar50 : zzaoVarArrValues) {
            i[zzaoVar50.f] = zzaoVar50;
        }
    }

    public zzao(String str, int i2, int i3, int i4, zzbl zzblVar) {
        super(str, i2);
        this.f = i3;
        int i5 = i4 - 1;
        if (i5 == 1 || i5 == 3) {
            zzblVar.getClass();
        }
        if (i4 == 1) {
            zzbl zzblVar2 = zzbl.f;
            zzblVar.ordinal();
        }
    }

    public static zzao[] values() {
        return (zzao[]) j.clone();
    }
}
