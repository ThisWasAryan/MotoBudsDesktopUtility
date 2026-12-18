package okio.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.io.EOFException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: renamed from: okio.internal.-Path, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"okio"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@JvmName
@SourceDebugExtension
public final class Path {
    public static final ByteString a;
    public static final ByteString b;
    public static final ByteString c;
    public static final ByteString d;
    public static final ByteString e;

    static {
        ByteString byteString = ByteString.i;
        a = ByteString.Companion.b("/");
        b = ByteString.Companion.b("\\");
        c = ByteString.Companion.b("/\\");
        d = ByteString.Companion.b(".");
        e = ByteString.Companion.b("..");
    }

    public static final int a(okio.Path path) {
        ByteString byteString = path.f;
        if (byteString.d() != 0) {
            if (byteString.k(0) != 47) {
                if (byteString.k(0) == 92) {
                    if (byteString.d() > 2 && byteString.k(1) == 92) {
                        ByteString byteString2 = b;
                        byteString2.getClass();
                        int iH = byteString.h(2, byteString2.getF());
                        return iH == -1 ? byteString.d() : iH;
                    }
                } else if (byteString.d() > 2 && byteString.k(1) == 58 && byteString.k(2) == 92) {
                    char cK = (char) byteString.k(0);
                    if ('a' <= cK && cK < '{') {
                        return 3;
                    }
                    if ('A' <= cK && cK < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    public static final okio.Path b(okio.Path path, okio.Path path2, boolean z) {
        path2.getClass();
        if (a(path2) != -1 || path2.i() != null) {
            return path2;
        }
        ByteString byteStringC = c(path);
        if (byteStringC == null && (byteStringC = c(path2)) == null) {
            byteStringC = f(okio.Path.g);
        }
        Buffer buffer = new Buffer();
        buffer.g0(path.f);
        if (buffer.g > 0) {
            buffer.g0(byteStringC);
        }
        buffer.g0(path2.f);
        return d(buffer, z);
    }

    public static final ByteString c(okio.Path path) {
        ByteString byteString = path.f;
        ByteString byteString2 = a;
        if (ByteString.i(byteString, byteString2) != -1) {
            return byteString2;
        }
        ByteString byteString3 = path.f;
        ByteString byteString4 = b;
        if (ByteString.i(byteString3, byteString4) != -1) {
            return byteString4;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011c A[EDGE_INSN: B:101:0x011c->B:84:0x011c BREAK  A[LOOP:1: B:53:0x00ab->B:116:0x00ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:86:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0125  */
    /* JADX WARN: Code duplicated, block: B:91:0x013a  */
    public static final okio.Path d(Buffer buffer, boolean z) throws EOFException {
        ByteString byteString;
        long j;
        char cF;
        boolean z2;
        ArrayList arrayList;
        boolean zO;
        ByteString byteString2;
        int size;
        int i;
        long jK;
        ByteString byteStringI;
        ByteString byteString3;
        Buffer buffer2 = new Buffer();
        ByteString byteStringE = null;
        int i2 = 0;
        while (true) {
            if (!buffer.P0(0L, a)) {
                byteString = b;
                if (!buffer.P0(0L, byteString)) {
                    break;
                }
            }
            byte b2 = buffer.readByte();
            if (byteStringE == null) {
                byteStringE = e(b2);
            }
            i2++;
        }
        boolean z3 = i2 >= 2 && Intrinsics.a(byteStringE, byteString);
        ByteString byteString4 = c;
        if (z3) {
            byteStringE.getClass();
            buffer2.g0(byteStringE);
            buffer2.g0(byteStringE);
        } else {
            if (i2 <= 0) {
                long jK2 = buffer.k(byteString4);
                if (byteStringE == null) {
                    byteStringE = jK2 == -1 ? f(okio.Path.g) : e(buffer.f(jK2));
                }
                if (Intrinsics.a(byteStringE, byteString) && buffer.g >= 2) {
                    j = -1;
                    if (buffer.f(1L) == 58 && (('a' <= (cF = (char) buffer.f(0L)) && cF < '{') || ('A' <= cF && cF < '['))) {
                        if (jK2 == 2) {
                            buffer2.X0(buffer, 3L);
                        } else {
                            buffer2.X0(buffer, 2L);
                        }
                    }
                }
                if (buffer2.g > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zO = buffer.o();
                    byteString2 = d;
                    if (!zO) {
                        break;
                    }
                    jK = buffer.k(byteString4);
                    if (jK == j) {
                        byteStringI = buffer.I(buffer.g);
                    } else {
                        byteStringI = buffer.I(jK);
                        buffer.readByte();
                    }
                    byteString3 = e;
                    if (Intrinsics.a(byteStringI, byteString3)) {
                        if (z2 || !arrayList.isEmpty()) {
                            if (z || (!z2 && (arrayList.isEmpty() || Intrinsics.a(CollectionsKt.E(arrayList), byteString3)))) {
                                arrayList.add(byteStringI);
                            } else if (!z3 || arrayList.size() != 1) {
                                if (!arrayList.isEmpty()) {
                                    arrayList.remove(arrayList.size() - 1);
                                }
                            }
                        }
                    } else if (Intrinsics.a(byteStringI, byteString2) && !Intrinsics.a(byteStringI, ByteString.i)) {
                        arrayList.add(byteStringI);
                    }
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    if (i > 0) {
                        buffer2.g0(byteStringE);
                    }
                    buffer2.g0((ByteString) arrayList.get(i));
                }
                if (buffer2.g == 0) {
                    buffer2.g0(byteString2);
                }
                return new okio.Path(buffer2.I(buffer2.g));
            }
            byteStringE.getClass();
            buffer2.g0(byteStringE);
        }
        j = -1;
        if (buffer2.g > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zO = buffer.o();
            byteString2 = d;
            if (!zO) {
                break;
                break;
            }
            jK = buffer.k(byteString4);
            if (jK == j) {
                byteStringI = buffer.I(buffer.g);
            } else {
                byteStringI = buffer.I(jK);
                buffer.readByte();
            }
            byteString3 = e;
            if (Intrinsics.a(byteStringI, byteString3)) {
                if (z2) {
                }
                if (z) {
                }
                arrayList.add(byteStringI);
            } else if (Intrinsics.a(byteStringI, byteString2)) {
            }
        }
        size = arrayList.size();
        while (i < size) {
            if (i > 0) {
                buffer2.g0(byteStringE);
            }
            buffer2.g0((ByteString) arrayList.get(i));
        }
        if (buffer2.g == 0) {
            buffer2.g0(byteString2);
        }
        return new okio.Path(buffer2.I(buffer2.g));
    }

    public static final ByteString e(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        j.x(wa.e(b2, "not a directory separator: "));
        return null;
    }

    public static final ByteString f(String str) {
        if (Intrinsics.a(str, "/")) {
            return a;
        }
        if (Intrinsics.a(str, "\\")) {
            return b;
        }
        j.x(l.j("not a directory separator: ", str));
        return null;
    }
}
