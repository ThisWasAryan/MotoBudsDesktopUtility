package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.RestrictTo;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class BadgeState {
    public final State a;
    public final State b = new State();
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final int k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new AnonymousClass1();
        public Integer A;
        public Integer B;
        public Integer C;
        public Integer D;
        public Integer E;
        public Integer F;
        public Integer G;
        public Integer H;
        public Boolean I;
        public int f;
        public Integer g;
        public Integer h;
        public Integer i;
        public Integer j;
        public Integer k;
        public Integer l;
        public Integer m;
        public String o;
        public Locale s;
        public CharSequence t;
        public CharSequence u;
        public int v;
        public int w;
        public Integer x;
        public Integer z;
        public int n = 255;
        public int p = -2;
        public int q = -2;
        public int r = -2;
        public Boolean y = Boolean.TRUE;

        /* JADX INFO: renamed from: com.google.android.material.badge.BadgeState$State$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        public class AnonymousClass1 implements Parcelable.Creator<State> {
            @Override // android.os.Parcelable.Creator
            public final State createFromParcel(Parcel parcel) {
                State state = new State();
                state.n = 255;
                state.p = -2;
                state.q = -2;
                state.r = -2;
                state.y = Boolean.TRUE;
                state.f = parcel.readInt();
                state.g = (Integer) parcel.readSerializable();
                state.h = (Integer) parcel.readSerializable();
                state.i = (Integer) parcel.readSerializable();
                state.j = (Integer) parcel.readSerializable();
                state.k = (Integer) parcel.readSerializable();
                state.l = (Integer) parcel.readSerializable();
                state.m = (Integer) parcel.readSerializable();
                state.n = parcel.readInt();
                state.o = parcel.readString();
                state.p = parcel.readInt();
                state.q = parcel.readInt();
                state.r = parcel.readInt();
                state.t = parcel.readString();
                state.u = parcel.readString();
                state.v = parcel.readInt();
                state.x = (Integer) parcel.readSerializable();
                state.z = (Integer) parcel.readSerializable();
                state.A = (Integer) parcel.readSerializable();
                state.B = (Integer) parcel.readSerializable();
                state.C = (Integer) parcel.readSerializable();
                state.D = (Integer) parcel.readSerializable();
                state.E = (Integer) parcel.readSerializable();
                state.H = (Integer) parcel.readSerializable();
                state.F = (Integer) parcel.readSerializable();
                state.G = (Integer) parcel.readSerializable();
                state.y = (Boolean) parcel.readSerializable();
                state.s = (Locale) parcel.readSerializable();
                state.I = (Boolean) parcel.readSerializable();
                return state;
            }

            @Override // android.os.Parcelable.Creator
            public final State[] newArray(int i) {
                return new State[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f);
            parcel.writeSerializable(this.g);
            parcel.writeSerializable(this.h);
            parcel.writeSerializable(this.i);
            parcel.writeSerializable(this.j);
            parcel.writeSerializable(this.k);
            parcel.writeSerializable(this.l);
            parcel.writeSerializable(this.m);
            parcel.writeInt(this.n);
            parcel.writeString(this.o);
            parcel.writeInt(this.p);
            parcel.writeInt(this.q);
            parcel.writeInt(this.r);
            CharSequence charSequence = this.t;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.u;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.v);
            parcel.writeSerializable(this.x);
            parcel.writeSerializable(this.z);
            parcel.writeSerializable(this.A);
            parcel.writeSerializable(this.B);
            parcel.writeSerializable(this.C);
            parcel.writeSerializable(this.D);
            parcel.writeSerializable(this.E);
            parcel.writeSerializable(this.H);
            parcel.writeSerializable(this.F);
            parcel.writeSerializable(this.G);
            parcel.writeSerializable(this.y);
            parcel.writeSerializable(this.s);
            parcel.writeSerializable(this.I);
        }
    }

    public BadgeState(Context context, State state) {
        AttributeSet attributeSetAsAttributeSet;
        int styleAttribute;
        int next;
        state = state == null ? new State() : state;
        int i = state.f;
        if (i != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSetAsAttributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayD = ThemeEnforcement.d(context, attributeSetAsAttributeSet, R.styleable.c, com.motorola.motobuds.R.attr.badgeStyle, styleAttribute == 0 ? com.motorola.motobuds.R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.c = typedArrayD.getDimensionPixelSize(4, -1);
        this.i = context.getResources().getDimensionPixelSize(com.motorola.motobuds.R.dimen.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(com.motorola.motobuds.R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayD.getDimensionPixelSize(14, -1);
        this.e = typedArrayD.getDimension(12, resources.getDimension(com.motorola.motobuds.R.dimen.m3_badge_size));
        this.g = typedArrayD.getDimension(17, resources.getDimension(com.motorola.motobuds.R.dimen.m3_badge_with_text_size));
        this.f = typedArrayD.getDimension(3, resources.getDimension(com.motorola.motobuds.R.dimen.m3_badge_size));
        this.h = typedArrayD.getDimension(13, resources.getDimension(com.motorola.motobuds.R.dimen.m3_badge_with_text_size));
        this.k = typedArrayD.getInt(24, 1);
        State state2 = this.b;
        int i2 = state.n;
        state2.n = i2 == -2 ? 255 : i2;
        int i3 = state.p;
        if (i3 != -2) {
            state2.p = i3;
        } else {
            boolean zHasValue = typedArrayD.hasValue(23);
            State state3 = this.b;
            if (zHasValue) {
                state3.p = typedArrayD.getInt(23, 0);
            } else {
                state3.p = -1;
            }
        }
        String str = state.o;
        if (str != null) {
            this.b.o = str;
        } else if (typedArrayD.hasValue(7)) {
            this.b.o = typedArrayD.getString(7);
        }
        State state4 = this.b;
        state4.t = state.t;
        CharSequence charSequence = state.u;
        state4.u = charSequence == null ? context.getString(com.motorola.motobuds.R.string.mtrl_badge_numberless_content_description) : charSequence;
        State state5 = this.b;
        int i4 = state.v;
        state5.v = i4 == 0 ? com.motorola.motobuds.R.plurals.mtrl_badge_content_description : i4;
        int i5 = state.w;
        state5.w = i5 == 0 ? com.motorola.motobuds.R.string.mtrl_exceed_max_badge_number_content_description : i5;
        Boolean bool = state.y;
        state5.y = Boolean.valueOf(bool == null || bool.booleanValue());
        State state6 = this.b;
        int i6 = state.q;
        state6.q = i6 == -2 ? typedArrayD.getInt(21, -2) : i6;
        State state7 = this.b;
        int i7 = state.r;
        state7.r = i7 == -2 ? typedArrayD.getInt(22, -2) : i7;
        State state8 = this.b;
        Integer num = state.j;
        state8.j = Integer.valueOf(num == null ? typedArrayD.getResourceId(5, com.motorola.motobuds.R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        State state9 = this.b;
        Integer num2 = state.k;
        state9.k = Integer.valueOf(num2 == null ? typedArrayD.getResourceId(6, 0) : num2.intValue());
        State state10 = this.b;
        Integer num3 = state.l;
        state10.l = Integer.valueOf(num3 == null ? typedArrayD.getResourceId(15, com.motorola.motobuds.R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        State state11 = this.b;
        Integer num4 = state.m;
        state11.m = Integer.valueOf(num4 == null ? typedArrayD.getResourceId(16, 0) : num4.intValue());
        State state12 = this.b;
        Integer num5 = state.g;
        state12.g = Integer.valueOf(num5 == null ? MaterialResources.a(context, typedArrayD, 1).getDefaultColor() : num5.intValue());
        State state13 = this.b;
        Integer num6 = state.i;
        state13.i = Integer.valueOf(num6 == null ? typedArrayD.getResourceId(8, com.motorola.motobuds.R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = state.h;
        if (num7 != null) {
            this.b.h = num7;
        } else {
            boolean zHasValue2 = typedArrayD.hasValue(9);
            State state14 = this.b;
            if (zHasValue2) {
                state14.h = Integer.valueOf(MaterialResources.a(context, typedArrayD, 9).getDefaultColor());
            } else {
                this.b.h = Integer.valueOf(new TextAppearance(context, state14.i.intValue()).j.getDefaultColor());
            }
        }
        State state15 = this.b;
        Integer num8 = state.x;
        state15.x = Integer.valueOf(num8 == null ? typedArrayD.getInt(2, 8388661) : num8.intValue());
        State state16 = this.b;
        Integer num9 = state.z;
        state16.z = Integer.valueOf(num9 == null ? typedArrayD.getDimensionPixelSize(11, resources.getDimensionPixelSize(com.motorola.motobuds.R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        State state17 = this.b;
        Integer num10 = state.A;
        state17.A = Integer.valueOf(num10 == null ? typedArrayD.getDimensionPixelSize(10, resources.getDimensionPixelSize(com.motorola.motobuds.R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        State state18 = this.b;
        Integer num11 = state.B;
        state18.B = Integer.valueOf(num11 == null ? typedArrayD.getDimensionPixelOffset(18, 0) : num11.intValue());
        State state19 = this.b;
        Integer num12 = state.C;
        state19.C = Integer.valueOf(num12 == null ? typedArrayD.getDimensionPixelOffset(25, 0) : num12.intValue());
        State state20 = this.b;
        Integer num13 = state.D;
        state20.D = Integer.valueOf(num13 == null ? typedArrayD.getDimensionPixelOffset(19, state20.B.intValue()) : num13.intValue());
        State state21 = this.b;
        Integer num14 = state.E;
        state21.E = Integer.valueOf(num14 == null ? typedArrayD.getDimensionPixelOffset(26, state21.C.intValue()) : num14.intValue());
        State state22 = this.b;
        Integer num15 = state.H;
        state22.H = Integer.valueOf(num15 == null ? typedArrayD.getDimensionPixelOffset(20, 0) : num15.intValue());
        State state23 = this.b;
        Integer num16 = state.F;
        state23.F = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        State state24 = this.b;
        Integer num17 = state.G;
        state24.G = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        State state25 = this.b;
        Boolean bool2 = state.I;
        state25.I = Boolean.valueOf(bool2 == null ? typedArrayD.getBoolean(0, false) : bool2.booleanValue());
        typedArrayD.recycle();
        Locale locale = state.s;
        State state26 = this.b;
        if (locale == null) {
            state26.s = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            state26.s = locale;
        }
        this.a = state;
    }
}
