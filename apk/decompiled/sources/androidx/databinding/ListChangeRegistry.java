package androidx.databinding;

import androidx.core.util.Pools;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ListChangeRegistry extends CallbackRegistry<ObservableList.OnListChangedCallback, ObservableList, ListChanges> {
    public static final Pools.SynchronizedPool k = new Pools.SynchronizedPool(10);

    /* JADX INFO: renamed from: androidx.databinding.ListChangeRegistry$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 extends CallbackRegistry.NotifierCallback<ObservableList.OnListChangedCallback, ObservableList, ListChanges> {
        @Override // androidx.databinding.CallbackRegistry.NotifierCallback
        public final void a(int i, Object obj, Object obj2, Object obj3) {
            ObservableList.OnListChangedCallback onListChangedCallback = (ObservableList.OnListChangedCallback) obj;
            ObservableList observableList = (ObservableList) obj2;
            ListChanges listChanges = (ListChanges) obj3;
            if (i == 1) {
                int i2 = listChanges.a;
                onListChangedCallback.e(observableList);
                return;
            }
            if (i == 2) {
                int i3 = listChanges.a;
                onListChangedCallback.f(observableList);
            } else if (i == 3) {
                int i4 = listChanges.a;
                onListChangedCallback.g(observableList);
            } else if (i != 4) {
                onListChangedCallback.a(observableList);
            } else {
                int i5 = listChanges.a;
                onListChangedCallback.h(observableList);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ListChanges {
        public int a;
    }

    public static ListChanges k(int i, int i2) {
        ListChanges listChanges = (ListChanges) k.a();
        if (listChanges == null) {
            listChanges = new ListChanges();
        }
        listChanges.a = i;
        return listChanges;
    }

    @Override // androidx.databinding.CallbackRegistry
    public final /* bridge */ /* synthetic */ void c(Object obj, int i, Object obj2) {
        throw null;
    }

    public final synchronized void l(ObservableArrayList observableArrayList, int i, ListChanges listChanges) {
        super.c(observableArrayList, i, listChanges);
        k.b(listChanges);
    }
}
