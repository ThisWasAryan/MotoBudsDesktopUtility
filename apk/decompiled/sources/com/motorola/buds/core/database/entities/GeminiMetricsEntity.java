package com.motorola.buds.core.database.entities;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Entity
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u00107\u001a\u000208J\u0006\u00109\u001a\u00020\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\u009f\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005HÆ\u0001J\u0014\u0010J\u001a\u0002082\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010L\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010M\u001a\u00020\u0003HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001e\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001e\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001e\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001e\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\u001e\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR\u001e\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\u001e\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010\u001cR\u001e\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR\u001e\u0010\u0011\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\u001cR\u001e\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001c¨\u0006N"}, d2 = {"Lcom/motorola/buds/core/database/entities/GeminiMetricsEntity;", "", "brEdrAddress", "", "ncSuccessCnt", "", "ncFailCnt", "vbSuccessCnt", "vbFailCnt", "dcSuccessCnt", "dcFailCnt", "ieSuccessCnt", "ieFailCnt", "ctSuccessCnt", "ctFailCnt", "crSuccessCnt", "crFailCnt", "eqSuccessCnt", "eqFailCnt", "<init>", "(Ljava/lang/String;IIIIIIIIIIIIII)V", "getBrEdrAddress", "()Ljava/lang/String;", "setBrEdrAddress", "(Ljava/lang/String;)V", "getNcSuccessCnt", "()I", "setNcSuccessCnt", "(I)V", "getNcFailCnt", "setNcFailCnt", "getVbSuccessCnt", "setVbSuccessCnt", "getVbFailCnt", "setVbFailCnt", "getDcSuccessCnt", "setDcSuccessCnt", "getDcFailCnt", "setDcFailCnt", "getIeSuccessCnt", "setIeSuccessCnt", "getIeFailCnt", "setIeFailCnt", "getCtSuccessCnt", "setCtSuccessCnt", "getCtFailCnt", "setCtFailCnt", "getCrSuccessCnt", "setCrSuccessCnt", "getCrFailCnt", "setCrFailCnt", "getEqSuccessCnt", "setEqSuccessCnt", "getEqFailCnt", "setEqFailCnt", "hasAnyActivity", "", "toJsonString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "toString", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class GeminiMetricsEntity {

    @PrimaryKey
    @ColumnInfo
    @NotNull
    private String brEdrAddress;

    @ColumnInfo
    private int crFailCnt;

    @ColumnInfo
    private int crSuccessCnt;

    @ColumnInfo
    private int ctFailCnt;

    @ColumnInfo
    private int ctSuccessCnt;

    @ColumnInfo
    private int dcFailCnt;

    @ColumnInfo
    private int dcSuccessCnt;

    @ColumnInfo
    private int eqFailCnt;

    @ColumnInfo
    private int eqSuccessCnt;

    @ColumnInfo
    private int ieFailCnt;

    @ColumnInfo
    private int ieSuccessCnt;

    @ColumnInfo
    private int ncFailCnt;

    @ColumnInfo
    private int ncSuccessCnt;

    @ColumnInfo
    private int vbFailCnt;

    @ColumnInfo
    private int vbSuccessCnt;

    public /* synthetic */ GeminiMetricsEntity(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i15 & 2) != 0 ? 0 : i, (i15 & 4) != 0 ? 0 : i2, (i15 & 8) != 0 ? 0 : i3, (i15 & 16) != 0 ? 0 : i4, (i15 & 32) != 0 ? 0 : i5, (i15 & 64) != 0 ? 0 : i6, (i15 & 128) != 0 ? 0 : i7, (i15 & 256) != 0 ? 0 : i8, (i15 & 512) != 0 ? 0 : i9, (i15 & 1024) != 0 ? 0 : i10, (i15 & 2048) != 0 ? 0 : i11, (i15 & 4096) != 0 ? 0 : i12, (i15 & 8192) != 0 ? 0 : i13, (i15 & 16384) != 0 ? 0 : i14);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrEdrAddress() {
        return this.brEdrAddress;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getCtSuccessCnt() {
        return this.ctSuccessCnt;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getCtFailCnt() {
        return this.ctFailCnt;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getCrSuccessCnt() {
        return this.crSuccessCnt;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getCrFailCnt() {
        return this.crFailCnt;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getEqSuccessCnt() {
        return this.eqSuccessCnt;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getEqFailCnt() {
        return this.eqFailCnt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNcSuccessCnt() {
        return this.ncSuccessCnt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNcFailCnt() {
        return this.ncFailCnt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVbSuccessCnt() {
        return this.vbSuccessCnt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVbFailCnt() {
        return this.vbFailCnt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDcSuccessCnt() {
        return this.dcSuccessCnt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getDcFailCnt() {
        return this.dcFailCnt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getIeSuccessCnt() {
        return this.ieSuccessCnt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getIeFailCnt() {
        return this.ieFailCnt;
    }

    @NotNull
    public final GeminiMetricsEntity copy(@NotNull String brEdrAddress, int ncSuccessCnt, int ncFailCnt, int vbSuccessCnt, int vbFailCnt, int dcSuccessCnt, int dcFailCnt, int ieSuccessCnt, int ieFailCnt, int ctSuccessCnt, int ctFailCnt, int crSuccessCnt, int crFailCnt, int eqSuccessCnt, int eqFailCnt) {
        brEdrAddress.getClass();
        return new GeminiMetricsEntity(brEdrAddress, ncSuccessCnt, ncFailCnt, vbSuccessCnt, vbFailCnt, dcSuccessCnt, dcFailCnt, ieSuccessCnt, ieFailCnt, ctSuccessCnt, ctFailCnt, crSuccessCnt, crFailCnt, eqSuccessCnt, eqFailCnt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeminiMetricsEntity)) {
            return false;
        }
        GeminiMetricsEntity geminiMetricsEntity = (GeminiMetricsEntity) other;
        return Intrinsics.a(this.brEdrAddress, geminiMetricsEntity.brEdrAddress) && this.ncSuccessCnt == geminiMetricsEntity.ncSuccessCnt && this.ncFailCnt == geminiMetricsEntity.ncFailCnt && this.vbSuccessCnt == geminiMetricsEntity.vbSuccessCnt && this.vbFailCnt == geminiMetricsEntity.vbFailCnt && this.dcSuccessCnt == geminiMetricsEntity.dcSuccessCnt && this.dcFailCnt == geminiMetricsEntity.dcFailCnt && this.ieSuccessCnt == geminiMetricsEntity.ieSuccessCnt && this.ieFailCnt == geminiMetricsEntity.ieFailCnt && this.ctSuccessCnt == geminiMetricsEntity.ctSuccessCnt && this.ctFailCnt == geminiMetricsEntity.ctFailCnt && this.crSuccessCnt == geminiMetricsEntity.crSuccessCnt && this.crFailCnt == geminiMetricsEntity.crFailCnt && this.eqSuccessCnt == geminiMetricsEntity.eqSuccessCnt && this.eqFailCnt == geminiMetricsEntity.eqFailCnt;
    }

    @NotNull
    public final String getBrEdrAddress() {
        return this.brEdrAddress;
    }

    public final int getCrFailCnt() {
        return this.crFailCnt;
    }

    public final int getCrSuccessCnt() {
        return this.crSuccessCnt;
    }

    public final int getCtFailCnt() {
        return this.ctFailCnt;
    }

    public final int getCtSuccessCnt() {
        return this.ctSuccessCnt;
    }

    public final int getDcFailCnt() {
        return this.dcFailCnt;
    }

    public final int getDcSuccessCnt() {
        return this.dcSuccessCnt;
    }

    public final int getEqFailCnt() {
        return this.eqFailCnt;
    }

    public final int getEqSuccessCnt() {
        return this.eqSuccessCnt;
    }

    public final int getIeFailCnt() {
        return this.ieFailCnt;
    }

    public final int getIeSuccessCnt() {
        return this.ieSuccessCnt;
    }

    public final int getNcFailCnt() {
        return this.ncFailCnt;
    }

    public final int getNcSuccessCnt() {
        return this.ncSuccessCnt;
    }

    public final int getVbFailCnt() {
        return this.vbFailCnt;
    }

    public final int getVbSuccessCnt() {
        return this.vbSuccessCnt;
    }

    public final boolean hasAnyActivity() {
        return this.ncSuccessCnt > 0 || this.ncFailCnt > 0 || this.vbSuccessCnt > 0 || this.vbFailCnt > 0 || this.dcSuccessCnt > 0 || this.dcFailCnt > 0 || this.ieSuccessCnt > 0 || this.ieFailCnt > 0 || this.ctSuccessCnt > 0 || this.ctFailCnt > 0 || this.crSuccessCnt > 0 || this.crFailCnt > 0 || this.eqSuccessCnt > 0 || this.eqFailCnt > 0;
    }

    public int hashCode() {
        return Integer.hashCode(this.eqFailCnt) + l.a(this.eqSuccessCnt, l.a(this.crFailCnt, l.a(this.crSuccessCnt, l.a(this.ctFailCnt, l.a(this.ctSuccessCnt, l.a(this.ieFailCnt, l.a(this.ieSuccessCnt, l.a(this.dcFailCnt, l.a(this.dcSuccessCnt, l.a(this.vbFailCnt, l.a(this.vbSuccessCnt, l.a(this.ncFailCnt, l.a(this.ncSuccessCnt, this.brEdrAddress.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setBrEdrAddress(@NotNull String str) {
        str.getClass();
        this.brEdrAddress = str;
    }

    public final void setCrFailCnt(int i) {
        this.crFailCnt = i;
    }

    public final void setCrSuccessCnt(int i) {
        this.crSuccessCnt = i;
    }

    public final void setCtFailCnt(int i) {
        this.ctFailCnt = i;
    }

    public final void setCtSuccessCnt(int i) {
        this.ctSuccessCnt = i;
    }

    public final void setDcFailCnt(int i) {
        this.dcFailCnt = i;
    }

    public final void setDcSuccessCnt(int i) {
        this.dcSuccessCnt = i;
    }

    public final void setEqFailCnt(int i) {
        this.eqFailCnt = i;
    }

    public final void setEqSuccessCnt(int i) {
        this.eqSuccessCnt = i;
    }

    public final void setIeFailCnt(int i) {
        this.ieFailCnt = i;
    }

    public final void setIeSuccessCnt(int i) {
        this.ieSuccessCnt = i;
    }

    public final void setNcFailCnt(int i) {
        this.ncFailCnt = i;
    }

    public final void setNcSuccessCnt(int i) {
        this.ncSuccessCnt = i;
    }

    public final void setVbFailCnt(int i) {
        this.vbFailCnt = i;
    }

    public final void setVbSuccessCnt(int i) {
        this.vbSuccessCnt = i;
    }

    @NotNull
    public final String toJsonString() {
        int i = this.ncSuccessCnt;
        int i2 = this.ncFailCnt;
        int i3 = this.vbSuccessCnt;
        int i4 = this.vbFailCnt;
        int i5 = this.dcSuccessCnt;
        int i6 = this.dcFailCnt;
        int i7 = this.ieSuccessCnt;
        int i8 = this.ieFailCnt;
        int i9 = this.ctSuccessCnt;
        int i10 = this.ctFailCnt;
        int i11 = this.crSuccessCnt;
        int i12 = this.crFailCnt;
        int i13 = this.eqSuccessCnt;
        int i14 = this.eqFailCnt;
        StringBuilder sbH = wa.h(i, i2, "{\"nc_success_cnt\":", ",\"nc_fail_cnt\":", ",\"vb_success_cnt\":");
        wa.n(sbH, i3, ",\"vb_fail_cnt\":", i4, ",\"dc_success_cnt\":");
        wa.n(sbH, i5, ",\"dc_fail_cnt\":", i6, ",\"ie_success_cnt\":");
        wa.n(sbH, i7, ",\"ie_fail_cnt\":", i8, ",\"ct_success_cnt\":");
        wa.n(sbH, i9, ",\"ct_fail_cnt\":", i10, ",\"cr_success_cnt\":");
        wa.n(sbH, i11, ",\"cr_fail_cnt\":", i12, ",\"eq_success_cnt\":");
        sbH.append(i13);
        sbH.append(",\"eq_fail_cnt\":");
        sbH.append(i14);
        sbH.append("}");
        return sbH.toString();
    }

    @NotNull
    public String toString() {
        String str = this.brEdrAddress;
        int i = this.ncSuccessCnt;
        int i2 = this.ncFailCnt;
        int i3 = this.vbSuccessCnt;
        int i4 = this.vbFailCnt;
        int i5 = this.dcSuccessCnt;
        int i6 = this.dcFailCnt;
        int i7 = this.ieSuccessCnt;
        int i8 = this.ieFailCnt;
        int i9 = this.ctSuccessCnt;
        int i10 = this.ctFailCnt;
        int i11 = this.crSuccessCnt;
        int i12 = this.crFailCnt;
        int i13 = this.eqSuccessCnt;
        int i14 = this.eqFailCnt;
        StringBuilder sbQ = e3.q("GeminiMetricsEntity(brEdrAddress=", i, str, ", ncSuccessCnt=", ", ncFailCnt=");
        wa.n(sbQ, i2, ", vbSuccessCnt=", i3, ", vbFailCnt=");
        wa.n(sbQ, i4, ", dcSuccessCnt=", i5, ", dcFailCnt=");
        wa.n(sbQ, i6, ", ieSuccessCnt=", i7, ", ieFailCnt=");
        wa.n(sbQ, i8, ", ctSuccessCnt=", i9, ", ctFailCnt=");
        wa.n(sbQ, i10, ", crSuccessCnt=", i11, ", crFailCnt=");
        wa.n(sbQ, i12, ", eqSuccessCnt=", i13, ", eqFailCnt=");
        return wa.g(sbQ, i14, ")");
    }

    public GeminiMetricsEntity(@NotNull String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        str.getClass();
        this.brEdrAddress = str;
        this.ncSuccessCnt = i;
        this.ncFailCnt = i2;
        this.vbSuccessCnt = i3;
        this.vbFailCnt = i4;
        this.dcSuccessCnt = i5;
        this.dcFailCnt = i6;
        this.ieSuccessCnt = i7;
        this.ieFailCnt = i8;
        this.ctSuccessCnt = i9;
        this.ctFailCnt = i10;
        this.crSuccessCnt = i11;
        this.crFailCnt = i12;
        this.eqSuccessCnt = i13;
        this.eqFailCnt = i14;
    }
}
