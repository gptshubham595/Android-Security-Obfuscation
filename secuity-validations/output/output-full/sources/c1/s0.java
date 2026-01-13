package c1;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import com.example.sample.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final v.i0 f819a = new v.i0(l0.f732f);

    /* renamed from: b, reason: collision with root package name */
    public static final v.o2 f820b = new v.o2(l0.f733g);

    /* renamed from: c, reason: collision with root package name */
    public static final v.o2 f821c;

    /* renamed from: d, reason: collision with root package name */
    public static final v.o2 f822d;

    /* renamed from: e, reason: collision with root package name */
    public static final v.o2 f823e;

    static {
        a.a.x(new e0.c(5));
        f821c = new v.o2(l0.f734h);
        f822d = new v.o2(l0.f735i);
        f823e = new v.o2(l0.f736j);
    }

    public static final void a(w wVar, o3.e eVar, v.q qVar, int i4) {
        v.y0 y0Var;
        LinkedHashMap linkedHashMap;
        boolean z4;
        qVar.U(-520299287);
        int i5 = (qVar.f(wVar) ? 4 : 2) | i4 | (qVar.f(eVar) ? 32 : 16);
        if (qVar.M(i5 & 1, (i5 & 19) != 18)) {
            Context context = wVar.getContext();
            Object objJ = qVar.J();
            Object obj = v.k.f3242a;
            if (objJ == obj) {
                objJ = v.y.k(new Configuration(context.getResources().getConfiguration()));
                qVar.b0(objJ);
            }
            v.y0 y0Var2 = (v.y0) objJ;
            Object objJ2 = qVar.J();
            if (objJ2 == obj) {
                objJ2 = new b1.a(5, y0Var2);
                qVar.b0(objJ2);
            }
            wVar.setConfigurationChangeObserver((o3.c) objJ2);
            Object objJ3 = qVar.J();
            if (objJ3 == obj) {
                objJ3 = new z0();
                qVar.b0(objJ3);
            }
            z0 z0Var = (z0) objJ3;
            p viewTreeOwners = wVar.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            v2.e eVar2 = viewTreeOwners.f793b;
            Object objJ4 = qVar.J();
            if (objJ4 == obj) {
                Object parent = wVar.getParent();
                p3.g.c(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = e0.b.class.getSimpleName() + ':' + strValueOf;
                b1.d1 d1Var = (b1.d1) ((b.j) eVar2).f269g.f335f;
                Bundle bundleH = d1Var.h(str);
                if (bundleH != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleH.keySet()) {
                        ArrayList parcelableArrayList = bundleH.getParcelableArrayList(str2);
                        p3.g.c(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>");
                        linkedHashMap.put(str2, parcelableArrayList);
                        y0Var2 = y0Var2;
                    }
                } else {
                    linkedHashMap = null;
                }
                y0Var = y0Var2;
                v.o2 o2Var = e0.d.f1111a;
                a1.d dVar = new a1.d(linkedHashMap);
                try {
                    d1Var.l(str, new b.e(1, dVar));
                    z4 = true;
                } catch (IllegalArgumentException unused) {
                    z4 = false;
                }
                Object o1Var = new o1(dVar, new p1(z4, d1Var, str));
                qVar.b0(o1Var);
                objJ4 = o1Var;
            } else {
                y0Var = y0Var2;
            }
            Object obj2 = (o1) objJ4;
            boolean zF = qVar.f(obj2);
            Object objJ5 = qVar.J();
            if (zF || objJ5 == obj) {
                objJ5 = new b1.a(6, obj2);
                qVar.b0(objJ5);
            }
            v.y.c(d3.n.f1059a, (o3.c) objJ5, qVar);
            Object objJ6 = qVar.J();
            if (objJ6 == obj) {
                if (Build.VERSION.SDK_INT < 31 || !((Vibrator) context.getSystemService(Vibrator.class)).areAllPrimitivesSupported(1, 7, 2)) {
                    objJ6 = new n1();
                } else {
                    wVar.getView();
                    objJ6 = new n1();
                }
                qVar.b0(objJ6);
            }
            s0.a aVar = (s0.a) objJ6;
            Configuration configuration = (Configuration) y0Var.getValue();
            Object objJ7 = qVar.J();
            if (objJ7 == obj) {
                objJ7 = new g1.a();
                qVar.b0(objJ7);
            }
            g1.a aVar2 = (g1.a) objJ7;
            Object objJ8 = qVar.J();
            Object obj3 = objJ8;
            if (objJ8 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                qVar.b0(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object objJ9 = qVar.J();
            if (objJ9 == obj) {
                objJ9 = new q0(configuration3, aVar2);
                qVar.b0(objJ9);
            }
            q0 q0Var = (q0) objJ9;
            boolean zF2 = qVar.f(context);
            Object objJ10 = qVar.J();
            if (zF2 || objJ10 == obj) {
                objJ10 = new p0(0, context, q0Var);
                qVar.b0(objJ10);
            }
            v.y.c(aVar2, (o3.c) objJ10, qVar);
            Object objJ11 = qVar.J();
            if (objJ11 == obj) {
                objJ11 = new g1.b();
                qVar.b0(objJ11);
            }
            g1.b bVar = (g1.b) objJ11;
            Object objJ12 = qVar.J();
            if (objJ12 == obj) {
                objJ12 = new r0(bVar);
                qVar.b0(objJ12);
            }
            r0 r0Var = (r0) objJ12;
            boolean zF3 = qVar.f(context);
            Object objJ13 = qVar.J();
            if (zF3 || objJ13 == obj) {
                objJ13 = new p0(1, context, r0Var);
                qVar.b0(objJ13);
            }
            v.y.c(bVar, (o3.c) objJ13, qVar);
            v.o1 o1Var2 = m1.f780v;
            v.y.b(new v.p1[]{f819a.a((Configuration) y0Var.getValue()), f820b.a(context), p2.a.f2511a.a(viewTreeOwners.f792a), w2.a.f3647a.a(eVar2), e0.d.f1111a.a(obj2), f823e.a(wVar.getView()), f821c.a(aVar2), f822d.a(bVar), o1Var2.a(Boolean.valueOf(((Boolean) qVar.h(o1Var2)).booleanValue() | wVar.getScrollCaptureInProgress$ui_release())), m1.f770l.a(aVar)}, d0.k.d(1059770793, new n0(wVar, z0Var, eVar), qVar), qVar, 56);
        } else {
            qVar.P();
        }
        v.r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new b1.i1(wVar, eVar, i4, 1);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
