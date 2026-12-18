package io.ktor.http.cio.internals;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/http/cio/internals/AsciiCharTree;", "", "T", "Node", "Companion", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AsciiCharTree<T> {
    public final Node a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/internals/AsciiCharTree$Companion;", "", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static AsciiCharTree a(List list, Function1 function1, Function2 function2) {
            T next;
            list.getClass();
            Iterator<T> it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Comparable comparable = (Comparable) function1.i(next);
                    do {
                        T next2 = it.next();
                        Comparable comparable2 = (Comparable) function1.i(next2);
                        if (comparable.compareTo(comparable2) < 0) {
                            next = next2;
                            comparable = comparable2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            if (next == null) {
                j.z("Unable to build char tree from an empty list");
                return null;
            }
            ((Number) function1.i(next)).intValue();
            if (!list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((Number) function1.i(it2.next())).intValue() == 0) {
                        j.x("There should be no empty entries");
                        return null;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            b(arrayList, list, 0, function1, function2);
            arrayList.trimToSize();
            return new AsciiCharTree(new Node((char) 0, EmptyList.f, arrayList));
        }

        public static void b(ArrayList arrayList, List list, int i, Function1 function1, Function2 function2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (T t : list) {
                Character ch = (Character) function2.invoke(t, Integer.valueOf(i));
                ch.getClass();
                Object arrayList2 = linkedHashMap.get(ch);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(ch, arrayList2);
                }
                ((List) arrayList2).add(t);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                char cCharValue = ((Character) entry.getKey()).charValue();
                List list2 = (List) entry.getValue();
                int i2 = i + 1;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (T t2 : list2) {
                    if (((Number) function1.i(t2)).intValue() > i2) {
                        arrayList4.add(t2);
                    }
                }
                b(arrayList3, arrayList4, i2, function1, function2);
                arrayList3.trimToSize();
                ArrayList arrayList5 = new ArrayList();
                for (T t3 : list2) {
                    if (((Number) function1.i(t3)).intValue() == i2) {
                        arrayList5.add(t3);
                    }
                }
                arrayList.add(new Node(cCharValue, arrayList5, arrayList3));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/cio/internals/AsciiCharTree$Node;", "T", "", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Node<T> {
        public final char a;
        public final List b;
        public final ArrayList c;
        public final Node[] d;

        /* JADX WARN: Multi-variable type inference failed */
        public Node(char c, List list, ArrayList arrayList) {
            this.a = c;
            this.b = list;
            this.c = arrayList;
            Node[] nodeArr = new Node[256];
            for (int i = 0; i < 256; i++) {
                ArrayList arrayList2 = this.c;
                int size = arrayList2.size();
                Object obj = null;
                boolean z = false;
                int i2 = 0;
                Object obj2 = null;
                while (true) {
                    if (i2 >= size) {
                        if (!z) {
                            break;
                        }
                        obj = obj2;
                        break;
                    } else {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        if (((Node) obj3).a == i) {
                            if (z) {
                                break;
                            }
                            z = true;
                            obj2 = obj3;
                        }
                    }
                }
                nodeArr[i] = obj;
            }
            this.d = nodeArr;
        }
    }

    public AsciiCharTree(Node node) {
        this.a = node;
    }

    public static List a(AsciiCharTree asciiCharTree, CharArrayBuilder charArrayBuilder, int i, int i2, Function2 function2) {
        asciiCharTree.getClass();
        if (charArrayBuilder.l == 0) {
            j.x("Couldn't search in char tree for empty string");
            return null;
        }
        Node node = asciiCharTree.a;
        while (i < i2) {
            char cCharAt = charArrayBuilder.charAt(i);
            if (((Boolean) function2.invoke(Character.valueOf(cCharAt), Integer.valueOf(cCharAt))).booleanValue()) {
                break;
            }
            node = node.d[cCharAt];
            if (node == null) {
                return EmptyList.f;
            }
            i++;
        }
        return node.b;
    }
}
