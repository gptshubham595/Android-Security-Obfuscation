package u2;

import a3.f;
import a3.j;
import android.os.Bundle;
import f4.s;
import i3.t;
import j3.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final Map f5137a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f5138b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f5139c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f5140d;

    /* renamed from: e, reason: collision with root package name */
    private final f.b f5141e;

    public b(Map map) {
        n.e(map, "initialState");
        this.f5137a = g0.n(map);
        this.f5138b = new LinkedHashMap();
        this.f5139c = new LinkedHashMap();
        this.f5140d = new LinkedHashMap();
        this.f5141e = new f.b() { // from class: u2.a
            @Override // a3.f.b
            public final Bundle a() {
                return b.c(this.f5136a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle c(b bVar) {
        i3.n[] nVarArr;
        for (Map.Entry entry : g0.m(bVar.f5140d).entrySet()) {
            bVar.d((String) entry.getKey(), ((s) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : g0.m(bVar.f5138b).entrySet()) {
            bVar.d((String) entry2.getKey(), ((f.b) entry2.getValue()).a());
        }
        Map map = bVar.f5137a;
        if (map.isEmpty()) {
            nVarArr = new i3.n[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry3 : map.entrySet()) {
                arrayList.add(t.a((String) entry3.getKey(), entry3.getValue()));
            }
            nVarArr = (i3.n[]) arrayList.toArray(new i3.n[0]);
        }
        Bundle bundleA = g2.b.a((i3.n[]) Arrays.copyOf(nVarArr, nVarArr.length));
        j.a(bundleA);
        return bundleA;
    }

    public final f.b b() {
        return this.f5141e;
    }

    public final void d(String str, Object obj) {
        n.e(str, "key");
        this.f5137a.put(str, obj);
        s sVar = (s) this.f5139c.get(str);
        if (sVar != null) {
            sVar.setValue(obj);
        }
        s sVar2 = (s) this.f5140d.get(str);
        if (sVar2 != null) {
            sVar2.setValue(obj);
        }
    }

    public /* synthetic */ b(Map map, int i5, h hVar) {
        this((i5 & 1) != 0 ? g0.g() : map);
    }
}
