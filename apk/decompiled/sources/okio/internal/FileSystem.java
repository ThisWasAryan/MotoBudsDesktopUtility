package okio.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;
import okio.Path;

/* JADX INFO: renamed from: okio.internal.-FileSystem, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"okio"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
@JvmName
@SourceDebugExtension
public final class FileSystem {
    /* JADX WARN: Code duplicated, block: B:45:0x00bf A[Catch: all -> 0x00e4, TRY_LEAVE, TryCatch #2 {all -> 0x00e4, blocks: (B:43:0x00b9, B:45:0x00bf), top: B:65:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00df A[LOOP:0: B:65:0x00b9->B:48:0x00df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:60:0x0111 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object a(SequenceScope sequenceScope, okio.FileSystem fileSystem, ArrayDeque arrayDeque, Path path, boolean z, BaseContinuationImpl baseContinuationImpl) throws Throwable {
        FileSystem$collectRecursively$1 fileSystem$collectRecursively$1;
        okio.FileSystem fileSystem2;
        SequenceScope sequenceScope2;
        boolean z2;
        ArrayDeque arrayDeque2;
        Path pathB;
        ArrayDeque arrayDeque3;
        ArrayDeque arrayDeque4;
        okio.FileSystem fileSystem3;
        SequenceScope sequenceScope3;
        Path path2;
        Iterator it;
        Path path3;
        boolean z3;
        FileSystem$collectRecursively$1 fileSystem$collectRecursively$2;
        Path path4 = path;
        if (baseContinuationImpl instanceof FileSystem$collectRecursively$1) {
            fileSystem$collectRecursively$1 = (FileSystem$collectRecursively$1) baseContinuationImpl;
            int i = fileSystem$collectRecursively$1.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                fileSystem$collectRecursively$1.p = i - Integer.MIN_VALUE;
            } else {
                fileSystem$collectRecursively$1 = new FileSystem$collectRecursively$1(baseContinuationImpl);
            }
        } else {
            fileSystem$collectRecursively$1 = new FileSystem$collectRecursively$1(baseContinuationImpl);
        }
        Object obj = fileSystem$collectRecursively$1.o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = fileSystem$collectRecursively$1.p;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (!z) {
                fileSystem$collectRecursively$1.i = sequenceScope;
                fileSystem$collectRecursively$1.j = fileSystem;
                fileSystem$collectRecursively$1.k = arrayDeque;
                fileSystem$collectRecursively$1.l = path4;
                fileSystem$collectRecursively$1.n = z;
                fileSystem$collectRecursively$1.p = 1;
                sequenceScope.a(path4, fileSystem$collectRecursively$1);
                return coroutineSingletons;
            }
            fileSystem2 = fileSystem;
            sequenceScope2 = sequenceScope;
            z2 = z;
            arrayDeque2 = arrayDeque;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        ResultKt.b(obj);
                        return unit;
                    }
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z2 = fileSystem$collectRecursively$1.n;
                it = fileSystem$collectRecursively$1.m;
                path2 = fileSystem$collectRecursively$1.l;
                arrayDeque3 = fileSystem$collectRecursively$1.k;
                okio.FileSystem fileSystem4 = fileSystem$collectRecursively$1.j;
                sequenceScope3 = fileSystem$collectRecursively$1.i;
                try {
                    ResultKt.b(obj);
                    arrayDeque4 = arrayDeque3;
                    fileSystem3 = fileSystem4;
                    while (it.hasNext()) {
                        try {
                            path3 = (Path) it.next();
                            fileSystem$collectRecursively$1.i = sequenceScope3;
                            fileSystem$collectRecursively$1.j = fileSystem3;
                            fileSystem$collectRecursively$1.k = arrayDeque4;
                            fileSystem$collectRecursively$1.l = path2;
                            fileSystem$collectRecursively$1.m = it;
                            fileSystem$collectRecursively$1.n = z2;
                            fileSystem$collectRecursively$1.p = 2;
                            z3 = z2;
                            fileSystem$collectRecursively$2 = fileSystem$collectRecursively$1;
                            if (a(sequenceScope3, fileSystem3, arrayDeque4, path3, z3, fileSystem$collectRecursively$2) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            z2 = z3;
                            fileSystem$collectRecursively$1 = fileSystem$collectRecursively$2;
                        } catch (Throwable th) {
                            th = th;
                            arrayDeque3 = arrayDeque4;
                            arrayDeque3.removeLast();
                            throw th;
                        }
                    }
                    arrayDeque4.removeLast();
                    path4 = path2;
                    sequenceScope2 = sequenceScope3;
                    if (z2) {
                        return unit;
                    }
                    fileSystem$collectRecursively$1.i = null;
                    fileSystem$collectRecursively$1.j = null;
                    fileSystem$collectRecursively$1.k = null;
                    fileSystem$collectRecursively$1.l = null;
                    fileSystem$collectRecursively$1.m = null;
                    fileSystem$collectRecursively$1.p = 3;
                    sequenceScope2.a(path4, fileSystem$collectRecursively$1);
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f;
                    return coroutineSingletons;
                } catch (Throwable th2) {
                    th = th2;
                    arrayDeque3.removeLast();
                    throw th;
                }
            }
            z2 = fileSystem$collectRecursively$1.n;
            path4 = fileSystem$collectRecursively$1.l;
            arrayDeque2 = fileSystem$collectRecursively$1.k;
            okio.FileSystem fileSystem5 = fileSystem$collectRecursively$1.j;
            sequenceScope2 = fileSystem$collectRecursively$1.i;
            ResultKt.b(obj);
            fileSystem2 = fileSystem5;
        }
        List listS = fileSystem2.s(path4);
        if (listS == null) {
            listS = EmptyList.f;
        }
        if (!listS.isEmpty()) {
            Path path5 = path4;
            int i3 = 0;
            while (true) {
                Path path6 = fileSystem2.F(path5).c;
                if (path6 == null) {
                    pathB = null;
                } else {
                    Path pathD = path5.d();
                    pathD.getClass();
                    pathB = Path.b(pathD, path6, false);
                }
                if (pathB == null) {
                    break;
                }
                i3++;
                path5 = pathB;
            }
            if (i3 == 0) {
                arrayDeque2.addLast(path5);
                try {
                    arrayDeque4 = arrayDeque2;
                    fileSystem3 = fileSystem2;
                    sequenceScope3 = sequenceScope2;
                    path2 = path4;
                    it = listS.iterator();
                    while (it.hasNext()) {
                        path3 = (Path) it.next();
                        fileSystem$collectRecursively$1.i = sequenceScope3;
                        fileSystem$collectRecursively$1.j = fileSystem3;
                        fileSystem$collectRecursively$1.k = arrayDeque4;
                        fileSystem$collectRecursively$1.l = path2;
                        fileSystem$collectRecursively$1.m = it;
                        fileSystem$collectRecursively$1.n = z2;
                        fileSystem$collectRecursively$1.p = 2;
                        z3 = z2;
                        fileSystem$collectRecursively$2 = fileSystem$collectRecursively$1;
                        if (a(sequenceScope3, fileSystem3, arrayDeque4, path3, z3, fileSystem$collectRecursively$2) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        z2 = z3;
                        fileSystem$collectRecursively$1 = fileSystem$collectRecursively$2;
                    }
                    arrayDeque4.removeLast();
                    path4 = path2;
                    sequenceScope2 = sequenceScope3;
                } catch (Throwable th3) {
                    th = th3;
                    arrayDeque3 = arrayDeque2;
                    arrayDeque3.removeLast();
                    throw th;
                }
            }
        }
        if (z2) {
            return unit;
        }
        fileSystem$collectRecursively$1.i = null;
        fileSystem$collectRecursively$1.j = null;
        fileSystem$collectRecursively$1.k = null;
        fileSystem$collectRecursively$1.l = null;
        fileSystem$collectRecursively$1.m = null;
        fileSystem$collectRecursively$1.p = 3;
        sequenceScope2.a(path4, fileSystem$collectRecursively$1);
        CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.f;
        return coroutineSingletons;
    }

    public static final void b(okio.FileSystem fileSystem, Path path) {
        fileSystem.getClass();
        Iterator itH = SequencesKt.h(new FileSystem$commonDeleteRecursively$sequence$1(null, fileSystem, path));
        while (itH.hasNext()) {
            fileSystem.g((Path) itH.next(), false);
        }
    }

    public static final SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 c(okio.FileSystem fileSystem, Path path) {
        return new SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1(new FileSystem$commonListRecursively$1(null, fileSystem, path));
    }
}
