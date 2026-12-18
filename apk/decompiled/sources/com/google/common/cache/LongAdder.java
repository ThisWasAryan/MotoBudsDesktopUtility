package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class LongAdder extends Striped64 implements Serializable, LongAddable {
    @Override // com.google.common.cache.LongAddable
    public final void a() {
        add(1L);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    @Override // com.google.common.cache.LongAddable
    public final void add(long j) {
        boolean zA;
        int iNextInt;
        Striped64.Cell[] cellArr;
        boolean z;
        int length;
        boolean z2;
        int length2;
        int length3;
        Striped64.Cell cell;
        Striped64.Cell[] cellArr2 = this.f;
        if (cellArr2 == null) {
            long j2 = this.g;
            if (b(j2, j2 + j)) {
                return;
            }
        }
        ThreadLocal threadLocal = Striped64.i;
        int[] iArr = (int[]) threadLocal.get();
        if (iArr == null || cellArr2 == null || (length3 = cellArr2.length) < 1 || (cell = cellArr2[(length3 - 1) & iArr[0]]) == null) {
            zA = true;
        } else {
            long j3 = cell.a;
            zA = cell.a(j3, j3 + j);
            if (zA) {
                return;
            }
        }
        if (iArr == null) {
            iArr = new int[1];
            threadLocal.set(iArr);
            iNextInt = Striped64.j.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr[0] = iNextInt;
        } else {
            iNextInt = iArr[0];
        }
        while (true) {
            boolean z3 = false;
            while (true) {
                cellArr = this.f;
                if (cellArr != null && (length = cellArr.length) > 0) {
                    Striped64.Cell cell2 = cellArr[(length - 1) & iNextInt];
                    if (cell2 != null) {
                        if (zA) {
                            long j4 = cell2.a;
                            if (cell2.a(j4, j4 + j)) {
                                return;
                            }
                            if (length < Striped64.k && this.f == cellArr) {
                                if (z3) {
                                    if (this.h == 0 && c()) {
                                        break;
                                    }
                                } else {
                                    z3 = true;
                                }
                            }
                        } else {
                            zA = true;
                        }
                        int i = iNextInt ^ (iNextInt << 13);
                        int i2 = i ^ (i >>> 17);
                        iNextInt = i2 ^ (i2 << 5);
                        iArr[0] = iNextInt;
                    } else if (this.h == 0) {
                        Striped64.Cell cell3 = new Striped64.Cell(j);
                        if (this.h == 0 && c()) {
                            try {
                                Striped64.Cell[] cellArr3 = this.f;
                                if (cellArr3 == null || (length2 = cellArr3.length) <= 0) {
                                    z2 = false;
                                } else {
                                    int i3 = (length2 - 1) & iNextInt;
                                    if (cellArr3[i3] == null) {
                                        cellArr3[i3] = cell3;
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                }
                                this.h = 0;
                                if (z2) {
                                    return;
                                }
                            } catch (Throwable th) {
                                this.h = 0;
                                throw th;
                            }
                        }
                    }
                    z3 = false;
                    int i4 = iNextInt ^ (iNextInt << 13);
                    int i5 = i4 ^ (i4 >>> 17);
                    iNextInt = i5 ^ (i5 << 5);
                    iArr[0] = iNextInt;
                } else if (this.h == 0 && this.f == cellArr && c()) {
                    try {
                        if (this.f == cellArr) {
                            Striped64.Cell[] cellArr4 = new Striped64.Cell[2];
                            cellArr4[iNextInt & 1] = new Striped64.Cell(j);
                            this.f = cellArr4;
                            z = true;
                        } else {
                            z = false;
                        }
                        this.h = 0;
                        if (z) {
                            return;
                        }
                    } catch (Throwable th2) {
                        this.h = 0;
                        throw th2;
                    }
                } else {
                    long j5 = this.g;
                    if (b(j5, j5 + j)) {
                        return;
                    }
                }
            }
            try {
                if (this.f == cellArr) {
                    Striped64.Cell[] cellArr5 = new Striped64.Cell[length << 1];
                    for (int i6 = 0; i6 < length; i6++) {
                        cellArr5[i6] = cellArr[i6];
                    }
                    this.f = cellArr5;
                }
                this.h = 0;
            } catch (Throwable th3) {
                this.h = 0;
                throw th3;
            }
        }
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return e();
    }

    public final long e() {
        long j = this.g;
        Striped64.Cell[] cellArr = this.f;
        if (cellArr != null) {
            for (Striped64.Cell cell : cellArr) {
                if (cell != null) {
                    j += cell.a;
                }
            }
        }
        return j;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return e();
    }

    @Override // java.lang.Number
    public final int intValue() {
        return (int) e();
    }

    @Override // java.lang.Number
    public final long longValue() {
        return e();
    }

    public final String toString() {
        return Long.toString(e());
    }
}
