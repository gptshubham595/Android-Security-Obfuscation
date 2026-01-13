package m;

import java.util.HashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f2066a = a(true);

    static {
        a(false);
    }

    public static final HashMap a(boolean z4) {
        HashMap map = new HashMap(9);
        b(map, z4, h0.b.f1334d);
        b(map, z4, h0.b.f1335e);
        b(map, z4, h0.b.f1336f);
        b(map, z4, h0.b.f1337g);
        b(map, z4, h0.b.f1338h);
        b(map, z4, h0.b.f1339i);
        b(map, z4, h0.b.f1340j);
        b(map, z4, h0.b.f1341k);
        b(map, z4, h0.b.f1342l);
        return map;
    }

    public static final void b(HashMap map, boolean z4, h0.e eVar) {
        map.put(eVar, new f(eVar, z4));
    }
}
