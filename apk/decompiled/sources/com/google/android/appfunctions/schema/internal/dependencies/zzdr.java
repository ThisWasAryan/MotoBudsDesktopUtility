package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF3' uses external variables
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
public final class zzdr {
    public static final zzdr f;
    public static final /* synthetic */ zzdr[] g;

    /* JADX INFO: Fake field, exist only in values array */
    zzdr EF1;

    /* JADX INFO: Fake field, exist only in values array */
    zzdr EF2;

    /* JADX INFO: Fake field, exist only in values array */
    zzdr EF3;

    static {
        zzdr zzdrVar = new zzdr("DOUBLE", 0, zzds.i);
        zzdr zzdrVar2 = new zzdr("FLOAT", 1, zzds.h);
        zzds zzdsVar = zzds.g;
        zzdr zzdrVar3 = new zzdr("INT64", 2, zzdsVar);
        zzdr zzdrVar4 = new zzdr("UINT64", 3, zzdsVar);
        zzds zzdsVar2 = zzds.f;
        zzdr zzdrVar5 = new zzdr("INT32", 4, zzdsVar2);
        zzdr zzdrVar6 = new zzdr("FIXED64", 5, zzdsVar);
        zzdr zzdrVar7 = new zzdr("FIXED32", 6, zzdsVar2);
        zzdr zzdrVar8 = new zzdr("BOOL", 7, zzds.j);
        zzdr zzdrVar9 = new zzdr("STRING", 8, zzds.k);
        zzds zzdsVar3 = zzds.n;
        zzdr zzdrVar10 = new zzdr("GROUP", 9, zzdsVar3);
        f = zzdrVar10;
        g = new zzdr[]{zzdrVar, zzdrVar2, zzdrVar3, zzdrVar4, zzdrVar5, zzdrVar6, zzdrVar7, zzdrVar8, zzdrVar9, zzdrVar10, new zzdr("MESSAGE", 10, zzdsVar3), new zzdr("BYTES", 11, zzds.l), new zzdr("UINT32", 12, zzdsVar2), new zzdr("ENUM", 13, zzds.m), new zzdr("SFIXED32", 14, zzdsVar2), new zzdr("SFIXED64", 15, zzdsVar), new zzdr("SINT32", 16, zzdsVar2), new zzdr("SINT64", 17, zzdsVar)};
    }

    public zzdr(String str, int i, zzds zzdsVar) {
        super(str, i);
    }

    public static zzdr[] values() {
        return (zzdr[]) g.clone();
    }
}
