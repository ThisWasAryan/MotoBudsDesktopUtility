package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.BackEventCompat;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.R;
import defpackage.j;
import defpackage.l;
import defpackage.wa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b \u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController;", "", "Companion", "Effect", "FragmentStateManagerOperation", "Operation", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class SpecialEffectsController {
    public final ViewGroup a;
    public final ArrayList b;
    public final ArrayList c;
    public boolean d;
    public boolean e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Companion;", "", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0010\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Effect;", "", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static class Effect {
        public boolean a;
        public boolean b;

        public boolean a() {
            return this instanceof DefaultSpecialEffectsController.AnimatorEffect;
        }

        public void b(ViewGroup viewGroup) {
            viewGroup.getClass();
        }

        public void c(ViewGroup viewGroup) {
            viewGroup.getClass();
        }

        public void d(BackEventCompat backEventCompat, ViewGroup viewGroup) {
            backEventCompat.getClass();
            viewGroup.getClass();
        }

        public void e(ViewGroup viewGroup) {
            viewGroup.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation;", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class FragmentStateManagerOperation extends Operation {
        public final FragmentStateManager l;

        /* JADX WARN: Illegal instructions before constructor call */
        public FragmentStateManagerOperation(Operation.State state, Operation.LifecycleImpact lifecycleImpact, FragmentStateManager fragmentStateManager) {
            Fragment fragment = fragmentStateManager.c;
            fragment.getClass();
            super(state, lifecycleImpact, fragment);
            this.l = fragmentStateManager;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public final void b() {
            super.b();
            this.c.s = false;
            this.l.k();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public final void e() {
            if (this.h) {
                return;
            }
            this.h = true;
            Operation.LifecycleImpact lifecycleImpact = this.b;
            Operation.LifecycleImpact lifecycleImpact2 = Operation.LifecycleImpact.g;
            FragmentStateManager fragmentStateManager = this.l;
            if (lifecycleImpact != lifecycleImpact2) {
                if (lifecycleImpact == Operation.LifecycleImpact.h) {
                    Fragment fragment = fragmentStateManager.c;
                    fragment.getClass();
                    View viewF0 = fragment.f0();
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewF0.findFocus() + " on view " + viewF0 + " for Fragment " + fragment);
                    }
                    viewF0.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragment2 = fragmentStateManager.c;
            fragment2.getClass();
            View viewFindFocus = fragment2.O.findFocus();
            if (viewFindFocus != null) {
                fragment2.m().k = viewFindFocus;
                if (FragmentManager.P(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment2);
                }
            }
            View viewF1 = this.c.f0();
            if (viewF1.getParent() == null) {
                fragmentStateManager.b();
                viewF1.setAlpha(0.0f);
            }
            if (viewF1.getAlpha() == 0.0f && viewF1.getVisibility() == 0) {
                viewF1.setVisibility(4);
            }
            Fragment.AnimationInfo animationInfo = fragment2.R;
            viewF1.setAlpha(animationInfo == null ? 1.0f : animationInfo.j);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation;", "", "LifecycleImpact", "State", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static class Operation {
        public State a;
        public LifecycleImpact b;
        public final Fragment c;
        public final ArrayList d;
        public boolean e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public final ArrayList j;
        public final ArrayList k;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class LifecycleImpact {
            public static final LifecycleImpact f;
            public static final LifecycleImpact g;
            public static final LifecycleImpact h;
            public static final /* synthetic */ LifecycleImpact[] i;

            static {
                LifecycleImpact lifecycleImpact = new LifecycleImpact("NONE", 0);
                f = lifecycleImpact;
                LifecycleImpact lifecycleImpact2 = new LifecycleImpact("ADDING", 1);
                g = lifecycleImpact2;
                LifecycleImpact lifecycleImpact3 = new LifecycleImpact("REMOVING", 2);
                h = lifecycleImpact3;
                i = new LifecycleImpact[]{lifecycleImpact, lifecycleImpact2, lifecycleImpact3};
            }

            public static LifecycleImpact valueOf(String str) {
                return (LifecycleImpact) Enum.valueOf(LifecycleImpact.class, str);
            }

            public static LifecycleImpact[] values() {
                return (LifecycleImpact[]) i.clone();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "", "Companion", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public static final class State {
            public static final State f;
            public static final State g;
            public static final State h;
            public static final State i;
            public static final /* synthetic */ State[] j;

            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$State$Companion;", "", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
            public static final class Companion {
                public static State a(View view) {
                    view.getClass();
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? State.i : b(view.getVisibility());
                }

                public static State b(int i) {
                    if (i == 0) {
                        return State.g;
                    }
                    if (i == 4) {
                        return State.i;
                    }
                    if (i == 8) {
                        return State.h;
                    }
                    j.x(wa.e(i, "Unknown visibility "));
                    return null;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
            public /* synthetic */ class WhenMappings {
                static {
                    int[] iArr = new int[State.values().length];
                    try {
                        iArr[0] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[1] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[2] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[3] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                }
            }

            static {
                State state = new State("REMOVED", 0);
                f = state;
                State state2 = new State("VISIBLE", 1);
                g = state2;
                State state3 = new State("GONE", 2);
                h = state3;
                State state4 = new State("INVISIBLE", 3);
                i = state4;
                j = new State[]{state, state2, state3, state4};
            }

            public static State valueOf(String str) {
                return (State) Enum.valueOf(State.class, str);
            }

            public static State[] values() {
                return (State[]) j.clone();
            }

            public final void a(View view, ViewGroup viewGroup) {
                view.getClass();
                viewGroup.getClass();
                int iOrdinal = ordinal();
                if (iOrdinal == 0) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup2 != null) {
                        if (FragmentManager.P(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup2);
                        }
                        viewGroup2.removeView(view);
                        return;
                    }
                    return;
                }
                if (iOrdinal == 1) {
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (FragmentManager.P(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + viewGroup);
                        }
                        viewGroup.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (iOrdinal == 2) {
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (iOrdinal != 3) {
                    return;
                }
                if (FragmentManager.P(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
        public /* synthetic */ class WhenMappings {
            static {
                int[] iArr = new int[LifecycleImpact.values().length];
                try {
                    iArr[1] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[2] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[0] = 3;
                } catch (NoSuchFieldError unused3) {
                }
            }
        }

        public Operation(State state, LifecycleImpact lifecycleImpact, Fragment fragment) {
            fragment.getClass();
            this.a = state;
            this.b = lifecycleImpact;
            this.c = fragment;
            this.d = new ArrayList();
            this.i = true;
            ArrayList arrayList = new ArrayList();
            this.j = arrayList;
            this.k = arrayList;
        }

        public final void a(ViewGroup viewGroup) {
            viewGroup.getClass();
            this.h = false;
            if (this.e) {
                return;
            }
            this.e = true;
            if (this.j.isEmpty()) {
                b();
                return;
            }
            for (Effect effect : CollectionsKt.k0(this.k)) {
                effect.getClass();
                if (!effect.b) {
                    effect.b(viewGroup);
                }
                effect.b = true;
            }
        }

        public void b() {
            int i = 0;
            this.h = false;
            if (this.f) {
                return;
            }
            if (FragmentManager.P(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f = true;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
        }

        public final void c(Effect effect) {
            effect.getClass();
            ArrayList arrayList = this.j;
            if (arrayList.remove(effect) && arrayList.isEmpty()) {
                b();
            }
        }

        public final void d(State state, LifecycleImpact lifecycleImpact) {
            int iOrdinal = lifecycleImpact.ordinal();
            Fragment fragment = this.c;
            State state2 = State.f;
            if (iOrdinal == 0) {
                if (this.a != state2) {
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.a + " -> " + state + '.');
                    }
                    this.a = state;
                    return;
                }
                return;
            }
            if (iOrdinal == 1) {
                if (this.a == state2) {
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.b + " to ADDING.");
                    }
                    this.a = State.g;
                    this.b = LifecycleImpact.g;
                    this.i = true;
                    return;
                }
                return;
            }
            if (iOrdinal != 2) {
                return;
            }
            if (FragmentManager.P(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.a + " -> REMOVED. mLifecycleImpact  = " + this.b + " to REMOVING.");
            }
            this.a = state2;
            this.b = LifecycleImpact.h;
            this.i = true;
        }

        public void e() {
            this.h = true;
        }

        public final String toString() {
            StringBuilder sbS = l.s("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
            sbS.append(this.a);
            sbS.append(" lifecycleImpact = ");
            sbS.append(this.b);
            sbS.append(" fragment = ");
            sbS.append(this.c);
            sbS.append('}');
            return sbS.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public SpecialEffectsController(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public static final SpecialEffectsController i(ViewGroup viewGroup, FragmentManager fragmentManager) {
        viewGroup.getClass();
        fragmentManager.getClass();
        SpecialEffectsControllerFactory specialEffectsControllerFactoryN = fragmentManager.N();
        specialEffectsControllerFactoryN.getClass();
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof SpecialEffectsController) {
            return (SpecialEffectsController) tag;
        }
        DefaultSpecialEffectsController defaultSpecialEffectsControllerA = specialEffectsControllerFactoryN.a(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, defaultSpecialEffectsControllerA);
        return defaultSpecialEffectsControllerA;
    }

    public final void a(Operation operation) {
        operation.getClass();
        if (operation.i) {
            operation.a.a(operation.c.f0(), this.a);
            operation.i = false;
        }
    }

    public abstract void b(ArrayList arrayList, boolean z);

    public final void c(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.i(arrayList, ((Operation) it.next()).k);
        }
        List listK0 = CollectionsKt.k0(CollectionsKt.o0(arrayList));
        int size = listK0.size();
        for (int i = 0; i < size; i++) {
            ((Effect) listK0.get(i)).c(this.a);
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            a((Operation) list.get(i2));
        }
        List listK1 = CollectionsKt.k0(list);
        int size3 = listK1.size();
        for (int i3 = 0; i3 < size3; i3++) {
            Operation operation = (Operation) listK1.get(i3);
            if (operation.k.isEmpty()) {
                operation.b();
            }
        }
    }

    public final void d(Operation.State state, Operation.LifecycleImpact lifecycleImpact, FragmentStateManager fragmentStateManager) {
        synchronized (this.b) {
            try {
                Fragment fragment = fragmentStateManager.c;
                fragment.getClass();
                Operation operationF = f(fragment);
                if (operationF == null) {
                    Fragment fragment2 = fragmentStateManager.c;
                    operationF = fragment2.s ? g(fragment2) : null;
                }
                if (operationF != null) {
                    operationF.d(state, lifecycleImpact);
                    return;
                }
                final FragmentStateManagerOperation fragmentStateManagerOperation = new FragmentStateManagerOperation(state, lifecycleImpact, fragmentStateManager);
                this.b.add(fragmentStateManagerOperation);
                final int i = 0;
                fragmentStateManagerOperation.d.add(new Runnable(this) { // from class: androidx.fragment.app.c
                    public final /* synthetic */ SpecialEffectsController g;

                    {
                        this.g = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i2 = i;
                        SpecialEffectsController.FragmentStateManagerOperation fragmentStateManagerOperation2 = fragmentStateManagerOperation;
                        SpecialEffectsController specialEffectsController = this.g;
                        switch (i2) {
                            case 0:
                                if (specialEffectsController.b.contains(fragmentStateManagerOperation2)) {
                                    SpecialEffectsController.Operation.State state2 = fragmentStateManagerOperation2.a;
                                    View view = fragmentStateManagerOperation2.c.O;
                                    view.getClass();
                                    state2.a(view, specialEffectsController.a);
                                }
                                break;
                            default:
                                specialEffectsController.b.remove(fragmentStateManagerOperation2);
                                specialEffectsController.c.remove(fragmentStateManagerOperation2);
                                break;
                        }
                    }
                });
                final int i2 = 1;
                fragmentStateManagerOperation.d.add(new Runnable(this) { // from class: androidx.fragment.app.c
                    public final /* synthetic */ SpecialEffectsController g;

                    {
                        this.g = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        SpecialEffectsController.FragmentStateManagerOperation fragmentStateManagerOperation2 = fragmentStateManagerOperation;
                        SpecialEffectsController specialEffectsController = this.g;
                        switch (i3) {
                            case 0:
                                if (specialEffectsController.b.contains(fragmentStateManagerOperation2)) {
                                    SpecialEffectsController.Operation.State state2 = fragmentStateManagerOperation2.a;
                                    View view = fragmentStateManagerOperation2.c.O;
                                    view.getClass();
                                    state2.a(view, specialEffectsController.a);
                                }
                                break;
                            default:
                                specialEffectsController.b.remove(fragmentStateManagerOperation2);
                                specialEffectsController.c.remove(fragmentStateManagerOperation2);
                                break;
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x016b  */
    public final void e() {
        boolean z;
        boolean z2;
        if (this.e) {
            return;
        }
        int i = 0;
        if (!this.a.isAttachedToWindow()) {
            h();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                boolean zIsEmpty = this.b.isEmpty();
                ArrayList arrayList = this.c;
                if (zIsEmpty) {
                    ArrayList arrayListM0 = CollectionsKt.m0(arrayList);
                    this.c.clear();
                    int size = arrayListM0.size();
                    while (i < size) {
                        Object obj = arrayListM0.get(i);
                        i++;
                        Operation operation = (Operation) obj;
                        if (FragmentManager.P(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + operation + " with no incoming pendingOperations");
                        }
                        ViewGroup viewGroup = this.a;
                        operation.getClass();
                        viewGroup.getClass();
                        if (!operation.e) {
                            operation.a(viewGroup);
                        }
                        if (!operation.f) {
                            this.c.add(operation);
                        }
                    }
                } else {
                    ArrayList arrayListM1 = CollectionsKt.m0(arrayList);
                    this.c.clear();
                    int size2 = arrayListM1.size();
                    int i2 = 0;
                    while (true) {
                        z = true;
                        if (i2 >= size2) {
                            break;
                        }
                        Object obj2 = arrayListM1.get(i2);
                        i2++;
                        Operation operation2 = (Operation) obj2;
                        if (FragmentManager.P(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + operation2);
                        }
                        ViewGroup viewGroup2 = this.a;
                        boolean z3 = operation2.c.s;
                        viewGroup2.getClass();
                        if (!operation2.e) {
                            if (z3) {
                                operation2.g = true;
                            }
                            operation2.a(viewGroup2);
                        }
                        if (!operation2.f) {
                            this.c.add(operation2);
                        }
                    }
                    k();
                    ArrayList arrayListM2 = CollectionsKt.m0(this.b);
                    if (arrayListM2.isEmpty()) {
                        return;
                    }
                    this.b.clear();
                    this.c.addAll(arrayListM2);
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    b(arrayListM2, this.d);
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    booleanRef.f = true;
                    int size3 = arrayListM2.size();
                    int i3 = 0;
                    boolean z4 = true;
                    while (i3 < size3) {
                        Object obj3 = arrayListM2.get(i3);
                        i3++;
                        Operation operation3 = (Operation) obj3;
                        if (operation3.k.isEmpty()) {
                            z2 = false;
                        } else {
                            ArrayList arrayList2 = operation3.k;
                            if (arrayList2 == null || !arrayList2.isEmpty()) {
                                int size4 = arrayList2.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 < size4) {
                                        Object obj4 = arrayList2.get(i4);
                                        i4++;
                                        if (!((Effect) obj4).a()) {
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                            z2 = true;
                        }
                        booleanRef.f = z2;
                        if (!operation3.c.s) {
                            z4 = false;
                        }
                    }
                    if (booleanRef.f) {
                        ArrayList arrayList3 = new ArrayList();
                        int size5 = arrayListM2.size();
                        int i5 = 0;
                        while (i5 < size5) {
                            Object obj5 = arrayListM2.get(i5);
                            i5++;
                            CollectionsKt.i(arrayList3, ((Operation) obj5).k);
                        }
                        if (arrayList3.isEmpty()) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    booleanRef.f = z;
                    if (!z4) {
                        j(arrayListM2);
                        c(arrayListM2);
                    } else if (z) {
                        j(arrayListM2);
                        int size6 = arrayListM2.size();
                        for (int i6 = 0; i6 < size6; i6++) {
                            a((Operation) arrayListM2.get(i6));
                        }
                    }
                    this.d = false;
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Operation f(Fragment fragment) {
        Object obj;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            obj = arrayList.get(i);
            i++;
            Operation operation = (Operation) obj;
            if (Intrinsics.a(operation.c, fragment) && !operation.e) {
                return (Operation) obj;
            }
        }
        obj = null;
        return (Operation) obj;
    }

    public final Operation g(Fragment fragment) {
        Object obj;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            obj = arrayList.get(i);
            i++;
            Operation operation = (Operation) obj;
            if (Intrinsics.a(operation.c, fragment) && !operation.e) {
                return (Operation) obj;
            }
        }
        obj = null;
        return (Operation) obj;
    }

    public final void h() {
        String str;
        String str2;
        if (FragmentManager.P(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.a.isAttachedToWindow();
        synchronized (this.b) {
            try {
                k();
                j(this.b);
                ArrayList arrayListM0 = CollectionsKt.m0(this.c);
                int size = arrayListM0.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayListM0.get(i2);
                    i2++;
                    Operation operation = (Operation) obj;
                    if (FragmentManager.P(2)) {
                        if (zIsAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + operation);
                    }
                    operation.a(this.a);
                }
                ArrayList arrayListM1 = CollectionsKt.m0(this.b);
                int size2 = arrayListM1.size();
                while (i < size2) {
                    Object obj2 = arrayListM1.get(i);
                    i++;
                    Operation operation2 = (Operation) obj2;
                    if (FragmentManager.P(2)) {
                        if (zIsAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + operation2);
                    }
                    operation2.a(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((Operation) list.get(i)).e();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.i(arrayList, ((Operation) it.next()).k);
        }
        List listK0 = CollectionsKt.k0(CollectionsKt.o0(arrayList));
        int size2 = listK0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Effect effect = (Effect) listK0.get(i2);
            effect.getClass();
            ViewGroup viewGroup = this.a;
            viewGroup.getClass();
            if (!effect.a) {
                effect.e(viewGroup);
            }
            effect.a = true;
        }
    }

    public final void k() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Operation operation = (Operation) obj;
            if (operation.b == Operation.LifecycleImpact.g) {
                operation.d(Operation.State.Companion.b(operation.c.f0().getVisibility()), Operation.LifecycleImpact.f);
            }
        }
    }
}
