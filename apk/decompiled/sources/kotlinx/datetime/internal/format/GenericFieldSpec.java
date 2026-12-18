package kotlinx.datetime.internal.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlinx.datetime.internal.DecimalFraction;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/datetime/internal/format/GenericFieldSpec;", "Target", "Type", "Lkotlinx/datetime/internal/format/AbstractFieldSpec;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class GenericFieldSpec<Target, Type> extends AbstractFieldSpec<Target, Type> {
    public final PropertyAccessor a;
    public final String b;
    public final Object c;

    public GenericFieldSpec(PropertyAccessor propertyAccessor, DecimalFraction decimalFraction, int i) {
        String name = propertyAccessor.a.getName();
        decimalFraction = (i & 4) != 0 ? null : decimalFraction;
        name.getClass();
        this.a = propertyAccessor;
        this.b = name;
        this.c = decimalFraction;
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Object getC() {
        return this.c;
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec
    public final Accessor b() {
        return this.a;
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec
    /* JADX INFO: renamed from: c */
    public final FieldSign getF() {
        return null;
    }

    @Override // kotlinx.datetime.internal.format.FieldSpec
    /* JADX INFO: renamed from: getName, reason: from getter */
    public final String getB() {
        return this.b;
    }
}
