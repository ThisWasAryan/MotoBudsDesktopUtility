package okio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lokio/Path;", "", "Companion", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class Path implements Comparable<Path> {
    public static final String g;
    public final ByteString f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokio/Path$Companion;", "", "", "DIRECTORY_SEPARATOR", "Ljava/lang/String;", "okio"}, k = 1, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static Path a(String str, boolean z) {
            str.getClass();
            ByteString byteString = okio.internal.Path.a;
            Buffer buffer = new Buffer();
            buffer.E0(str);
            return okio.internal.Path.d(buffer, z);
        }
    }

    static {
        String str = File.separator;
        str.getClass();
        g = str;
    }

    public Path(ByteString byteString) {
        byteString.getClass();
        this.f = byteString;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = okio.internal.Path.a(this);
        ByteString byteString = this.f;
        if (iA == -1) {
            iA = 0;
        } else if (iA < byteString.d() && byteString.k(iA) == 92) {
            iA++;
        }
        int iD = byteString.d();
        int i = iA;
        while (iA < iD) {
            if (byteString.k(iA) == 47 || byteString.k(iA) == 92) {
                arrayList.add(byteString.q(i, iA));
                i = iA + 1;
            }
            iA++;
        }
        if (i < byteString.d()) {
            arrayList.add(byteString.q(i, byteString.d()));
        }
        return arrayList;
    }

    public final String b() {
        ByteString byteString = okio.internal.Path.a;
        ByteString byteStringR = this.f;
        int iM = ByteString.m(byteStringR, byteString);
        if (iM == -1) {
            iM = ByteString.m(byteStringR, okio.internal.Path.b);
        }
        if (iM != -1) {
            byteStringR = ByteString.r(byteStringR, iM + 1, 0, 2);
        } else if (i() != null && byteStringR.d() == 2) {
            byteStringR = ByteString.i;
        }
        return byteStringR.u();
    }

    public final Path c() {
        return Companion.a(this.f.u(), true);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Path path) {
        Path path2 = path;
        path2.getClass();
        return this.f.compareTo(path2.f);
    }

    public final Path d() {
        ByteString byteString = okio.internal.Path.d;
        ByteString byteString2 = this.f;
        if (Intrinsics.a(byteString2, byteString)) {
            return null;
        }
        ByteString byteString3 = okio.internal.Path.a;
        if (Intrinsics.a(byteString2, byteString3)) {
            return null;
        }
        ByteString byteString4 = okio.internal.Path.b;
        if (Intrinsics.a(byteString2, byteString4)) {
            return null;
        }
        ByteString byteString5 = okio.internal.Path.e;
        byteString2.getClass();
        byteString5.getClass();
        int iD = byteString2.d();
        byte[] bArr = byteString5.f;
        if (byteString2.o(iD - bArr.length, byteString5, bArr.length) && (byteString2.d() == 2 || byteString2.o(byteString2.d() - 3, byteString3, 1) || byteString2.o(byteString2.d() - 3, byteString4, 1))) {
            return null;
        }
        int iM = ByteString.m(byteString2, byteString3);
        if (iM == -1) {
            iM = ByteString.m(byteString2, byteString4);
        }
        if (iM == 2 && i() != null) {
            if (byteString2.d() == 3) {
                return null;
            }
            return new Path(ByteString.r(byteString2, 0, 3, 1));
        }
        if (iM == 1) {
            byteString4.getClass();
            if (byteString2.o(0, byteString4, byteString4.d())) {
                return null;
            }
        }
        if (iM != -1 || i() == null) {
            if (iM == -1) {
                return new Path(byteString);
            }
            return iM == 0 ? new Path(ByteString.r(byteString2, 0, 1, 1)) : new Path(ByteString.r(byteString2, 0, iM, 1));
        }
        if (byteString2.d() == 2) {
            return null;
        }
        return new Path(ByteString.r(byteString2, 0, 2, 1));
    }

    public final Path e(Path path) {
        path.getClass();
        ByteString byteString = path.f;
        int iA = okio.internal.Path.a(this);
        ByteString byteString2 = this.f;
        Path path2 = iA == -1 ? null : new Path(byteString2.q(0, iA));
        int iA2 = okio.internal.Path.a(path);
        if (!Intrinsics.a(path2, iA2 == -1 ? null : new Path(byteString.q(0, iA2)))) {
            h9.x("Paths of different roots cannot be relative to each other: ", this, " and ", path);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = path.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && Intrinsics.a(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && byteString2.d() == byteString.d()) {
            return Companion.a(".", false);
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(okio.internal.Path.e) != -1) {
            h9.x("Impossible relative path to resolve: ", this, " and ", path);
            return null;
        }
        if (Intrinsics.a(byteString, okio.internal.Path.d)) {
            return this;
        }
        Buffer buffer = new Buffer();
        ByteString byteStringC = okio.internal.Path.c(path);
        if (byteStringC == null && (byteStringC = okio.internal.Path.c(this)) == null) {
            byteStringC = okio.internal.Path.f(g);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            buffer.g0(okio.internal.Path.e);
            buffer.g0(byteStringC);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            buffer.g0((ByteString) arrayListA.get(i));
            buffer.g0(byteStringC);
            i++;
        }
        return okio.internal.Path.d(buffer, false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Path) && Intrinsics.a(((Path) obj).f, this.f);
    }

    public final Path h(String str) {
        str.getClass();
        Buffer buffer = new Buffer();
        buffer.E0(str);
        return okio.internal.Path.b(this, okio.internal.Path.d(buffer, false), false);
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    public final Character i() {
        ByteString byteString = okio.internal.Path.a;
        ByteString byteString2 = this.f;
        if (ByteString.i(byteString2, byteString) != -1 || byteString2.d() < 2 || byteString2.k(1) != 58) {
            return null;
        }
        char cK = (char) byteString2.k(0);
        if (('a' > cK || cK >= '{') && ('A' > cK || cK >= '[')) {
            return null;
        }
        return Character.valueOf(cK);
    }

    public final File toFile() {
        return new File(this.f.u());
    }

    public final String toString() {
        return this.f.u();
    }
}
