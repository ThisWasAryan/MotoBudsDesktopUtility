package kotlinx.datetime.internal.format.parser;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/datetime/internal/format/parser/StringSetParserOperation;", "Output", "Lkotlinx/datetime/internal/format/parser/ParserOperation;", "TrieNode", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class StringSetParserOperation<Output> implements ParserOperation<Output> {
    public final AssignableField a;
    public final String b;
    public final TrieNode c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/datetime/internal/format/parser/StringSetParserOperation$TrieNode;", "", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class TrieNode {
        public final List a = new ArrayList();
        public boolean b = false;
    }

    public StringSetParserOperation(Collection collection, AssignableField assignableField, String str) {
        assignableField.getClass();
        str.getClass();
        this.a = assignableField;
        this.b = str;
        this.c = new TrieNode();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2.length() <= 0) {
                h9.w(this.b, "Found an empty string in ");
                throw null;
            }
            TrieNode trieNode = this.c;
            int length = str2.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str2.charAt(i);
                List list = trieNode.a;
                final String strValueOf = String.valueOf(cCharAt);
                int iL = CollectionsKt.l(list, list.size(), new Function1<Pair<? extends String, ? extends TrieNode>, Integer>() { // from class: kotlinx.datetime.internal.format.parser.StringSetParserOperation$special$$inlined$binarySearchBy$default$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj) {
                        return Integer.valueOf(ComparisonsKt.a((String) ((Pair) obj).f, strValueOf));
                    }
                });
                if (iL < 0) {
                    TrieNode trieNode2 = new TrieNode();
                    list.add((-iL) - 1, new Pair(String.valueOf(cCharAt), trieNode2));
                    trieNode = trieNode2;
                } else {
                    trieNode = (TrieNode) ((Pair) list.get(iL)).g;
                }
            }
            if (trieNode.b) {
                j.v(l.k("The string '", str2, "' was passed several times"));
                throw null;
            }
            trieNode.b = true;
        }
        b(this.c);
    }

    public static final void b(TrieNode trieNode) {
        List<Pair> list = trieNode.a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b((TrieNode) ((Pair) it.next()).g);
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : list) {
            String str = (String) pair.f;
            TrieNode trieNode2 = (TrieNode) pair.g;
            boolean z = trieNode2.b;
            List list2 = trieNode2.a;
            if (z || list2.size() != 1) {
                arrayList.add(new Pair(str, trieNode2));
            } else {
                Pair pair2 = (Pair) CollectionsKt.W(list2);
                String str2 = (String) pair2.f;
                arrayList.add(new Pair(str + str2, (TrieNode) pair2.g));
            }
        }
        list.clear();
        list.addAll(CollectionsKt.b0(arrayList, new StringSetParserOperation$_init_$reduceTrie$$inlined$sortedBy$1()));
    }

    @Override // kotlinx.datetime.internal.format.parser.ParserOperation
    public final Object a(Copyable copyable, final String str, final int i) {
        String str2;
        TrieNode trieNode;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f = i;
        TrieNode trieNode2 = this.c;
        Integer numValueOf = null;
        loop0: while (intRef.f <= str.length()) {
            if (trieNode2.b) {
                numValueOf = Integer.valueOf(intRef.f);
            }
            Iterator it = trieNode2.a.iterator();
            do {
                if (!it.hasNext()) {
                    break loop0;
                }
                Pair pair = (Pair) it.next();
                str2 = (String) pair.f;
                trieNode = (TrieNode) pair.g;
            } while (!StringsKt.R(str, intRef.f, str2, false));
            intRef.f = str2.length() + intRef.f;
            trieNode2 = trieNode;
        }
        if (numValueOf == null) {
            return new ParseError(i, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.StringSetParserOperation$consume$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "Expected " + this.g.b + " but got " + str.subSequence(i, intRef.f).toString();
                }
            });
        }
        final String string = str.subSequence(i, numValueOf.intValue()).toString();
        final AssignableField assignableField = this.a;
        final Object objC = assignableField.c(copyable, string);
        return objC == null ? numValueOf : new ParseError(i, new Function0<String>() { // from class: kotlinx.datetime.internal.format.parser.ParserOperationKt$setWithoutReassigning$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "Attempting to assign conflicting values '" + objC + "' and '" + string + "' to field '" + assignableField.getName() + '\'';
            }
        });
    }
}
