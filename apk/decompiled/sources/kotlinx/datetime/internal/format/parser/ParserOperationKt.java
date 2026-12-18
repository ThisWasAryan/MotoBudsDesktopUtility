package kotlinx.datetime.internal.format.parser;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-datetime"}, k = 2, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ParserOperationKt {
    public static final ParserStructure a(Integer num, Integer num2, Integer num3, AssignableField assignableField, String str, boolean z) {
        int iIntValue;
        EmptyList emptyList;
        assignableField.getClass();
        str.getClass();
        int iIntValue2 = num.intValue() + (z ? 1 : 0);
        if (num2 != null) {
            iIntValue = num2.intValue();
            if (z) {
                iIntValue++;
            }
        } else {
            iIntValue = Integer.MAX_VALUE;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        int iMin = Math.min(iIntValue, iIntValue3);
        if (iIntValue2 >= iMin) {
            return b(z, assignableField, str, iIntValue2, iIntValue);
        }
        ParserStructure parserStructureB = b(z, assignableField, str, iIntValue2, iIntValue2);
        while (true) {
            emptyList = EmptyList.f;
            if (iIntValue2 >= iMin) {
                break;
            }
            iIntValue2++;
            parserStructureB = new ParserStructure(emptyList, CollectionsKt.H(b(z, assignableField, str, iIntValue2, iIntValue2), ParserKt.a(CollectionsKt.H(new ParserStructure(CollectionsKt.G(new PlainStringParserOperation(" ")), emptyList), parserStructureB))));
        }
        if (iIntValue3 > iIntValue) {
            return ParserKt.a(CollectionsKt.H(new ParserStructure(CollectionsKt.G(new PlainStringParserOperation(StringsKt.L(iIntValue3 - iIntValue, " "))), emptyList), parserStructureB));
        }
        return iIntValue3 == iIntValue ? parserStructureB : new ParserStructure(emptyList, CollectionsKt.H(b(z, assignableField, str, iIntValue3 + 1, iIntValue), parserStructureB));
    }

    public static final ParserStructure b(boolean z, AssignableField assignableField, String str, int i, int i2) {
        if (i2 < (z ? 1 : 0) + 1) {
            j.m("Check failed.");
            return null;
        }
        ListBuilder listBuilderR = CollectionsKt.r();
        if (z) {
            listBuilderR.add(new PlainStringParserOperation("-"));
        }
        listBuilderR.add(new NumberSpanParserOperation(CollectionsKt.G(new UnsignedIntConsumer(Integer.valueOf(i - (z ? 1 : 0)), Integer.valueOf(i2 - (z ? 1 : 0)), assignableField, str, z))));
        return new ParserStructure(CollectionsKt.n(listBuilderR), EmptyList.f);
    }
}
