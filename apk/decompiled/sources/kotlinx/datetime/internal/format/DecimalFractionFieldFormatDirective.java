package kotlinx.datetime.internal.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure;
import kotlinx.datetime.internal.format.formatter.FormatterStructure;
import kotlinx.datetime.internal.format.parser.FractionPartConsumer;
import kotlinx.datetime.internal.format.parser.NumberSpanParserOperation;
import kotlinx.datetime.internal.format.parser.ParserStructure;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/DecimalFractionFieldFormatDirective;", "Target", "Lkotlinx/datetime/internal/format/FieldFormatDirective;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public abstract class DecimalFractionFieldFormatDirective<Target> implements FieldFormatDirective<Target> {
    public final FieldSpec a;
    public final int b;
    public final int c;
    public final List d;

    public DecimalFractionFieldFormatDirective(FieldSpec fieldSpec, int i, int i2, List list) {
        fieldSpec.getClass();
        this.a = fieldSpec;
        this.b = i;
        this.c = i2;
        this.d = list;
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public final FormatterStructure a() {
        return new DecimalFractionFormatterStructure(new DecimalFractionFieldFormatDirective$formatter$1(1, this.a.b(), Accessor.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0), this.b, this.c, this.d);
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public final ParserStructure b() {
        Integer numValueOf = Integer.valueOf(this.b);
        Integer numValueOf2 = Integer.valueOf(this.c);
        FieldSpec fieldSpec = this.a;
        return new ParserStructure(CollectionsKt.G(new NumberSpanParserOperation(CollectionsKt.G(new FractionPartConsumer(numValueOf, numValueOf2, fieldSpec.b(), fieldSpec.getB())))), EmptyList.f);
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    /* JADX INFO: renamed from: c, reason: from getter */
    public final FieldSpec getA() {
        return this.a;
    }
}
