package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Lokio/Options;", "Lkotlin/collections/AbstractList;", "Lokio/ByteString;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Companion", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    public final ByteString[] f;
    public final int[] g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lokio/Options$Companion;", "", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static void a(long j, Buffer buffer, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
            int i4;
            int i5;
            ArrayList arrayList3;
            long j2;
            int i6;
            int i7 = i;
            ArrayList arrayList4 = arrayList;
            ArrayList arrayList5 = arrayList2;
            if (i2 >= i3) {
                j.x("Failed requirement.");
                return;
            }
            for (int i8 = i2; i8 < i3; i8++) {
                if (((ByteString) arrayList4.get(i8)).d() < i7) {
                    j.x("Failed requirement.");
                    return;
                }
            }
            ByteString byteString = (ByteString) arrayList.get(i2);
            ByteString byteString2 = (ByteString) arrayList4.get(i3 - 1);
            if (i7 == byteString.d()) {
                int iIntValue = ((Number) arrayList5.get(i2)).intValue();
                int i9 = i2 + 1;
                ByteString byteString3 = (ByteString) arrayList4.get(i9);
                i4 = i9;
                i5 = iIntValue;
                byteString = byteString3;
            } else {
                i4 = i2;
                i5 = -1;
            }
            if (byteString.k(i7) == byteString2.k(i7)) {
                int iMin = Math.min(byteString.d(), byteString2.d());
                int i10 = 0;
                for (int i11 = i7; i11 < iMin && byteString.k(i11) == byteString2.k(i11); i11++) {
                    i10++;
                }
                long j3 = (buffer.g / 4) + j + 2 + ((long) i10) + 1;
                buffer.m3writeInt(-i10);
                buffer.m3writeInt(i5);
                int i12 = i7 + i10;
                while (i7 < i12) {
                    buffer.m3writeInt(byteString.k(i7) & 255);
                    i7++;
                }
                if (i4 + 1 == i3) {
                    if (i12 == ((ByteString) arrayList4.get(i4)).d()) {
                        buffer.m3writeInt(((Number) arrayList5.get(i4)).intValue());
                        return;
                    } else {
                        j.m("Check failed.");
                        return;
                    }
                }
                Buffer buffer2 = new Buffer();
                buffer.m3writeInt(((int) ((buffer2.g / 4) + j3)) * (-1));
                a(j3, buffer2, i12, arrayList4, i4, i3, arrayList5);
                buffer.Y0(buffer2);
                return;
            }
            int i13 = 1;
            for (int i14 = i4 + 1; i14 < i3; i14++) {
                if (((ByteString) arrayList4.get(i14 - 1)).k(i7) != ((ByteString) arrayList4.get(i14)).k(i7)) {
                    i13++;
                }
            }
            long j4 = (buffer.g / 4) + j + 2 + ((long) (i13 * 2));
            buffer.m3writeInt(i13);
            buffer.m3writeInt(i5);
            for (int i15 = i4; i15 < i3; i15++) {
                int iK = ((ByteString) arrayList4.get(i15)).k(i7);
                if (i15 == i4 || iK != ((ByteString) arrayList4.get(i15 - 1)).k(i7)) {
                    buffer.m3writeInt(iK & 255);
                }
            }
            Buffer buffer3 = new Buffer();
            int i16 = i4;
            while (i16 < i3) {
                byte bK = ((ByteString) arrayList4.get(i16)).k(i7);
                int i17 = i16 + 1;
                int i18 = i17;
                while (true) {
                    if (i18 >= i3) {
                        i18 = i3;
                        break;
                    } else if (bK != ((ByteString) arrayList4.get(i18)).k(i7)) {
                        break;
                    } else {
                        i18++;
                    }
                }
                if (i17 == i18 && i7 + 1 == ((ByteString) arrayList4.get(i16)).d()) {
                    buffer.m3writeInt(((Number) arrayList5.get(i16)).intValue());
                    arrayList3 = arrayList5;
                    j2 = j4;
                    i6 = i18;
                } else {
                    buffer.m3writeInt(((int) ((buffer3.g / 4) + j4)) * (-1));
                    arrayList3 = arrayList5;
                    j2 = j4;
                    i6 = i18;
                    a(j2, buffer3, i7 + 1, arrayList, i16, i6, arrayList3);
                    arrayList4 = arrayList;
                }
                j4 = j2;
                i16 = i6;
                arrayList5 = arrayList3;
            }
            buffer.Y0(buffer3);
        }

        public static Options b(ByteString... byteStringArr) {
            if (byteStringArr.length == 0) {
                return new Options(new ByteString[0], new int[]{0, -1});
            }
            ArrayList arrayListY = ArraysKt.Y(byteStringArr);
            CollectionsKt.Y(arrayListY);
            int size = arrayListY.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(-1);
            }
            int length = byteStringArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                arrayList.set(CollectionsKt.m(arrayListY, byteStringArr[i2]), Integer.valueOf(i3));
                i2++;
                i3++;
            }
            if (((ByteString) arrayListY.get(0)).d() <= 0) {
                j.x("the empty byte string is not a supported option");
                return null;
            }
            int i4 = 0;
            while (i4 < arrayListY.size()) {
                ByteString byteString = (ByteString) arrayListY.get(i4);
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < arrayListY.size()) {
                    ByteString byteString2 = (ByteString) arrayListY.get(i6);
                    byteString2.getClass();
                    byteString.getClass();
                    if (!byteString2.o(0, byteString, byteString.d())) {
                        break;
                    }
                    if (byteString2.d() == byteString.d()) {
                        h9.w(byteString2, "duplicate option: ");
                        return null;
                    }
                    if (((Number) arrayList.get(i6)).intValue() > ((Number) arrayList.get(i4)).intValue()) {
                        arrayListY.remove(i6);
                        ((Number) arrayList.remove(i6)).intValue();
                    } else {
                        i6++;
                    }
                }
                i4 = i5;
            }
            Buffer buffer = new Buffer();
            a(0L, buffer, 0, arrayListY, 0, arrayListY.size(), arrayList);
            int i7 = (int) (buffer.g / 4);
            int[] iArr = new int[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                iArr[i8] = buffer.readInt();
            }
            return new Options((ByteString[]) Arrays.copyOf(byteStringArr, byteStringArr.length), iArr);
        }
    }

    public Options(ByteString[] byteStringArr, int[] iArr) {
        this.f = byteStringArr;
        this.g = iArr;
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: b */
    public final int getG() {
        return this.f.length;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return super.contains((ByteString) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final Object get(int i) {
        return this.f[i];
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.indexOf((ByteString) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.lastIndexOf((ByteString) obj);
        }
        return -1;
    }
}
