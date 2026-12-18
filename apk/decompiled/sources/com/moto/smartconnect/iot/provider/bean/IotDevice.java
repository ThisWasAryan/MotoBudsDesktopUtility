package com.moto.smartconnect.iot.provider.bean;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import defpackage.l;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Entity
public class IotDevice implements Serializable {

    @NonNull
    @ColumnInfo
    public String address;

    @ColumnInfo
    public String battery_icon;

    @ColumnInfo
    public String battery_level;

    @ColumnInfo
    public int color;

    @ColumnInfo
    public String extra_key;

    @ColumnInfo
    public String extra_type;

    @ColumnInfo
    public String extra_value;

    @ColumnInfo
    public String image;

    @ColumnInfo
    public String intent_action;

    @ColumnInfo
    public String intent_class;

    @ColumnInfo
    public String intent_package;

    @ColumnInfo
    public String intent_type;

    @ColumnInfo
    public String model_Id;

    @ColumnInfo
    public String status;

    @ColumnInfo
    public String subTitle;

    @ColumnInfo
    public int template;

    @ColumnInfo
    public String text1;

    @ColumnInfo
    public String text10;

    @ColumnInfo
    public String text11;

    @ColumnInfo
    public String text12;

    @ColumnInfo
    public String text13;

    @ColumnInfo
    public String text14;

    @ColumnInfo
    public String text15;

    @ColumnInfo
    public String text16;

    @ColumnInfo
    public String text17;

    @ColumnInfo
    public String text18;

    @ColumnInfo
    public String text19;

    @ColumnInfo
    public String text2;

    @ColumnInfo
    public String text20;

    @ColumnInfo
    public String text3;

    @ColumnInfo
    public String text4;

    @ColumnInfo
    public String text5;

    @ColumnInfo
    public String text6;

    @ColumnInfo
    public String text7;

    @ColumnInfo
    public String text8;

    @ColumnInfo
    public String text9;

    @ColumnInfo
    public String title;

    @ColumnInfo
    public int ui_style;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        private String mAddress;
        private String mBatteryIcon;
        private String mBatteryLevel;
        private int mColor = -1;
        private String mExtraKey;
        private String mExtraType;
        private String mExtraValue;
        private String mImage;
        private String mIntentAction;
        private String mIntentClass;
        private String mIntentPackage;
        private String mIntentType;
        private String mModelId;
        private String mStatus;
        private String mSubTitle;
        private int mTemplate;
        private String mText1;
        private String mText10;
        private String mText11;
        private String mText12;
        private String mText13;
        private String mText14;
        private String mText15;
        private String mText16;
        private String mText17;
        private String mText18;
        private String mText19;
        private String mText2;
        private String mText20;
        private String mText3;
        private String mText4;
        private String mText5;
        private String mText6;
        private String mText7;
        private String mText8;
        private String mText9;
        private String mTitle;
        private int mUiStyle;

        public IotDevice build() {
            return new IotDevice(this.mAddress, this.mModelId, this.mColor, this.mUiStyle, this.mTemplate, this.mImage, this.mTitle, this.mSubTitle, this.mStatus, this.mBatteryIcon, this.mBatteryLevel, this.mIntentType, this.mIntentAction, this.mIntentPackage, this.mIntentClass, this.mExtraType, this.mExtraKey, this.mExtraValue, this.mText1, this.mText2, this.mText3, this.mText4, this.mText5, this.mText6, this.mText7, this.mText8, this.mText9, this.mText10, this.mText11, this.mText12, this.mText13, this.mText14, this.mText15, this.mText16, this.mText17, this.mText18, this.mText19, this.mText20);
        }

        public Builder setBatteryIcon(String str) {
            this.mBatteryIcon = str;
            return this;
        }

        public Builder setBatteryLevel(String str) {
            this.mBatteryLevel = str;
            return this;
        }

        public Builder setColor(int i) {
            this.mColor = i;
            return this;
        }

        public Builder setDeviceAddress(String str) {
            this.mAddress = str;
            return this;
        }

        public Builder setExtraKey(String str) {
            this.mExtraKey = str;
            return this;
        }

        public Builder setExtraType(String str) {
            this.mExtraType = str;
            return this;
        }

        public Builder setExtraValue(String str) {
            this.mExtraValue = str;
            return this;
        }

        public Builder setImage(String str) {
            this.mImage = str;
            return this;
        }

        public Builder setIntentAction(String str) {
            this.mIntentAction = str;
            return this;
        }

        public Builder setIntentClass(String str) {
            this.mIntentClass = str;
            return this;
        }

        public Builder setIntentPackage(String str) {
            this.mIntentPackage = str;
            return this;
        }

        public Builder setIntentType(String str) {
            this.mIntentType = str;
            return this;
        }

        public Builder setModelId(String str) {
            this.mModelId = str;
            return this;
        }

        public Builder setStatus(String str) {
            this.mStatus = str;
            return this;
        }

        public Builder setSubTitle(String str) {
            this.mSubTitle = str;
            return this;
        }

        public Builder setTemplate(int i) {
            this.mTemplate = i;
            return this;
        }

        public Builder setText1(String str) {
            this.mText1 = str;
            return this;
        }

        public Builder setText10(String str) {
            this.mText10 = str;
            return this;
        }

        public Builder setText11(String str) {
            this.mText11 = str;
            return this;
        }

        public Builder setText12(String str) {
            this.mText12 = str;
            return this;
        }

        public Builder setText13(String str) {
            this.mText13 = str;
            return this;
        }

        public Builder setText14(String str) {
            this.mText14 = str;
            return this;
        }

        public Builder setText15(String str) {
            this.mText15 = str;
            return this;
        }

        public Builder setText16(String str) {
            this.mText16 = str;
            return this;
        }

        public Builder setText17(String str) {
            this.mText17 = str;
            return this;
        }

        public Builder setText18(String str) {
            this.mText18 = str;
            return this;
        }

        public Builder setText19(String str) {
            this.mText19 = str;
            return this;
        }

        public Builder setText2(String str) {
            this.mText2 = str;
            return this;
        }

        public Builder setText20(String str) {
            this.mText20 = str;
            return this;
        }

        public Builder setText3(String str) {
            this.mText3 = str;
            return this;
        }

        public Builder setText4(String str) {
            this.mText4 = str;
            return this;
        }

        public Builder setText5(String str) {
            this.mText5 = str;
            return this;
        }

        public Builder setText6(String str) {
            this.mText6 = str;
            return this;
        }

        public Builder setText7(String str) {
            this.mText7 = str;
            return this;
        }

        public Builder setText8(String str) {
            this.mText8 = str;
            return this;
        }

        public Builder setText9(String str) {
            this.mText9 = str;
            return this;
        }

        public Builder setTitle(String str) {
            this.mTitle = str;
            return this;
        }

        public Builder setUiStyle(int i) {
            this.mUiStyle = i;
            return this;
        }
    }

    public IotDevice(@NonNull String str, String str2, int i, int i2, int i3, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35) {
        this.address = str;
        this.model_Id = str2;
        this.color = i;
        this.ui_style = i2;
        this.template = i3;
        this.image = str3;
        this.title = str4;
        this.subTitle = str5;
        this.status = str6;
        this.battery_icon = str7;
        this.battery_level = str8;
        this.intent_type = str9;
        this.intent_action = str10;
        this.intent_package = str11;
        this.intent_class = str12;
        this.extra_type = str13;
        this.extra_key = str14;
        this.extra_value = str15;
        this.text1 = str16;
        this.text2 = str17;
        this.text3 = str18;
        this.text4 = str19;
        this.text5 = str20;
        this.text6 = str21;
        this.text7 = str22;
        this.text8 = str23;
        this.text9 = str24;
        this.text10 = str25;
        this.text11 = str26;
        this.text12 = str27;
        this.text13 = str28;
        this.text14 = str29;
        this.text15 = str30;
        this.text16 = str31;
        this.text17 = str32;
        this.text18 = str33;
        this.text19 = str34;
        this.text20 = str35;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IotDevice{address='");
        sb.append(this.address);
        sb.append("', model_Id='");
        sb.append(this.model_Id);
        sb.append("', color='");
        sb.append(this.color);
        sb.append("', ui_style='");
        sb.append(this.ui_style);
        sb.append("', template='");
        sb.append(this.template);
        sb.append("'\n, image='");
        sb.append(this.image);
        sb.append("', title='");
        sb.append(this.title);
        sb.append("', subTitle='");
        sb.append(this.subTitle);
        sb.append("', status='");
        sb.append(this.status);
        sb.append("', battery_icon='");
        sb.append(this.battery_icon);
        sb.append("', battery_level='");
        sb.append(this.battery_level);
        sb.append("'\n, intent_type='");
        sb.append(this.intent_type);
        sb.append("', intent_action='");
        sb.append(this.intent_action);
        sb.append("', intent_package='");
        sb.append(this.intent_package);
        sb.append("', intent_class='");
        sb.append(this.intent_class);
        sb.append("'\n, extra_type='");
        sb.append(this.extra_type);
        sb.append("', extra_key='");
        sb.append(this.extra_key);
        sb.append("', extra_value='");
        sb.append(this.extra_value);
        sb.append("'\n, text1='");
        sb.append(this.text1);
        sb.append("', text2='");
        sb.append(this.text2);
        sb.append("', text3='");
        sb.append(this.text3);
        sb.append("', text4='");
        sb.append(this.text4);
        sb.append("', text5='");
        sb.append(this.text5);
        sb.append("'\n, text6='");
        sb.append(this.text6);
        sb.append("', text7='");
        sb.append(this.text7);
        sb.append("', text8='");
        sb.append(this.text8);
        sb.append("', text9='");
        sb.append(this.text9);
        sb.append("', text10='");
        sb.append(this.text10);
        sb.append("'\n, text11='");
        sb.append(this.text11);
        sb.append("', text12='");
        sb.append(this.text12);
        sb.append("', text13='");
        sb.append(this.text13);
        sb.append("', text14='");
        sb.append(this.text14);
        sb.append("', text15='");
        sb.append(this.text15);
        sb.append("'\n, text16='");
        sb.append(this.text16);
        sb.append("', text17='");
        sb.append(this.text17);
        sb.append("', text18='");
        sb.append(this.text18);
        sb.append("', text19='");
        sb.append(this.text19);
        sb.append("', text20='");
        return l.p(sb, this.text20, "'}");
    }
}
