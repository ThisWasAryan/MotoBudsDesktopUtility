package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "", "", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Immutable
@SourceDebugExtension
public final class SnapshotIdSet implements Iterable<Integer>, KMappedMarker {
    public static final SnapshotIdSet j = new SnapshotIdSet(0, 0, 0, null);
    public final long f;
    public final long g;
    public final int h;
    public final int[] i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotIdSet$Companion;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", l = {295, 300, 307}, m = "invokeSuspend")
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Integer>, Continuation<? super Unit>, Object> {
        public int[] h;
        public int i;
        public int j;
        public int k;
        public /* synthetic */ Object l;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = SnapshotIdSet.this.new AnonymousClass1(continuation);
            anonymousClass1.l = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        /* JADX WARN: Code duplicated, block: B:24:0x007f  */
        /* JADX WARN: Code duplicated, block: B:27:0x0095  */
        /* JADX WARN: Code duplicated, block: B:30:0x009a  */
        /* JADX WARN: Code duplicated, block: B:32:0x009e  */
        /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007d -> B:26:0x0093). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00bc -> B:37:0x00bd). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x0095
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                r23 = this;
                r0 = r23
                androidx.compose.runtime.snapshots.SnapshotIdSet r1 = androidx.compose.runtime.snapshots.SnapshotIdSet.this
                long r2 = r1.f
                int r4 = r1.h
                long r5 = r1.g
                kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                int r8 = r0.k
                r9 = 0
                r12 = 3
                r13 = 2
                r14 = 64
                r16 = 0
                r18 = 1
                r10 = 1
                if (r8 == 0) goto L4a
                if (r8 == r10) goto L3b
                if (r8 == r13) goto L31
                if (r8 != r12) goto L2b
                int r1 = r0.i
                java.lang.Object r5 = r0.l
                kotlin.sequences.SequenceScope r5 = (kotlin.sequences.SequenceScope) r5
                kotlin.ResultKt.b(r24)
                goto Lbd
            L2b:
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j.m(r0)
                return r9
            L31:
                int r1 = r0.i
                java.lang.Object r8 = r0.l
                kotlin.sequences.SequenceScope r8 = (kotlin.sequences.SequenceScope) r8
                kotlin.ResultKt.b(r24)
                goto L93
            L3b:
                int r1 = r0.j
                int r8 = r0.i
                int[] r11 = r0.h
                java.lang.Object r15 = r0.l
                kotlin.sequences.SequenceScope r15 = (kotlin.sequences.SequenceScope) r15
                kotlin.ResultKt.b(r24)
                int r8 = r8 + r10
                goto L58
            L4a:
                kotlin.ResultKt.b(r24)
                java.lang.Object r8 = r0.l
                r15 = r8
                kotlin.sequences.SequenceScope r15 = (kotlin.sequences.SequenceScope) r15
                int[] r11 = r1.i
                if (r11 == 0) goto L6f
                int r1 = r11.length
                r8 = 0
            L58:
                if (r8 >= r1) goto L6f
                r2 = r11[r8]
                java.lang.Integer r3 = new java.lang.Integer
                r3.<init>(r2)
                r0.l = r15
                r0.h = r11
                r0.i = r8
                r0.j = r1
                r0.k = r10
                r15.a(r3, r0)
                return r7
            L6f:
                int r1 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
                if (r1 == 0) goto L96
                r8 = r15
                r1 = 0
            L75:
                if (r1 >= r14) goto L95
                long r21 = r18 << r1
                long r21 = r5 & r21
                int r11 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
                if (r11 == 0) goto L93
                int r4 = r4 + r1
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r4)
                r0.l = r8
                r0.h = r9
                r0.i = r1
                r0.k = r13
                r8.a(r2, r0)
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                return r7
            L93:
                int r1 = r1 + r10
                goto L75
            L95:
                r15 = r8
            L96:
                int r1 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
                if (r1 == 0) goto Lc0
                r5 = r15
                r15 = 0
            L9c:
                if (r15 >= r14) goto Lc0
                long r20 = r18 << r15
                long r20 = r2 & r20
                int r1 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
                if (r1 == 0) goto Lbc
                int r1 = r15 + 64
                int r1 = r1 + r4
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r1)
                r0.l = r5
                r0.h = r9
                r0.i = r15
                r0.k = r12
                r5.a(r2, r0)
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
                return r7
            Lbc:
                r1 = r15
            Lbd:
                int r15 = r1 + 1
                goto L9c
            Lc0:
                kotlin.Unit r0 = kotlin.Unit.a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotIdSet.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public SnapshotIdSet(long j2, long j3, int i, int[] iArr) {
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = iArr;
    }

    public final SnapshotIdSet b(SnapshotIdSet snapshotIdSet) {
        SnapshotIdSet snapshotIdSet2 = j;
        if (snapshotIdSet == snapshotIdSet2) {
            return this;
        }
        if (this == snapshotIdSet2) {
            return snapshotIdSet2;
        }
        int i = snapshotIdSet.h;
        int i2 = this.h;
        if (i == i2) {
            int[] iArr = snapshotIdSet.i;
            int[] iArr2 = this.i;
            if (iArr == iArr2) {
                return new SnapshotIdSet((~snapshotIdSet.f) & this.f, (~snapshotIdSet.g) & this.g, i2, iArr2);
            }
        }
        Iterator<Integer> it = snapshotIdSet.iterator();
        while (it.hasNext()) {
            this = this.c(it.next().intValue());
        }
        return this;
    }

    public final SnapshotIdSet c(int i) {
        int[] iArr;
        int iB;
        int i2 = this.h;
        int i3 = i - i2;
        if (i3 >= 0 && i3 < 64) {
            long j2 = 1 << i3;
            long j3 = this.g;
            if ((j3 & j2) != 0) {
                return new SnapshotIdSet(this.f, j3 & (~j2), i2, this.i);
            }
        } else if (i3 >= 64 && i3 < 128) {
            long j4 = 1 << (i3 - 64);
            long j5 = this.f;
            if ((j5 & j4) != 0) {
                return new SnapshotIdSet((~j4) & j5, this.g, i2, this.i);
            }
        } else if (i3 < 0 && (iArr = this.i) != null && (iB = SnapshotIdSetKt.b(iArr, i)) >= 0) {
            int length = iArr.length;
            int i4 = length - 1;
            if (i4 == 0) {
                return new SnapshotIdSet(this.f, this.g, this.h, null);
            }
            int[] iArr2 = new int[i4];
            if (iB > 0) {
                ArraysKt.l(0, 0, iB, iArr, iArr2);
            }
            if (iB < i4) {
                ArraysKt.l(iB, iB + 1, length, iArr, iArr2);
            }
            return new SnapshotIdSet(this.f, this.g, this.h, iArr2);
        }
        return this;
    }

    public final boolean e(int i) {
        int[] iArr;
        int i2 = i - this.h;
        if (i2 >= 0 && i2 < 64) {
            return (this.g & (1 << i2)) != 0;
        }
        if (i2 < 64 || i2 >= 128) {
            return i2 <= 0 && (iArr = this.i) != null && SnapshotIdSetKt.b(iArr, i) >= 0;
        }
        return (this.f & (1 << (i2 - 64))) != 0;
    }

    public final SnapshotIdSet g(SnapshotIdSet snapshotIdSet) {
        SnapshotIdSet snapshotIdSet2 = j;
        if (snapshotIdSet == snapshotIdSet2) {
            return this;
        }
        if (this == snapshotIdSet2) {
            return snapshotIdSet;
        }
        int i = snapshotIdSet.h;
        int i2 = this.h;
        if (i == i2) {
            int[] iArr = snapshotIdSet.i;
            int[] iArr2 = this.i;
            if (iArr == iArr2) {
                return new SnapshotIdSet(this.f | snapshotIdSet.f, this.g | snapshotIdSet.g, i2, iArr2);
            }
        }
        if (this.i == null) {
            Iterator<Integer> it = iterator();
            while (it.hasNext()) {
                snapshotIdSet = snapshotIdSet.h(it.next().intValue());
            }
            return snapshotIdSet;
        }
        Iterator<Integer> it2 = snapshotIdSet.iterator();
        while (it2.hasNext()) {
            this = this.h(it2.next().intValue());
        }
        return this;
    }

    public final SnapshotIdSet h(int i) {
        int i2;
        long j2;
        int i3 = this.h;
        int i4 = i - i3;
        long j3 = this.f;
        long j4 = this.g;
        int[] iArr = this.i;
        if (i4 >= 0 && i4 < 64) {
            long j5 = 1 << i4;
            if ((j4 & j5) == 0) {
                return new SnapshotIdSet(j3, j4 | j5, i3, iArr);
            }
        } else if (i4 >= 64 && i4 < 128) {
            long j6 = 1 << (i4 - 64);
            if ((j3 & j6) == 0) {
                return new SnapshotIdSet(j6 | j3, j4, i3, iArr);
            }
        } else if (i4 < 128) {
            if (iArr == null) {
                return new SnapshotIdSet(j3, j4, i3, new int[]{i});
            }
            int iB = SnapshotIdSetKt.b(iArr, i);
            if (iB < 0) {
                int i5 = -(iB + 1);
                int length = iArr.length;
                int[] iArr2 = new int[length + 1];
                ArraysKt.l(0, 0, i5, iArr, iArr2);
                ArraysKt.l(i5 + 1, i5, length, iArr, iArr2);
                iArr2[i5] = i;
                return new SnapshotIdSet(this.f, this.g, this.h, iArr2);
            }
        } else if (!e(i)) {
            int i6 = ((i + 1) / 64) * 64;
            int i7 = this.h;
            ArrayList arrayList = null;
            long j7 = j3;
            while (true) {
                if (i7 >= i6) {
                    i2 = i7;
                    j2 = j4;
                    break;
                }
                if (j4 != 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        if (iArr != null) {
                            for (int i8 : iArr) {
                                arrayList.add(Integer.valueOf(i8));
                            }
                        }
                    }
                    for (int i9 = 0; i9 < 64; i9++) {
                        if ((j4 & (1 << i9)) != 0) {
                            arrayList.add(Integer.valueOf(i9 + i7));
                        }
                    }
                }
                if (j7 == 0) {
                    i2 = i6;
                    j2 = 0;
                    break;
                }
                i7 += 64;
                j4 = j7;
                j7 = 0;
            }
            return new SnapshotIdSet(j7, j2, i2, arrayList != null ? CollectionsKt.j0(arrayList) : iArr).h(i);
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator<Integer> iterator() {
        return SequencesKt.h(new AnonymousClass1(null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(CollectionsKt.o(this, 10));
        Iterator<Integer> it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
