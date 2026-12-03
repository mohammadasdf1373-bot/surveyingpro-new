package a5;

import com.secmtp.sdk.expressad.video.dynview.ww.ww;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    public static String a(double d10, String str) {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(new Locale(ww.nwm, "US"));
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.applyPattern(str);
        return decimalFormat.format(d10);
    }

    public static String b(int i10) {
        String strConcat = "#0";
        if (i10 > 0) {
            strConcat = "#0.";
        }
        while (i10 > 0) {
            strConcat = strConcat.concat("0");
            i10--;
        }
        return strConcat;
    }

    public static String c(int i10, boolean z10) {
        StringBuilder sb2 = new StringBuilder("#0");
        if (i10 > 0) {
            sb2.append('.');
            for (int i11 = 0; i11 < i10; i11++) {
                if (z10) {
                    sb2.append('0');
                } else {
                    sb2.append('#');
                }
            }
        }
        return sb2.toString();
    }

    public static List d(String str, char c10) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iIndexOf = str.indexOf(c10);
        int i10 = 0;
        while (iIndexOf != -1) {
            if (i10 == iIndexOf) {
                arrayList.add("");
            } else {
                arrayList.add(str.substring(i10, iIndexOf));
            }
            i10 = iIndexOf + 1;
            iIndexOf = str.indexOf(c10, i10);
        }
        if (i10 != str.length()) {
            arrayList.add(str.substring(i10));
        }
        return arrayList;
    }
}
