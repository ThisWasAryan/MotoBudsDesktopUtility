package kotlinx.datetime.internal.format;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.reflect.KMutableProperty1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/datetime/internal/format/PropertyAccessor;", "Object", "Field", "Lkotlinx/datetime/internal/format/Accessor;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class PropertyAccessor<Object, Field> implements Accessor<Object, Field> {
    public final KMutableProperty1 a;

    public PropertyAccessor(KMutableProperty1 kMutableProperty1) {
        kMutableProperty1.getClass();
        this.a = kMutableProperty1;
    }

    @Override // kotlinx.datetime.internal.format.Accessor
    public final Object a(Object obj) {
        return this.a.get(obj);
    }

    @Override // kotlinx.datetime.internal.format.Accessor
    public final Object b(Object obj) {
        KMutableProperty1 kMutableProperty1 = this.a;
        Object obj2 = kMutableProperty1.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        y5.g(kMutableProperty1.getName(), " is not set", "Field ");
        return null;
    }

    @Override // kotlinx.datetime.internal.format.parser.AssignableField
    public final Object c(Object obj, Object obj2) {
        KMutableProperty1 kMutableProperty1 = this.a;
        Object obj3 = kMutableProperty1.get(obj);
        if (obj3 == null) {
            kMutableProperty1.n(obj, obj2);
            return null;
        }
        if (obj3.equals(obj2)) {
            return null;
        }
        return obj3;
    }

    @Override // kotlinx.datetime.internal.format.parser.AssignableField
    public final String getName() {
        return this.a.getName();
    }
}
