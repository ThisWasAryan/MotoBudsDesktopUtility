package kotlinx.datetime.internal.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.h9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.internal.format.formatter.FormatterStructure;
import kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure;
import kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter;
import kotlinx.datetime.internal.format.parser.NumberSpanParserOperation;
import kotlinx.datetime.internal.format.parser.ParserOperationKt;
import kotlinx.datetime.internal.format.parser.ParserStructure;
import kotlinx.datetime.internal.format.parser.PlainStringParserOperation;
import kotlinx.datetime.internal.format.parser.UnsignedIntConsumer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/SignedIntFieldFormatDirective;", "Target", "Lkotlinx/datetime/internal/format/FieldFormatDirective;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class SignedIntFieldFormatDirective<Target> implements FieldFormatDirective<Target> {
    public final FieldSpec a;
    public final Integer b;
    public final Integer c;

    public SignedIntFieldFormatDirective(FieldSpec fieldSpec, Integer num, Integer num2) {
        fieldSpec.getClass();
        this.a = fieldSpec;
        this.b = num;
        this.c = num2;
        if (num.intValue() >= 0) {
            return;
        }
        h9.j(num, ") is negative", "The minimum number of digits (");
        throw null;
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public final FormatterStructure a() {
        SignedIntFormatterStructure signedIntFormatterStructure = new SignedIntFormatterStructure(this.b.intValue(), new SignedIntFieldFormatDirective$formatter$formatter$1(1, this.a.b(), Accessor.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0));
        return this.c != null ? new SpacePaddedFormatter(signedIntFormatterStructure) : signedIntFormatterStructure;
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public final ParserStructure b() {
        FieldSpec fieldSpec = this.a;
        Accessor accessorB = fieldSpec.b();
        String b = fieldSpec.getB();
        accessorB.getClass();
        b.getClass();
        Integer num = this.b;
        Integer num2 = this.c;
        ArrayList arrayListN = CollectionsKt.N(ParserOperationKt.a(num, null, num2, accessorB, b, true));
        arrayListN.add(ParserOperationKt.a(num, 4, num2, accessorB, b, false));
        List listH = CollectionsKt.H(new PlainStringParserOperation("+"), new NumberSpanParserOperation(CollectionsKt.G(new UnsignedIntConsumer(5, null, accessorB, b, false))));
        EmptyList emptyList = EmptyList.f;
        arrayListN.add(new ParserStructure(listH, emptyList));
        return new ParserStructure(emptyList, arrayListN);
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    /* JADX INFO: renamed from: c, reason: from getter */
    public final FieldSpec getA() {
        return this.a;
    }
}
