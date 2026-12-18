package okio.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.wa;
import defpackage.y5;
import defpackage.zd;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okio.Buffer;
import okio.FileHandle;
import okio.FileSystem;
import okio.Path;
import okio.RealBufferedSource;
import okio.ZipFileSystem;
import okio.internal.ZipFilesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"okio"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ZipFilesKt {
    public static final LinkedHashMap a(ArrayList arrayList) {
        String str = Path.g;
        Path pathA = Path.Companion.a("/", false);
        LinkedHashMap linkedHashMapH = MapsKt.h(new Pair(pathA, new ZipEntry(pathA, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532)));
        for (ZipEntry zipEntry : CollectionsKt.b0(arrayList, new ZipFilesKt$buildIndex$$inlined$sortedBy$1())) {
            if (((ZipEntry) linkedHashMapH.put(zipEntry.a, zipEntry)) == null) {
                while (true) {
                    Path path = zipEntry.a;
                    Path pathD = path.d();
                    if (pathD == null) {
                        break;
                    }
                    ZipEntry zipEntry2 = (ZipEntry) linkedHashMapH.get(pathD);
                    if (zipEntry2 != null) {
                        zipEntry2.q.add(path);
                        break;
                    }
                    ZipEntry zipEntry3 = new ZipEntry(pathD, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                    linkedHashMapH.put(pathD, zipEntry3);
                    zipEntry3.q.add(path);
                    zipEntry = zipEntry3;
                }
            }
        }
        return linkedHashMapH;
    }

    public static final String b(int i) {
        CharsKt.b(16);
        String string = Integer.toString(i, 16);
        string.getClass();
        return "0x".concat(string);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b6 A[Catch: all -> 0x014a, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x014a, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:66:0x0149, B:62:0x0142, B:69:0x014e, B:97:0x01a9, B:100:0x01b6, B:95:0x01a4, B:107:0x01c2, B:110:0x01ce, B:111:0x01d5, B:112:0x01d6, B:113:0x01d9, B:114:0x01da, B:115:0x01ef, B:59:0x013d, B:92:0x019f, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:50:0x012c, B:46:0x0125, B:53:0x0130, B:54:0x0135, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:104:0x01ba, B:105:0x01bf), top: B:131:0x000d, inners: #0, #1, #6, #10 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a9 A[Catch: all -> 0x014a, TRY_LEAVE, TryCatch #4 {all -> 0x014a, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:66:0x0149, B:62:0x0142, B:69:0x014e, B:97:0x01a9, B:100:0x01b6, B:95:0x01a4, B:107:0x01c2, B:110:0x01ce, B:111:0x01d5, B:112:0x01d6, B:113:0x01d9, B:114:0x01da, B:115:0x01ef, B:59:0x013d, B:92:0x019f, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:50:0x012c, B:46:0x0125, B:53:0x0130, B:54:0x0135, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:104:0x01ba, B:105:0x01bf), top: B:131:0x000d, inners: #0, #1, #6, #10 }] */
    public static final ZipFileSystem c(Path path, FileSystem fileSystem, Function1 function1) {
        RealBufferedSource realBufferedSource;
        Throwable th;
        Throwable th2;
        Throwable th3;
        fileSystem.getClass();
        FileHandle fileHandleH = fileSystem.H(path);
        try {
            long size = fileHandleH.size();
            long j = size - 22;
            long j2 = 0;
            if (j < 0) {
                throw new IOException("not a zip: size=" + fileHandleH.size());
            }
            long jMax = Math.max(size - 65558, 0L);
            do {
                RealBufferedSource realBufferedSource2 = new RealBufferedSource(fileHandleH.g(j));
                try {
                    if (realBufferedSource2.c() == 101010256) {
                        int iE = realBufferedSource2.e() & 65535;
                        int iE2 = realBufferedSource2.e() & 65535;
                        long jE = realBufferedSource2.e() & 65535;
                        if (jE != (realBufferedSource2.e() & 65535) || iE != 0 || iE2 != 0) {
                            throw new IOException("unsupported zip: spanned");
                        }
                        realBufferedSource2.skip(4L);
                        long jC = ((long) realBufferedSource2.c()) & 4294967295L;
                        int iE3 = realBufferedSource2.e() & 65535;
                        EocdRecord eocdRecord = new EocdRecord(jE, iE3, jC);
                        realBufferedSource2.f(iE3);
                        realBufferedSource2.close();
                        long j3 = j - 20;
                        if (j3 > 0) {
                            RealBufferedSource realBufferedSource3 = new RealBufferedSource(fileHandleH.g(j3));
                            try {
                                if (realBufferedSource3.c() == 117853008) {
                                    int iC = realBufferedSource3.c();
                                    long jD = realBufferedSource3.d();
                                    if (realBufferedSource3.c() != 1 || iC != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    RealBufferedSource realBufferedSource4 = new RealBufferedSource(fileHandleH.g(jD));
                                    try {
                                        int iC2 = realBufferedSource4.c();
                                        if (iC2 != 101075792) {
                                            throw new IOException("bad zip: expected " + b(101075792) + " but was " + b(iC2));
                                        }
                                        realBufferedSource4.skip(12L);
                                        int iC3 = realBufferedSource4.c();
                                        int iC4 = realBufferedSource4.c();
                                        long jD2 = realBufferedSource4.d();
                                        if (jD2 != realBufferedSource4.d() || iC3 != 0 || iC4 != 0) {
                                            throw new IOException("unsupported zip: spanned");
                                        }
                                        realBufferedSource4.skip(8L);
                                        EocdRecord eocdRecord2 = new EocdRecord(jD2, iE3, realBufferedSource4.d());
                                        try {
                                            realBufferedSource4.close();
                                            th3 = null;
                                        } catch (Throwable th4) {
                                            th3 = th4;
                                        }
                                        eocdRecord = eocdRecord2;
                                        if (th3 != null) {
                                            throw th3;
                                        }
                                    } catch (Throwable th5) {
                                        try {
                                            realBufferedSource4.close();
                                        } catch (Throwable th6) {
                                            ExceptionsKt.a(th5, th6);
                                        }
                                        th3 = th5;
                                    }
                                }
                                try {
                                    realBufferedSource3.close();
                                    th2 = null;
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            } catch (Throwable th8) {
                                try {
                                    realBufferedSource3.close();
                                } catch (Throwable th9) {
                                    ExceptionsKt.a(th8, th9);
                                }
                                th2 = th8;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        RealBufferedSource realBufferedSource5 = new RealBufferedSource(fileHandleH.g(eocdRecord.b));
                        try {
                            long j4 = eocdRecord.a;
                            while (j2 < j4) {
                                ZipEntry zipEntryD = d(realBufferedSource5);
                                realBufferedSource = realBufferedSource5;
                                try {
                                    if (zipEntryD.h >= eocdRecord.b) {
                                        throw new IOException("bad zip: local file header offset >= central directory offset");
                                    }
                                    if (((Boolean) function1.i(zipEntryD)).booleanValue()) {
                                        arrayList.add(zipEntryD);
                                    }
                                    j2++;
                                    realBufferedSource5 = realBufferedSource;
                                } catch (Throwable th10) {
                                    th = th10;
                                    th = th;
                                    try {
                                        realBufferedSource.close();
                                    } catch (Throwable th11) {
                                        ExceptionsKt.a(th, th11);
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    ZipFileSystem zipFileSystem = new ZipFileSystem(path, fileSystem, a(arrayList));
                                    try {
                                        fileHandleH.close();
                                    } catch (Throwable unused) {
                                    }
                                    return zipFileSystem;
                                }
                            }
                            try {
                                realBufferedSource5.close();
                                th = null;
                            } catch (Throwable th12) {
                                th = th12;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            realBufferedSource = realBufferedSource5;
                        }
                        if (th == null) {
                            throw th;
                        }
                        ZipFileSystem zipFileSystem2 = new ZipFileSystem(path, fileSystem, a(arrayList));
                        fileHandleH.close();
                        return zipFileSystem2;
                    }
                    realBufferedSource2.close();
                    j--;
                } catch (Throwable th14) {
                    realBufferedSource2.close();
                    throw th14;
                }
            } while (j >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th15) {
            if (fileHandleH == null) {
                throw th15;
            }
            try {
                fileHandleH.close();
                throw th15;
            } catch (Throwable th16) {
                ExceptionsKt.a(th15, th16);
                throw th15;
            }
        }
    }

    public static final ZipEntry d(final RealBufferedSource realBufferedSource) throws IOException {
        int iC = realBufferedSource.c();
        if (iC != 33639248) {
            throw new IOException("bad zip: expected " + b(33639248) + " but was " + b(iC));
        }
        realBufferedSource.skip(4L);
        short sE = realBufferedSource.e();
        int i = sE & 65535;
        if ((sE & 1) != 0) {
            y5.j("unsupported zip: general purpose bit flag=".concat(b(i)));
            return null;
        }
        int iE = realBufferedSource.e() & 65535;
        int iE2 = realBufferedSource.e() & 65535;
        int iE3 = realBufferedSource.e() & 65535;
        long jC = ((long) realBufferedSource.c()) & 4294967295L;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.f = ((long) realBufferedSource.c()) & 4294967295L;
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.f = ((long) realBufferedSource.c()) & 4294967295L;
        int iE4 = realBufferedSource.e() & 65535;
        int iE5 = realBufferedSource.e() & 65535;
        int iE6 = realBufferedSource.e() & 65535;
        realBufferedSource.skip(8L);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        longRef3.f = ((long) realBufferedSource.c()) & 4294967295L;
        String strF = realBufferedSource.f(iE4);
        if (StringsKt.n(strF, (char) 0)) {
            y5.j("bad zip: filename contains 0x00");
            return null;
        }
        long j = longRef2.f == 4294967295L ? 8L : 0L;
        if (longRef.f == 4294967295L) {
            j += 8;
        }
        if (longRef3.f == 4294967295L) {
            j += 8;
        }
        final long j2 = j;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        e(realBufferedSource, iE5, new Function2() { // from class: ae
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) throws IOException {
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                RealBufferedSource realBufferedSource2 = realBufferedSource;
                if (iIntValue == 1) {
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (booleanRef2.f) {
                        y5.j("bad zip: zip64 extra repeated");
                        return null;
                    }
                    booleanRef2.f = true;
                    if (jLongValue < j2) {
                        y5.j("bad zip: zip64 extra too short");
                        return null;
                    }
                    Ref.LongRef longRef4 = longRef2;
                    long jD = longRef4.f;
                    if (jD == 4294967295L) {
                        jD = realBufferedSource2.d();
                    }
                    longRef4.f = jD;
                    Ref.LongRef longRef5 = longRef;
                    longRef5.f = longRef5.f == 4294967295L ? realBufferedSource2.d() : 0L;
                    Ref.LongRef longRef6 = longRef3;
                    longRef6.f = longRef6.f == 4294967295L ? realBufferedSource2.d() : 0L;
                } else if (iIntValue == 10) {
                    if (jLongValue < 4) {
                        y5.j("bad zip: NTFS extra too short");
                        return null;
                    }
                    realBufferedSource2.skip(4L);
                    ZipFilesKt.e(realBufferedSource2, (int) (jLongValue - 4), new zd(objectRef, realBufferedSource2, objectRef2, objectRef3));
                }
                return Unit.a;
            }
        });
        if (j2 > 0 && !booleanRef.f) {
            y5.j("bad zip: zip64 extra required but absent");
            return null;
        }
        String strF2 = realBufferedSource.f(iE6);
        String str = Path.g;
        return new ZipEntry(Path.Companion.a("/", false).h(strF), StringsKt.t(strF, "/", false), strF2, jC, longRef.f, longRef2.f, iE, longRef3.f, iE3, iE2, (Long) objectRef.f, (Long) objectRef2.f, (Long) objectRef3.f, 57344);
    }

    public static final void e(RealBufferedSource realBufferedSource, int i, Function2 function2) throws IOException {
        Buffer buffer = realBufferedSource.g;
        long j = i;
        while (j != 0) {
            if (j < 4) {
                y5.j("bad zip: truncated header in extra field");
                return;
            }
            int iE = realBufferedSource.e() & 65535;
            long jE = ((long) realBufferedSource.e()) & 65535;
            long j2 = j - 4;
            if (j2 < jE) {
                y5.j("bad zip: truncated value in extra field");
                return;
            }
            realBufferedSource.z(jE);
            long j3 = buffer.g;
            function2.invoke(Integer.valueOf(iE), Long.valueOf(jE));
            long j4 = (buffer.g + jE) - j3;
            if (j4 < 0) {
                y5.j(wa.e(iE, "unsupported zip: too many bytes processed for "));
                return;
            } else {
                if (j4 > 0) {
                    buffer.skip(j4);
                }
                j = j2 - jE;
            }
        }
    }

    public static final ZipEntry f(RealBufferedSource realBufferedSource, ZipEntry zipEntry) {
        int iC = realBufferedSource.c();
        if (iC != 67324752) {
            throw new IOException("bad zip: expected " + b(67324752) + " but was " + b(iC));
        }
        realBufferedSource.skip(2L);
        short sE = realBufferedSource.e();
        int i = sE & 65535;
        if ((sE & 1) != 0) {
            y5.j("unsupported zip: general purpose bit flag=".concat(b(i)));
            return null;
        }
        realBufferedSource.skip(18L);
        long jE = ((long) realBufferedSource.e()) & 65535;
        int iE = realBufferedSource.e() & 65535;
        realBufferedSource.skip(jE);
        if (zipEntry == null) {
            realBufferedSource.skip(iE);
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        e(realBufferedSource, iE, new zd(realBufferedSource, objectRef, objectRef2, objectRef3));
        return new ZipEntry(zipEntry.a, zipEntry.b, zipEntry.c, zipEntry.d, zipEntry.e, zipEntry.f, zipEntry.g, zipEntry.h, zipEntry.i, zipEntry.j, zipEntry.k, zipEntry.l, zipEntry.m, (Integer) objectRef.f, (Integer) objectRef2.f, (Integer) objectRef3.f);
    }
}
