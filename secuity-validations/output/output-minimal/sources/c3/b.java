package c3;

import a3.f;
import a3.i;
import a3.j;
import android.os.Bundle;
import androidx.lifecycle.k;
import androidx.lifecycle.m;
import androidx.lifecycle.o;
import i3.t;
import i3.x;
import j3.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: i, reason: collision with root package name */
    private static final a f1406i = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final i f1407a;

    /* renamed from: b, reason: collision with root package name */
    private final u3.a f1408b;

    /* renamed from: c, reason: collision with root package name */
    private final c f1409c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f1410d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1411e;

    /* renamed from: f, reason: collision with root package name */
    private Bundle f1412f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1413g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1414h;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a {
        public /* synthetic */ a(h hVar) {
            this();
        }

        private a() {
        }
    }

    public b(i iVar, u3.a aVar) {
        n.e(iVar, "owner");
        n.e(aVar, "onAttach");
        this.f1407a = iVar;
        this.f1408b = aVar;
        this.f1409c = new c();
        this.f1410d = new LinkedHashMap();
        this.f1414h = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(b bVar, o oVar, k.a aVar) {
        n.e(oVar, "<unused var>");
        n.e(aVar, "event");
        if (aVar == k.a.ON_START) {
            bVar.f1414h = true;
        } else if (aVar == k.a.ON_STOP) {
            bVar.f1414h = false;
        }
    }

    public final Bundle c(String str) {
        n.e(str, "key");
        if (!this.f1413g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.f1412f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleA = a3.c.a(bundle);
        Bundle bundleC = a3.c.b(bundleA, str) ? a3.c.c(bundleA, str) : null;
        j.e(j.a(bundle), str);
        if (a3.c.f(a3.c.a(bundle))) {
            this.f1412f = null;
        }
        return bundleC;
    }

    public final f.b d(String str) {
        f.b bVar;
        n.e(str, "key");
        synchronized (this.f1409c) {
            Iterator it = this.f1410d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                f.b bVar2 = (f.b) entry.getValue();
                if (n.a(str2, str)) {
                    bVar = bVar2;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    public final boolean e() {
        return this.f1414h;
    }

    public final void f() {
        if (this.f1407a.f().b() != k.b.f1122n) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f1411e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f1408b.a();
        this.f1407a.f().a(new m() { // from class: c3.a
            @Override // androidx.lifecycle.m
            public final void n(o oVar, k.a aVar) {
                b.g(this.f1405m, oVar, aVar);
            }
        });
        this.f1411e = true;
    }

    public final void h(Bundle bundle) {
        if (!this.f1411e) {
            f();
        }
        if (this.f1407a.f().b().b(k.b.f1124p)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.f1407a.f().b()).toString());
        }
        if (this.f1413g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleC = null;
        if (bundle != null) {
            Bundle bundleA = a3.c.a(bundle);
            if (a3.c.b(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundleC = a3.c.c(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.f1412f = bundleC;
        this.f1413g = true;
    }

    public final void i(Bundle bundle) {
        i3.n[] nVarArr;
        n.e(bundle, "outBundle");
        Map mapG = g0.g();
        if (mapG.isEmpty()) {
            nVarArr = new i3.n[0];
        } else {
            ArrayList arrayList = new ArrayList(mapG.size());
            for (Map.Entry entry : mapG.entrySet()) {
                arrayList.add(t.a((String) entry.getKey(), entry.getValue()));
            }
            nVarArr = (i3.n[]) arrayList.toArray(new i3.n[0]);
        }
        Bundle bundleA = g2.b.a((i3.n[]) Arrays.copyOf(nVarArr, nVarArr.length));
        Bundle bundleA2 = j.a(bundleA);
        Bundle bundle2 = this.f1412f;
        if (bundle2 != null) {
            j.b(bundleA2, bundle2);
        }
        synchronized (this.f1409c) {
            try {
                for (Map.Entry entry2 : this.f1410d.entrySet()) {
                    j.c(bundleA2, (String) entry2.getKey(), ((f.b) entry2.getValue()).a());
                }
                x xVar = x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (a3.c.f(a3.c.a(bundleA))) {
            return;
        }
        j.c(j.a(bundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleA);
    }

    public final void j(String str, f.b bVar) {
        n.e(str, "key");
        n.e(bVar, "provider");
        synchronized (this.f1409c) {
            if (this.f1410d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.f1410d.put(str, bVar);
            x xVar = x.f2830a;
        }
    }

    public final void k(String str) {
        n.e(str, "key");
        synchronized (this.f1409c) {
        }
    }
}
