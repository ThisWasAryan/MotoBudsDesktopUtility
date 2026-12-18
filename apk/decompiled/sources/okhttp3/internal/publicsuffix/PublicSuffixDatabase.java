package okhttp3.internal.publicsuffix;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.DropSequence;
import kotlin.sequences.DropTakeSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal._UtilCommonKt;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
public final class PublicSuffixDatabase {
    public static final ByteString b = new ByteString(Arrays.copyOf(new byte[]{42}, 1));
    public static final List c = CollectionsKt.G("*");
    public static final PublicSuffixDatabase d = new PublicSuffixDatabase(new AssetPublicSuffixList());
    public final AssetPublicSuffixList a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase$Companion;", "", "Lokio/ByteString;", "WILDCARD_LABEL", "Lokio/ByteString;", "", "", "PREVAILING_RULE", "Ljava/util/List;", "", "EXCEPTION_MARKER", "C", "Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "instance", "Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final String a(ByteString byteString, ByteString[] byteStringArr, int i) {
            int i2;
            boolean z;
            int i3;
            int i4;
            ByteString byteString2 = PublicSuffixDatabase.b;
            int iD = byteString.d();
            int i5 = 0;
            while (i5 < iD) {
                int i6 = (i5 + iD) / 2;
                while (i6 > -1 && byteString.k(i6) != 10) {
                    i6--;
                }
                int i7 = i6 + 1;
                int i8 = 1;
                while (true) {
                    i2 = i7 + i8;
                    if (byteString.k(i2) == 10) {
                        break;
                    }
                    i8++;
                }
                int i9 = i2 - i7;
                int i10 = i;
                boolean z2 = false;
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (z2) {
                        i3 = 46;
                        z = false;
                    } else {
                        byte bK = byteStringArr[i10].k(i11);
                        byte[] bArr = _UtilCommonKt.a;
                        int i13 = bK & 255;
                        z = z2;
                        i3 = i13;
                    }
                    byte bK2 = byteString.k(i7 + i12);
                    byte[] bArr2 = _UtilCommonKt.a;
                    i4 = i3 - (bK2 & 255);
                    if (i4 != 0) {
                        break;
                    }
                    i12++;
                    i11++;
                    if (i12 == i9) {
                        break;
                    }
                    if (byteStringArr[i10].d() != i11) {
                        z2 = z;
                    } else {
                        if (i10 == byteStringArr.length - 1) {
                            break;
                        }
                        i10++;
                        i11 = -1;
                        z2 = true;
                    }
                }
                if (i4 >= 0) {
                    if (i4 <= 0) {
                        int i14 = i9 - i12;
                        int iD2 = byteStringArr[i10].d() - i11;
                        int length = byteStringArr.length;
                        for (int i15 = i10 + 1; i15 < length; i15++) {
                            iD2 += byteStringArr[i15].d();
                        }
                        if (iD2 >= i14) {
                            if (iD2 <= i14) {
                                return byteString.q(i7, i9 + i7).p(Charsets.a);
                            }
                        }
                    }
                    i5 = i2 + 1;
                }
                iD = i6;
            }
            return null;
        }
    }

    public PublicSuffixDatabase(AssetPublicSuffixList assetPublicSuffixList) {
        this.a = assetPublicSuffixList;
    }

    public static List b(String str) {
        List listO = StringsKt.O(str, new char[]{'.'});
        return Intrinsics.a(CollectionsKt.E(listO), "") ? CollectionsKt.t(listO) : listO;
    }

    public final String a(String str) {
        String strA;
        String strA2;
        String strA3;
        List listO;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listB = b(unicode);
        AssetPublicSuffixList assetPublicSuffixList = this.a;
        AtomicBoolean atomicBoolean = assetPublicSuffixList.a;
        if (atomicBoolean.get() || !atomicBoolean.compareAndSet(false, true)) {
            try {
                assetPublicSuffixList.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        assetPublicSuffixList.c();
                        break;
                    } catch (Throwable th) {
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                } catch (InterruptedIOException unused2) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    assetPublicSuffixList.e = e;
                    if (z) {
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (assetPublicSuffixList.c == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Unable to load " + ((Object) assetPublicSuffixList.f) + " resource.");
            illegalStateException.initCause(assetPublicSuffixList.e);
            throw illegalStateException;
        }
        int size3 = listB.size();
        ByteString[] byteStringArr = new ByteString[size3];
        for (int i = 0; i < size3; i++) {
            ByteString byteString = ByteString.i;
            byteStringArr[i] = ByteString.Companion.b((String) listB.get(i));
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                strA = null;
                break;
            }
            strA = Companion.a(assetPublicSuffixList.a(), byteStringArr, i2);
            if (strA != null) {
                break;
            }
            i2++;
        }
        if (size3 <= 1) {
            strA2 = null;
            break;
        }
        ByteString[] byteStringArr2 = (ByteString[]) byteStringArr.clone();
        int length = byteStringArr2.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                strA2 = null;
                break;
            }
            byteStringArr2[i3] = b;
            strA2 = Companion.a(assetPublicSuffixList.a(), byteStringArr2, i3);
            if (strA2 != null) {
                break;
            }
            i3++;
        }
        if (strA2 == null) {
            strA3 = null;
            break;
        }
        int i4 = size3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                strA3 = null;
                break;
            }
            ByteString byteString2 = assetPublicSuffixList.d;
            if (byteString2 == null) {
                Intrinsics.f("exceptionBytes");
                throw null;
            }
            strA3 = Companion.a(byteString2, byteStringArr, i5);
            if (strA3 != null) {
                break;
            }
            i5++;
        }
        if (strA3 != null) {
            listO = StringsKt.O("!".concat(strA3), new char[]{'.'});
        } else if (strA == null && strA2 == null) {
            listO = c;
        } else {
            EmptyList emptyList = EmptyList.f;
            List listO2 = strA != null ? StringsKt.O(strA, new char[]{'.'}) : emptyList;
            listO = strA2 != null ? StringsKt.O(strA2, new char[]{'.'}) : emptyList;
            if (listO2.size() > listO.size()) {
                listO = listO2;
            }
        }
        if (listB.size() == listO.size() && ((String) listO.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listO.get(0)).charAt(0) == '!') {
            size = listB.size();
            size2 = listO.size();
        } else {
            size = listB.size();
            size2 = listO.size() + 1;
        }
        int i6 = size - size2;
        Sequence collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 = new CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1(b(str));
        if (i6 < 0) {
            j.v(e3.j("Requested element count ", i6, " is less than zero."));
            return null;
        }
        if (i6 != 0) {
            collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 = collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 instanceof DropTakeSequence ? ((DropTakeSequence) collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1).b(i6) : new DropSequence(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1, i6);
        }
        return SequencesKt.i(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1, ".");
    }
}
