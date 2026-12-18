package kotlin.uuid;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.text.HexExtensionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/uuid/Uuid;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@ExperimentalUuidApi
public final class Uuid implements Comparable<Uuid>, Serializable {
    public static final Uuid h = new Uuid(0, 0);
    public final long f;
    public final long g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lkotlin/uuid/Uuid$Companion;", "", "", "SIZE_BYTES", "I", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static Uuid a(String str) {
            str.getClass();
            int length = str.length();
            Uuid uuid = Uuid.h;
            int i = 0;
            if (length == 32) {
                long j = 0;
                while (i < 16) {
                    long j2 = j << 4;
                    char cCharAt = str.charAt(i);
                    if ((cCharAt >>> '\b') == 0) {
                        long j3 = HexExtensionsKt.c[cCharAt];
                        if (j3 >= 0) {
                            j = j2 | j3;
                            i++;
                        }
                    }
                    UuidKt__UuidKt.b(str, i, "a hexadecimal digit");
                    throw null;
                }
                long j4 = 0;
                for (int i2 = 16; i2 < 32; i2++) {
                    long j5 = j4 << 4;
                    char cCharAt2 = str.charAt(i2);
                    if ((cCharAt2 >>> '\b') == 0) {
                        long j6 = HexExtensionsKt.c[cCharAt2];
                        if (j6 >= 0) {
                            j4 = j5 | j6;
                        }
                    }
                    UuidKt__UuidKt.b(str, i2, "a hexadecimal digit");
                    throw null;
                }
                return (j == 0 && j4 == 0) ? uuid : new Uuid(j, j4);
            }
            if (length != 36) {
                StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                sb.append(str.length() <= 64 ? str : str.substring(0, 64).concat("..."));
                sb.append("\" of length ");
                sb.append(str.length());
                throw new IllegalArgumentException(sb.toString());
            }
            long j7 = 0;
            while (i < 8) {
                long j8 = j7 << 4;
                char cCharAt3 = str.charAt(i);
                if ((cCharAt3 >>> '\b') == 0) {
                    long j9 = HexExtensionsKt.c[cCharAt3];
                    if (j9 >= 0) {
                        j7 = j8 | j9;
                        i++;
                    }
                }
                UuidKt__UuidKt.b(str, i, "a hexadecimal digit");
                throw null;
            }
            if (str.charAt(8) != '-') {
                UuidKt__UuidKt.b(str, 8, "'-' (hyphen)");
                throw null;
            }
            long j10 = 0;
            for (int i3 = 9; i3 < 13; i3++) {
                long j11 = j10 << 4;
                char cCharAt4 = str.charAt(i3);
                if ((cCharAt4 >>> '\b') == 0) {
                    long j12 = HexExtensionsKt.c[cCharAt4];
                    if (j12 >= 0) {
                        j10 = j11 | j12;
                    }
                }
                UuidKt__UuidKt.b(str, i3, "a hexadecimal digit");
                throw null;
            }
            if (str.charAt(13) != '-') {
                UuidKt__UuidKt.b(str, 13, "'-' (hyphen)");
                throw null;
            }
            long j13 = 0;
            for (int i4 = 14; i4 < 18; i4++) {
                long j14 = j13 << 4;
                char cCharAt5 = str.charAt(i4);
                if ((cCharAt5 >>> '\b') == 0) {
                    long j15 = HexExtensionsKt.c[cCharAt5];
                    if (j15 >= 0) {
                        j13 = j14 | j15;
                    }
                }
                UuidKt__UuidKt.b(str, i4, "a hexadecimal digit");
                throw null;
            }
            if (str.charAt(18) != '-') {
                UuidKt__UuidKt.b(str, 18, "'-' (hyphen)");
                throw null;
            }
            long j16 = 0;
            for (int i5 = 19; i5 < 23; i5++) {
                long j17 = j16 << 4;
                char cCharAt6 = str.charAt(i5);
                if ((cCharAt6 >>> '\b') == 0) {
                    long j18 = HexExtensionsKt.c[cCharAt6];
                    if (j18 >= 0) {
                        j16 = j17 | j18;
                    }
                }
                UuidKt__UuidKt.b(str, i5, "a hexadecimal digit");
                throw null;
            }
            if (str.charAt(23) != '-') {
                UuidKt__UuidKt.b(str, 23, "'-' (hyphen)");
                throw null;
            }
            long j19 = 0;
            for (int i6 = 24; i6 < 36; i6++) {
                long j20 = j19 << 4;
                char cCharAt7 = str.charAt(i6);
                if ((cCharAt7 >>> '\b') == 0) {
                    long j21 = HexExtensionsKt.c[cCharAt7];
                    if (j21 >= 0) {
                        j19 = j20 | j21;
                    }
                }
                UuidKt__UuidKt.b(str, i6, "a hexadecimal digit");
                throw null;
            }
            long j22 = (j7 << 32) | (j10 << 16) | j13;
            long j23 = (j16 << 48) | j19;
            return (j22 == 0 && j23 == 0) ? uuid : new Uuid(j22, j23);
        }
    }

    public Uuid(long j, long j2) {
        this.f = j;
        this.g = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Uuid uuid) {
        Uuid uuid2 = uuid;
        uuid2.getClass();
        long j = uuid2.f;
        long j2 = this.f;
        return j2 != j ? Long.compareUnsigned(j2, j) : Long.compareUnsigned(this.g, uuid2.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Uuid)) {
            return false;
        }
        Uuid uuid = (Uuid) obj;
        return this.f == uuid.f && this.g == uuid.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.f ^ this.g);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        UuidKt__UuidJVMKt.a(this.f, 0, 0, 4, bArr);
        bArr[8] = 45;
        UuidKt__UuidJVMKt.a(this.f, 9, 4, 6, bArr);
        bArr[13] = 45;
        UuidKt__UuidJVMKt.a(this.f, 14, 6, 8, bArr);
        bArr[18] = 45;
        UuidKt__UuidJVMKt.a(this.g, 19, 0, 2, bArr);
        bArr[23] = 45;
        UuidKt__UuidJVMKt.a(this.g, 24, 2, 8, bArr);
        return StringsKt.p(bArr);
    }
}
