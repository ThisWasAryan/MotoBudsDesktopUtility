package kotlin.sequences;

import defpackage.e3;
import defpackage.j;
import defpackage.qa;
import defpackage.r4;
import defpackage.xb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"kotlin/sequences/SequencesKt__SequenceBuilderKt", "kotlin/sequences/SequencesKt__SequencesJVMKt", "kotlin/sequences/SequencesKt__SequencesKt", "kotlin/sequences/SequencesKt___SequencesJvmKt", "kotlin/sequences/SequencesKt___SequencesKt"}, k = 4, mv = {2, 3, 0}, xi = 49)
public final class SequencesKt extends SequencesKt___SequencesKt {
    public static ConstrainedOnceSequence a(final Iterator it) {
        it.getClass();
        return new ConstrainedOnceSequence(new Sequence<Object>() { // from class: kotlin.sequences.SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            /* JADX INFO: renamed from: iterator, reason: from getter */
            public final Iterator getA() {
                return it;
            }
        });
    }

    public static FilteringSequence c(TransformingSequence transformingSequence) {
        return new FilteringSequence(transformingSequence, false, new xb(8));
    }

    public static Object d(Sequence sequence) {
        Iterator it = sequence.getA();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static ConstrainedOnceSequence e(Function0 function0) {
        return new ConstrainedOnceSequence(new GeneratorSequence(function0, new r4(2, function0)));
    }

    public static Sequence f(Object obj, Function1 function1) {
        return obj == null ? EmptySequence.a : new GeneratorSequence(new qa(12, obj), function1);
    }

    public static Sequence g(a aVar, Function1 function1) {
        return new GeneratorSequence(aVar, function1);
    }

    public static Iterator h(Function2 function2) {
        SequenceBuilderIterator sequenceBuilderIterator = new SequenceBuilderIterator();
        sequenceBuilderIterator.i = IntrinsicsKt.a(sequenceBuilderIterator, sequenceBuilderIterator, function2);
        return sequenceBuilderIterator;
    }

    public static String i(Sequence sequence, String str) {
        sequence.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : sequence) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            StringsKt.k(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static Object j(Sequence sequence) {
        Iterator it = sequence.getA();
        if (!it.hasNext()) {
            j.z("Sequence is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Sequence k(SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1, int i) {
        if (i < 0) {
            j.v(e3.j("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return EmptySequence.a;
        }
        return sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 instanceof DropTakeSequence ? ((DropTakeSequence) sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1).a(i) : new TakeSequence(sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1, i);
    }

    public static List l(Sequence sequence) {
        sequence.getClass();
        Iterator it = sequence.getA();
        if (!it.hasNext()) {
            return EmptyList.f;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return CollectionsKt.G(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
