package kotlinx.datetime.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.datetime.format.AbstractDateTimeFormatBuilder;
import kotlinx.datetime.internal.format.AlternativesParsingFormatStructure;
import kotlinx.datetime.internal.format.AppendableFormatStructure;
import kotlinx.datetime.internal.format.CachedFormatStructure;
import kotlinx.datetime.internal.format.ConcatenatedFormatStructure;
import kotlinx.datetime.internal.format.ConstantFormatStructure;
import kotlinx.datetime.internal.format.OptionalFormatStructure;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u00020\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/datetime/format/AbstractDateTimeFormatBuilder;", "Target", "ActualSelf", "Lkotlinx/datetime/format/DateTimeFormatBuilder;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public interface AbstractDateTimeFormatBuilder<Target, ActualSelf extends AbstractDateTimeFormatBuilder<Target, ActualSelf>> extends DateTimeFormatBuilder {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class DefaultImpls {
        public static void a(AbstractDateTimeFormatBuilder abstractDateTimeFormatBuilder, Function1[] function1Arr, Function1 function1) {
            ArrayList arrayList = new ArrayList(function1Arr.length);
            for (Function1 function2 : function1Arr) {
                AbstractDateTimeFormatBuilder abstractDateTimeFormatBuilderU = abstractDateTimeFormatBuilder.u();
                function2.i(abstractDateTimeFormatBuilderU);
                arrayList.add(new ConcatenatedFormatStructure(abstractDateTimeFormatBuilderU.getA().a));
            }
            AbstractDateTimeFormatBuilder abstractDateTimeFormatBuilderU2 = abstractDateTimeFormatBuilder.u();
            function1.i(abstractDateTimeFormatBuilderU2);
            abstractDateTimeFormatBuilder.getA().a(new AlternativesParsingFormatStructure(new ConcatenatedFormatStructure(abstractDateTimeFormatBuilderU2.getA().a), arrayList));
        }

        public static void b(AbstractDateTimeFormatBuilder abstractDateTimeFormatBuilder, String str, Function1 function1) {
            AppendableFormatStructure a = abstractDateTimeFormatBuilder.getA();
            AbstractDateTimeFormatBuilder abstractDateTimeFormatBuilderU = abstractDateTimeFormatBuilder.u();
            function1.i(abstractDateTimeFormatBuilderU);
            a.a(new OptionalFormatStructure(str, new ConcatenatedFormatStructure(abstractDateTimeFormatBuilderU.getA().a)));
        }

        public static CachedFormatStructure c(AbstractDateTimeFormatBuilder abstractDateTimeFormatBuilder) {
            ArrayList arrayList = abstractDateTimeFormatBuilder.getA().a;
            new ConcatenatedFormatStructure(arrayList);
            return new CachedFormatStructure(arrayList);
        }

        public static void d(AbstractDateTimeFormatBuilder abstractDateTimeFormatBuilder, String str) {
            str.getClass();
            abstractDateTimeFormatBuilder.getA().a(new ConstantFormatStructure(str));
        }
    }

    /* JADX INFO: renamed from: a */
    AppendableFormatStructure getA();

    void b(String str, Function1 function1);

    void q(Function1[] function1Arr, Function1 function1);

    AbstractDateTimeFormatBuilder u();
}
