package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DateRangePickerDefaults$DateRangePickerHeadline$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ DateRangePickerDefaults g;
    public final /* synthetic */ Long h;
    public final /* synthetic */ Long i;
    public final /* synthetic */ int j;
    public final /* synthetic */ DatePickerFormatter k;
    public final /* synthetic */ Modifier l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateRangePickerDefaults$DateRangePickerHeadline$3(DateRangePickerDefaults dateRangePickerDefaults, Long l, Long l2, int i, DatePickerFormatter datePickerFormatter, Modifier modifier, int i2) {
        super(2);
        this.g = dateRangePickerDefaults;
        this.h = l;
        this.i = l2;
        this.j = i;
        this.k = datePickerFormatter;
        this.l = modifier;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl;
        Modifier modifier;
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(221185);
        ComposerImpl composerImplO = ((Composer) obj).o(-1611069472);
        Long l = this.h;
        int i = (composerImplO.I(l) ? 4 : 2) | iA;
        Long l2 = this.i;
        int i2 = i | (composerImplO.I(l2) ? 32 : 16);
        int i3 = this.j;
        int i4 = i2 | (composerImplO.h(i3) ? 256 : 128);
        DatePickerFormatter datePickerFormatter = this.k;
        int i5 = i4 | (composerImplO.I(datePickerFormatter) ? 2048 : 1024);
        int i6 = 74899 & i5;
        DateRangePickerDefaults dateRangePickerDefaults = this.g;
        Modifier modifier2 = this.l;
        if (i6 == 74898 && composerImplO.r()) {
            composerImplO.v();
            composerImpl = composerImplO;
            modifier = modifier2;
        } else {
            final String strA = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_picker_start_headline, composerImplO);
            final String strA2 = Strings_androidKt.a(com.motorola.motobuds.R.string.m3c_date_range_picker_end_headline, composerImplO);
            ComposableLambdaImpl composableLambdaImplB = ComposableLambdaKt.b(composerImplO, 482821121, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Composer composer = (Composer) obj3;
                    if ((((Number) obj4).intValue() & 3) == 2 && composer.r()) {
                        composer.v();
                    } else {
                        TextKt.b(strA, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 131070);
                    }
                    return Unit.a;
                }
            });
            ComposableLambdaImpl composableLambdaImplB2 = ComposableLambdaKt.b(composerImplO, -1522669758, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Composer composer = (Composer) obj3;
                    if ((((Number) obj4).intValue() & 3) == 2 && composer.r()) {
                        composer.v();
                    } else {
                        TextKt.b(strA2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 131070);
                    }
                    return Unit.a;
                }
            });
            ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$DateRangePickerKt.a;
            composerImpl = composerImplO;
            modifier = modifier2;
            dateRangePickerDefaults.a(l, l2, i3, datePickerFormatter, modifier, strA, strA2, composableLambdaImplB, composableLambdaImplB2, composerImpl, (i5 & 7168) | 918552576 | (i5 & 14) | (i5 & 112) | (i5 & 896) | 24576, 6);
        }
        RecomposeScopeImpl recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new DateRangePickerDefaults$DateRangePickerHeadline$3(dateRangePickerDefaults, l, l2, i3, datePickerFormatter, modifier, iA);
        }
        return Unit.a;
    }
}
