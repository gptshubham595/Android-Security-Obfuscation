package androidx.lifecycle;

import a3.f;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f0 implements f.b {

    /* renamed from: a, reason: collision with root package name */
    private final a3.f f1103a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1104b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f1105c;

    /* renamed from: d, reason: collision with root package name */
    private final i3.g f1106d;

    public f0(a3.f fVar, final n0 n0Var) {
        v3.n.e(fVar, "savedStateRegistry");
        v3.n.e(n0Var, "viewModelStoreOwner");
        this.f1103a = fVar;
        this.f1106d = i3.h.b(new u3.a() { // from class: androidx.lifecycle.e0
            @Override // u3.a
            public final Object a() {
                return f0.f(n0Var);
            }
        });
    }

    private final g0 d() {
        return (g0) this.f1106d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0 f(n0 n0Var) {
        return d0.e(n0Var);
    }

    @Override // a3.f.b
    public Bundle a() {
        i3.n[] nVarArr;
        Map mapG = j3.g0.g();
        if (mapG.isEmpty()) {
            nVarArr = new i3.n[0];
        } else {
            ArrayList arrayList = new ArrayList(mapG.size());
            for (Map.Entry entry : mapG.entrySet()) {
                arrayList.add(i3.t.a((String) entry.getKey(), entry.getValue()));
            }
            nVarArr = (i3.n[]) arrayList.toArray(new i3.n[0]);
        }
        Bundle bundleA = g2.b.a((i3.n[]) Arrays.copyOf(nVarArr, nVarArr.length));
        Bundle bundleA2 = a3.j.a(bundleA);
        Bundle bundle = this.f1105c;
        if (bundle != null) {
            a3.j.b(bundleA2, bundle);
        }
        for (Map.Entry entry2 : d().e().entrySet()) {
            String str = (String) entry2.getKey();
            Bundle bundleA3 = ((a0) entry2.getValue()).a().a();
            if (!a3.c.f(a3.c.a(bundleA3))) {
                a3.j.c(bundleA2, str, bundleA3);
            }
        }
        this.f1104b = false;
        return bundleA;
    }

    public final Bundle c(String str) {
        i3.n[] nVarArr;
        v3.n.e(str, "key");
        e();
        Bundle bundle = this.f1105c;
        if (bundle == null || !a3.c.b(a3.c.a(bundle), str)) {
            return null;
        }
        Bundle bundleD = a3.c.d(a3.c.a(bundle), str);
        if (bundleD == null) {
            Map mapG = j3.g0.g();
            if (mapG.isEmpty()) {
                nVarArr = new i3.n[0];
            } else {
                ArrayList arrayList = new ArrayList(mapG.size());
                for (Map.Entry entry : mapG.entrySet()) {
                    arrayList.add(i3.t.a((String) entry.getKey(), entry.getValue()));
                }
                nVarArr = (i3.n[]) arrayList.toArray(new i3.n[0]);
            }
            bundleD = g2.b.a((i3.n[]) Arrays.copyOf(nVarArr, nVarArr.length));
            a3.j.a(bundleD);
        }
        a3.j.e(a3.j.a(bundle), str);
        if (a3.c.f(a3.c.a(bundle))) {
            this.f1105c = null;
        }
        return bundleD;
    }

    public final void e() {
        i3.n[] nVarArr;
        if (this.f1104b) {
            return;
        }
        Bundle bundleA = this.f1103a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Map mapG = j3.g0.g();
        if (mapG.isEmpty()) {
            nVarArr = new i3.n[0];
        } else {
            ArrayList arrayList = new ArrayList(mapG.size());
            for (Map.Entry entry : mapG.entrySet()) {
                arrayList.add(i3.t.a((String) entry.getKey(), entry.getValue()));
            }
            nVarArr = (i3.n[]) arrayList.toArray(new i3.n[0]);
        }
        Bundle bundleA2 = g2.b.a((i3.n[]) Arrays.copyOf(nVarArr, nVarArr.length));
        Bundle bundleA3 = a3.j.a(bundleA2);
        Bundle bundle = this.f1105c;
        if (bundle != null) {
            a3.j.b(bundleA3, bundle);
        }
        if (bundleA != null) {
            a3.j.b(bundleA3, bundleA);
        }
        this.f1105c = bundleA2;
        this.f1104b = true;
        d();
    }
}
