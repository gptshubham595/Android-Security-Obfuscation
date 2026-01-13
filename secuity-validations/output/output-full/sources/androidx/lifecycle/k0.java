package androidx.lifecycle;

import android.os.Bundle;
import android.view.View;
import b1.d1;
import com.example.sample.R;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a2.b f199a = new a2.b(2);

    /* renamed from: b, reason: collision with root package name */
    public static final a2.b f200b = new a2.b(3);

    /* renamed from: c, reason: collision with root package name */
    public static final a2.b f201c = new a2.b(4);

    /* renamed from: d, reason: collision with root package name */
    public static final a2.b f202d = new a2.b(7);

    public static final void a(q0 q0Var, d1 d1Var, w wVar) throws NoSuchMethodException, SecurityException {
        AutoCloseable autoCloseable;
        p3.g.e(d1Var, "registry");
        p3.g.e(wVar, "lifecycle");
        s2.a aVar = q0Var.f224a;
        if (aVar != null) {
            synchronized (aVar.f2867a) {
                autoCloseable = (AutoCloseable) aVar.f2868b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        i0 i0Var = (i0) autoCloseable;
        if (i0Var == null || i0Var.f198f) {
            return;
        }
        i0Var.e(wVar, d1Var);
        p pVar = wVar.f234c;
        if (pVar == p.f217e || pVar.compareTo(p.f219g) >= 0) {
            d1Var.m();
        } else {
            wVar.a(new h(wVar, d1Var));
        }
    }

    public static h0 b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            h0 h0Var = new h0();
            new LinkedHashMap();
            h0Var.f195a = new l1.m(e3.v.f1131d);
            return h0Var;
        }
        ClassLoader classLoader = h0.class.getClassLoader();
        p3.g.b(classLoader);
        bundle.setClassLoader(classLoader);
        f3.f fVar = new f3.f(bundle.size());
        for (String str : bundle.keySet()) {
            p3.g.b(str);
            fVar.put(str, bundle.get(str));
        }
        fVar.b();
        fVar.f1296p = true;
        if (fVar.f1292l <= 0) {
            fVar = f3.f.f1283q;
            p3.g.c(fVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        }
        h0 h0Var2 = new h0();
        new LinkedHashMap();
        h0Var2.f195a = new l1.m(fVar);
        return h0Var2;
    }

    public static final u c(View view) {
        p3.g.e(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            u uVar = tag instanceof u ? (u) tag : null;
            if (uVar != null) {
                return uVar;
            }
            Object objU = a.a.u(view);
            view = objU instanceof View ? (View) objU : null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00f0 A[Catch: all -> 0x00b2, TRY_LEAVE, TryCatch #1 {all -> 0x00b2, blocks: (B:16:0x0076, B:18:0x008f, B:24:0x00ac, B:27:0x00b4, B:28:0x00c8, B:34:0x00e1, B:36:0x00f0, B:30:0x00cf, B:32:0x00d8, B:19:0x0098, B:21:0x009e, B:22:0x00a6), top: B:42:0x0076, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.lifecycle.n0 d(androidx.lifecycle.u0 r9) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.k0.d(androidx.lifecycle.u0):androidx.lifecycle.n0");
    }
}
