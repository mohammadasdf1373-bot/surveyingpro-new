package a4;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.secmtp.sdk.core.common.nm.ww;
import com.secmtp.sdk.expressad.vv.ww.wv;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e95ed76db85a69fa58443face35ef53b55006425a06ab4ede2f7ac339dd73aaa */
/* JADX INFO: loaded from: classes.dex */
abstract class m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f236a;

    static {
        HashMap map = new HashMap(13);
        f236a = map;
        Integer numValueOf = Integer.valueOf(Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE);
        map.put("normal", numValueOf);
        Integer numValueOf2 = Integer.valueOf(ww.mv);
        map.put(TtmlNode.BOLD, numValueOf2);
        map.put("bolder", 1);
        map.put("lighter", -1);
        map.put("100", 100);
        map.put("200", 200);
        map.put("300", 300);
        map.put("400", numValueOf);
        map.put("500", 500);
        map.put("600", Integer.valueOf(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE));
        map.put("700", numValueOf2);
        map.put("800", 800);
        map.put("900", Integer.valueOf(wv.wmwv));
    }

    static Integer a(String str) {
        return (Integer) f236a.get(str);
    }
}
