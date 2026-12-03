package a4;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f187a;

    static {
        HashMap map = new HashMap(10);
        f187a = map;
        map.put(DevicePublicKeyStringDef.NONE, a0.none);
        map.put("xMinYMin", a0.xMinYMin);
        map.put("xMidYMin", a0.xMidYMin);
        map.put("xMaxYMin", a0.xMaxYMin);
        map.put("xMinYMid", a0.xMinYMid);
        map.put("xMidYMid", a0.xMidYMid);
        map.put("xMaxYMid", a0.xMaxYMid);
        map.put("xMinYMax", a0.xMinYMax);
        map.put("xMidYMax", a0.xMidYMax);
        map.put("xMaxYMax", a0.xMaxYMax);
    }

    static a0 a(String str) {
        return (a0) f187a.get(str);
    }
}
