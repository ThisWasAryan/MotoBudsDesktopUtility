package kotlinx.datetime.internal.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.yb;
import kotlin.Metadata;
import kotlinx.datetime.internal.format.formatter.FormatterStructure;
import kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter;
import kotlinx.datetime.internal.format.formatter.UnsignedIntFormatterStructure;
import kotlinx.datetime.internal.format.parser.ParserOperationKt;
import kotlinx.datetime.internal.format.parser.ParserStructure;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/internal/format/UnsignedIntFieldFormatDirective;", "Target", "Lkotlinx/datetime/internal/format/FieldFormatDirective;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public abstract class UnsignedIntFieldFormatDirective<Target> implements FieldFormatDirective<Target> {
    public final UnsignedFieldSpec a;
    public final int b;
    public final Integer c;
    public final int d;

    public UnsignedIntFieldFormatDirective(UnsignedFieldSpec unsignedFieldSpec, int i, Integer num) {
        unsignedFieldSpec.getClass();
        this.a = unsignedFieldSpec;
        this.b = i;
        this.c = num;
        int i2 = unsignedFieldSpec.g;
        this.d = i2;
        if (i < 0) {
            j.v(e3.j("The minimum number of digits (", i, ") is negative"));
            throw null;
        }
        if (i2 < i) {
            yb.m("The maximum number of digits (", i2, ") is less than the minimum number of digits (", i, 41);
            throw null;
        }
        if (num == null || num.intValue() > i) {
            return;
        }
        throw new IllegalArgumentException(("The space padding (" + num + ") should be more than the minimum number of digits (" + i + ')').toString());
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public final FormatterStructure a() {
        UnsignedIntFormatterStructure unsignedIntFormatterStructure = new UnsignedIntFormatterStructure(this.b, new UnsignedIntFieldFormatDirective$formatter$formatter$1(1, this.a.a, Accessor.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0));
        return this.c != null ? new SpacePaddedFormatter(unsignedIntFormatterStructure) : unsignedIntFormatterStructure;
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public final ParserStructure b() {
        Integer numValueOf = Integer.valueOf(this.b);
        Integer numValueOf2 = Integer.valueOf(this.d);
        UnsignedFieldSpec unsignedFieldSpec = this.a;
        return ParserOperationKt.a(numValueOf, numValueOf2, this.c, unsignedFieldSpec.a, unsignedFieldSpec.d, false);
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public final /* bridge */ /* synthetic */ FieldSpec c() {
        return this.a;
    }
}
