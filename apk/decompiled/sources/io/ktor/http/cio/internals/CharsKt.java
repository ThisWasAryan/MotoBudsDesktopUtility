package io.ktor.http.cio.internals;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.f1;
import defpackage.j;
import defpackage.k;
import io.ktor.http.HttpMethod;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http-cio"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CharsKt {
    public static final AsciiCharTree a = AsciiCharTree.Companion.a(HttpMethod.h, new k(21), new f1(1));
    public static final long[] b;
    public static final byte[] c;

    static {
        long j;
        long j2;
        long j3;
        int i = 0;
        IntRange intRange = new IntRange(0, 255, 1);
        ArrayList arrayList = new ArrayList(CollectionsKt.o(intRange, 10));
        IntProgressionIterator it = intRange.iterator();
        while (it.h) {
            int iNextInt = it.nextInt();
            if (48 > iNextInt || iNextInt >= 58) {
                j = iNextInt;
                if (j < 97 || j > 102) {
                    if (j < 65 || j > 70) {
                        j2 = -1;
                    } else {
                        j3 = 55;
                    }
                    arrayList.add(Long.valueOf(j2));
                } else {
                    j3 = 87;
                }
            } else {
                j = iNextInt;
                j3 = 48;
            }
            j2 = j - j3;
            arrayList.add(Long.valueOf(j2));
        }
        b = CollectionsKt.l0(arrayList);
        IntRange intRange2 = new IntRange(0, 15, 1);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.o(intRange2, 10));
        IntProgressionIterator it2 = intRange2.iterator();
        while (it2.h) {
            int iNextInt2 = it2.nextInt();
            arrayList2.add(Byte.valueOf((byte) (iNextInt2 < 10 ? iNextInt2 + 48 : (char) (((char) (iNextInt2 + 97)) - '\n'))));
        }
        byte[] bArr = new byte[arrayList2.size()];
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            bArr[i] = ((Number) obj).byteValue();
            i++;
        }
        c = bArr;
    }

    public static final int a(int i, int i2, CharSequence charSequence) {
        charSequence.getClass();
        int i3 = 0;
        while (i < i2) {
            int iCharAt = charSequence.charAt(i);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            i3 = (i3 * 31) + iCharAt;
            i++;
        }
        return i3;
    }

    public static final void b(CharSequence charSequence, int i) {
        throw new NumberFormatException("Invalid number: " + ((Object) charSequence) + ", wrong digit: " + ((CharArrayBuilder.SubSequenceImpl) charSequence).charAt(i) + " at position " + i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(ByteWriteChannel byteWriteChannel, int i, ContinuationImpl continuationImpl) {
        CharsKt$writeIntHex$1 charsKt$writeIntHex$1;
        int i2;
        int i3;
        byte[] bArr;
        if (continuationImpl instanceof CharsKt$writeIntHex$1) {
            charsKt$writeIntHex$1 = (CharsKt$writeIntHex$1) continuationImpl;
            int i4 = charsKt$writeIntHex$1.o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                charsKt$writeIntHex$1.o = i4 - Integer.MIN_VALUE;
            } else {
                charsKt$writeIntHex$1 = new CharsKt$writeIntHex$1(continuationImpl);
            }
        } else {
            charsKt$writeIntHex$1 = new CharsKt$writeIntHex$1(continuationImpl);
        }
        Object obj = charsKt$writeIntHex$1.n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i5 = charsKt$writeIntHex$1.o;
        if (i5 != 0) {
            if (i5 != 1 && i5 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i6 = charsKt$writeIntHex$1.m;
            int i7 = charsKt$writeIntHex$1.l;
            int i8 = charsKt$writeIntHex$1.k;
            byte[] bArr2 = charsKt$writeIntHex$1.j;
            ByteWriteChannel byteWriteChannel2 = charsKt$writeIntHex$1.i;
            ResultKt.b(obj);
            i2 = i7;
            i = i8;
            bArr = bArr2;
            i3 = i6;
            byteWriteChannel = byteWriteChannel2;
            break;
        }
        ResultKt.b(obj);
        if (i <= 0) {
            j.x("Does only work for positive numbers");
            return null;
        }
        int i9 = 0;
        i2 = i;
        while (true) {
            i3 = i9 + 1;
            bArr = c;
            if (i9 < 8) {
                int i10 = i2 >>> 28;
                i2 <<= 4;
                if (i10 != 0) {
                    byte b2 = bArr[i10];
                    charsKt$writeIntHex$1.i = byteWriteChannel;
                    charsKt$writeIntHex$1.j = bArr;
                    charsKt$writeIntHex$1.k = i;
                    charsKt$writeIntHex$1.l = i2;
                    charsKt$writeIntHex$1.m = i3;
                    charsKt$writeIntHex$1.o = 1;
                    if (ByteWriteChannelOperationsKt.c(byteWriteChannel, b2, charsKt$writeIntHex$1) != coroutineSingletons) {
                        break;
                    }
                } else {
                    i9 = i3;
                }
            }
            return coroutineSingletons;
        }
        while (true) {
            int i11 = i3 + 1;
            if (i3 >= 8) {
                return Unit.a;
            }
            int i12 = i2 >>> 28;
            i2 <<= 4;
            byte b3 = bArr[i12];
            charsKt$writeIntHex$1.i = byteWriteChannel;
            charsKt$writeIntHex$1.j = bArr;
            charsKt$writeIntHex$1.k = i;
            charsKt$writeIntHex$1.l = i2;
            charsKt$writeIntHex$1.m = i11;
            charsKt$writeIntHex$1.o = 2;
            if (ByteWriteChannelOperationsKt.c(byteWriteChannel, b3, charsKt$writeIntHex$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i3 = i11;
        }
    }
}
