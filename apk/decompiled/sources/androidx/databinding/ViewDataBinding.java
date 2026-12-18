package androidx.databinding;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewbinding.ViewBinding;
import com.motorola.motobuds.R;
import defpackage.j;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewDataBinding extends BaseObservable implements ViewBinding {
    public static final boolean u = true;
    public final Runnable g;
    public boolean h;
    public final WeakListener[] i;
    public final View j;
    public boolean k;
    public final Choreographer l;
    public final Choreographer.FrameCallback m;
    public final Handler n;
    public final DataBindingComponent o;
    public ViewDataBinding p;
    public LifecycleOwner q;
    public OnStartListener r;
    public boolean s;
    public static final int t = Build.VERSION.SDK_INT;
    public static final AnonymousClass1 v = new AnonymousClass1();
    public static final AnonymousClass4 w = new AnonymousClass4();
    public static final ReferenceQueue x = new ReferenceQueue();
    public static final View.OnAttachStateChangeListener y = new AnonymousClass6();

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements CreateWeakListener {
        @Override // androidx.databinding.CreateWeakListener
        public final WeakListener a(ViewDataBinding viewDataBinding, int i, ReferenceQueue referenceQueue) {
            return new WeakPropertyListener(viewDataBinding, i, referenceQueue).f;
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 implements CreateWeakListener {
        @Override // androidx.databinding.CreateWeakListener
        public final WeakListener a(ViewDataBinding viewDataBinding, int i, ReferenceQueue referenceQueue) {
            return new WeakListListener(viewDataBinding, i, referenceQueue).f;
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass3 implements CreateWeakListener {
        @Override // androidx.databinding.CreateWeakListener
        public final WeakListener a(ViewDataBinding viewDataBinding, int i, ReferenceQueue referenceQueue) {
            return new WeakMapListener(viewDataBinding, i, referenceQueue).f;
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass4 implements CreateWeakListener {
        @Override // androidx.databinding.CreateWeakListener
        public final WeakListener a(ViewDataBinding viewDataBinding, int i, ReferenceQueue referenceQueue) {
            return new LiveDataListener(viewDataBinding, i, referenceQueue).f;
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass5 extends CallbackRegistry.NotifierCallback<OnRebindCallback, ViewDataBinding, Void> {
        @Override // androidx.databinding.CallbackRegistry.NotifierCallback
        public final void a(int i, Object obj, Object obj2, Object obj3) {
            OnRebindCallback onRebindCallback = (OnRebindCallback) obj;
            if (i == 1) {
                onRebindCallback.getClass();
            } else if (i == 2) {
                onRebindCallback.getClass();
            } else {
                if (i != 3) {
                    return;
                }
                onRebindCallback.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass7 implements Runnable {
        public AnonymousClass7() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this) {
                ViewDataBinding.this.h = false;
            }
            while (true) {
                Reference referencePoll = ViewDataBinding.x.poll();
                if (referencePoll == null) {
                    break;
                } else if (referencePoll instanceof WeakListener) {
                    ((WeakListener) referencePoll).b();
                }
            }
            boolean zIsAttachedToWindow = ViewDataBinding.this.j.isAttachedToWindow();
            ViewDataBinding viewDataBinding = ViewDataBinding.this;
            if (zIsAttachedToWindow) {
                viewDataBinding.g();
                return;
            }
            View view = viewDataBinding.j;
            View.OnAttachStateChangeListener onAttachStateChangeListener = ViewDataBinding.y;
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            ViewDataBinding.this.j.addOnAttachStateChangeListener(onAttachStateChangeListener);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class IncludedLayouts {
        public final String[][] a;
        public final int[][] b;
        public final int[][] c;

        public IncludedLayouts(int i) {
            this.a = new String[i][];
            this.b = new int[i][];
            this.c = new int[i][];
        }

        public final void a(int i, String[] strArr, int[] iArr, int[] iArr2) {
            this.a[i] = strArr;
            this.b[i] = iArr;
            this.c[i] = iArr2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class LiveDataListener implements Observer, ObservableReference<LiveData<?>> {
        public final WeakListener f;
        public WeakReference g = null;

        public LiveDataListener(ViewDataBinding viewDataBinding, int i, ReferenceQueue referenceQueue) {
            this.f = new WeakListener(viewDataBinding, i, this, referenceQueue);
        }

        @Override // androidx.databinding.ObservableReference
        public final void b(LifecycleOwner lifecycleOwner) {
            WeakReference weakReference = this.g;
            LifecycleOwner lifecycleOwner2 = weakReference == null ? null : (LifecycleOwner) weakReference.get();
            LiveData liveData = (LiveData) this.f.c;
            if (liveData != null) {
                if (lifecycleOwner2 != null) {
                    liveData.j(this);
                }
                if (lifecycleOwner != null) {
                    liveData.e(lifecycleOwner, this);
                }
            }
            if (lifecycleOwner != null) {
                this.g = new WeakReference(lifecycleOwner);
            }
        }

        @Override // androidx.databinding.ObservableReference
        public final void c(Object obj) {
            ((LiveData) obj).j(this);
        }

        @Override // androidx.databinding.ObservableReference
        public final void d(Object obj) {
            LiveData liveData = (LiveData) obj;
            WeakReference weakReference = this.g;
            LifecycleOwner lifecycleOwner = weakReference == null ? null : (LifecycleOwner) weakReference.get();
            if (lifecycleOwner != null) {
                liveData.e(lifecycleOwner, this);
            }
        }

        @Override // androidx.lifecycle.Observer
        public final void e(Object obj) {
            WeakListener weakListener = this.f;
            ViewDataBinding viewDataBindingA = weakListener.a();
            if (viewDataBindingA != null) {
                viewDataBindingA.h(weakListener.b, 0, weakListener.c);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class OnStartListener implements LifecycleObserver {
        public final WeakReference f;

        public OnStartListener(ViewDataBinding viewDataBinding) {
            this.f = new WeakReference(viewDataBinding);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = (ViewDataBinding) this.f.get();
            if (viewDataBinding != null) {
                viewDataBinding.g();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class PropertyChangedInverseListener extends Observable.OnPropertyChangedCallback implements InverseBindingListener {
        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public final void e(int i, Observable observable) {
            if (i == 0 || i == 0) {
                a();
            }
        }
    }

    public ViewDataBinding(Object obj, View view, int i) {
        DataBindingComponent dataBindingComponentD = d(obj);
        this.g = new AnonymousClass7();
        this.h = false;
        this.o = dataBindingComponentD;
        this.i = new WeakListener[i];
        this.j = view;
        if (Looper.myLooper() == null) {
            j.m("DataBinding must be created in view's UI Thread");
            throw null;
        }
        this.l = Choreographer.getInstance();
        this.m = new Choreographer.FrameCallback() { // from class: androidx.databinding.ViewDataBinding.8
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                ((AnonymousClass7) ViewDataBinding.this.g).run();
            }
        };
    }

    public static DataBindingComponent d(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof DataBindingComponent) {
            return (DataBindingComponent) obj;
        }
        j.x("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        return null;
    }

    public static ViewDataBinding m(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, Object obj) {
        return DataBindingUtil.b(layoutInflater, i, viewGroup, z, d(obj));
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:46:0x0098  */
    public static void o(DataBindingComponent dataBindingComponent, View view, Object[] objArr, IncludedLayouts includedLayouts, SparseIntArray sparseIntArray, boolean z) {
        int iCharAt;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int id;
        int i6;
        int i7;
        int length;
        IncludedLayouts includedLayouts2 = includedLayouts;
        if ((view != null ? (ViewDataBinding) view.getTag(R.id.dataBinding) : null) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        int i8 = 0;
        int i9 = 1;
        if (z && str != null && str.startsWith("layout")) {
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf > 0 && (length = str.length()) != (i7 = iLastIndexOf + 1)) {
                int i10 = i7;
                while (true) {
                    if (i10 >= length) {
                        int length2 = str.length();
                        iCharAt = 0;
                        while (i7 < length2) {
                            iCharAt = (iCharAt * 10) + (str.charAt(i7) - '0');
                            i7++;
                        }
                        if (objArr[iCharAt] == null) {
                            objArr[iCharAt] = view;
                        }
                        if (includedLayouts2 == null) {
                            iCharAt = -1;
                        }
                        z2 = true;
                    } else if (Character.isDigit(str.charAt(i10))) {
                        i10++;
                    }
                }
            }
            iCharAt = -1;
            z2 = false;
        } else if (str == null || !str.startsWith("binding_")) {
            iCharAt = -1;
            z2 = false;
        } else {
            int length3 = str.length();
            iCharAt = 0;
            for (int i11 = 8; i11 < length3; i11++) {
                iCharAt = (iCharAt * 10) + (str.charAt(i11) - '0');
            }
            if (objArr[iCharAt] == null) {
                objArr[iCharAt] = view;
            }
            if (includedLayouts2 == null) {
                iCharAt = -1;
            }
            z2 = true;
        }
        if (!z2 && (id = view.getId()) > 0 && sparseIntArray != null && (i6 = sparseIntArray.get(id, -1)) >= 0 && objArr[i6] == null) {
            objArr[i6] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i12 = 0;
            int i13 = 0;
            while (i12 < childCount) {
                View childAt = viewGroup.getChildAt(i12);
                if (iCharAt < 0 || !(childAt.getTag() instanceof String)) {
                    i = i9;
                    i2 = i12;
                    i3 = i13;
                    i4 = 0;
                } else {
                    String str2 = (String) childAt.getTag();
                    if (str2.endsWith("_0") && str2.startsWith("layout") && str2.indexOf(47) > 0) {
                        CharSequence charSequenceSubSequence = str2.subSequence(str2.indexOf(47) + i9, str2.length() - 2);
                        String[] strArr = includedLayouts2.a[iCharAt];
                        int length4 = strArr.length;
                        i = i9;
                        int i14 = i13;
                        while (true) {
                            if (i14 >= length4) {
                                i14 = -1;
                                break;
                            } else if (TextUtils.equals(charSequenceSubSequence, strArr[i14])) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        if (i14 >= 0) {
                            int i15 = i14 + 1;
                            int i16 = includedLayouts2.b[iCharAt][i14];
                            int i17 = includedLayouts2.c[iCharAt][i14];
                            String str3 = (String) viewGroup.getChildAt(i12).getTag();
                            String strSubstring = str3.substring(i8, str3.length() - 1);
                            int length5 = strSubstring.length();
                            int childCount2 = viewGroup.getChildCount();
                            int i18 = i12;
                            int i19 = i12 + 1;
                            while (true) {
                                if (i19 >= childCount2) {
                                    i5 = i16;
                                    break;
                                }
                                View childAt2 = viewGroup.getChildAt(i19);
                                int i20 = i19;
                                String str4 = childAt2.getTag() instanceof String ? (String) childAt2.getTag() : null;
                                if (str4 != null && str4.startsWith(strSubstring)) {
                                    i5 = i16;
                                    if (str4.length() == str3.length() && str4.charAt(str4.length() - 1) == '0') {
                                        break;
                                    }
                                    int length6 = str4.length();
                                    if (length6 != length5) {
                                        int i21 = length5;
                                        while (true) {
                                            if (i21 >= length6) {
                                                i18 = i20;
                                                break;
                                            } else if (!Character.isDigit(str4.charAt(i21))) {
                                                break;
                                            } else {
                                                i21++;
                                            }
                                        }
                                    }
                                } else {
                                    i5 = i16;
                                }
                                i19 = i20 + 1;
                                i16 = i5;
                            }
                            if (i18 == i12) {
                                objArr[i5] = DataBindingUtil.a.b(dataBindingComponent, childAt, i17);
                            } else {
                                int i22 = i18 - i12;
                                int i23 = i22 + 1;
                                View[] viewArr = new View[i23];
                                for (int i24 = 0; i24 < i23; i24++) {
                                    viewArr[i24] = viewGroup.getChildAt(i12 + i24);
                                }
                                objArr[i5] = DataBindingUtil.a.c(dataBindingComponent, viewArr, i17);
                                i12 += i22;
                            }
                            i3 = i15;
                            i2 = i12;
                            i4 = i;
                        }
                    } else {
                        i = i9;
                    }
                    i2 = i12;
                    i3 = i13;
                    i4 = 0;
                }
                if (i4 == 0) {
                    o(dataBindingComponent, childAt, objArr, includedLayouts, sparseIntArray, false);
                }
                i12 = i2 + 1;
                includedLayouts2 = includedLayouts;
                i13 = i3;
                i9 = i;
                i8 = 0;
            }
        }
    }

    public static Object[] p(DataBindingComponent dataBindingComponent, View view, int i, IncludedLayouts includedLayouts, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i];
        o(dataBindingComponent, view, objArr, includedLayouts, sparseIntArray, true);
        return objArr;
    }

    public static int u(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static boolean v(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public abstract void e();

    public final void f() {
        if (this.k) {
            t();
        } else if (l()) {
            this.k = true;
            e();
            this.k = false;
        }
    }

    public final void g() {
        ViewDataBinding viewDataBinding = this.p;
        if (viewDataBinding == null) {
            f();
        } else {
            viewDataBinding.g();
        }
    }

    public final void h(int i, int i2, Object obj) {
        if (this.s || !q(i, i2, obj)) {
            return;
        }
        t();
    }

    public abstract boolean l();

    public abstract void n();

    public abstract boolean q(int i, int i2, Object obj);

    public final void r(int i, Object obj, CreateWeakListener createWeakListener) {
        if (obj == null) {
            return;
        }
        WeakListener[] weakListenerArr = this.i;
        WeakListener weakListenerA = weakListenerArr[i];
        if (weakListenerA == null) {
            weakListenerA = createWeakListener.a(this, i, x);
            weakListenerArr[i] = weakListenerA;
            LifecycleOwner lifecycleOwner = this.q;
            if (lifecycleOwner != null) {
                weakListenerA.a.b(lifecycleOwner);
            }
        }
        weakListenerA.b();
        weakListenerA.c = obj;
        weakListenerA.a.d(obj);
    }

    public final void t() {
        ViewDataBinding viewDataBinding = this.p;
        if (viewDataBinding != null) {
            viewDataBinding.t();
            return;
        }
        LifecycleOwner lifecycleOwner = this.q;
        if (lifecycleOwner == null || lifecycleOwner.getF().d.compareTo(Lifecycle.State.i) >= 0) {
            synchronized (this) {
                try {
                    if (this.h) {
                        return;
                    }
                    this.h = true;
                    if (u) {
                        this.l.postFrameCallback(this.m);
                    } else {
                        this.n.post(this.g);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void w(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        LifecycleOwner lifecycleOwner2 = this.q;
        if (lifecycleOwner2 == lifecycleOwner) {
            return;
        }
        if (lifecycleOwner2 != null) {
            lifecycleOwner2.getF().c(this.r);
        }
        this.q = lifecycleOwner;
        if (lifecycleOwner != null) {
            if (this.r == null) {
                this.r = new OnStartListener(this);
            }
            lifecycleOwner.getF().a(this.r);
        }
        for (WeakListener weakListener : this.i) {
            if (weakListener != null) {
                weakListener.a.b(lifecycleOwner);
            }
        }
    }

    public final void x(int i, MutableLiveData mutableLiveData) {
        this.s = true;
        try {
            AnonymousClass4 anonymousClass4 = w;
            WeakListener[] weakListenerArr = this.i;
            if (mutableLiveData == null) {
                WeakListener weakListener = weakListenerArr[i];
                if (weakListener != null) {
                    weakListener.b();
                }
            } else {
                WeakListener weakListener2 = weakListenerArr[i];
                if (weakListener2 == null) {
                    r(i, mutableLiveData, anonymousClass4);
                } else if (weakListener2.c != mutableLiveData) {
                    weakListener2.b();
                    r(i, mutableLiveData, anonymousClass4);
                }
            }
        } finally {
            this.s = false;
        }
    }

    public final void y(int i, Observable observable) {
        WeakListener[] weakListenerArr = this.i;
        if (observable == null) {
            WeakListener weakListener = weakListenerArr[i];
            if (weakListener != null) {
                weakListener.b();
                return;
            }
            return;
        }
        WeakListener weakListener2 = weakListenerArr[i];
        AnonymousClass1 anonymousClass1 = v;
        if (weakListener2 == null) {
            r(i, observable, anonymousClass1);
        } else {
            if (weakListener2.c == observable) {
                return;
            }
            weakListener2.b();
            r(i, observable, anonymousClass1);
        }
    }

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBinding$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass6 implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            int i = ViewDataBinding.t;
            ((AnonymousClass7) (view != null ? (ViewDataBinding) view.getTag(R.id.dataBinding) : null).g).run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class WeakListListener extends ObservableList.OnListChangedCallback implements ObservableReference<ObservableList> {
        public final WeakListener f;

        public WeakListListener(ViewDataBinding viewDataBinding, int i, ReferenceQueue referenceQueue) {
            this.f = new WeakListener(viewDataBinding, i, this, referenceQueue);
        }

        @Override // androidx.databinding.ObservableList.OnListChangedCallback
        public final void a(ObservableList observableList) {
            ObservableList observableList2;
            WeakListener weakListener = this.f;
            ViewDataBinding viewDataBindingA = weakListener.a();
            if (viewDataBindingA != null && (observableList2 = (ObservableList) weakListener.c) == observableList) {
                viewDataBindingA.h(weakListener.b, 0, observableList2);
            }
        }

        @Override // androidx.databinding.ObservableReference
        public final void c(Object obj) {
            ((ObservableList) obj).F(this);
        }

        @Override // androidx.databinding.ObservableReference
        public final void d(Object obj) {
            ((ObservableList) obj).i1(this);
        }

        @Override // androidx.databinding.ObservableList.OnListChangedCallback
        public final void e(ObservableList observableList) {
            a(observableList);
        }

        @Override // androidx.databinding.ObservableList.OnListChangedCallback
        public final void f(ObservableList observableList) {
            a(observableList);
        }

        @Override // androidx.databinding.ObservableList.OnListChangedCallback
        public final void g(ObservableList observableList) {
            a(observableList);
        }

        @Override // androidx.databinding.ObservableList.OnListChangedCallback
        public final void h(ObservableList observableList) {
            a(observableList);
        }

        @Override // androidx.databinding.ObservableReference
        public final void b(LifecycleOwner lifecycleOwner) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class WeakMapListener extends ObservableMap.OnMapChangedCallback implements ObservableReference<ObservableMap> {
        public final WeakListener f;

        public WeakMapListener(ViewDataBinding viewDataBinding, int i, ReferenceQueue referenceQueue) {
            this.f = new WeakListener(viewDataBinding, i, this, referenceQueue);
        }

        @Override // androidx.databinding.ObservableMap.OnMapChangedCallback
        public final void a(ObservableMap observableMap) {
            WeakListener weakListener = this.f;
            ViewDataBinding viewDataBindingA = weakListener.a();
            if (viewDataBindingA == null || observableMap != weakListener.c) {
                return;
            }
            viewDataBindingA.h(weakListener.b, 0, observableMap);
        }

        @Override // androidx.databinding.ObservableReference
        public final void c(Object obj) {
            ((ObservableMap) obj).t1(this);
        }

        @Override // androidx.databinding.ObservableReference
        public final void d(Object obj) {
            ((ObservableMap) obj).n1(this);
        }

        @Override // androidx.databinding.ObservableReference
        public final void b(LifecycleOwner lifecycleOwner) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class WeakPropertyListener extends Observable.OnPropertyChangedCallback implements ObservableReference<Observable> {
        public final WeakListener f;

        public WeakPropertyListener(ViewDataBinding viewDataBinding, int i, ReferenceQueue referenceQueue) {
            this.f = new WeakListener(viewDataBinding, i, this, referenceQueue);
        }

        @Override // androidx.databinding.ObservableReference
        public final void c(Object obj) {
            ((Observable) obj).j(this);
        }

        @Override // androidx.databinding.ObservableReference
        public final void d(Object obj) {
            ((Observable) obj).a(this);
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public final void e(int i, Observable observable) {
            WeakListener weakListener = this.f;
            ViewDataBinding viewDataBindingA = weakListener.a();
            if (viewDataBindingA != null && ((Observable) weakListener.c) == observable) {
                viewDataBindingA.h(weakListener.b, i, observable);
            }
        }

        @Override // androidx.databinding.ObservableReference
        public final void b(LifecycleOwner lifecycleOwner) {
        }
    }
}
