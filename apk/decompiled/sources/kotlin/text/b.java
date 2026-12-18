package kotlin.text;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Function2 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0085 A[LOOP:0: B:19:0x0055->B:30:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf A[LOOP:2: B:36:0x0090->B:47:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x002b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x002b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object next;
        String str;
        Pair pair;
        String str2;
        Object next2;
        String str3;
        String str4;
        int i = this.f;
        Object obj3 = this.g;
        switch (i) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                charSequence.getClass();
                int iE = StringsKt__StringsKt.e(charSequence, (char[]) obj3, iIntValue, false);
                if (iE < 0) {
                    return null;
                }
                return new Pair(Integer.valueOf(iE), 1);
            default:
                List list = (List) obj3;
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                charSequence2.getClass();
                if (list.size() == 1) {
                    String str5 = (String) CollectionsKt.W(list);
                    int iZ = StringsKt.z(charSequence2, str5, iIntValue2, false, 4);
                    if (iZ < 0) {
                        pair = null;
                    } else {
                        pair = new Pair(Integer.valueOf(iZ), str5);
                    }
                } else {
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    IntRange intRange = new IntRange(iIntValue2, charSequence2.length(), 1);
                    boolean z = charSequence2 instanceof String;
                    int i2 = intRange.h;
                    int i3 = intRange.g;
                    if (z) {
                        if ((i2 <= 0 || iIntValue2 > i3) && (i2 >= 0 || i3 > iIntValue2)) {
                            pair = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        pair = new Pair(Integer.valueOf(iIntValue2), str3);
                                    } else if (iIntValue2 != i3) {
                                        iIntValue2 += i2;
                                    } else {
                                        pair = null;
                                    }
                                } while (!str4.regionMatches(0, (String) charSequence2, iIntValue2, str4.length()));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    pair = new Pair(Integer.valueOf(iIntValue2), str3);
                                } else if (iIntValue2 != i3) {
                                    iIntValue2 += i2;
                                } else {
                                    pair = null;
                                }
                            }
                        }
                    } else if ((i2 <= 0 || iIntValue2 > i3) && (i2 >= 0 || i3 > iIntValue2)) {
                        pair = null;
                    } else {
                        int i4 = iIntValue2;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    pair = new Pair(Integer.valueOf(i4), str);
                                } else if (i4 != i3) {
                                    i4 += i2;
                                } else {
                                    pair = null;
                                }
                            } while (!StringsKt__StringsKt.g(str2, 0, charSequence2, i4, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                pair = new Pair(Integer.valueOf(i4), str);
                            } else if (i4 != i3) {
                                i4 += i2;
                            } else {
                                pair = null;
                            }
                        }
                    }
                }
                if (pair != null) {
                    return new Pair(pair.f, Integer.valueOf(((String) pair.g).length()));
                }
                return null;
        }
    }
}
