package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.TypedArrayUtils;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class SwitchPreference extends TwoStatePreference {
    public final Listener K;
    public final String L;
    public final String M;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class Listener implements CompoundButton.OnCheckedChangeListener {
        public Listener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            SwitchPreference.this.n(z);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchPreference(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int iA = TypedArrayUtils.a(context, com.motorola.motobuds.R.attr.switchPreferenceStyle, android.R.attr.switchPreferenceStyle);
        super(context, attributeSet, iA);
        this.K = new Listener();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.m, iA, 0);
        String string = typedArrayObtainStyledAttributes.getString(7);
        this.G = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.F) {
            d();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(6);
        this.H = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.F) {
            d();
        }
        String string3 = typedArrayObtainStyledAttributes.getString(9);
        this.L = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        d();
        String string4 = typedArrayObtainStyledAttributes.getString(8);
        this.M = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        d();
        this.J = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void h(PreferenceViewHolder preferenceViewHolder) {
        super.h(preferenceViewHolder);
        p(preferenceViewHolder.q(android.R.id.switch_widget));
        o(preferenceViewHolder.q(android.R.id.summary));
    }

    @Override // androidx.preference.Preference
    public final void k(View view) {
        super.k(view);
        if (((AccessibilityManager) this.f.getSystemService("accessibility")).isEnabled()) {
            p(view.findViewById(android.R.id.switch_widget));
            o(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(View view) {
        boolean z = view instanceof Switch;
        if (z) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.F);
        }
        if (z) {
            Switch r4 = (Switch) view;
            r4.setTextOn(this.L);
            r4.setTextOff(this.M);
            r4.setOnCheckedChangeListener(this.K);
        }
    }
}
