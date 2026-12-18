package coil3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.ComponentRegistry;
import coil3.decode.Decoder;
import coil3.fetch.Fetcher;
import coil3.map.Mapper;
import coil3.util.Collections_jvmCommonKt;
import defpackage.m4;
import defpackage.o;
import defpackage.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcoil3/ComponentRegistry;", "", "Builder", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ComponentRegistry {
    public final List a;
    public final List b;
    public final List c;
    public List d;
    public List e;
    public final Lazy f;
    public final Lazy g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/ComponentRegistry$Builder;", "", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Builder {
        public final ArrayList a;
        public final ArrayList b;
        public final ArrayList c;
        public final ArrayList d;
        public final ArrayList e;

        public Builder(ComponentRegistry componentRegistry) {
            this.a = CollectionsKt.m0(componentRegistry.a);
            this.b = CollectionsKt.m0(componentRegistry.b);
            this.c = CollectionsKt.m0(componentRegistry.c);
            List list = (List) componentRegistry.f.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new o(10, (Pair) it.next()));
            }
            this.d = arrayList;
            List list2 = (List) componentRegistry.g.getValue();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new m4((Decoder.Factory) it2.next(), 0));
            }
            this.e = arrayList2;
        }

        public final void a(Fetcher.Factory factory, ClassReference classReference) {
            this.d.add(new u0(factory, 5, classReference));
        }

        public final void b(Mapper mapper, ClassReference classReference) {
            this.b.add(new Pair(mapper, classReference));
        }

        public final ComponentRegistry c() {
            return new ComponentRegistry(Collections_jvmCommonKt.a(this.a), Collections_jvmCommonKt.a(this.b), Collections_jvmCommonKt.a(this.c), Collections_jvmCommonKt.a(this.d), Collections_jvmCommonKt.a(this.e));
        }
    }

    public ComponentRegistry(List list, List list2, List list3, List list4, List list5) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        final int i = 0;
        this.f = LazyKt.b(new Function0(this) { // from class: l4
            public final /* synthetic */ ComponentRegistry g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                EmptyList emptyList = EmptyList.f;
                int i3 = 0;
                ComponentRegistry componentRegistry = this.g;
                switch (i2) {
                    case 0:
                        List list6 = componentRegistry.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i3 < size) {
                            CollectionsKt.i(arrayList, (List) ((Function0) list6.get(i3)).invoke());
                            i3++;
                        }
                        componentRegistry.d = emptyList;
                        return arrayList;
                    default:
                        List list7 = componentRegistry.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i3 < size2) {
                            CollectionsKt.i(arrayList2, (List) ((Function0) list7.get(i3)).invoke());
                            i3++;
                        }
                        componentRegistry.e = emptyList;
                        return arrayList2;
                }
            }
        });
        final int i2 = 1;
        this.g = LazyKt.b(new Function0(this) { // from class: l4
            public final /* synthetic */ ComponentRegistry g;

            {
                this.g = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                EmptyList emptyList = EmptyList.f;
                int i4 = 0;
                ComponentRegistry componentRegistry = this.g;
                switch (i3) {
                    case 0:
                        List list6 = componentRegistry.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i4 < size) {
                            CollectionsKt.i(arrayList, (List) ((Function0) list6.get(i4)).invoke());
                            i4++;
                        }
                        componentRegistry.d = emptyList;
                        return arrayList;
                    default:
                        List list7 = componentRegistry.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i4 < size2) {
                            CollectionsKt.i(arrayList2, (List) ((Function0) list7.get(i4)).invoke());
                            i4++;
                        }
                        componentRegistry.e = emptyList;
                        return arrayList2;
                }
            }
        });
    }
}
